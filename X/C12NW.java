package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12NW, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12NW {
    public final Function0<Boolean> LIZ;
    public final Function0<Integer> LIZIZ;
    public final Function0<String> LIZJ;
    public final Function0<Boolean> LIZLLL;
    public final Function0<Long> LJ;
    public final Function0<Boolean> LJFF;
    public final Function0<Integer> LJI;
    public final Function0<Integer> LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C12NW) {
            return CheckNpe.checkEqual(((C12NW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CircleEnvInfoProviderEntity:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C12NW(Function0<Boolean> isPrivacyCheckPassedProvider, Function0<Integer> curUserDoubleFollowCountProvider, Function0<String> currentUIDProvider, Function0<Boolean> isLoginProvider, Function0<Long> serverTimeMillsProvider, Function0<Boolean> isFollowMutualSettingAvailableProvider, Function0<Integer> curUserLabelValueProvider, Function0<Integer> curUserCountProvider) {
        Intrinsics.checkNotNullParameter(isPrivacyCheckPassedProvider, "isPrivacyCheckPassedProvider");
        Intrinsics.checkNotNullParameter(curUserDoubleFollowCountProvider, "curUserDoubleFollowCountProvider");
        Intrinsics.checkNotNullParameter(currentUIDProvider, "currentUIDProvider");
        Intrinsics.checkNotNullParameter(isLoginProvider, "isLoginProvider");
        Intrinsics.checkNotNullParameter(serverTimeMillsProvider, "serverTimeMillsProvider");
        Intrinsics.checkNotNullParameter(isFollowMutualSettingAvailableProvider, "isFollowMutualSettingAvailableProvider");
        Intrinsics.checkNotNullParameter(curUserLabelValueProvider, "curUserLabelValueProvider");
        Intrinsics.checkNotNullParameter(curUserCountProvider, "curUserCountProvider");
        this.LIZ = isPrivacyCheckPassedProvider;
        this.LIZIZ = curUserDoubleFollowCountProvider;
        this.LIZJ = currentUIDProvider;
        this.LIZLLL = isLoginProvider;
        this.LJ = serverTimeMillsProvider;
        this.LJFF = isFollowMutualSettingAvailableProvider;
        this.LJI = curUserLabelValueProvider;
        this.LJII = curUserCountProvider;
    }
}
