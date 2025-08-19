package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15eQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20612315eQ {
    public final Fragment LIZ;
    public final View LIZIZ;
    public final String LIZJ;
    public final FragmentActivity LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20612315eQ) {
            return CheckNpe.checkEqual(((C20612315eQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TitleBarParam:%s,%s,%s,%s", LIZ());
    }

    public C20612315eQ(View rootView, Fragment fragment, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = fragment;
        this.LIZIZ = rootView;
        this.LIZJ = "homepage_familiar";
        this.LIZLLL = activity;
    }
}
