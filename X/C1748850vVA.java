package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0vVA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1748850vVA extends AbstractC1748840vV9 {
    public String LIZJ() {
        throw null;
    }

    @Override // X.AbstractC1748840vV9
    public final JSONObject LIZ(C1748860vVB params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Conversation conversation = params.LIZ;
        if (conversation == null) {
            return null;
        }
        return C20553215Nv.LIZIZ.LJIJJLI().LIZLLL(conversation, params.LIZIZ, LIZJ(), params.LIZJ);
    }

    @Override // X.AbstractC1748840vV9
    public final String LIZIZ(C1748860vVB params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Conversation conversation = params.LIZ;
        if (conversation == null) {
            return null;
        }
        String strLJFF = C20553215Nv.LIZIZ.LJIJJLI().LJFF(LIZJ(), conversation);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"__serverData\": ");
        sb.append(strLJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
