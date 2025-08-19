package X;

import android.content.LocusId;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0HJu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443310HJu {
    public final String LIZ;
    public final LocusId LIZIZ;

    public final int hashCode() {
        int iHashCode;
        String str = this.LIZ;
        if (str == null) {
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return 31 + iHashCode;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocusIdCompat[");
        int length = this.LIZ.length();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(length);
        sb2.append("_chars");
        sb.append(StringBuilderCache.release(sb2));
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public C443310HJu(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.LIZ = str;
            if (Build.VERSION.SDK_INT >= 29) {
                this.LIZIZ = new LocusId(str);
                return;
            } else {
                this.LIZIZ = null;
                return;
            }
        }
        throw new IllegalArgumentException("id cannot be empty");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C443310HJu.class != obj.getClass()) {
            return false;
        }
        C443310HJu c443310HJu = (C443310HJu) obj;
        String str = this.LIZ;
        if (str == null) {
            if (c443310HJu.LIZ == null) {
                return true;
            }
            return false;
        }
        return str.equals(c443310HJu.LIZ);
    }
}
