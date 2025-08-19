package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.token.TokenObjectProvider;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0HHC, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HHC {
    public final Context LIZ;
    public Uri LIZIZ;

    public C0HHC(Context context) {
        this.LIZ = context.getApplicationContext();
    }

    public final Uri LIZ(String str, Map<String, String> map) {
        if (this.LIZIZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("content://");
            sb.append(TokenObjectProvider.getAuthority(this.LIZ));
            this.LIZIZ = Uri.parse(StringBuilderCache.release(sb));
        }
        Uri.Builder builderAppendPath = this.LIZIZ.buildUpon().appendPath(str);
        if (map != null) {
            HashMap map2 = (HashMap) map;
            if (!map2.isEmpty()) {
                for (Map.Entry entry : map2.entrySet()) {
                    builderAppendPath.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
        return builderAppendPath.build();
    }
}
