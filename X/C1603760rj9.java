package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.message.INotifyEffectMessage;
import com.bytedance.android.livesdk.interactivity.InteractivityPlatformContext;
import com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0rj9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1603760rj9 extends AnimPlayer<C1599860rcr> {
    public final C1604380rk9 LIZJ;

    @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
    public final AnimPlayer.PlayerType LIZIZ() {
        return AnimPlayer.PlayerType.WindScreen;
    }

    @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
    public final boolean LIZ(C1599860rcr c1599860rcr) {
        INotifyEffectMessage iNotifyEffectMessage;
        if (c1599860rcr != null && (iNotifyEffectMessage = c1599860rcr.LJIJ) != null && iNotifyEffectMessage.getSceneConfig() != null && TextUtils.equals(c1599860rcr.LJIJ.getSceneConfig().getScene(), "sell_well") && LIZLLL()) {
            return false;
        }
        return true;
    }

    public C1603760rj9(InteractivityPlatformContext interactivityPlatformContext, DataCenter dataCenter) {
        super(interactivityPlatformContext, dataCenter);
        this.LIZJ = new C1604380rk9(dataCenter);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
    
        if (X.C07P4.LIZJ(r7, java.lang.Long.valueOf(r1)) == false) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage r17, android.content.Context r18, X.C1604150rjm r19, android.view.ViewGroup r20, X.InterfaceC1604510rkM r21) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1603760rj9.LIZJ(com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage, android.content.Context, X.0rjm, android.view.ViewGroup, X.0rkM):void");
    }
}
