package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y0z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1845460y0z extends AbstractC560050Lr6<Conversation> {
    public static final /* synthetic */ int LIZIZ = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1845460y0z(RelationFilterParams parameters) {
        super(parameters);
        Intrinsics.checkNotNullParameter(parameters, "parameters");
    }

    public final boolean LIZ(Conversation obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        if ((obj.isGroupChat() && C1838840xqJ.LIZIZ.LIZJ().LJIIJ(obj)) || ConversationExtKt.LLD(obj) || C1709030uSw.LIZ(obj)) {
            return false;
        }
        return true;
    }
}
