package X;

import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kbM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329850kbM {
    public AmeBaseFragment LIZ;
    public final C1329870kbO LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1329850kbM) {
            return CheckNpe.checkEqual(((C1329850kbM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TopicDetailFragmentModel:%s,%s", LIZ());
    }

    public C1329850kbM(AmeBaseFragment fragment, C1329870kbO tabConfig) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tabConfig, "tabConfig");
        this.LIZ = fragment;
        this.LIZIZ = tabConfig;
    }
}
