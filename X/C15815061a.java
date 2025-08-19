package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.widget.ScreenLiveLinkWidget;
import com.bytedance.android.livesdk.chatroom.interact.AudienceLandscapeInteractionFragment;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.061a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C15815061a implements C04QC<IBroadcastService> {
    public final /* synthetic */ AudienceLandscapeInteractionFragment LIZ;

    public C15815061a(AudienceLandscapeInteractionFragment audienceLandscapeInteractionFragment) {
        this.LIZ = audienceLandscapeInteractionFragment;
    }

    @Override // X.C04QC
    public final void onSuccess(IBroadcastService iBroadcastService, String str) {
        final IBroadcastService iBroadcastService2 = iBroadcastService;
        AudienceLandscapeInteractionFragment audienceLandscapeInteractionFragment = this.LIZ;
        audienceLandscapeInteractionFragment.mScreenLinkControlWidget = iBroadcastService2.createScreenControlWidget(new InterfaceC1448780nhB() { // from class: X.061c
            @Override // X.InterfaceC1448780nhB
            public final InterfaceC316240CLb getLiveVideoClientFactory() {
                return this.LIZIZ.LIZ.mVideoClientFactory;
            }

            @Override // X.InterfaceC1448780nhB
            public final Widget LIZ() {
                Widget widgetCreateScreenLiveWidget = iBroadcastService2.createScreenLiveWidget(this.LIZIZ.LIZ.mVideoClientFactory);
                this.LIZIZ.LIZ.mWidgetManager.load(R.id.wx7, widgetCreateScreenLiveWidget);
                return widgetCreateScreenLiveWidget;
            }

            @Override // X.InterfaceC1448780nhB
            public final void LIZIZ(ScreenLiveLinkWidget screenLiveLinkWidget) {
                this.LIZIZ.LIZ.mWidgetManager.unload(screenLiveLinkWidget);
            }
        }, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(audienceLandscapeInteractionFragment.mRootView, R.id.s32), null);
        AudienceLandscapeInteractionFragment audienceLandscapeInteractionFragment2 = this.LIZ;
        audienceLandscapeInteractionFragment2.mWidgetManager.load(R.id.l3i, audienceLandscapeInteractionFragment2.mScreenLinkControlWidget);
    }
}
