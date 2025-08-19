package X;

import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.tracker.LiveSingleAction;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0hlk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1220970hlk {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str, List list) {
        String str2;
        Iterator it = list.iterator();
        while (true) {
            str2 = null;
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            Map<String, Object> info = ((LiveSingleAction) it.next()).getInfo();
            if (info != null) {
                obj = info.get(str);
            }
            if ((obj instanceof String) && (str2 = (String) obj) != null && str2.length() > 0) {
                break;
            }
        }
        return str2;
    }
}
