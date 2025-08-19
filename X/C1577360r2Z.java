package X;

import android.text.Spannable;
import com.bytedance.android.live.base.model.message.ICommonChatMessage;
import com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage;
import com.bytedance.android.live.base.model.message.IText;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r2Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577360r2Z extends C1950107dg implements IDanmakuRichTextMessage {
    public final ICommonChatMessage b;
    public Spannable c;

    @Override // com.bytedance.android.live.base.model.message.IRichTextMessage
    public final IText getRichText() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage
    public final Spannable getRenderSpan() {
        return this.c;
    }

    @Override // com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage
    public final IText getRichTextContent() {
        return this.b.getRichDisplayText();
    }

    @Override // com.bytedance.android.live.base.model.message.IRichTextMessage
    public final InterfaceC2582409xT getSelfFakeRichContent() {
        return this.b.getSelfFakeRichContent();
    }

    @Override // X.C1950107dg, X.InterfaceC1594020rTR
    public final boolean isHot() {
        return this.b.isHotChat();
    }

    @Override // com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage
    public final String getDefaultContent() {
        String chatContent = this.b.getChatContent();
        if (chatContent == null) {
            return "";
        }
        return chatContent;
    }

    @Override // com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage
    public final void setRenderSpan(Spannable spannable) {
        this.c = spannable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1577360r2Z(ICommonChatMessage message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
        this.b = message;
    }

    @Override // com.bytedance.android.live.base.model.message.IRichTextMessage
    public final void setSelfFakeRichContent(InterfaceC2582409xT context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b.setSelfFakeRichContent(context);
    }
}
