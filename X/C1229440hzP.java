package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.seekbar.SupportSeekBarFrameLayout;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hzP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229440hzP {
    public static long LIZ;
    public static long LIZIZ;
    public static final Map<String, Long> LIZJ = new LinkedHashMap();

    public static void LIZIZ(String str, String str2) {
        if (str != null && Intrinsics.areEqual(str2, "homepage_hot")) {
            LIZJ.put(str, Long.valueOf(System.currentTimeMillis()));
        }
    }

    public static void LIZ(Aweme aweme, String str) {
        String aid;
        String authorUid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        Object objValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (aweme != null) {
            objValueOf = Integer.valueOf(aweme.getAwemeType());
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", objValueOf);
        eventMapBuilderNewBuilder.appendParam("is_scroll", SupportSeekBarFrameLayout.i ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("progress_false_touch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.seekbar.util.SeekBarTouchOptMobHelper", "com.ss.android.ugc.aweme.feed.ui.seekbar.util.SeekBarTouchOptMobHelper", "mobProgressFalseTouch", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(Aweme aweme, String str, String str2) {
        if (str == null) {
            return;
        }
        Map<String, Long> map = LIZJ;
        Long l = (Long) ((LinkedHashMap) map).get(str);
        if (l != null) {
            long jLongValue = l.longValue();
            map.remove(str);
            if (System.currentTimeMillis() - jLongValue < PageSessionHandleDelay.DEFAULT && Intrinsics.areEqual(str2, "homepage_hot")) {
                LIZ(aweme, str);
            }
        }
    }
}
