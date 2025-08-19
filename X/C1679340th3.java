package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0th3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679340th3 {
    public static String LIZ;
    public static String LIZIZ;
    public static String LIZJ;
    public static String LIZLLL;
    public static String LJ;
    public static String LJFF;

    public static void LIZ(String eventType, int i, Aweme aweme, String logPb) {
        String aid;
        String authorUid;
        int i2;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(logPb, "logPb");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        Integer numValueOf = null;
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
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        if (i == 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("thumbs_is_null", i2);
        eventMapBuilderNewBuilder.appendParam("url_is_null", i);
        eventMapBuilderNewBuilder.appendParam("log_pb", logPb);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("error_progress_thumbnail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.seekbar.ThumbnailMobHelper", "com.ss.android.ugc.aweme.seekbar.ThumbnailMobHelper", "mobNoThumbnail", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;ILjava/lang/String;)V", "0");
    }

    public static void LIZIZ(long j, Aweme aweme, Integer num, String eventType, String str, boolean z) {
        String aid;
        String aid2;
        String authorUid;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        int i = 1;
        if (aweme != null) {
            if (!Intrinsics.areEqual(LIZJ, aweme.getAid()) || !Intrinsics.areEqual(LIZLLL, eventType)) {
                String string = null;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                LIZJ = aid;
                LIZLLL = eventType;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                if (aweme != null) {
                    aid2 = aweme.getAid();
                } else {
                    aid2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid2);
                if (aweme != null) {
                    authorUid = aweme.getAuthorUid();
                } else {
                    authorUid = null;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                if (aweme != null) {
                    numValueOf = Integer.valueOf(aweme.getAwemeType());
                } else {
                    numValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
                eventMapBuilderNewBuilder.appendParam("get_duration", j);
                if (!z) {
                    i = 0;
                }
                eventMapBuilderNewBuilder.appendParam("success", i);
                if (num != null) {
                    string = num.toString();
                }
                eventMapBuilderNewBuilder.appendParamIfNotNull("error_code", string);
                eventMapBuilderNewBuilder.appendParamIfNotNull("error_desc", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("get_progress_thumbnail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.seekbar.ThumbnailMobHelper", "com.ss.android.ugc.aweme.seekbar.ThumbnailMobHelper", "mobThumbnailSuccess", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;JZLjava/lang/Integer;Ljava/lang/String;)V", "0");
            }
        }
    }
}
