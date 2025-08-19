package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.module.digg.MultEmojiStruct;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uPn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1707080uPn {
    public final IMUser LIZ;
    public final MultEmojiStruct LIZIZ;
    public final String LIZJ;
    public final Message LIZLLL;

    public C1707080uPn(IMUser user, long j, MultEmojiStruct emojiStruct, String conversationId, Message message) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(emojiStruct, "emojiStruct");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = user;
        this.LIZIZ = emojiStruct;
        this.LIZJ = conversationId;
        this.LIZLLL = message;
    }
}
