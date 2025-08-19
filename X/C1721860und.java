package X;

import android.net.Uri;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0und, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721860und extends C1723870uqs {
    public final String LJIILIIL;

    @Override // X.AbstractC1718440ui7
    public final UrlModel LJIIJJI() {
        long conversationShortId;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZ.LIZ.getConversationId());
        EmojiServiceProxy.get().LJIILL();
        C1740810vIC c1740810vIC = C1740810vIC.LIZ;
        String str = this.LJIILIIL;
        if (conversationLJII != null) {
            conversationShortId = conversationLJII.getConversationShortId();
        } else {
            conversationShortId = 0;
        }
        Emoji emojiLIZ = c1740810vIC.LIZ(conversationShortId, str);
        if (emojiLIZ != null) {
            return emojiLIZ.getStaticUrl();
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1721860und(InputPanelParams params, String schema) {
        super(params);
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIILIIL = "";
        String queryParameter = Uri.parse(schema).getQueryParameter("emoji_name");
        this.LJIILIIL = queryParameter != null ? queryParameter : "";
    }
}
