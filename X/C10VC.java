package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10VC, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10VC {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final Function0<Boolean> LIZJ;
    public final Function0<C2082007yx> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10VC) {
            return CheckNpe.checkEqual(((C10VC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProfileScreenShotListenerParam:%s,%s,%s,%s", LIZ());
    }

    public C10VC(FragmentActivity context, BasePandaFragment lifecycleOwner, Function0 visibleChecker, Function0 triggerParamsBuilder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(visibleChecker, "visibleChecker");
        Intrinsics.checkNotNullParameter(triggerParamsBuilder, "triggerParamsBuilder");
        this.LIZ = context;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = visibleChecker;
        this.LIZLLL = triggerParamsBuilder;
    }
}
