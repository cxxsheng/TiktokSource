package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.data.Reservation")
/* renamed from: X.0AQI, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQI {

    @SerializedName("appointment_id")
    public long LIZ;

    @SerializedName("anchor_id")
    public long LIZIZ;

    @SerializedName("room_id")
    public long LIZJ;

    @SerializedName("start_time")
    public long LIZLLL;

    @SerializedName("end_time")
    public long LJ;

    @SerializedName("btn_rect")
    public List<Long> LJFF;

    @SerializedName("btn_color")
    public String LJI;

    @SerializedName("is_reserved")
    public boolean LJII;
}
