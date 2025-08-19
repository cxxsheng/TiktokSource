package X;

import android.content.Context;
import com.aweme.im.platform.host.business.push.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.ImFastReplyFragment;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;

/* renamed from: X.0y5i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848390y5i implements InterfaceC1641806Of {
    public boolean LIZ;
    public final /* synthetic */ ImFastReplyFragment LIZIZ;
    public final /* synthetic */ Context LIZJ;
    public final /* synthetic */ C1848410y5k LIZLLL;

    @Override // X.InterfaceC1641806Of
    public final void onClickClose() {
        InterfaceC1848400y5j pushGuideController = this.LIZIZ.getPushGuideController();
        if (pushGuideController != null) {
            pushGuideController.dismiss();
        }
    }

    @Override // X.InterfaceC1641806Of
    public final void onHide() {
        if (!this.LIZ) {
            this.LIZIZ.logReplyFriendOpenPush("close");
        }
    }

    @Override // X.InterfaceC1641806Of
    public final void LIZ() {
        InterfaceC1848420y5l interfaceC1848420y5l;
        IMKevaConfig.Companion.getClass();
        IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
        iMKevaConfigLIZ.setReplyFriendsChatOpenPushGuideExitCount(iMKevaConfigLIZ.getReplyFriendsChatOpenPushGuideExitCount() - 1);
        InterfaceC1866530yYy awemePush = PlatformAbility.LIZIZ.getAwemePush();
        Context context = this.LIZJ;
        Scene scene = Scene.VideoReplyInputBox;
        C1848410y5k c1848410y5k = this.LIZLLL;
        if (c1848410y5k != null) {
            interfaceC1848420y5l = c1848410y5k.LIZJ;
        } else {
            interfaceC1848420y5l = null;
        }
        awemePush.LJIILL(context, scene, interfaceC1848420y5l);
        this.LIZ = true;
        InterfaceC1848400y5j pushGuideController = this.LIZIZ.getPushGuideController();
        if (pushGuideController != null) {
            pushGuideController.dismiss();
        }
    }

    public final void LIZIZ() {
        IMKevaConfig.Companion.getClass();
        IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
        iMKevaConfigLIZ.setReplyFriendsChatOpenPushGuideExitCount(iMKevaConfigLIZ.getReplyFriendsChatOpenPushGuideExitCount() + 1);
        C1750190vXK.LIZ().setReplyFriendsChatOpenPushGuideShowTime(System.currentTimeMillis() / 1000);
        this.LIZIZ.logReplyFriendOpenPush("show");
    }

    public C1848390y5i(ImFastReplyFragment imFastReplyFragment, Context context, C1848410y5k c1848410y5k) {
        this.LIZIZ = imFastReplyFragment;
        this.LIZJ = context;
        this.LIZLLL = c1848410y5k;
    }
}
