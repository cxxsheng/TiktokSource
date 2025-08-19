package X;

import android.app.Activity;
import android.app.Application;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;

/* renamed from: X.1Bfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public interface InterfaceC2214971Bfo extends Application.ActivityLifecycleCallbacks {
    void LJJIFFI(InterfaceC2214161BeV interfaceC2214161BeV);

    Set<Activity> LJJIJIIJI();

    int LJJLIIIJILLIZJL();

    long LJJLIL();

    ConcurrentHashMap<Long, Long> LJLILLLLZI(long j, long j2);

    @Deprecated(message = "use getTopActivities instead.")
    Activity getTopActivity();

    boolean isAppBackground();
}
