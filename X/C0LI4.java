package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0LI4, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LI4 {

    @SerializedName("custom_duration_stage")
    public final ArrayList<C0LI9> LIZ = new ArrayList<>();

    @SerializedName("mob_stages")
    public final List<String> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf("sdk_develop_call_api", "sdk_call_host_app", "douyin_ability_launch", "douyin_call_other", "douyin_call_other_back", "douyin_ability_end", "douyin_call_sdk", "sdk_ability_complete", "open_share_start", "checkEnv_start", "checkEnv_end", "checkPermission_start", "checkPermission_end", "checkMedia_start", "checkMedia_end", "handleShareParam_start", "handleShareParam_end", "checkShare_start", "show_draft_dialog", "draft_dialog_stay_app", "draft_dialog_back_third", "show_publish_dialog", "publish_dialog_stay_app", "publish_dialog_back_third");

    @SerializedName("call_sdk_keep_params_list")
    public final List<String> LIZJ;

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final ArrayList<C0LI9> LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }
}
