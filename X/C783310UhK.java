package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UhK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783310UhK {
    public final int LIZ;
    public final CharSequence LIZIZ;
    public final MutableLiveData<Integer> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C783310UhK) {
            return CheckNpe.checkEqual(((C783310UhK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabTitleItemViewBinder$TabTitleItemViewBinderData:%s,%s,%s", LIZ());
    }

    public C783310UhK(int i, CharSequence title, MutableLiveData<Integer> tabSelectedIndex) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tabSelectedIndex, "tabSelectedIndex");
        this.LIZ = i;
        this.LIZIZ = title;
        this.LIZJ = tabSelectedIndex;
    }
}
