package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0zHY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1894170zHY {
    public final String LIZ;
    public final String LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("(");
        sb.append(this.LIZIZ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public static C1894170zHY LIZ(File file) {
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf <= 0) {
            return null;
        }
        String strSubstring = name.substring(iLastIndexOf);
        String str = ".cnt";
        if (!".cnt".equals(strSubstring)) {
            if (!".tmp".equals(strSubstring)) {
                return null;
            }
            str = ".tmp";
        }
        String strSubstring2 = name.substring(0, iLastIndexOf);
        if (str.equals(".tmp")) {
            int iLastIndexOf2 = strSubstring2.lastIndexOf(46);
            if (iLastIndexOf2 <= 0) {
                return null;
            }
            strSubstring2 = strSubstring2.substring(0, iLastIndexOf2);
        }
        return new C1894170zHY(str, strSubstring2);
    }

    public C1894170zHY(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
