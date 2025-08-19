package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.list.util.CommonUtilKt;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.android.shopping.mall.opt.MallOptUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* renamed from: X.0Mrw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C586050Mrw extends AbstractC586030Mru {
    public final long LIZJ;
    public final int LIZLLL;
    public boolean LJ;
    public HomePageDTO LJFF;
    public final /* synthetic */ ECMallFeed LJI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C586050Mrw(ECMallFeed eCMallFeed, long j) {
        super(eCMallFeed, "load_more");
        this.LJI = eCMallFeed;
        this.LIZJ = j;
        String str = MallOptUtil.LIZ;
        this.LIZLLL = MallOptUtil.LJIIIIZZ(0, eCMallFeed.LIZJ.LIZJ);
    }

    @Override // X.AbstractC586030Mru
    public final void LIZ(String apiKey, Throwable t2) throws JSONException {
        View view;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(t2, "t");
        if (Intrinsics.areEqual(apiKey, "favorite_feed")) {
            this.LJI.LIZIZ.xo();
            ECMallFeed eCMallFeed = this.LJI;
            long j = this.LIZJ;
            int[] iArr = new int[2];
            C587290Mtw c587290Mtw = eCMallFeed.LJJJJZI;
            if (c587290Mtw != null && (view = c587290Mtw.LIZ) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            }
            eCMallFeed.LJJJJI(2, j, null, null, null, iArr[1], null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v42, types: [T, java.lang.Integer] */
    @Override // X.AbstractC586030Mru
    public final void LJFF(ECHybridNetworkVO requestVO, String apiKey, String result) throws JSONException {
        Object objCreateFailure;
        final String str;
        boolean z;
        C404390Fmc c404390FmcLIZLLL;
        Map<String, C586060Mrx> mapLJ;
        C586060Mrx c586060Mrx;
        View view;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(requestVO, "requestVO");
        if (Intrinsics.areEqual(apiKey, "favorite_feed")) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            try {
                objectRef.element = this.LJI.LJJII(result, requestVO, "load_more", this.LJFF);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.ecm15", "hsu", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Lazy lazy = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C0NBA.LIZIZ, "handle load success on normal fetch");
                EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
            }
            Integer num = (Integer) objectRef.element;
            if (num != null && num.intValue() == -1011) {
                str = "sid_not_match";
            } else {
                str = null;
            }
            int[] iArr = new int[2];
            C587290Mtw c587290Mtw = this.LJI.LJJJJZI;
            if (c587290Mtw != null && (view = c587290Mtw.LIZ) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            }
            final int i = iArr[1];
            if (((Boolean) this.LJI.LJJIII.getValue()).booleanValue()) {
                final ECMallFeed eCMallFeed = this.LJI;
                final long j = eCMallFeed.LJJJJZ;
                eCMallFeed.LJIIZILJ.post(new Runnable() { // from class: X.0Mry
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        eCMallFeed.LJJJJI(1, this.LIZJ, Long.valueOf(jCurrentTimeMillis), objectRef.element, str, i, Long.valueOf(j));
                    }
                });
                z = true;
            } else {
                z = true;
                this.LJI.LJJJJI(1, this.LIZJ, Long.valueOf(jCurrentTimeMillis), (Integer) objectRef.element, str, i, null);
            }
            this.LJI.LJJIJL(this.LIZLLL);
            if (i > 0) {
                String str2 = MallOptUtil.LIZ;
                String str3 = this.LJI.LIZJ.LIZJ;
                C404390Fmc c404390FmcLIZLLL2 = MallOptUtil.LJ().LIZLLL();
                if (c404390FmcLIZLLL2 != null && (c404390FmcLIZLLL = MallOptUtil.LJ().LIZLLL()) != null && (mapLJ = c404390FmcLIZLLL.LJ()) != null && (c586060Mrx = mapLJ.get(str3)) != null) {
                    Integer numLIZ = c586060Mrx.LIZ();
                    if (numLIZ == null) {
                        numLIZ = c404390FmcLIZLLL2.LIZ();
                    }
                    Boolean boolLIZIZ = c586060Mrx.LIZIZ();
                    if (boolLIZIZ == null) {
                        boolLIZIZ = c404390FmcLIZLLL2.LIZIZ();
                    }
                    Long lLIZJ = c586060Mrx.LIZJ();
                    if (lLIZJ == null) {
                        lLIZJ = c404390FmcLIZLLL2.LIZJ();
                    }
                    Integer numLIZLLL = c586060Mrx.LIZLLL();
                    if (numLIZLLL == null) {
                        numLIZLLL = c404390FmcLIZLLL2.LIZLLL();
                    }
                    CommonUtilKt.postFrameCallbackCompat(new ALambdaS539S0200000_14(this.LJI, new C586060Mrx(numLIZ, boolLIZIZ, lLIZJ, numLIZLLL), 46));
                }
            }
            this.LJI.LLFFF = z;
        }
    }

    @Override // X.AbstractC586030Mru, com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LIZJ(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(requestVO, "requestVO");
        if (((Boolean) this.LJI.LJJIIJ.getValue()).booleanValue()) {
            if (Intrinsics.areEqual(apiKey, "favorite_feed") && this.LJ) {
                return;
            }
            if (Intrinsics.areEqual(apiKey, "favorite_feed")) {
                this.LJ = true;
            }
            super.LIZJ(requestVO, apiKey, result, z);
            return;
        }
        super.LIZJ(requestVO, apiKey, result, z);
    }

    @Override // X.AbstractC586030Mru, com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LIZLLL(final ECHybridNetworkVO requestVO, final String apiKey, final String result, final boolean z) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(requestVO, "requestVO");
        C582800Mmh.LIZJ(apiKey, result, requestVO);
        if (((Boolean) this.LJI.LJJIIJ.getValue()).booleanValue() && Intrinsics.areEqual(apiKey, "favorite_feed")) {
            try {
                this.LJFF = (HomePageDTO) new Gson().fromJson(result, HomePageDTO.class);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.ecm15", "ores", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            AsyncStackHandler.postAtFrontOfQueue(this.LJI.LJIIZILJ, new Runnable() { // from class: X.0Ms0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ(requestVO, apiKey, result, z);
                }
            });
        }
    }
}
