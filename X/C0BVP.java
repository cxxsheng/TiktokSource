package X;

import com.bytedance.android.live.broadcast.api.model.multicamera.RTCInfo;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0BVP, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BVP {

    @SerializedName("device_id")
    public Long LIZ;

    @SerializedName("device_model")
    public String LIZIZ;

    @SerializedName("status")
    public Integer LIZJ;

    @SerializedName("view_id")
    public Long LIZLLL;

    @SerializedName("rtc_info")
    public RTCInfo LJ;

    public final Long LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final RTCInfo LIZJ() {
        return this.LJ;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public final Long LJ() {
        return this.LIZLLL;
    }

    public final void LJFF(Integer num) {
        this.LIZJ = num;
    }
}
