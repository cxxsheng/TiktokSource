package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O64, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O64 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("from_group_id", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        eventMapBuilderNewBuilder.appendParam("event_type", eventType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mask_remove", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.blur.GaussianBlurMob", "com.ss.android.ugc.aweme.closefriends.blur.GaussianBlurMob", "maskRemoveMob", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(String str, long j, Uri uri, boolean z, String str2) {
        long j2 = 1000000;
        long jNanoTime = (System.nanoTime() - j) / j2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("url", String.valueOf(uri));
        eventMapBuilderNewBuilder.appendParam("duration", jNanoTime);
        eventMapBuilderNewBuilder.appendParam("status", "0");
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("is_cache", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("is_mask", "0");
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("item_type", str2);
        eventMapBuilderNewBuilder.appendParam("error", "");
        eventMapBuilderNewBuilder.appendParam("start_time", String.valueOf(j / j2));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_mask_image_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.blur.GaussianBlurMob", "com.ss.android.ugc.aweme.closefriends.blur.GaussianBlurMob", "monitorMaksImageLoad", "(Ljava/lang/String;JLandroid/net/Uri;ZZLjava/lang/String;Ljava/lang/Throwable;)V", "0");
    }
}
