package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.model.LiveVerifyChecklist;
import java.util.HashMap;

/* renamed from: X.0mxo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420650mxo {
    public final HashMap<String, String> LIZ() {
        String str;
        C1420670mxq c1420670mxq = C1420670mxq.LJI;
        HashMap<String, String> map = new HashMap<>();
        LiveVerifyChecklist liveVerifyChecklist = c1420670mxq.LIZ;
        if (liveVerifyChecklist != null) {
            map.put("realname_verify", String.valueOf(liveVerifyChecklist.realname_verify));
            boolean z = c1420670mxq.LIZ.live_agreement;
            String str2 = ProfileManager.VERSION;
            if (!z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            map.put("live_agreement", str);
            if (!c1420670mxq.LIZ.live_answer) {
                str2 = "0";
            }
            map.put("live_answer", str2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1420670mxq.LJ);
            sb.append("");
            map.put("current_type", StringBuilderCache.release(sb));
        }
        return map;
    }
}
