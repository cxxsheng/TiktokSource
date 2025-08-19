package X;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.api.TtlType;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bxQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997570bxQ extends AbstractC977160bQV {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final C980500bVt LIZIZ;
    public final C997590bxS LIZJ;
    public final SparseArray<Integer> LIZLLL;
    public final ConcurrentLinkedQueue<DuxTextView> LJ;
    public volatile boolean LJFF;
    public volatile boolean LJI;
    public final TransmitHandler LJII;

    @Override // X.AbstractC977160bQV
    public final void LIZIZ() {
        this.LJFF = true;
        Nita nita = Nita.INSTANCE;
        getClass();
        Context context = this.LIZ.LIZ;
        nita.getClass();
        Nita.LJ(context, "SaasFeedCardNitaView");
        this.LJ.clear();
        Log.INSTANCE.d("NativePreloadAbility", "onLifecycleOwnerDestroy");
    }

    public final DuxTextView LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!Intrinsics.areEqual(this.LIZ.LIZ, context)) {
            Log.INSTANCE.d("NativePreloadAbility", "获取预创建的TextView失败，context不一致");
            return null;
        }
        DuxTextView duxTextViewPoll = this.LJ.poll();
        if (this.LJ.size() < this.LIZIZ.LJI() && !this.LJI) {
            this.LJI = true;
            this.LJII.post(new Runnable() { // from class: X.0bxR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Log log = Log.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("校验预创建TextView个数，PoolSize = ");
                    sb.append(this.a.LJ.size());
                    sb.append("，ConfigMinCount = ");
                    sb.append(this.a.LIZIZ.LJI());
                    log.d("NativePreloadAbility", StringBuilderCache.release(sb));
                    if (this.a.LJ.size() < this.a.LIZIZ.LJFF()) {
                        C997570bxQ c997570bxQ = this.a;
                        c997570bxQ.LJ(c997570bxQ.LIZIZ.LJI() - this.a.LJ.size(), c997570bxQ.LIZ.LIZ);
                    }
                    this.a.LJI = false;
                }
            });
        }
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取预创建的TextView：");
        sb.append(duxTextViewPoll);
        log.d("NativePreloadAbility", StringBuilderCache.release(sb));
        return duxTextViewPoll;
    }

    public final void LJ(final int i, final Context context) {
        if (i <= 0) {
            return;
        }
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("预创建TextView,count = ");
        sb.append(i);
        log.d("NativePreloadAbility", StringBuilderCache.release(sb));
        ThreadPoolHelper.getScheduledExecutor().execute(new Runnable() { // from class: X.0bxT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                for (int i2 = 0; i2 < i && !this.LJFF; i2++) {
                    DuxTextView duxTextView = new DuxTextView(context, null, 0);
                    if (!this.LJFF) {
                        this.LJ.add(duxTextView);
                        Log log2 = Log.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("存入预创建的TextView，PoolSize = ");
                        sb2.append(this.LJ.size());
                        log2.d("NativePreloadAbility", StringBuilderCache.release(sb2));
                    }
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0bxS, com.bytedance.nita.api.INitaView] */
    public C997570bxQ(C977220bQb pagePerfContext, C980500bVt config) {
        Context context;
        super(pagePerfContext);
        Intrinsics.checkNotNullParameter(pagePerfContext, "pagePerfContext");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ = config;
        ?? r4 = new AbsNitaView() { // from class: X.0bxS
            @Override // com.bytedance.nita.api.INitaView
            public final int theme() {
                return 0;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final String viewTag() {
                return "SaasFeedCardNitaView";
            }

            @Override // com.bytedance.nita.api.INitaView
            public final NitaSchdulerType schdulerType() {
                return NitaSchdulerType.AT_ONCE;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final TtlType ttlType() {
                return TtlType.ACTIVITY_DESTORY;
            }

            @Override // com.bytedance.nita.api.INitaView
            public final int[] layoutResIds() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d14f9));
                arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d14f5));
                arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d14fc));
                arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d2690));
                return CollectionsKt___CollectionsKt.toIntArray(arrayList);
            }
        };
        this.LIZJ = r4;
        this.LIZLLL = new SparseArray<>();
        this.LJ = new ConcurrentLinkedQueue<>();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NativePreloadAbility_<init>_mainHandler");
        this.LJII = transmitHandler;
        this.LJFF = false;
        if (config.LIZ() == 1 && config.LJ() > 0 && (context = pagePerfContext.LIZ) != null) {
            Nita nita = Nita.INSTANCE;
            if (!nita.hasNitaView("SaasFeedCardNitaView")) {
                nita.addNitaView(r4);
            }
            nita.preCreateView("SaasFeedCardNitaView", config.LJ(), context);
            for (int i : r4.layoutResIds()) {
                this.LIZLLL.put(i, Integer.valueOf(this.LIZIZ.LJ()));
            }
            Log.INSTANCE.d("NativePreloadAbility", "开始预解析View");
        }
        if (this.LIZIZ.LIZJ() == 1 && this.LIZIZ.LJFF() > 0) {
            LJ(this.LIZIZ.LJFF(), pagePerfContext.LIZ);
        }
        if (this.LIZIZ.LIZIZ() == 1) {
            Log.INSTANCE.d("NativePreloadAbility", "预创建LivePlayerView");
            Context context2 = this.LIZ.LIZ;
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            final C998040byB c998040byB = (C998040byB) ViewModelProviders.of((FragmentActivity) context2).get(C998040byB.class);
            ThreadPoolHelper.getScheduledExecutor().execute(new Runnable() { // from class: X.0bxx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C998040byB c998040byB2 = c998040byB;
                    Context context3 = this.LIZ.LIZ;
                    C0ZP5 c0zp5 = C0ZP4.LIZ;
                    c998040byB2.Yk1(context3, new C903750ZQs(C0ZP6.LIZ("nearby_feed_preview"), "nearby_feed_preview", null, false, false, false, null, false, 2044));
                }
            });
        }
    }

    public final View LJI(Context context, int i, ViewGroup viewGroup) throws Throwable {
        int iIntValue;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Integer num = this.LIZLLL.get(i);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (this.LIZIZ.LIZ() == 1 && iIntValue > 0) {
            try {
                C997590bxS c997590bxS = this.LIZJ;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                View view = c997590bxS.getView(i, (Activity) context, true);
                if (viewGroup != null) {
                    viewGroup.addView(view);
                }
                Log.INSTANCE.d("NativePreloadAbility", "预取view成功");
                Result.m1866constructorimpl(view);
                obj = view;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.per1.nat10.nat33", "gvinn", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
            Object obj2 = obj;
            if (thM1869exceptionOrNullimpl != null) {
                Log.INSTANCE.d("NativePreloadAbility", "预取view失败，走到兜底逻辑2");
                Object objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, true);
                Intrinsics.checkNotNullExpressionValue(objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                obj2 = objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = (View) obj2;
        } else {
            Log.INSTANCE.d("NativePreloadAbility", "未命中实验");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
            Log.INSTANCE.d("NativePreloadAbility", "预取view失败，走到兜底逻辑1");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, true);
        }
        if (iIntValue > 0) {
            this.LIZLLL.put(i, Integer.valueOf(iIntValue - 1));
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
