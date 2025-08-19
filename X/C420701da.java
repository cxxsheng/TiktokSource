package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01da, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C420701da {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C420801db LIZ;

    @SerializedName("log_pb")
    public final C01ZI LIZIZ;

    @SerializedName("popups_infos")
    public List<C1109010erA> LIZJ;

    @SerializedName("status_code")
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C420701da) {
            return CheckNpe.checkEqual(((C420701da) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StartupPopupsResponse:%s,%s,%s,%s", LIZ());
    }

    public final List<C1109010erA> LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final void LIZLLL(List<C1109010erA> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LIZJ = list;
    }

    public C420701da(C420801db extra, C01ZI log_pb, List<C1109010erA> popups_infos, int i) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(log_pb, "log_pb");
        Intrinsics.checkNotNullParameter(popups_infos, "popups_infos");
        this.LIZ = extra;
        this.LIZIZ = log_pb;
        this.LIZJ = popups_infos;
        this.LIZLLL = i;
    }
}
