package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tW0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1672490tW0 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("support_scenes")
    public final String[] LIZIZ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String[] LIZIZ() {
        return this.LIZIZ;
    }

    public C1672490tW0() {
        this(true, new String[]{"homepage_hot", "others_homepage", "general_search", "homepage_familiar", "homepage_fresh", "homepage_follow", "personal_homepage", "chat", "compilation_play", "message", "search_result", "watch_later_play", "homepage_mediumvideo", "douyinselect_homepage_my_tab", "media_history"});
    }

    public C1672490tW0(boolean z) {
        this(z, new String[]{"homepage_hot", "others_homepage", "general_search", "homepage_familiar", "homepage_fresh", "homepage_follow", "personal_homepage", "chat", "compilation_play", "message", "search_result", "watch_later_play", "homepage_mediumvideo", "douyinselect_homepage_my_tab", "media_history"});
    }

    public C1672490tW0(boolean z, String[] supportScenes) {
        Intrinsics.checkNotNullParameter(supportScenes, "supportScenes");
        this.LIZ = z;
        this.LIZIZ = supportScenes;
    }
}
