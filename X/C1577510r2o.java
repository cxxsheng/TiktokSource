package X;

import android.text.Spannable;
import com.bytedance.android.live.base.model.data.ScreenChatMessageContentExt;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage;
import com.bytedance.android.live.base.model.message.IEmojiChatMessage;
import com.bytedance.android.live.base.model.message.ILandscapeAreaCommon;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r2o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577510r2o implements InterfaceC1594020rTR, IDanmakuRichTextMessage, InterfaceC1598760rb5 {
    public final IEmojiChatMessage a;
    public Spannable b;

    @Override // X.InterfaceC1594020rTR
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC1594020rTR
    public final List<String> LIZJ() {
        return null;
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
    public final ILandscapeAreaCommon getLandscapeAreaCommon() {
        return null;
    }

    @Override // X.InterfaceC1594020rTR
    public final /* bridge */ /* synthetic */ C07SQ getMedal() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.IRichTextMessage
    public final IText getRichText() {
        return null;
    }

    @Override // X.InterfaceC1594020rTR
    public final int getScore() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.message.IRichTextMessage
    public final InterfaceC2582409xT getSelfFakeRichContent() {
        return null;
    }

    @Override // X.InterfaceC1594020rTR
    public final boolean isHot() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IRichTextMessage
    public final void setSelfFakeRichContent(InterfaceC2582409xT context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1594020rTR
    public final IBaseLiveMessage getMessage() {
        return this.a;
    }

    @Override // com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage
    public final Spannable getRenderSpan() {
        return this.b;
    }

    @Override // X.InterfaceC1598760rb5
    public final long LIZ() {
        return this.a.getReceiveTime();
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
    public final CharSequence getChatContent() {
        Spannable spannable = this.b;
        if (spannable == null) {
            return "";
        }
        return spannable;
    }

    @Override // X.InterfaceC1594020rTR
    public final long getMessageId() {
        return this.a.getMessageId();
    }

    @Override // com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage
    public final IText getRichTextContent() {
        return this.a.getEmojiContent();
    }

    @Override // X.InterfaceC1594020rTR
    public final IBaseUser getUserInfo() {
        return this.a.getUserInfo();
    }

    @Override // X.InterfaceC1594020rTR
    public final boolean isSelfSendFake() {
        return this.a.isInsert();
    }

    @Override // com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage
    public final String getDefaultContent() {
        String defaultContent = this.a.getDefaultContent();
        if (defaultContent == null) {
            return "";
        }
        return defaultContent;
    }

    @Override // X.InterfaceC1598760rb5
    public final long getPriorityScore() {
        ICommonMessageData baseMessage = this.a.getBaseMessage();
        if (baseMessage != null) {
            return baseMessage.getPriorityScore();
        }
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage
    public final void setRenderSpan(Spannable spannable) {
        this.b = spannable;
    }

    public C1577510r2o(IEmojiChatMessage emojiChatMessage) {
        Intrinsics.checkNotNullParameter(emojiChatMessage, "emojiChatMessage");
        this.a = emojiChatMessage;
    }
}
