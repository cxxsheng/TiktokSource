package X;

import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Cr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2121408Cr {
    public final Context LIZ;
    public final ViewGroup LIZIZ;
    public final String LIZJ;
    public final Function0<List<String>> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2121408Cr) {
            return CheckNpe.checkEqual(((C2121408Cr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SelfFollowingListRecUserDelegateParam:%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2121408Cr(Context context, ViewGroup parentView, String previousPage, Function0<? extends List<String>> getUidList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(getUidList, "getUidList");
        this.LIZ = context;
        this.LIZIZ = parentView;
        this.LIZJ = previousPage;
        this.LIZLLL = getUidList;
    }
}
