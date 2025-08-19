package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12c1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19833012c1 {
    public List<String> LIZ;
    public String LIZIZ;
    public Uri LIZJ;

    public C19833012c1() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19833012c1)) {
            return false;
        }
        C19833012c1 c19833012c1 = (C19833012c1) obj;
        return Intrinsics.areEqual(this.LIZ, c19833012c1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19833012c1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19833012c1.LIZJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Uri uri = this.LIZJ;
        return iHashCode2 + (uri != null ? uri.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReWriterInfo(resPrefix=");
        sb.append(this.LIZ);
        sb.append(", resPath=");
        sb.append(this.LIZIZ);
        sb.append(", templateUri=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19833012c1(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }
}
