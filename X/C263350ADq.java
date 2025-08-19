package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;

@ProtoMessage("webcast.game.api.EntranceResponse.EntranceItem")
/* renamed from: X.0ADq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263350ADq {

    @SerializedName("interact_id")
    public long LIZ;

    @SerializedName("name")
    public String LIZIZ;

    @SerializedName("rank")
    public int LIZLLL;

    @SerializedName("group_type")
    public long LJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LJFF;

    @SerializedName("support_players")
    public int LJI;

    @SerializedName("icon_url")
    public List<String> LIZJ = new ArrayList();

    @SerializedName("support_live_mode_list")
    public List<Long> LJII = new ArrayList();

    @SerializedName("support_live_entrance_list")
    public List<Long> LJIIIIZZ = new ArrayList();
}
