package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

@ProtoMessage("webcast.im.Response")
/* renamed from: X.0ANc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265810ANc {

    @SerializedName("messages")
    public List<C265830ANe> LIZ;

    @SerializedName("cursor")
    public String LIZIZ;

    @SerializedName("fetch_interval")
    public long LIZJ;

    @SerializedName("now")
    public long LIZLLL;

    @SerializedName("internal_ext")
    public String LJ;

    @SerializedName("fetch_type")
    public int LJFF;

    @SerializedName("route_params")
    public Map<String, String> LJI;

    @SerializedName("heartbeat_duration")
    public long LJII;

    @SerializedName("need_ack")
    public boolean LJIIIIZZ;

    @SerializedName("push_server")
    public String LJIIIZ;
}
