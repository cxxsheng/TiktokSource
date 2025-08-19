package X;

import com.bytedance.android.live.recharge.platform.model.NoPasswordPayType;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17lO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21165117lO {

    @SerializedName("sign_info")
    public final List<C470610IQu> LIZ;

    @SerializedName("render_data_info")
    public final String LIZIZ;

    @SerializedName("pay_type")
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21165117lO) {
            return CheckNpe.checkEqual(((C21165117lO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NoPasswordSignInfo:%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final List<C470610IQu> LIZLLL() {
        return this.LIZ;
    }

    public C21165117lO() {
        this(CollectionsKt__CollectionsKt.emptyList(), "", NoPasswordPayType.NOT_USE_NO_PASSWORD.getValue());
    }

    public final boolean LJ() {
        if (this.LIZJ == NoPasswordPayType.USE_DY_OR_ZFB_PAY.getValue()) {
            return true;
        }
        return false;
    }

    public final boolean LJFF() {
        if (this.LIZJ == NoPasswordPayType.USE_ONE_STEP_PAY.getValue()) {
            return true;
        }
        return false;
    }

    public final boolean LJI() {
        if (this.LIZJ == NoPasswordPayType.USE_RECHARGE_PANEL.getValue()) {
            return true;
        }
        return false;
    }

    public final boolean LJII() {
        if (this.LIZJ != NoPasswordPayType.NOT_USE_NO_PASSWORD.getValue() && this.LIZJ != NoPasswordPayType.USE_RECHARGE_PANEL.getValue()) {
            return true;
        }
        return false;
    }

    public C21165117lO(List<C470610IQu> signList, String renderData, int i) {
        Intrinsics.checkNotNullParameter(signList, "signList");
        Intrinsics.checkNotNullParameter(renderData, "renderData");
        this.LIZ = signList;
        this.LIZIZ = renderData;
        this.LIZJ = i;
    }
}
