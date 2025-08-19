package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10uP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19437410uP {
    public final Fragment LIZ;
    public final FragmentActivity LIZIZ;
    public final C775730UOi LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19437410uP) {
            return CheckNpe.checkEqual(((C19437410uP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FansNoticeListModuleParams:%s,%s,%s", LIZ());
    }

    public C19437410uP(Fragment fragment, FragmentActivity activity, C775730UOi uiConfig) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        this.LIZ = fragment;
        this.LIZIZ = activity;
        this.LIZJ = uiConfig;
    }
}
