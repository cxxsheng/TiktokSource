package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W1O, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W1O {

    @SerializedName("switch_title")
    public final String LIZ;

    @SerializedName("switch_subtitle")
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0W1O) {
            return CheckNpe.checkEqual(((C0W1O) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CanBeSearchedByPhoneNumberConfig:%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C0W1O() {
        this("通过手机号搜索到我", "打开后，其他用户可以通过你的手机号搜索到你的账号，并可以关注你。");
    }

    public C0W1O(String switchTitle, String switchDesc) {
        Intrinsics.checkNotNullParameter(switchTitle, "switchTitle");
        Intrinsics.checkNotNullParameter(switchDesc, "switchDesc");
        this.LIZ = switchTitle;
        this.LIZIZ = switchDesc;
    }
}
