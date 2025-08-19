package X;

import com.bytedance.android.live.base.model.data.ScreenChatMessageContentExt;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonChatMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.ILandscapeAreaCommon;
import com.bytedance.android.live.base.model.message.ILandscapeAreaCommonIm;
import com.bytedance.android.live.base.model.user.IBaseUser;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07dg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1950107dg implements InterfaceC1594020rTR, InterfaceC1598910rbK, InterfaceC1598760rb5 {
    public final ICommonChatMessage a;

    @Override // X.InterfaceC1594020rTR
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC1594020rTR
    public final String LJ() {
        return null;
    }

    @Override // X.InterfaceC1594020rTR
    public final boolean LJIIIIZZ() {
        return false;
    }

    @Override // X.InterfaceC1594020rTR
    public final ScreenChatMessageContentExt getContentExt() {
        return null;
    }

    @Override // X.InterfaceC1594020rTR
    public final /* bridge */ /* synthetic */ C07SQ getMedal() {
        return null;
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
    public final ILandscapeAreaCommon getLandscapeAreaCommon() {
        return this.a.getLandscapeAreaCommon();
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

    @Override // X.InterfaceC1594020rTR
    public boolean isHot() {
        return this.a.isHotChat();
    }

    @Override // X.InterfaceC1594020rTR
    public final boolean isSelfSendFake() {
        return this.a.isSelfSendFake();
    }

    @Override // X.InterfaceC1598910rbK
    public final boolean isSendReview() {
        return this.a.isSendReview();
    }

    @Override // X.InterfaceC1594020rTR
    public final List<String> LIZJ() {
        ILandscapeAreaCommonIm landscapeAreaCommon = this.a.getLandscapeAreaCommon();
        if (landscapeAreaCommon != null) {
            return landscapeAreaCommon.getColorList();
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

    @Override // X.InterfaceC1598760rb5
    public final long getPriorityScore() {
        ICommonMessageData baseMessage = this.a.getBaseMessage();
        if (baseMessage != null) {
            return baseMessage.getPriorityScore();
        }
        return 0L;
    }

    @Override // X.InterfaceC1594020rTR
    public final int getScore() {
        long priorityScore;
        ICommonMessageData baseMessage = this.a.getBaseMessage();
        if (baseMessage != null) {
            priorityScore = baseMessage.getPriorityScore();
        } else {
            priorityScore = 0;
        }
        return (int) (priorityScore % 100);
    }

    public C1950107dg(ICommonChatMessage chatMessage) {
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        this.a = chatMessage;
    }
}
