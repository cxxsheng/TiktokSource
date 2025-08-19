package X;

import com.ss.android.ugc.aweme.search.event.PushSearchPoiToastEvent;
import com.ss.android.ugc.aweme.search.mob.SearchTransferPoiToastMobEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gQA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1169150gQA {
    public static final List<Long> LIZ = new ArrayList();
    public static String LIZIZ;

    public static void LIZIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LIZIZ = message;
        SearchTransferPoiToastMobEvent searchTransferPoiToastMobEvent = new SearchTransferPoiToastMobEvent();
        searchTransferPoiToastMobEvent.LIZLLL("reporter", "android");
        searchTransferPoiToastMobEvent.LIZLLL("show_result", "fail");
        searchTransferPoiToastMobEvent.LIZLLL("fail_reason", "search transfer invisible");
        searchTransferPoiToastMobEvent.LIZLLL("raw_data", message);
        searchTransferPoiToastMobEvent.post();
    }

    public static void LIZ(String message, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!((ArrayList) LIZ).isEmpty()) {
            EventBusWrapper.post(new PushSearchPoiToastEvent(message, z));
        } else {
            LIZIZ(message);
        }
    }
}
