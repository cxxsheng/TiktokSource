package X;

import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.HighlightDataAppointment")
/* renamed from: X.0AGn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public class C264100AGn {

    @SerializedName("appointment_timestamp")
    public long LIZ;

    @SerializedName("demotion")
    public boolean LIZIZ;

    @SerializedName("anchor_uid")
    public long LIZJ;

    @SerializedName("anchor_open_id")
    public String LIZLLL;

    @SerializedName("current_number")
    public long LJ;

    @SerializedName("text")
    public String LJFF;

    @SerializedName("appointment_id")
    public long LJI;

    @SerializedName("scheduled_time")
    public int LJII;

    @SerializedName("scheduled_date")
    public int LJIIIIZZ;

    @SerializedName("scheduled_weekdays")
    public List<Integer> LJIIIZ;

    @SerializedName("show_duration")
    public int LJIIJ;

    @SerializedName("date_text")
    public String LJIIJJI;

    @SerializedName("time_text")
    public String LJIIL;

    @IgnoreProtoFieldCheck
    @SerializedName("has_red_packet")
    public Boolean LJIILIIL;
}
