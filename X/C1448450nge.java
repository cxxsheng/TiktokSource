package X;

import com.bytedance.android.live.broadcast.api.model.multicamera.RTCInfo;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0nge, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1448450nge {

    @SerializedName("view_id")
    public final Long LIZ;

    @SerializedName("room_id")
    public final Long LIZIZ;

    @SerializedName("rtc_info")
    public final RTCInfo LIZJ;

    @SerializedName("stream_info")
    public final StreamUrl LIZLLL;

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final RTCInfo LIZIZ() {
        return this.LIZJ;
    }

    public final StreamUrl LIZJ() {
        return this.LIZLLL;
    }

    public final Long LIZLLL() {
        return this.LIZ;
    }
}
