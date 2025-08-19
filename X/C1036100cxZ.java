package X;

import android.os.Bundle;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cxZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1036100cxZ {
    public static boolean LIZ(int i, Aweme aweme) {
        List<ImageUrlStruct> list;
        ImageUrlStruct imageUrlStruct;
        Video video;
        String string;
        if (!C01AR.LIZ || aweme == null || (list = aweme.images) == null || (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, i)) == null || (video = imageUrlStruct.video) == null) {
            return false;
        }
        Bundle extraInfo = video.getExtraInfo();
        if (extraInfo != null) {
            string = extraInfo.getString("video_live_photo_tag");
        } else {
            string = null;
        }
        return Intrinsics.areEqual(string, "live_photo");
    }

    public static boolean LIZIZ(int i, Aweme aweme) {
        List<ImageUrlStruct> list;
        ImageUrlStruct imageUrlStruct;
        Video video;
        String string;
        if (!C01AR.LIZ || aweme == null || (list = aweme.images) == null || (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, i)) == null || (video = imageUrlStruct.video) == null) {
            return false;
        }
        Bundle extraInfo = video.getExtraInfo();
        if (extraInfo != null) {
            string = extraInfo.getString("video_live_photo_tag");
        } else {
            string = null;
        }
        return Intrinsics.areEqual(string, UGCMonitor.TYPE_VIDEO);
    }

    public static void LIZJ(int i, String eventName, String lynxData) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(lynxData, "lynxData");
        if (!C01AR.LIZ) {
            return;
        }
        Event event = new Event("commentStreamEvent", System.currentTimeMillis(), null);
        event.setMapParams(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("methodType", eventName), TuplesKt.to("lynxData", lynxData), TuplesKt.to("activeIndex", Integer.valueOf(i))));
        EventCenter.enqueueEvent(event);
    }
}
