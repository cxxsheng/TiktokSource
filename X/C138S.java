package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.138S, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C138S {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Map<String, Float> LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZJ);
        sb.append(", ");
        sb.append(this.LIZLLL);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public C138S(Map<String, Float> map) {
        String str;
        int i;
        this.LIZLLL = map;
        String strLIZ = C200027138c.LIZ(map);
        this.LIZIZ = strLIZ;
        strLIZ.getClass();
        if (!strLIZ.equals(ProfileManager.VERSION)) {
            if (!strLIZ.equals("2")) {
                str = "screen_up";
            } else {
                str = "screen_vertical";
            }
        } else {
            str = "screen_down";
        }
        this.LIZJ = str;
        strLIZ.getClass();
        if (!strLIZ.equals(ProfileManager.VERSION)) {
            if (!strLIZ.equals("2")) {
                i = 0;
            } else {
                i = 2;
            }
        } else {
            i = 1;
        }
        this.LIZ = i;
    }
}
