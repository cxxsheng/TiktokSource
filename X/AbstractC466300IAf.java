package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0IAf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC466300IAf {
    public abstract JSONObject LIZ();

    public abstract void LIZIZ();

    public void onEvent(C466050I9g c466050I9g, String str) {
        C0I9G c0i9g;
        JSONObject jSONObjectLIZ = LIZ();
        if (c466050I9g != null && (c0i9g = c466050I9g.LJJIIZ) != null) {
            c0i9g.onEvent(str, jSONObjectLIZ);
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EventTracking# ");
                sb.append(str);
                sb.append(c466050I9g.LIZ);
                sb.append(", ");
                sb.append(jSONObjectLIZ);
                C0I9Q.LIZ(StringBuilderCache.release(sb));
            }
            LIZIZ();
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("EventTracking# ");
                sb2.append(str);
                sb2.append(c466050I9g.LIZ);
                sb2.append(" reset.");
                C0I9Q.LIZ(StringBuilderCache.release(sb2));
            }
        }
    }
}
