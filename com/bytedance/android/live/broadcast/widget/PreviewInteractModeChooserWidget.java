package com.bytedance.android.live.broadcast.widget;

import X.AbstractC1444290nZw;
import X.C1443590nYo;
import X.C1443610nYq;
import X.C1443740nZ3;
import X.C1444340na1;
import X.C1444370na4;
import X.C1621630sBy;
import X.C280670AsY;
import X.InterfaceC1445080nbD;
import Y.AConsumerS117S0100000_30;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.model.AudioInteractMode;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewInteractModeChooserWidget extends AbsPreviewWidget {
    public static final Lazy<String> r;
    public static final Map<AudioInteractMode, C1443610nYq> s;

    /* renamed from: t, reason: collision with root package name */
    public static final Map<AudioInteractMode, C1443610nYq> f5685t;
    public final String p = "PreviewInteractModeChooserWidget";
    public C1443740nZ3 q = new C1443740nZ3(false, false, false);

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d386a;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    public final String Ah() {
        PreviewSourceParam value = ((StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class).getValue()).Vl1().getValue();
        if (value != null) {
            return value.getQuickLiveSource();
        }
        return null;
    }

    public final AbstractC1444290nZw Bh() {
        C280670AsY c280670AsYLIZIZ;
        C1444370na4 c1444370na4;
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null && (c280670AsYLIZIZ = interfaceC1445080nbD.LIZIZ()) != null && (c1444370na4 = (C1444370na4) c280670AsYLIZIZ.getAbility(C1444370na4.class)) != null) {
            return c1444370na4.getValue();
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1445080nbD interfaceC1445080nbD;
        C280670AsY c280670AsYLIZIZ;
        C1444370na4 c1444370na4;
        Observable<AbstractC1444290nZw> observableLIZ;
        Disposable disposableSubscribe;
        super.onCreate();
        ((StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class).getValue()).al1().LIZ(new ALambdaS914S0100000_30(this, 398));
        Jg().bl1(new ALambdaS914S0100000_30(this, 399));
        if (C1443590nYo.LIZ(Ah()) && (interfaceC1445080nbD = this.f) != null && (c280670AsYLIZIZ = interfaceC1445080nbD.LIZIZ()) != null && (c1444370na4 = (C1444370na4) c280670AsYLIZIZ.getAbility(C1444370na4.class)) != null && (observableLIZ = c1444370na4.LIZ()) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 400), 191))) != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037 A[PHI: r1 r2
      0x0037: PHI (r1v7 kotlin.Pair<java.lang.Integer, java.lang.Integer>) = (r1v6 kotlin.Pair<java.lang.Integer, java.lang.Integer>), (r1v11 kotlin.Pair<java.lang.Integer, java.lang.Integer>) binds: [B:13:0x0035, B:11:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x0037: PHI (r2v5 com.bytedance.android.live.broadcast.preview.StartLiveViewModel) = 
      (r2v4 com.bytedance.android.live.broadcast.preview.StartLiveViewModel)
      (r2v9 com.bytedance.android.live.broadcast.preview.StartLiveViewModel)
     binds: [B:13:0x0035, B:11:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zh() {
        /*
            r6 = this;
            X.0Oqj r0 = new com.bytedance.android.livesdk.config.SSettingKey<java.lang.Boolean>() { // from class: X.0Oqj
                static {
                    /*
                        X.0Oqj r0 = new X.0Oqj
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0Oqj) X.0Oqj.LIZ X.0Oqj
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C636260Oqj.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        java.lang.String r2 = "视频聊自动取消横屏开播"
                        java.lang.Boolean r1 = java.lang.Boolean.TRUE
                        java.lang.String r0 = "live_not_surpport_chat_room_in_landscape_mode"
                        r3.<init>(r0, r2, r1, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C636260Oqj.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r4 = 0
            if (r0 == 0) goto L87
            java.lang.Class<com.bytedance.android.live.broadcast.preview.StartLiveViewModel> r0 = com.bytedance.android.live.broadcast.preview.StartLiveViewModel.class
            kotlin.Lazy r0 = com.bytedance.android.live.broadcast.preview.base.IPreviewWidget.DefaultImpls.LIZIZ(r6, r0)
            if (r0 == 0) goto Led
            java.lang.Object r2 = r0.getValue()
            com.bytedance.android.live.broadcast.preview.StartLiveViewModel r2 = (com.bytedance.android.live.broadcast.preview.StartLiveViewModel) r2
            if (r2 == 0) goto L2d
            X.04Zy r0 = r2.rl1()
            if (r0 == 0) goto L2d
            java.lang.Object r1 = r0.getValue()
            kotlin.Pair r1 = (kotlin.Pair) r1
            if (r1 != 0) goto L37
        L2d:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r0 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LIVE_BROADCAST_PREVIEW_LANDSCAPE_RATIO
            java.lang.Object r1 = r0.LIZ()
            kotlin.Pair r1 = (kotlin.Pair) r1
            if (r1 == 0) goto L87
        L37:
            java.lang.Object r0 = r1.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != 0) goto L4f
            java.lang.Object r0 = r1.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 == 0) goto L87
        L4f:
            r5 = 0
            if (r2 == 0) goto L68
            X.04Zy r3 = r2.rl1()
            if (r3 == 0) goto L68
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r2.<init>(r1, r0)
            r3.setValue(r2)
        L68:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r3 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LIVE_BROADCAST_PREVIEW_LANDSCAPE_RATIO
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r2.<init>(r1, r0)
            r3.getClass()
            X.C289910BHu.LJ(r3, r2)
            r0 = 2131862226(0x7f11a2d2, float:1.9358347E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
        L87:
            X.0nbD r0 = r6.f
            if (r0 == 0) goto Leb
            X.0AsY r1 = r0.LIZIZ()
            if (r1 == 0) goto Leb
            java.lang.Class<X.0nZ5> r0 = X.C1443760nZ5.class
            X.0nb7 r0 = r1.getAbility(r0)
            X.0nZ5 r0 = (X.C1443760nZ5) r0
            if (r0 == 0) goto Leb
            X.0nZ6 r5 = r0.c
        L9d:
            java.lang.Class<com.bytedance.android.live.broadcast.preview.StartLiveViewModel> r0 = com.bytedance.android.live.broadcast.preview.StartLiveViewModel.class
            kotlin.Lazy r0 = com.bytedance.android.live.broadcast.preview.base.IPreviewWidget.DefaultImpls.LIZIZ(r6, r0)
            if (r0 == 0) goto Lab
            java.lang.Object r4 = r0.getValue()
            com.bytedance.android.live.broadcast.preview.StartLiveViewModel r4 = (com.bytedance.android.live.broadcast.preview.StartLiveViewModel) r4
        Lab:
            r3 = 12
            if (r5 == 0) goto Le8
            int r1 = r5.LIZIZ()
            r2 = 2
            if (r5 == 0) goto Le9
            int r0 = r5.LIZJ()
        Lba:
            if (r1 != r3) goto Lbf
            r3 = 12
            r2 = r0
        Lbf:
            if (r5 == 0) goto Le8
            if (r4 == 0) goto Le8
            X.04Zt r1 = r4.gm1()
            if (r1 == 0) goto Ld0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r1.setValue(r0)
        Ld0:
            X.04Zt r1 = r4.im1()
            if (r1 == 0) goto Ldd
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1.setValue(r0)
        Ldd:
            X.04Zt r1 = r4.Sl1()
            if (r1 == 0) goto Le8
            com.bytedance.android.live.broadcast.model.VideoInteractMode r0 = com.bytedance.android.live.broadcast.model.VideoInteractMode.CHATROOM
            r1.setValue(r0)
        Le8:
            return
        Le9:
            r0 = 2
            goto Lba
        Leb:
            r5 = r4
            goto L9d
        Led:
            r2 = r4
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.PreviewInteractModeChooserWidget.zh():void");
    }

    static {
        Lazy<String> lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(33));
        r = lazy;
        AudioInteractMode audioInteractMode = AudioInteractMode.Radio;
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119068);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        AudioInteractMode audioInteractMode2 = AudioInteractMode.Chat;
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119062);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        AudioInteractMode audioInteractMode3 = AudioInteractMode.KTV;
        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119067);
        Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
        AudioInteractMode audioInteractMode4 = AudioInteractMode.Chorus;
        String value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "access$getAudioChorusTitle(...)");
        s = MapsKt__MapsKt.mapOf(TuplesKt.to(audioInteractMode, new C1443610nYq(strLJJIII, R.drawable.__res_0x7f0868c8, R.drawable.__res_0x7f0868c9)), TuplesKt.to(audioInteractMode2, new C1443610nYq(strLJJIII2, R.drawable.__res_0x7f0868be, R.drawable.__res_0x7f0868c1)), TuplesKt.to(audioInteractMode3, new C1443610nYq(strLJJIII3, R.drawable.__res_0x7f0868c6, R.drawable.__res_0x7f0868c7)), TuplesKt.to(audioInteractMode4, new C1443610nYq(value, R.drawable.__res_0x7f0868c2, R.drawable.__res_0x7f0868c3)));
        String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f119069);
        Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
        String strLJJIII5 = C1621630sBy.LJJIII(R.string.__res_0x7f119063);
        Intrinsics.checkNotNullExpressionValue(strLJJIII5, "getString(...)");
        String strLJJIII6 = C1621630sBy.LJJIII(R.string.__res_0x7f119067);
        Intrinsics.checkNotNullExpressionValue(strLJJIII6, "getString(...)");
        String strLJJIII7 = C1621630sBy.LJJIII(R.string.__res_0x7f119066);
        Intrinsics.checkNotNullExpressionValue(strLJJIII7, "getString(...)");
        AudioInteractMode audioInteractMode5 = AudioInteractMode.VideoChat;
        String strLJJIII8 = C1621630sBy.LJJIII(R.string.__res_0x7f119064);
        Intrinsics.checkNotNullExpressionValue(strLJJIII8, "getString(...)");
        f5685t = MapsKt__MapsKt.mapOf(TuplesKt.to(audioInteractMode, new C1443610nYq(strLJJIII4, 0, 0)), TuplesKt.to(audioInteractMode2, new C1443610nYq(strLJJIII5, 0, 0)), TuplesKt.to(audioInteractMode3, new C1443610nYq(strLJJIII6, 0, 0)), TuplesKt.to(audioInteractMode4, new C1443610nYq(strLJJIII7, 0, 0)), TuplesKt.to(audioInteractMode5, new C1443610nYq(strLJJIII8, 0, 0)));
    }

    public static void Dh(AbstractC1444290nZw abstractC1444290nZw) {
        if (Intrinsics.areEqual(abstractC1444290nZw, C1444340na1.LIZJ)) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null) {
                iInteractService.updateSwitchSceneSource("live_shoot_page_chatroom_tab");
                return;
            }
            return;
        }
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 == null) {
            return;
        }
        iInteractService2.updateSwitchSceneSource("live_shoot_page");
    }

    public final void Ch(C1443740nZ3 c1443740nZ3) {
        this.q = c1443740nZ3;
        if (C1443590nYo.LIZ(Ah())) {
            if (c1443740nZ3.LIZJ && c1443740nZ3.LIZIZ) {
                xh();
                return;
            } else {
                dc();
                return;
            }
        }
        if (c1443740nZ3.LIZ && c1443740nZ3.LIZIZ) {
            xh();
        } else {
            dc();
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        boolean z;
        String str;
        if (C1443590nYo.LIZ(Ah())) {
            boolean zAreEqual = Intrinsics.areEqual(Bh(), C1444340na1.LIZJ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[PreviewInteractModeChooserWidget] onLiveModeChange isTitleInteractTab:");
            sb.append(zAreEqual);
            sb.append(" liveMode:");
            if (liveMode != null) {
                str = liveMode.sceneName;
            } else {
                str = null;
            }
            sb.append(str);
            ALogger.i("StartInteractOpt", StringBuilderCache.release(sb));
            Ch(C1443740nZ3.LIZ(this.q, false, false, zAreEqual, 3));
            if (zAreEqual && liveMode == LiveMode.VIDEO) {
                zh();
                return;
            }
            return;
        }
        C1443740nZ3 c1443740nZ3 = this.q;
        if (liveMode == LiveMode.AUDIO) {
            z = true;
        } else {
            z = false;
        }
        Ch(C1443740nZ3.LIZ(c1443740nZ3, z, false, false, 6));
    }
}
