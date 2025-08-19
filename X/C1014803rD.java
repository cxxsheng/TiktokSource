package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03rD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1014803rD {
    public final Fragment LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HideTitleBarTask$BottomSpaceParams:%s", this.LIZ);
    }

    public C1014803rD(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1014803rD)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1014803rD) obj).LIZ}, new Object[]{this.LIZ});
    }
}
