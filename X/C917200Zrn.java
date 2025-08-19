package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Zrn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917200Zrn {

    @SerializedName("support_scene_list")
    public List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf("4", "5", "8", GeckoXAdapter.DEFAULT_BUCKET_ID, "11", "12", "16");

    @SerializedName("disable_scene_list")
    public List<String> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(ProfileManager.VERSION, "2");

    @SerializedName("video_live_enable_mic_room")
    public boolean LIZJ = true;

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }
}
