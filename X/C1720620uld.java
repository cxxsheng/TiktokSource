package X;

import android.view.View;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720620uld {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final View LIZIZ(View view) {
        if (view != null) {
            return view.findFocus();
        }
        return null;
    }

    @JvmStatic
    public static final boolean LIZ(View view) {
        View viewLIZIZ = LIZIZ(view);
        if (viewLIZIZ == null || viewLIZIZ.getId() == R.id.msg_et) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LIZJ(Conversation conversation, String key, String value) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Map<String, String> localExt = conversation.getLocalExt();
        if (localExt == null) {
            localExt = new LinkedHashMap<>();
        }
        localExt.put(key, value);
        conversation.setLocalExt(localExt);
        String conversationId = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C1754620veT.LIZ(conversationId).LJJ(localExt, null);
    }
}
