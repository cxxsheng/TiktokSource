package X;

import com.bytedance.ug.sdk.luckydog.api.window.PopupModel;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1520, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1520 {

    @SerializedName("resource_type")
    public String LIZ;

    @SerializedName("popup")
    public PopupModel LIZIZ;

    @SerializedName("redirectto")
    public C968790bD0 LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass1520) {
            return CheckNpe.checkEqual(((AnonymousClass1520) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ResourceLaunchModel:%s,%s,%s", LIZ());
    }

    public final PopupModel LIZIZ() {
        return this.LIZIZ;
    }

    public final C968790bD0 LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public AnonymousClass1520(String str, PopupModel popupModel, C968790bD0 c968790bD0) {
        this.LIZ = str;
        this.LIZIZ = popupModel;
        this.LIZJ = c968790bD0;
    }
}
