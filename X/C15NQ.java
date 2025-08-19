package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15NQ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15NQ {
    public static final /* synthetic */ int LIZ = 0;

    public static C15NP LIZ(Conversation conversation) {
        String str;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Map<String, String> mapLIZ = C1747500vSz.LIZ(conversation);
        if (mapLIZ != null) {
            str = mapLIZ.get("a:consecutive_chat_data");
        } else {
            str = null;
        }
        return (C15NP) GsonUtil.LJII(C15NP.class, str);
    }
}
