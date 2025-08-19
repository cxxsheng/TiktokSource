package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.02tu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C776702tu {

    @SerializedName("search_button_list")
    public final List<String> LIZ;

    @SerializedName("ogc_button_list")
    public final List<String> LIZIZ;

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public C776702tu() {
        this(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"video_abstract", "video_chapter", "video_summary", "video_ai_desc", "video_notes", "video_notes_v2", "video_full_summary"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"playlet_iaa", "playlet_iaa_next", "playlet_vip", "playlet_collect", "playlet_pre_access", "lvideo_iaa", "lvideo_selection"}));
    }

    public C776702tu(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
