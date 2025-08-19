package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UhL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783320UhL {
    public final List<CharSequence> LIZ;
    public final MutableLiveData<Integer> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C783320UhL) {
            return CheckNpe.checkEqual(((C783320UhL) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorLinkTabTitleViewBinder$AnchorLinkTabTitleViewBinderData:%s,%s", LIZ());
    }

    public C783320UhL(MutableLiveData tabSelectedIndex, List titles) {
        Intrinsics.checkNotNullParameter(titles, "titles");
        Intrinsics.checkNotNullParameter(tabSelectedIndex, "tabSelectedIndex");
        this.LIZ = titles;
        this.LIZIZ = tabSelectedIndex;
    }
}
