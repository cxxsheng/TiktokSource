package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V2x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795640V2x {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C795640V2x) {
            return CheckNpe.checkEqual(((C795640V2x) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AccountPasswordMobHelper$PasswordMobResultData:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C795640V2x(String str, String str2, String str3, String str4, int i, boolean z) {
        this(str, str2, i, str3, z, str4, "");
    }

    public C795640V2x(String enterFrom, String enterMethod, int i, String errorMsg, boolean z, String scene, String type) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = enterFrom;
        this.LIZIZ = enterMethod;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJ = errorMsg;
        this.LJFF = scene;
        this.LJI = type;
    }
}
