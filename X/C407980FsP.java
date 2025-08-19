package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0FsP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407980FsP {

    @SerializedName("icon_type")
    public final Map<String, String> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("red", "https://lf3-static.bytednsdoc.com/obj/eden-cn/zzeh7plsnuhog/im_auth_icon_red.png"), TuplesKt.to("yellow", "https://lf3-static.bytednsdoc.com/obj/eden-cn/zzeh7plsnuhog/im_auth_icon_yellow.png"), TuplesKt.to("blue", "https://lf3-static.bytednsdoc.com/obj/eden-cn/zzeh7plsnuhog/im_auth_icon_blue.png"));

    @SerializedName("mob_params_bdp_log_list")
    public final List<String> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf("room_id", "anchor_id", "group_id", "author_id");

    @SerializedName("mob_params_upload_list")
    public final List<String> LIZJ = CollectionsKt__CollectionsKt.mutableListOf("from_att_uid", "conversation_id", "message_id", "room_id", "anchor_id", "group_id", "author_id");

    public final Map<String, String> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }
}
