package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.group.impl.common.util.report.common.GroupBaseEvent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xkf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1835340xkf extends GroupBaseEvent<C1835340xkf> {
    @Override // com.ss.android.ugc.aweme.im.group.impl.common.util.report.common.GroupBaseEvent
    public final GroupBaseEvent LJIIJJI() {
        return this;
    }

    public final void LJIIL(String publishStatus, Map mobExt) {
        Intrinsics.checkNotNullParameter(mobExt, "mobExt");
        Intrinsics.checkNotNullParameter(publishStatus, "publishStatus");
        LIZJ("publish_condition_status", publishStatus);
        LJII(mobExt);
        report();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1835340xkf(String eventName, Conversation conversation, String enterFrom, String enterMethod) {
        super(eventName, conversation, enterFrom, enterMethod);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
    }
}
