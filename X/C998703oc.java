package X;

import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.03oc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C998703oc {
    public static final C998703oc LIZ;
    public static boolean LIZIZ;

    static {
        C998703oc c998703oc = new C998703oc();
        LIZ = c998703oc;
        EventBusWrapper.register(c998703oc);
    }

    @Subscribe
    public final void onHighPriorityDialogEvent(C998803od event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZIZ = event.LIZ;
    }
}
