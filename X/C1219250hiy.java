package X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hiy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1219250hiy {
    public final Activity LIZ;
    public final Fragment LIZIZ;
    public final RecyclerView LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1219250hiy)) {
            return false;
        }
        C1219250hiy c1219250hiy = (C1219250hiy) obj;
        return Intrinsics.areEqual(this.LIZ, c1219250hiy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1219250hiy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1219250hiy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1219250hiy.LIZLLL);
    }

    public final int hashCode() {
        Activity activity = this.LIZ;
        int iHashCode = (activity == null ? 0 : activity.hashCode()) * 31;
        Fragment fragment = this.LIZIZ;
        int iHashCode2 = (iHashCode + (fragment == null ? 0 : fragment.hashCode())) * 31;
        RecyclerView recyclerView = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (recyclerView == null ? 0 : recyclerView.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DoubleColumnContext(activity=");
        sb.append(this.LIZ);
        sb.append(", fragment=");
        sb.append(this.LIZIZ);
        sb.append(", recyclerView=");
        sb.append(this.LIZJ);
        sb.append(", realEnterFrom=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1219250hiy(FragmentActivity fragmentActivity, Fragment fragment, RecyclerView recyclerView, String str) {
        this.LIZ = fragmentActivity;
        this.LIZIZ = fragment;
        this.LIZJ = recyclerView;
        this.LIZLLL = str;
    }
}
