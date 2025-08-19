package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EwJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301641EwJ extends AbstractC420440GTv {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Function0<String> LJ;
    public final boolean LJFF;

    public C2301641EwJ() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301641EwJ) {
            return CheckNpe.checkEqual(((C2301641EwJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AigcTaskEnhanceAlgorithmModel:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C2301641EwJ(int i) {
        this("", "", "", "", AFLambdaS345S0000000_47.get$arr$(BuildConfig.VERSION_CODE), false);
    }

    public C2301641EwJ(String groupName, String channelName, String bundleName, String cdnSchema, Function0<String> backupScript, boolean z) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(bundleName, "bundleName");
        Intrinsics.checkNotNullParameter(cdnSchema, "cdnSchema");
        Intrinsics.checkNotNullParameter(backupScript, "backupScript");
        this.LIZ = groupName;
        this.LIZIZ = channelName;
        this.LIZJ = bundleName;
        this.LIZLLL = cdnSchema;
        this.LJ = backupScript;
        this.LJFF = z;
    }
}
