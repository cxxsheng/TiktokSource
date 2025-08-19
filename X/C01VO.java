package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.ActivityState;
import java.util.List;

/* renamed from: X.01VO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01VO {

    @SerializedName("version")
    public final long LIZ;

    @SerializedName("state")
    public final int LIZIZ = ActivityState.UNKNOWN.getValue();

    @SerializedName("is_last_activity_day")
    public final boolean LIZJ;

    @SerializedName("future_exit_time")
    public long LIZLLL;

    @SerializedName("today_send_message")
    public final boolean LJ;

    @SerializedName("last_send_message_time")
    public final long LJFF;

    @SerializedName("red_packet_process")
    public final float LJI;

    @SerializedName("in_process_convs")
    public final List<Object> LJII;

    @SerializedName("today_reward")
    public final C418101dA LJIIIIZZ;

    @SerializedName("recent_grant_rewards")
    public final List<Object> LJIIIZ;
}
