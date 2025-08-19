package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.038y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8377038y {

    @SerializedName(Constants.APP_ID)
    public final List<String> LIZ;

    @SerializedName("protocols")
    public final Map<String, String> LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8377038y) {
            return CheckNpe.checkEqual(((C8377038y) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProtocolEntry:%s,%s", LIZIZ());
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final Map<String, String> LIZJ() {
        return this.LIZIZ;
    }

    public C8377038y(List<String> list, Map<String, String> map) {
        this.LIZ = list;
        this.LIZIZ = map;
    }
}
