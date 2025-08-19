package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;

/* renamed from: X.13mZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20153213mZ {
    public static final C20153213mZ LJI = new C20153213mZ("unknown", "");
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneConfig{scene='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", activity='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", tab='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", subTab='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", extra='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", state='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static String LIZ(String str) {
        if ("null".equals(str)) {
            return null;
        }
        return str;
    }

    public static C20153213mZ LIZJ(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("#");
        if (strArrSplit.length != 6) {
            return null;
        }
        return new C20153213mZ(LIZ(strArrSplit[0]), LIZ(strArrSplit[1]), LIZ(strArrSplit[2]), LIZ(strArrSplit[3]), LIZ(strArrSplit[4]), LIZ(strArrSplit[5]));
    }

    public C20153213mZ(String str, String str2) {
        this(str, str2, null, null, null, null);
    }

    public C20153213mZ(String str, String str2, String str3, String str4, String str5) {
        this(str, str2, str3, str4, str5, null);
    }

    public final boolean LIZIZ(String str, String str2, String str3, String str4, HashSet<String> hashSet) {
        String str5 = this.LJFF;
        if (str5 != null && hashSet != null && !hashSet.contains(str5)) {
            return false;
        }
        String str6 = this.LIZIZ;
        if (str6 != null && !str6.equals(str)) {
            return false;
        }
        String str7 = this.LIZJ;
        if (str7 != null && !str7.equals(str2)) {
            return false;
        }
        String str8 = this.LIZLLL;
        if (str8 != null && !str8.equals(str3)) {
            return false;
        }
        String str9 = this.LJ;
        if (str9 != null && !str9.equals(str4)) {
            return false;
        }
        return true;
    }

    public C20153213mZ(String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
