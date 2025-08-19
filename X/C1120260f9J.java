package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f9J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1120260f9J {

    @SerializedName("step")
    public Integer LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ;

    @SerializedName("sub_title")
    public String LIZJ;

    @SerializedName("desc")
    public String LIZLLL;

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final void LIZJ() {
        this.LIZLLL = "朋友的最新照片就会出现在桌面上啦";
    }

    public final void LIZLLL(Integer num) {
        this.LIZ = num;
    }

    public final void LJ(String str) {
        this.LIZJ = str;
    }

    public final void LJFF(String str) {
        this.LIZIZ = str;
    }

    public final String LIZIZ(String field) {
        Intrinsics.checkNotNullParameter(field, "field");
        int iHashCode = field.hashCode();
        if (iHashCode != -2090050568) {
            if (iHashCode != 3079825) {
                if (iHashCode == 110371416 && field.equals(MiPushMessage.KEY_TITLE)) {
                    return this.LIZIZ;
                }
                return null;
            }
            if (field.equals("desc")) {
                return this.LIZLLL;
            }
            return null;
        }
        if (field.equals("subTitle")) {
            return this.LIZJ;
        }
        return null;
    }
}
