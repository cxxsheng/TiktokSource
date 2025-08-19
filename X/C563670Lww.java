package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Map;
import org.json.JSONArray;

/* renamed from: X.0Lww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563670Lww {
    public static String LIZ(Conversation conversation) {
        String str;
        if (conversation == null) {
            return "6-其他";
        }
        Map<String, String> ext = conversation.getExt();
        if (ext != null) {
            str = ext.get("a:s_consult_tags");
        } else {
            str = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tags=");
        sb.append(str);
        sb.append(" id=");
        sb.append(conversation.getConversationId());
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (str != null && str.length() > 0) {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            for (int i = 0; i < length; i++) {
                switch (JSONArrayProtectorUtils.getInt(jSONArray, i)) {
                    case 1001:
                        z2 = true;
                        break;
                    case 1002:
                        z = true;
                        break;
                    case 1003:
                        z3 = true;
                        break;
                }
            }
            if (z) {
                return "6-已留资";
            }
            if (z2) {
                return "6-高意向";
            }
            if (z3) {
                return "6-无效消息";
            }
        }
        return "6-其他";
    }
}
