package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15AX, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C15AX implements C0LRA {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;

    public C15AX() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C15AX) {
            return CheckNpe.checkEqual(((C15AX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NoticePageTitleState:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C15AX(int i) {
        this("", false, -1);
    }

    public C15AX(String title, boolean z, int i) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = title;
        this.LIZIZ = z;
        this.LIZJ = i;
    }
}
