package X;

import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.password.SetPasswordFragment;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V15, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V15 {
    public final BaseAccountFlowFragment LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;
    public final Scene LIZLLL;
    public final Step LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0V15) {
            return CheckNpe.checkEqual(((C0V15) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BusinessAccountSetPasswordModel:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0V15(SetPasswordFragment fragment, Scene scene, Step step, String newPassword, Map params) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(newPassword, "newPassword");
        this.LIZ = fragment;
        this.LIZIZ = "/passport/staff_relation_password/set/";
        this.LIZJ = params;
        this.LIZLLL = scene;
        this.LJ = step;
        this.LJFF = newPassword;
    }
}
