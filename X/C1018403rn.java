package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03rn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1018403rn {
    public final Activity LIZ;
    public final LifecycleOwner LIZIZ;
    public final User LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1018403rn) {
            return CheckNpe.checkEqual(((C1018403rn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowShareProfileLinkSnackBarParam:%s,%s,%s", LIZ());
    }

    public C1018403rn(FragmentActivity activity, LifecycleOwner lifecycleOwner, User user) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ = activity;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = user;
    }
}
