package X;

import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09DH, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09DH extends C09DI {
    public final List<Message> LIZIZ;
    public final Conversation LIZJ;
    public final IMUser LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C09DH(List<Message> list, Conversation conversation, IMUser iMUser, Context context, SessionInfo currentSessionInfo) {
        super(context, currentSessionInfo);
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentSessionInfo, "currentSessionInfo");
        this.LIZIZ = list;
        this.LIZJ = conversation;
        this.LIZLLL = iMUser;
    }
}
