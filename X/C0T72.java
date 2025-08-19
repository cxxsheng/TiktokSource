package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T72, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T72 implements C0T73 {
    public final List<C0T73> LIZ = new ArrayList();

    @Override // X.C0T73
    public void onEvent(AbstractC745520T6d event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            try {
                ((C0T73) it.next()).onEvent(event);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.wave.co.EventObserverList", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EventObserver event:");
                sb.append(event.LIZ);
                sb.append(" run error:");
                sb.append(C0T74.LIZ(UserPublishActiveness.INVALID_VALUE, th));
                C2381321I3r.LIZIZ(777005, StringBuilderCache.release(sb), th);
            }
        }
    }
}
