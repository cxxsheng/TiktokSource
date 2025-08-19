package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y13, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1845500y13 extends AbstractC560050Lr6<Conversation> {
    public static final /* synthetic */ int LIZIZ = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1845500y13(RelationFilterParams parameters) {
        super(parameters);
        Intrinsics.checkNotNullParameter(parameters, "parameters");
    }

    public final boolean LIZ(Conversation obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (Intrinsics.areEqual(obj.getConversationId(), "flow_conv_id")) {
            return true;
        }
        if (obj.getLastMessage() == null) {
            return false;
        }
        if (obj.isGroupChat() && C1838840xqJ.LIZIZ.LIZJ().LJIIJ(obj)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Share panel RecentConversationFilter1 ");
            sb.append(obj.getConversationId());
            IMLog.i(StringBuilderCache.release(sb));
            return false;
        }
        if (!C1709030uSw.LIZ(obj)) {
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Share panel RecentConversationFilter3 ");
        sb2.append(obj.getConversationId());
        IMLog.i(StringBuilderCache.release(sb2));
        return false;
    }
}
