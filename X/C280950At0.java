package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livelite.LivePluginState;
import com.bytedance.android.livelite.utils.ALogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0At0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280950At0 {
    public static C280960At1 LIZIZ;
    public static C08V1 LIZJ;
    public static final C280950At0 LIZ = new C280950At0();
    public static final MutableLiveData<LivePluginState> LIZLLL = new MutableLiveData<>();

    public static InterfaceC280600AsR LIZ() {
        C280960At1 c280960At1 = LIZIZ;
        if (c280960At1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inner");
            c280960At1 = null;
        }
        return (InterfaceC280600AsR) c280960At1.LIZIZ.getValue();
    }

    public final void LIZIZ(C0BEE depend) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        if (LIZIZ != null) {
            return;
        }
        synchronized (this) {
            if (LIZIZ != null) {
                return;
            }
            LIZIZ = new C280960At1(depend);
            ALogger.LIZJ("LiveLiteSDK", "init");
        }
    }
}
