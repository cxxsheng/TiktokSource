package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0HCJ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HCJ {
    public static final Map<String, C0HCK> LIZ;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        LIZ = concurrentHashMap;
        concurrentHashMap.put("_contains", new C0HCK() { // from class: X.0HCG
            @Override // X.C0HCK
            public final Bundle LIZ(Context context, String str, Bundle bundle) {
                if (bundle == null) {
                    return null;
                }
                String string = bundle.getString("_storage_key");
                String string2 = bundle.getString("_key");
                if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                    return null;
                }
                Bundle bundle2 = new Bundle();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("process for ");
                sb.append(string);
                StringBuilderCache.release(sb);
                bundle2.putBoolean("_result", C0HTK.LIZ.LIZ(context, string, str, true).contains(string2));
                return bundle2;
            }
        });
    }
}
