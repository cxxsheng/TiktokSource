package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dc9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061260dc9 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(C1061280dcB params) {
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", params.LIZ);
        eventMapBuilderNewBuilder.appendParam("group_id", params.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("author_id", params.LIZJ);
        eventMapBuilderNewBuilder.appendParam("is_author", params.LIZLLL ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("action", params.LJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pic_cmt_clear_confirm", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.EmojiStatistics", "com.ss.android.ugc.aweme.comment.statistics.EmojiStatistics", "mobCmtClearConfirm", "(Lcom/ss/android/ugc/aweme/comment/statistics/CmtClearConfirmParams;)V", ProfileManager.VERSION);
    }

    public static EventMapBuilder LIZ(C1061270dcA c1061270dcA) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("emoji_type", c1061270dcA.LIZ);
        eventMapBuilderNewBuilder.appendParam("enter_from", c1061270dcA.LJII);
        if (TextUtils.equals(c1061270dcA.LIZ, "xmoji")) {
            eventMapBuilderNewBuilder.appendParam("emoji_id", c1061270dcA.LJ);
            eventMapBuilderNewBuilder.appendParam("group_id", c1061270dcA.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("author_id", c1061270dcA.LIZJ);
        } else {
            if (TextUtils.equals(c1061270dcA.LIZ, "recommend")) {
                eventMapBuilderNewBuilder.appendParam("group_id", c1061270dcA.LIZIZ);
                eventMapBuilderNewBuilder.appendParam("author_id", c1061270dcA.LIZJ);
                eventMapBuilderNewBuilder.appendParam("emoji_uri", c1061270dcA.LJ);
                eventMapBuilderNewBuilder.appendParam("position", c1061270dcA.LJFF);
                eventMapBuilderNewBuilder.appendParam("log_pb", c1061270dcA.LJI);
                return eventMapBuilderNewBuilder;
            }
            if (TextUtils.equals(c1061270dcA.LIZ, "search")) {
                eventMapBuilderNewBuilder.appendParam("group_id", c1061270dcA.LIZIZ);
                eventMapBuilderNewBuilder.appendParam("author_id", c1061270dcA.LIZJ);
                eventMapBuilderNewBuilder.appendParam("search_keyword", c1061270dcA.LIZLLL);
                eventMapBuilderNewBuilder.appendParam("emoji_uri", c1061270dcA.LJ);
                eventMapBuilderNewBuilder.appendParam("position", c1061270dcA.LJFF);
                eventMapBuilderNewBuilder.appendParam("log_pb", c1061270dcA.LJI);
                return eventMapBuilderNewBuilder;
            }
        }
        return eventMapBuilderNewBuilder;
    }
}
