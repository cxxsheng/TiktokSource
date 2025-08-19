package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.helper.FeedRequestEventData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cYh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1020680cYh {
    public static FeedRequestEventData LIZ(C1020750cYo response) {
        Object obj;
        Intrinsics.checkNotNullParameter(response, "response");
        response.getClass();
        Bundle bundle = response.LIZJ;
        if (bundle != null) {
            obj = bundle.get("feed_request_event_data");
        } else {
            obj = null;
        }
        if (!(obj instanceof FeedRequestEventData)) {
            return null;
        }
        return (FeedRequestEventData) obj;
    }
}
