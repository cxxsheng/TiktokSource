package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0Uc3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780040Uc3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, boolean z) {
        int i;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            i = 0;
        } else {
            i = 1;
        }
        eventMapBuilderNewBuilder.appendParam("status", i);
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("url", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_rich_image_load_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.commonfeed.photos.TeenPhotosMob", "com.ss.android.ugc.aweme.teen.commonfeed.photos.TeenPhotosMob", "imageLoad", "(ZLjava/lang/String;)V", "0");
    }
}
