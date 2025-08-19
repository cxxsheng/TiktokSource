package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.group.impl.common.util.report.common.GroupBaseEvent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FSO, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FSO {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Conversation conversation, String selectedUid, final String mentionMethod) {
        Intrinsics.checkNotNullParameter(selectedUid, "selectedUid");
        Intrinsics.checkNotNullParameter(mentionMethod, "mentionMethod");
        if (ConversationExtKt.LLI(C522410KUa.LJ(selectedUid), conversation)) {
            new GroupBaseEvent<C0FSN>(conversation, mentionMethod) { // from class: X.0FSN
                @Override // com.ss.android.ugc.aweme.im.group.impl.common.util.report.common.GroupBaseEvent
                public final GroupBaseEvent LJIIJJI() {
                    return this;
                }

                {
                    Intrinsics.checkNotNullParameter(mentionMethod, "mentionMethod");
                    LJI("mention_method", mentionMethod);
                }
            }.report();
        }
    }
}
