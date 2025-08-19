package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0dbK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060750dbK {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_from_real", "anchor_name", "anchor_type_real", "enter_method_real"});

    @JvmStatic
    public static final void LIZ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("function_module", "comment_header_template_anchor_new_old_data_abnormal");
        eventMapBuilderNewBuilder.appendParam("error_msg", str);
        eventMapBuilderNewBuilder.appendParam("anchor_type_real", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("track_abnormal_case", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentAnchorStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentAnchorStatistics", "mobAnchorInfoMismatch", "(Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
