package X;

import com.bytedance.android.live.base.model.data.ScreenChatMessageContentExt;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ILandscapeAreaCommon;
import com.bytedance.android.live.base.model.message.IScreenMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07TG, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07TG implements InterfaceC1594020rTR, InterfaceC1598910rbK {
    public final IScreenMessage a;

    @Override // X.InterfaceC1594020rTR
    public final List<String> LIZJ() {
        return null;
    }

    @Override // X.InterfaceC1594020rTR
    public final boolean LJIIIIZZ() {
        return false;
    }

    @Override // X.InterfaceC1594020rTR
    public final ILandscapeAreaCommon getLandscapeAreaCommon() {
        return null;
    }

    @Override // X.InterfaceC1594020rTR
    public final /* bridge */ /* synthetic */ C07SQ getMedal() {
        return null;
    }

    @Override // X.InterfaceC1594020rTR
    public final int getScore() {
        return 0;
    }

    @Override // X.InterfaceC1594020rTR
    public final boolean isHot() {
        return false;
    }

    @Override // X.InterfaceC1594020rTR
    public final boolean isSelfSendFake() {
        return false;
    }

    @Override // X.InterfaceC1594020rTR
    public final IBaseLiveMessage getMessage() {
        return this.a;
    }

    @Override // X.InterfaceC1598910rbK
    public final long LIZ() {
        return this.a.getEventTime();
    }

    @Override // X.InterfaceC1594020rTR
    public final boolean LIZIZ() {
        return this.a.isOfficialDanmaku();
    }

    @Override // X.InterfaceC1594020rTR
    public final String LIZLLL() {
        return C1594000rTP.LIZ(this);
    }

    @Override // X.InterfaceC1594020rTR
    public final boolean LJFF() {
        return C1594000rTP.LIZJ(this);
    }

    @Override // X.InterfaceC1594020rTR
    public final int LJI() {
        return C1594000rTP.LIZIZ(this);
    }

    @Override // X.InterfaceC1594020rTR
    public final boolean LJII() {
        return C1594000rTP.LIZLLL(this);
    }

    @Override // X.InterfaceC1594020rTR
    public final ScreenChatMessageContentExt getContentExt() {
        return this.a.getContentExt();
    }

    @Override // X.InterfaceC1594020rTR
    public final long getMessageId() {
        return this.a.getMessageId();
    }

    @Override // X.InterfaceC1598910rbK
    public final long getReceiveTime() {
        return this.a.getReceiveTime();
    }

    @Override // X.InterfaceC1594020rTR
    public final IBaseUser getUserInfo() {
        return this.a.getUserInfo();
    }

    @Override // X.InterfaceC1598910rbK
    public final boolean isSendReview() {
        return this.a.getSendReview();
    }

    @Override // X.InterfaceC1594020rTR
    public final String LJ() {
        C07TF effect = this.a.getEffect();
        if (effect != null) {
            return ((C2493509j8) effect).LIZJ;
        }
        return null;
    }

    @Override // X.InterfaceC1598910rbK
    public final String LJIIIZ() {
        String chatContent = this.a.getChatContent();
        Intrinsics.checkNotNullExpressionValue(chatContent, "getChatContent(...)");
        return chatContent;
    }

    @Override // X.InterfaceC1594020rTR
    public final CharSequence getChatContent() {
        String chatContent = this.a.getChatContent();
        if (chatContent == null) {
            return "";
        }
        return chatContent;
    }

    public C07TG(IScreenMessage screenMessage) {
        Intrinsics.checkNotNullParameter(screenMessage, "screenMessage");
        this.a = screenMessage;
    }
}
