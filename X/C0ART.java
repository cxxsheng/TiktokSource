package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.api.linkmic.RivalsResponse.RivalGroupData")
/* renamed from: X.0ART, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ART {

    @SerializedName("group_name")
    public String LIZ;

    @SerializedName("rivals_list")
    public List<Room> LIZIZ;

    @SerializedName("log_id")
    public String LIZJ;
}
