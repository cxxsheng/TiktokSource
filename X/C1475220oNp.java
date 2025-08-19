package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.open.api.GetBootConfigResponse.Data")
/* renamed from: X.0oNp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1475220oNp {

    @SerializedName("room_crypt")
    public C1475380oO5 LIZ;

    @SerializedName("ability_list")
    public List<C1475180oNl> LIZIZ;

    @SerializedName("domain_allow_list")
    public List<C1475330oO0> LIZJ;

    @SerializedName("disable_interact_im")
    public boolean LIZLLL;

    @SerializedName("block_consume_list")
    public boolean LJ;

    @SerializedName("live_scene")
    public List<Integer> LJFF;

    @SerializedName("game_category")
    public String LJI;

    @SerializedName("shelves_enable")
    public Boolean LJII = Boolean.FALSE;
}
