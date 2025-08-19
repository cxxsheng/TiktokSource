package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONArray;

/* renamed from: X.0ivy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265750ivy {
    public final boolean LIZ;
    public final String LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoreDumpConfig{isEnable=");
        sb.append(this.LIZ);
        sb.append(", nativeCrashFeature=");
        sb.append((Object) null);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1265750ivy(JSONArray jSONArray, boolean z, boolean z2) {
        boolean z3;
        if (z && z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.LIZ = z3;
        if (jSONArray == null || jSONArray.length() >= 10) {
            this.LIZ = false;
        }
        if (this.LIZ) {
            StringBuffer stringBuffer = new StringBuffer("");
            boolean zEquals = ProfileManager.VERSION.equals(jSONArray.optString(0));
            for (int i = 0; i < jSONArray.length(); i++) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(jSONArray.optString(i));
                sb.append("#");
                stringBuffer.append(StringBuilderCache.release(sb));
            }
            this.LIZ = zEquals;
            this.LIZIZ = stringBuffer.toString();
            return;
        }
        if (C1264610iu8.LIZIZ()) {
            this.LIZ = true;
            this.LIZIZ = "1#all#all#null#lib#SIG#0#0#7#";
        }
    }
}
