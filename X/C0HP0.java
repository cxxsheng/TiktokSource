package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* renamed from: X.0HP0, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HP0 {
    public final List<String> LIZ;
    public final List<String> LIZIZ;

    public C0HP0() {
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        List<String> list = this.LIZ;
        if (list != null) {
            iHashCode = list.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        List<String> list2 = this.LIZIZ;
        if (list2 != null) {
            iHashCode2 = list2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        return (i + iHashCode2) * 31 * 31;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IntentFilter{actions=");
        sb.append(this.LIZ);
        sb.append(", categories=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append((Object) null);
        sb.append(", mimetype=");
        sb.append((String) null);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0HP0(List<String> list) {
        this.LIZ = list;
        this.LIZIZ = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0HP0)) {
            return false;
        }
        C0HP0 c0hp0 = (C0HP0) obj;
        List<String> list = this.LIZ;
        if (list != null) {
            if (!list.equals(c0hp0.LIZ)) {
                return false;
            }
        } else if (c0hp0.LIZ != null) {
            return false;
        }
        List<String> list2 = this.LIZIZ;
        if (list2 != null) {
            if (!list2.equals(c0hp0.LIZIZ)) {
                return false;
            }
        } else if (c0hp0.LIZIZ != null) {
            return false;
        }
        c0hp0.getClass();
        c0hp0.getClass();
        return true;
    }
}
