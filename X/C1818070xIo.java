package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xIo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1818070xIo {
    public final String LIZ;
    public String LIZIZ = "";
    public String LIZJ = "debug";
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public String LJI = "";
    public String LJII = "";
    public String LJIIIIZZ = "";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1818070xIo) && Intrinsics.areEqual(this.LIZ, ((C1818070xIo) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XRInteractConfig(roomId=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1818070xIo(String str) {
        this.LIZ = str;
    }
}
