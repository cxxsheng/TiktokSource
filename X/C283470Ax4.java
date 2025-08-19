package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ax4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283470Ax4 {
    public final String LIZ;
    public final Class<? extends Fragment> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C283470Ax4) {
            return CheckNpe.checkEqual(((C283470Ax4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FragmentPage:%s,%s", LIZ());
    }

    public C283470Ax4(String title, Class<? extends Fragment> clazz) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.LIZ = title;
        this.LIZIZ = clazz;
    }
}
