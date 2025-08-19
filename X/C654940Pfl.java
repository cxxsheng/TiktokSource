package X;

import com.bytedance.android.livesdkapi.model.TabName;
import com.bytedance.android.livesdkapi.model.UserType;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pfl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654940Pfl {

    @SerializedName("tab_name")
    public final String LIZ;

    @SerializedName("user_type")
    public final String LIZIZ;

    @SerializedName("is_need_cart_anim")
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C654940Pfl) {
            return CheckNpe.checkEqual(((C654940Pfl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveKtvFirstLevelTab:%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C654940Pfl() {
        this(TabName.UNKNOWN.getValue(), UserType.UNKNOWN.getValue(), false);
    }

    public C654940Pfl(String tabName, String userType, boolean z) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(userType, "userType");
        this.LIZ = tabName;
        this.LIZIZ = userType;
        this.LIZJ = z;
    }
}
