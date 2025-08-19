package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UhM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783330UhM {
    public final List<C404900FnR> LIZ;
    public final MutableLiveData<Integer> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C783330UhM) {
            return CheckNpe.checkEqual(((C783330UhM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorLinkTabExtViewBinder$AnchorLinkTabExtViewBinderData:%s,%s", LIZ());
    }

    public C783330UhM(MutableLiveData tabSelectedIndex, List tabs) {
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Intrinsics.checkNotNullParameter(tabSelectedIndex, "tabSelectedIndex");
        this.LIZ = tabs;
        this.LIZIZ = tabSelectedIndex;
    }
}
