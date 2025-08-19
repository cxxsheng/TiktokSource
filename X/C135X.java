package X;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.135X, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C135X implements InterfaceC19936012sd {
    public static final C135X a = new C135X();
    public static int b;
    public static int c;
    public static boolean d;

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "app_background") && !AppMonitor.INSTANCE.isAppBackground()) {
            b = 0;
            c = 0;
        }
    }
}
