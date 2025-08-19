package X;

import android.text.TextUtils;
import android.util.LruCache;
import java.util.Map;

/* renamed from: X.0hWY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211550hWY {
    public final LruCache<String, C1217460hg5> LIZ;
    public final int LIZIZ;

    public final String toString() {
        String strSubstring;
        if (this.LIZ.size() - 1 == -1) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        Map<String, C1217460hg5> mapSnapshot = this.LIZ.snapshot();
        if (mapSnapshot != null) {
            for (String str : mapSnapshot.keySet()) {
                Object[] objArr = new Object[2];
                objArr[0] = str;
                C1217460hg5 c1217460hg5 = mapSnapshot.get(str);
                int size = c1217460hg5.LIZ.size();
                StringBuilder sb2 = new StringBuilder();
                for (int i = 0; i < size; i++) {
                    String str2 = c1217460hg5.LIZ.get(i);
                    if (!TextUtils.isEmpty(str2)) {
                        sb2.append("|");
                        sb2.append(str2);
                    }
                }
                if (sb2.length() < 1) {
                    strSubstring = "";
                } else {
                    strSubstring = sb2.substring(1, sb2.length());
                }
                objArr[1] = strSubstring;
                sb.append(String.format("%s+%s", objArr));
                sb.append(", ");
            }
        }
        int length = sb.length();
        sb.replace(length - 2, length, "]");
        return sb.toString();
    }

    public C1211550hWY(int i, int i2) {
        this.LIZ = new LruCache<>(i);
        this.LIZIZ = i2;
    }
}
