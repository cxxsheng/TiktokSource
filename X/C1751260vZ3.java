package X;

import com.coremedia.iso.boxes.UserBox;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;

/* renamed from: X.0vZ3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1751260vZ3 {

    @SerializedName("uri")
    public String LIZ;

    @SerializedName("sec_uid")
    public String LIZIZ;

    @SerializedName(UserBox.TYPE)
    public String LIZJ;

    @SerializedName("message_id")
    public String LIZLLL;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public Integer LJ;

    @SerializedName("skey")
    public String LJFF;

    @SerializedName("conv_short_id")
    public String LJI;

    public final void LIZ(String str) {
        this.LJI = str;
    }

    public final void LIZIZ(String str) {
        this.LIZLLL = str;
    }

    public final void LIZJ(Integer num) {
        this.LJ = num;
    }

    public final void LIZLLL(String str) {
        this.LIZJ = str;
    }

    public final void LJ(String str) {
        this.LIZIZ = str;
    }

    public final void LJFF(String str) {
        this.LJFF = str;
    }

    public final void LJI(String str) {
        this.LIZ = str;
    }
}
