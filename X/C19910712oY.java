package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12oY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19910712oY {
    public static final C19910712oY LIZJ;
    public static final C19910712oY LIZLLL;
    public static final C19910712oY LJ;
    public static final C19910712oY LJFF;
    public static final C19910712oY LJI;
    public static final C19910712oY LJII;
    public final boolean LIZ;
    public final String LIZIZ;

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.LIZ), this.LIZIZ);
    }

    static {
        boolean z = true;
        LIZJ = new C19910712oY(z, (String) null, 6);
        int i = 4;
        LIZLLL = new C19910712oY(z, "already_added", i);
        LJ = new C19910712oY(z, "change_parent_and_add", i);
        boolean z2 = false;
        LJFF = new C19910712oY(z2, "empty_layoutparms", i);
        LJI = new C19910712oY(z2, "no_host_viewgroup", i);
        LJII = new C19910712oY(z2, "parent_not_viewgroup", i);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowResult[success=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C19910712oY) {
            C19910712oY c19910712oY = (C19910712oY) obj;
            if (this.LIZ == c19910712oY.LIZ && Intrinsics.areEqual(this.LIZIZ, c19910712oY.LIZIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C19910712oY(String str, boolean z, Exception exc) {
        this.LIZ = z;
        this.LIZIZ = str;
    }

    public /* synthetic */ C19910712oY(boolean z, String str, int i) {
        this((i & 2) != 0 ? null : str, z, (Exception) null);
    }
}
