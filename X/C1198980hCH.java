package X;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.search.vision.result.abtest.ShortVideoCommentOptimizationExperiment;
import com.ss.android.ugc.aweme.search.vision.result.settings.PhotoSearchUIRefactorModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("photo_search_ui_refactor_config")
/* renamed from: X.0hCH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1198980hCH {

    @Group(isDefault = true, value = "兜底")
    public static final PhotoSearchUIRefactorModel LIZ;

    static {
        List<String> headerRefactorUnSupported;
        PhotoSearchUIRefactorModel photoSearchUIRefactorModel = new PhotoSearchUIRefactorModel(CollectionsKt__CollectionsKt.mutableListOf("video_to_mall_find_same_bubble", "video_to_mall_find_same_single", "video_to_mall_find_same_multi", "video_to_mall_find_same_loading"));
        if (!ShortVideoCommentOptimizationExperiment.LIZ() && (headerRefactorUnSupported = photoSearchUIRefactorModel.getHeaderRefactorUnSupported()) != null) {
            headerRefactorUnSupported.add("short_video_comment_top_bar");
        }
        LIZ = photoSearchUIRefactorModel;
    }
}
