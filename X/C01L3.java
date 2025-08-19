package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.01L3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01L3 {
    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ForwardShareInfo{mShareId='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", mAweme=");
        sb.append((Object) null);
        sb.append(", mPlayerManager=");
        sb.append((Object) null);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C01L3) {
                obj.getClass();
                if (TextUtils.equals(null, null)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
