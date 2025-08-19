package X;

import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.abtest.ImEmojiPanelLandingStrategySetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uiB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718480uiB extends C1718470uiA {
    @Override // X.C1718470uiA
    public final boolean LIZ() {
        C1718510uiE c1718510uiE;
        if (this.LIZIZ.isEnterpriseChat() || (c1718510uiE = (C1718510uiE) ImEmojiPanelLandingStrategySetting.LIZ.getValue()) == null || c1718510uiE.LIZIZ() != 8) {
            return false;
        }
        EmojiServiceProxy.get().LJJIL();
        if (!C1737240vCR.LIZ.LJIILJJIL() || !super.LIZ()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1718480uiB(int i, SessionInfo sessionInfo) {
        super(i, sessionInfo);
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
    }
}
