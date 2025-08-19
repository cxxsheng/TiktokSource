package X;

import com.ss.android.ugc.aweme.feedliveshare.screen.data.TogetherFeedEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414120G5n {
    public static final C414120G5n LIZ = new C414120G5n();
    public static final ArrayList<TogetherFeedEvent> LIZIZ = new ArrayList<>();

    public final synchronized void LIZ(List<TogetherFeedEvent> eventList) {
        Intrinsics.checkNotNullParameter(eventList, "eventList");
        LIZIZ.addAll(eventList);
    }
}
