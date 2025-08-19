package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vdx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754300vdx {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Keva repo = Keva.getRepo("GroupMuteGuide");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0FQE.LIZIZ().getUid());
        sb.append('_');
        sb.append(conversation.getConversationId());
        sb.append("_reminder");
        repo.storeBoolean(StringBuilderCache.release(sb), true);
    }
}
