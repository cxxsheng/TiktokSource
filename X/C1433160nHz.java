package X;

import Y.AActionS591S0100000_30;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Completable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nHz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1433160nHz extends ConstraintLayout {
    public final String a;
    public final LiveEffectScene b;
    public final WeakReference<LifecycleOwner> c;
    public final Lazy d;
    public final CompositeDisposable e;
    public final C1433170nI0 f;
    public final Lazy g;

    private final C1433250nI8 getAdjustBarListAdapter() {
        return (C1433250nI8) this.g.getValue();
    }

    private final RecyclerView getAdjustBarRecyclerView() {
        return (RecyclerView) this.d.getValue();
    }

    private final C1432540nGz getStickerDataViewModel() {
        return (C1432540nGz) C1431410nFA.LIZIZ(this.b, this.a, C1432540nGz.class);
    }

    private final C1431870nFu getStickerUIViewModel() {
        return (C1431870nFu) C1431410nFA.LIZIZ(this.b, this.a, C1431870nFu.class);
    }

    public final C1431930nG0 getStickerRenderViewModel() {
        return (C1431930nG0) C1431410nFA.LIZIZ(this.b, this.a, C1431930nG0.class);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        C1431930nG0 stickerRenderViewModel;
        MutableLiveData<Sticker> mutableLiveData;
        Completable completableYk1;
        Disposable disposableSubscribe;
        super.onAttachedToWindow();
        C1432540nGz stickerDataViewModel = getStickerDataViewModel();
        if (stickerDataViewModel != null && (completableYk1 = stickerDataViewModel.Yk1()) != null && (disposableSubscribe = completableYk1.subscribe(new AActionS591S0100000_30(this, 15))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.e);
        }
        LifecycleOwner lifecycleOwner = this.c.get();
        if (lifecycleOwner != null && (stickerRenderViewModel = getStickerRenderViewModel()) != null && (mutableLiveData = stickerRenderViewModel.f) != null) {
            mutableLiveData.observe(lifecycleOwner, new C506060JmD(new ALambdaS914S0100000_30(this, 797)));
        }
        RecyclerView adjustBarRecyclerView = getAdjustBarRecyclerView();
        if (adjustBarRecyclerView != null) {
            final Context context = adjustBarRecyclerView.getContext();
            adjustBarRecyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.bytedance.android.live.effect.common.LiveCommonStickerAdjustBarView$initView$1$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollVertically() {
                    return false;
                }
            });
            adjustBarRecyclerView.setAdapter(getAdjustBarListAdapter());
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.com.LiveCommonStickerAdjustBarView", "com_bytedance_android_live_effect_common_LiveCommonStickerAdjustBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D1(com.bytedance.android.livesdkapi.depend.model.Sticker r10) {
        /*
            r9 = this;
            X.0nI8 r6 = r9.getAdjustBarListAdapter()
            X.0nG0 r8 = r9.getStickerRenderViewModel()
            if (r8 == 0) goto L12
            if (r10 != 0) goto L30
            java.util.Map r5 = kotlin.collections.MapsKt.emptyMap()
            if (r5 != 0) goto L16
        L12:
            java.util.Map r5 = kotlin.collections.MapsKt.emptyMap()
        L16:
            r6.getClass()
            java.lang.String r0 = "initValueMap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r6.c = r10
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r6.d
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            r0.clear()
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r6.d
            r0.putAll(r5)
            r6.notifyDataSetChanged()
            return
        L30:
            java.util.List r2 = r10.getComposerConfigList()
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r0)
            int r1 = kotlin.collections.MapsKt.mapCapacity(r0)
            r0 = 16
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r0)
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>(r0)
            java.util.Iterator r7 = r2.iterator()
        L4d:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L16
            java.lang.Object r4 = r7.next()
            X.0nKc r4 = (X.C1434790nKc) r4
            java.lang.String r3 = r4.LJFF()
            com.bytedance.android.live.effect.api.ILiveEffectComposerManager r2 = r8.Zk1()
            java.lang.String r1 = r10.getEffectId()
            java.lang.String r0 = r4.LJFF()
            java.lang.Float r0 = r2.LLLZLL(r1, r0)
            if (r0 != 0) goto L87
            int r0 = r4.LIZ()
        L73:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
            java.lang.Object r1 = r0.getFirst()
            java.lang.Object r0 = r0.getSecond()
            r5.put(r1, r0)
            goto L4d
        L87:
            float r0 = r0.floatValue()
            int r0 = X.C1434810nKe.LIZ(r4, r0)
            goto L73
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1433160nHz.D1(com.bytedance.android.livesdkapi.depend.model.Sticker):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0nI0] */
    public C1433160nHz(Context mContext, LiveEffectContextFactoryDelegate$Type type, LiveEffectScene scene, WeakReference lifecycleOwner) throws Throwable {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = "live_camera_move";
        this.b = scene;
        this.c = lifecycleOwner;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3b2d, this, true);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 503));
        this.e = new CompositeDisposable();
        this.f = new InterfaceC1433280nIB() { // from class: X.0nI0
            @Override // X.InterfaceC1433280nIB
            public final void LIZ(Sticker sticker, C1434790nKc composerConfig) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(composerConfig, "composerConfig");
            }

            @Override // X.InterfaceC1433280nIB
            public final void LIZIZ(Sticker sticker, C1434790nKc composerConfig, int i) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                Intrinsics.checkNotNullParameter(composerConfig, "composerConfig");
                C1431930nG0 stickerRenderViewModel = this.LIZ.getStickerRenderViewModel();
                if (stickerRenderViewModel != null) {
                    stickerRenderViewModel.Zk1().LLLZIL(stickerRenderViewModel.e, sticker, composerConfig.LJFF(), C1434810nKe.LIZLLL(composerConfig, i), ILiveEffectComposerManager.EffectInstanceType.DEFAULT, null);
                }
            }
        };
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 502));
    }
}
