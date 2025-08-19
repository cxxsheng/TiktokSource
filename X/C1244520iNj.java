package X;

import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0iNj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244520iNj {
    public static final /* synthetic */ int LIZ = 0;

    static {
        EventBusWrapper.register(new C1244520iNj());
    }

    @Subscribe
    public final void onABRequestReturnEvent(C1275550jBm event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1244540iNl.LJ = C374401Qt.LIZ();
    }
}
