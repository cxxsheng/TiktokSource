package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sync.diff.DiffMatchPatch;

/* renamed from: X.14aw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public class C20335914aw {
    public DiffMatchPatch.Operation LIZ;
    public String LIZIZ;

    public final int hashCode() {
        int iHashCode;
        DiffMatchPatch.Operation operation = this.LIZ;
        int iHashCode2 = 0;
        if (operation == null) {
            iHashCode = 0;
        } else {
            iHashCode = operation.hashCode();
        }
        String str = this.LIZIZ;
        if (str != null) {
            iHashCode2 = str.hashCode();
        }
        return iHashCode + (iHashCode2 * 31);
    }

    public final String toString() {
        String strReplace = this.LIZIZ.replace('\n', (char) 182);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Diff(");
        sb.append(this.LIZ);
        sb.append(",\"");
        sb.append(strReplace);
        sb.append("\")");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20335914aw.class != obj.getClass()) {
            return false;
        }
        C20335914aw c20335914aw = (C20335914aw) obj;
        if (this.LIZ != c20335914aw.LIZ) {
            return false;
        }
        String str = this.LIZIZ;
        if (str == null) {
            if (c20335914aw.LIZIZ != null) {
                return false;
            }
        } else if (!str.equals(c20335914aw.LIZIZ)) {
            return false;
        }
        return true;
    }

    public C20335914aw(DiffMatchPatch.Operation operation, String str) {
        this.LIZ = operation;
        this.LIZIZ = str;
    }
}
