package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.interactors.LikeClickInteractor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uPl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707060uPl extends LikeClickInteractor {
    @Override // com.ss.android.ugc.aweme.im.business.readedpage.hades.interactors.LikeClickInteractor
    public final void LJII(boolean z) {
        String str;
        AbstractC1707130uPs abstractC1707130uPs = this.LIZ;
        Message message = abstractC1707130uPs.LIZIZ;
        if (message == null) {
            return;
        }
        if (z) {
            str = "double_click";
        } else {
            str = "long_press";
        }
        abstractC1707130uPs.LIZJ();
        ((C1707200uPz) abstractC1707130uPs).LJIIIIZZ(message, "[爱心]", str);
    }

    @Override // com.ss.android.ugc.aweme.im.business.readedpage.hades.interactors.LikeClickInteractor
    public final void LIZJ(Context context, String emojiKey) {
        String conversationId;
        AbstractC1707130uPs abstractC1707130uPs;
        Message message;
        Intrinsics.checkNotNullParameter(emojiKey, "emojiKey");
        if (context == null) {
            return;
        }
        Message message2 = this.LIZ.LIZIZ;
        if (message2 != null) {
            conversationId = message2.getConversationId();
        } else {
            conversationId = null;
        }
        if (C1711270uWY.LIZ(context, conversationId) || (message = (abstractC1707130uPs = this.LIZ).LIZIZ) == null) {
            return;
        }
        C1708980uSr.LJIIJJI(message, emojiKey, abstractC1707130uPs);
        AbstractC1707130uPs abstractC1707130uPs2 = this.LIZ;
        Message message3 = abstractC1707130uPs2.LIZIZ;
        if (message3 != null) {
            C1708980uSr.LIZ(message3, emojiKey, abstractC1707130uPs2);
        }
        ((C1707200uPz) this.LIZ).LJIIIIZZ(message, emojiKey, "follow");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1707060uPl(AbstractC1707130uPs hadesRoom, C1707170uPw c1707170uPw, Context itemContext) {
        super(hadesRoom, c1707170uPw, itemContext);
        Intrinsics.checkNotNullParameter(hadesRoom, "hadesRoom");
        Intrinsics.checkNotNullParameter(itemContext, "itemContext");
    }
}
