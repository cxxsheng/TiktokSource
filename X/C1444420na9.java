package X;

import com.bytedance.android.live.broadcast.api.model.PreCreateInfoResponse;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.broadcast.preview.v2.scene.abi.LiveModeJudgement;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.setting.StartPageAbConfig;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0na9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444420na9 implements InterfaceC1447060neP {
    public final StartLiveScene LIZ;

    @Override // X.InterfaceC1447060neP
    public final AbstractC783390UhS getName() {
        return C1446810ne0.LIZ;
    }

    @Override // X.InterfaceC1447060neP
    public final void run() {
        LiveMode liveModeValueOf;
        InterfaceC1162704Zy<PreCreateInfoResponse> interfaceC1162704ZyJl1;
        PreCreateInfoResponse value;
        StartLiveScene startLiveScene = this.LIZ;
        C1444390na6 c1444390na6 = new C1444390na6(startLiveScene, startLiveScene.LJ().LJIIL);
        c1444390na6.NW(this.LIZ.g);
        c1444390na6.NW(this.LIZ.e);
        c1444390na6.NW(new InterfaceC1444400na7() { // from class: X.0naB
            @Override // X.InterfaceC1444400na7
            public final void G2(LiveMode liveMode, LiveMode mode) {
                InterfaceC1302800jtj interfaceC1302800jtj;
                Intrinsics.checkNotNullParameter(mode, "mode");
                if (this.a.LIZ.LJ().LJI && (interfaceC1302800jtj = this.a.LIZ.l) != null) {
                    interfaceC1302800jtj.P1(mode);
                }
            }
        });
        c1444390na6.NW(new InterfaceC1444400na7() { // from class: X.0naA
            @Override // X.InterfaceC1444400na7
            public final void G2(LiveMode liveMode, LiveMode mode) {
                Intrinsics.checkNotNullParameter(mode, "mode");
                this.a.LIZ.e.LIZLLL().gl1().setValue(mode);
            }
        });
        this.LIZ.j.LIZ(InterfaceC1444510naI.class, c1444390na6);
        if (StartPageAbConfig.LIZLLL()) {
            PreviewWidgetContext previewWidgetContextLIZLLL = c1444390na6.a.e.LIZLLL();
            if (previewWidgetContextLIZLLL != null && (interfaceC1162704ZyJl1 = previewWidgetContextLIZLLL.jl1()) != null && (value = interfaceC1162704ZyJl1.getValue()) != null) {
                LiveModeJudgement liveModeJudgement = c1444390na6.e;
                StartLiveScene startLiveScene2 = c1444390na6.a;
                PreviewSourceParam previewSourceParam = c1444390na6.b;
                liveModeJudgement.getClass();
                Intrinsics.checkNotNullParameter(startLiveScene2, "startLiveScene");
                liveModeJudgement.LIZ(new C1443760nZ5(startLiveScene2, value, previewSourceParam));
                liveModeJudgement.LIZ(new C1444370na4(startLiveScene2, value, previewSourceParam));
                return;
            }
            return;
        }
        PreviewSourceParam previewSourceParam2 = c1444390na6.b;
        if (LivePluginProperties.LIVE_BROADCAST_IS_MEDIA.LIZ().booleanValue()) {
            liveModeValueOf = LiveMode.MEDIA;
        } else {
            String liveScene = null;
            if (previewSourceParam2 != null) {
                try {
                    liveScene = previewSourceParam2.getLiveScene();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.uti.liv205", "glivmod1", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("SelectLiveTypeWidget", "sourceParams json parse error");
                }
            }
            liveModeValueOf = LiveMode.createBySchemeLiveScene(liveScene);
            if (liveModeValueOf == null) {
                try {
                    String strLIZ = LivePluginProperties.LIVE_START_LIVE_MODE_NAME.LIZ();
                    Intrinsics.checkNotNullExpressionValue(strLIZ, "getValue(...)");
                    liveModeValueOf = LiveMode.valueOf(strLIZ);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.w.uti.liv205", "glivmod1", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("SelectLiveTypeWidget", "LiveMode.valueOf e " + e2);
                    liveModeValueOf = LiveMode.VIDEO;
                }
                if (liveModeValueOf == LiveMode.MEDIA) {
                    liveModeValueOf = LiveMode.VIDEO;
                }
            }
            if (!C1444620naT.LIZ.getValue().booleanValue() && liveModeValueOf == LiveMode.SCREEN_RECORD) {
                liveModeValueOf = LiveMode.VIDEO;
            }
            if (liveModeValueOf == null) {
                liveModeValueOf = LiveMode.VIDEO;
            }
        }
        c1444390na6.GP(liveModeValueOf);
    }

    public C1444420na9(StartLiveScene startLiveScene, C1445620nc5 roomCoreDataCenter) {
        Intrinsics.checkNotNullParameter(startLiveScene, "startLiveScene");
        Intrinsics.checkNotNullParameter(roomCoreDataCenter, "roomCoreDataCenter");
        this.LIZ = startLiveScene;
    }
}
