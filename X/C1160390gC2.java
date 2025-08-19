package X;

import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.utils.LuckyCatALogHelper;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0gC2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1160390gC2 {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static int LIZJ = 1;
    public static int LIZLLL;

    public static void LIZ() {
        LuckyCatALogHelper luckyCatALogHelper = LuckyCatALogHelper.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEvent: ");
        sb.append("closeAdAfterAwarded");
        String strRelease = StringBuilderCache.release(sb);
        luckyCatALogHelper.getClass();
        LuckyCatALogHelper.LIZ(4, "ExcitingAdEventManager", strRelease);
        EventCenter.enqueueEvent(new Event("closeAdAfterAwarded", System.currentTimeMillis(), null));
    }
}
