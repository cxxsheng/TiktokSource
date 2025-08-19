package com.bytedance.android.livesdk.chatroom.replay.player.seekbar.thumbprogress;

import X.C12IR;
import X.C1637570sbg;
import X.C1718006hL;
import X.C1830406zT;
import X.C1831206zb;
import X.C20081113aw;
import X.C945080aal;
import X.InterfaceC1162304Zu;
import X.InterfaceC1830906zY;
import X.RunnableC1830706zW;
import Y.AConsumerS91S0100000_3;
import Y.AOSubscribeS358S0200000_3;
import android.animation.Animator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplaySeekBar;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class ThumbProcessViewHolder {
    public final Context LIZ;
    public final C1718006hL LIZIZ;
    public final C1830406zT LIZJ;
    public final ViewGroup LIZLLL;
    public final int LJ;
    public View LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public VideoModel LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public long LJIJI;
    public long LJIJJ;
    public int LJIJJLI;
    public int LJIL;
    public volatile int LJJ;
    public final CompositeDisposable LJJI;
    public Animator LJJIFFI;
    public Animator LJJII;
    public String LJJIII;

    public final ReplaySeekBar LJ() {
        return (ReplaySeekBar) this.LJIILL.getValue();
    }

    public final View LJFF() {
        return (View) this.LJIILJJIL.getValue();
    }

    public final TextView LJI() {
        Object value = this.LJIIJJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final C20081113aw LIZJ() {
        List<C20081113aw> thumbInfoList;
        VideoModel videoModel = this.LJIILLIIL;
        if (videoModel != null && (thumbInfoList = videoModel.getThumbInfoList()) != null && thumbInfoList.get(0) != null) {
            return thumbInfoList.get(0);
        }
        return null;
    }

    public final String LIZLLL() {
        int iHashCode;
        VideoRef videoRef;
        String str;
        VideoModel videoModel = this.LJIILLIIL;
        if (videoModel == null || (videoRef = videoModel.getVideoRef()) == null || (str = videoRef.mVideoId) == null) {
            VideoModel videoModel2 = this.LJIILLIIL;
            if (videoModel2 != null) {
                iHashCode = videoModel2.hashCode();
            } else {
                iHashCode = 0;
            }
            return String.valueOf(iHashCode);
        }
        return str;
    }

    public final boolean LIZ() {
        if (this.LIZIZ.ml1().getValue().booleanValue()) {
            C1830406zT c1830406zT = this.LIZJ;
            C20081113aw c20081113awLIZJ = LIZJ();
            c1830406zT.getClass();
            if (C1830406zT.LIZ(c20081113awLIZJ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIIIIZZ() {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        boolean z = true;
        booleanRef.element = true;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LJIJ;
        this.LIZJ.getClass();
        if (jCurrentTimeMillis <= 20) {
            z = false;
        }
        booleanRef.element = z;
        if (!z) {
            return;
        }
        int i = this.LJJ;
        this.LIZJ.getClass();
        if (i > 10) {
            ALogger.e("ThumbProcessViewHolder", "loadThumbs:Running Task up to limit,skip");
            return;
        }
        Observable observableCreate = Observable.create(new AOSubscribeS358S0200000_3(this, booleanRef, 1));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableCreate.compose(new C945080aal()).subscribe(new ThumbProcessViewHolder$loadThumbs$2(this));
    }

    public final void LJIIIZ() {
        int size;
        ArrayList<String> arrayList;
        C1830406zT c1830406zT = this.LIZJ;
        C20081113aw c20081113awLIZJ = LIZJ();
        c1830406zT.getClass();
        if (C1830406zT.LIZ(c20081113awLIZJ)) {
            final C20081113aw c20081113awLIZJ2 = LIZJ();
            this.LIZJ.getClass();
            View view = null;
            if (C1830406zT.LIZLLL(c20081113awLIZJ2) == 1) {
                View view2 = this.LJFF;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                    view2 = null;
                }
                TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.06zV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZIZ(c20081113awLIZJ2, CollectionsKt__CollectionsKt.arrayListOf(0));
                    }
                }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            }
            this.LIZJ.getClass();
            if (C1830406zT.LIZLLL(c20081113awLIZJ2) == 2) {
                LIZIZ(c20081113awLIZJ2, CollectionsKt__CollectionsKt.arrayListOf(0));
                C20081113aw c20081113awLIZJ3 = LIZJ();
                if (c20081113awLIZJ3 != null && (arrayList = c20081113awLIZJ3.LJII) != null) {
                    size = arrayList.size();
                } else {
                    size = 0;
                }
                final IntRange intRangeUntil = RangesKt___RangesKt.until(0, size);
                View view3 = this.LJFF;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                } else {
                    view = view3;
                }
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.06zX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZIZ(c20081113awLIZJ2, CollectionsKt___CollectionsKt.toList(intRangeUntil));
                    }
                }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            }
        }
    }

    public final void LJII() {
        View view;
        View view2;
        View view3;
        if (LIZ()) {
            C20081113aw c20081113awLIZJ = LIZJ();
            long jLongValue = this.LIZIZ.al1().getValue().longValue();
            C1718006hL c1718006hL = this.LIZIZ;
            float fFloatValue = ((Number) ((InterfaceC1162304Zu) c1718006hL.o.LIZ(c1718006hL, C1718006hL.F[11])).getValue()).floatValue();
            if (c20081113awLIZJ != null) {
                int iLIZIZ = (int) ((jLongValue / 1000) / c20081113awLIZJ.LIZIZ());
                this.LJIL = iLIZIZ / (c20081113awLIZJ.LIZJ(5) * c20081113awLIZJ.LIZJ(6));
                float fAbs = Math.abs(fFloatValue);
                this.LIZJ.getClass();
                if (fAbs < 800) {
                    this.LIZJ.getClass();
                    if (C1830406zT.LIZLLL(c20081113awLIZJ) == 2) {
                        if (fFloatValue > 0.0f) {
                            LIZIZ(c20081113awLIZJ, CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(this.LJIL), Integer.valueOf(this.LJIL + 1)));
                        } else if (fFloatValue < 0.0f) {
                            LIZIZ(c20081113awLIZJ, CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(this.LJIL), Integer.valueOf(this.LJIL - 1)));
                        } else if (fFloatValue == 0.0f) {
                            LIZIZ(c20081113awLIZJ, CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(this.LJIL)));
                        }
                    }
                }
                this.LIZJ.getClass();
                if (C1830406zT.LIZLLL(c20081113awLIZJ) == 1 && LIZ()) {
                    LIZIZ(c20081113awLIZJ, CollectionsKt__CollectionsKt.arrayListOf(0));
                }
                if (this.LJIJJLI != iLIZIZ || ((view3 = (View) this.LJIIIZ.getValue()) != null && view3.getVisibility() == 0)) {
                    this.LJIJJLI = iLIZIZ;
                    LJIIIIZZ();
                    return;
                }
                return;
            }
            ALogger.e("ThumbProcessViewHolder", "handleThumbShow: null currentThumbInfo");
            return;
        }
        int i = this.LJ;
        if ((i == 2 || i == 3 || i == 4 || i == 5) && (((view = (View) this.LJIIIZ.getValue()) == null || view.getVisibility() != 0) && (view2 = (View) this.LJIIIZ.getValue()) != null)) {
            TimonTransmit.android_view_View_post(view2, new RunnableC1830706zW(this, true));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("can't show thumbInfo: enable:");
        sb.append(this.LIZIZ.ml1().getValue().booleanValue());
        ALogger.d("ThumbProcessViewHolder", StringBuilderCache.release(sb));
    }

    public final <T extends View> T LJIIJ(int i) {
        View view = this.LJFF;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            view = null;
        }
        return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.06zR] */
    public final void LIZIZ(C20081113aw c20081113aw, final List<Integer> list) {
        String str;
        InterfaceC1830906zY interfaceC1830906zY;
        InterfaceC1830906zY interfaceC1830906zY2;
        if (c20081113aw != null) {
            this.LIZJ.getClass();
            if (C1830406zT.LIZ(c20081113aw)) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LJIIZILJ;
                this.LIZJ.getClass();
                if (jCurrentTimeMillis >= LivePhotoEditExperiments.DEFAULT) {
                    final long jCurrentTimeMillis2 = System.currentTimeMillis();
                    this.LJIIZILJ = jCurrentTimeMillis2;
                    C1830406zT c1830406zT = this.LIZJ;
                    Context context = this.LIZ;
                    String strLIZLLL = LIZLLL();
                    ?? r5 = new C12IR() { // from class: X.06zR
                        @Override // X.C12IR
                        public final void LIZ() {
                        }

                        @Override // X.C12IR
                        public final void onPause() {
                        }

                        @Override // X.C12IR
                        public final void onFail() {
                            this.LIZ.LJIIIIZZ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("tryDownloadThumb for ");
                            String strLIZLLL2 = this.LIZ.LIZLLL();
                            if (strLIZLLL2 == null) {
                                strLIZLLL2 = "null";
                            }
                            sb.append(strLIZLLL2);
                            sb.append(':');
                            sb.append(list);
                            sb.append(" fail!!!!");
                            ALogger.e("ThumbProcessViewHolder", StringBuilderCache.release(sb));
                        }

                        @Override // X.C12IR
                        public final void onSuccess() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("tryDownloadThumb for ");
                            String strLIZLLL2 = this.LIZ.LIZLLL();
                            if (strLIZLLL2 == null) {
                                strLIZLLL2 = "null";
                            }
                            sb.append(strLIZLLL2);
                            sb.append(':');
                            sb.append(list);
                            sb.append(" success,cost:");
                            sb.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                            ALogger.d("ThumbProcessViewHolder", StringBuilderCache.release(sb));
                            this.LIZ.LJIIIIZZ();
                        }
                    };
                    c1830406zT.getClass();
                    if (context != null && strLIZLLL != null && list != null) {
                        File fileLIZ = C1831206zb.LIZ(context);
                        Intrinsics.checkNotNullExpressionValue(fileLIZ, "getCacheDirectory(...)");
                        File file = new File(fileLIZ, "live_longvideo_thumb");
                        File file2 = new File(file, strLIZLLL);
                        if (file.exists() && file.listFiles() != null) {
                            File[] fileArrListFiles = file.listFiles();
                            Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "listFiles(...)");
                            if (fileArrListFiles.length != 0) {
                                Iterator it = ArrayIteratorKt.iterator(file.listFiles());
                                long length = 0;
                                while (it.hasNext()) {
                                    length += ((File) it.next()).length();
                                }
                                if (length > 20971520) {
                                    C1830406zT.LJ(file);
                                }
                            }
                        }
                        if (!file2.exists() && !file2.mkdirs()) {
                            return;
                        }
                        int iLIZLLL = C1830406zT.LIZLLL(c20081113aw);
                        if (iLIZLLL != 1) {
                            if (iLIZLLL == 2) {
                                Iterator<Integer> it2 = list.iterator();
                                while (it2.hasNext()) {
                                    int iIntValue = it2.next().intValue();
                                    if (iIntValue >= 0 && iIntValue < c20081113aw.LJII.size()) {
                                        String str2 = c20081113aw.LJII.get(iIntValue);
                                        Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                                        String str3 = str2;
                                        if (!new File(file2, C1830406zT.LIZJ(str3)).exists() && (interfaceC1830906zY2 = c1830406zT.LIZ) != 0) {
                                            String path = file2.getPath();
                                            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                                            interfaceC1830906zY2.LIZ(str3, path, C1830406zT.LIZJ(str3), r5);
                                        }
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        if (c20081113aw.LIZIZ.equals("")) {
                            str = c20081113aw.LJII.get(0);
                        } else {
                            str = c20081113aw.LIZIZ;
                        }
                        Intrinsics.checkNotNull(str);
                        if (!new File(file2, C1830406zT.LIZJ(str)).exists() && (interfaceC1830906zY = c1830406zT.LIZ) != 0) {
                            String path2 = file2.getPath();
                            Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
                            interfaceC1830906zY.LIZ(str, path2, C1830406zT.LIZJ(str), r5);
                        }
                    }
                }
            }
        }
    }

    public ThumbProcessViewHolder(Context context, C1718006hL mVSProgressContext, C1830406zT mThumbManager, ViewGroup parent, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mVSProgressContext, "mVSProgressContext");
        Intrinsics.checkNotNullParameter(mThumbManager, "mThumbManager");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZ = context;
        this.LIZIZ = mVSProgressContext;
        this.LIZJ = mThumbManager;
        this.LIZLLL = parent;
        this.LJ = i;
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 161));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 164));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 163));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 165));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 166));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 168));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 167));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 169));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS834S0100000_3(this, 162));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, BalanceExecutionNormalLow.ID));
        this.LJIIZILJ = -1L;
        this.LJIJJLI = -1;
        this.LJIL = -1;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJJI = compositeDisposable;
        this.LJJIII = "null";
        if (i != 1) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d40ff, parent, false);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4102, parent, false);
                    }
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4100, parent, false);
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4103, parent, false);
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4101, parent, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View view = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = null;
        }
        parent.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 0);
        ReplaySeekBar replaySeekBarLJ = LJ();
        if (replaySeekBarLJ != null) {
            replaySeekBarLJ.setThumbShow(false);
            replaySeekBarLJ.setTouchAble(false);
        }
        Disposable disposableSubscribe = mVSProgressContext.al1().onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, mVSProgressContext, 46), 185));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        compositeDisposable.add(disposableSubscribe);
        compositeDisposable.add(DataContextExtensionKt.LIZ(mVSProgressContext.pl1(), new ALambdaS887S0100000_3(this, 349)));
        Disposable disposableSubscribe2 = mVSProgressContext.pl1().onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 350), 185));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        compositeDisposable.add(disposableSubscribe2);
        compositeDisposable.add(DataContextExtensionKt.LIZ(mVSProgressContext.ol1(), new ALambdaS476S0200000_3(this, mVSProgressContext, 47)));
        compositeDisposable.add(DataContextExtensionKt.LIZ(mVSProgressContext.ll1(), new ALambdaS887S0100000_3(this, 351)));
        View view2 = this.LJFF;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootView");
        } else {
            view = view2;
        }
        UtilityKotlinExtentionsKt.LJII(view);
    }
}
