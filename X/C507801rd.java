package X;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.shopping.buynow.starter.BuyNowStarterHolder;
import com.bytedance.android.shopping.buynow.starter.BuyNowStarterWeakReferenceHolder;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.01rd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C507801rd {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC352450Dl2 LIZ(String str) {
        if (ECSettingKeys.getBUY_NOW_STARTER_HOLDER_MEMORY_LEAK()) {
            Reference reference = (Reference) BuyNowStarterWeakReferenceHolder.INSTANCE.get((Object) str);
            if (reference != null) {
                return (InterfaceC352450Dl2) reference.get();
            }
            return null;
        }
        return (InterfaceC352450Dl2) BuyNowStarterHolder.INSTANCE.get((Object) str);
    }

    public static InterfaceC352450Dl2 LIZJ(String str) {
        if (ECSettingKeys.getBUY_NOW_STARTER_HOLDER_MEMORY_LEAK()) {
            Reference reference = (Reference) TypeIntrinsics.asMutableMap(BuyNowStarterWeakReferenceHolder.INSTANCE).remove(str);
            if (reference != null) {
                return (InterfaceC352450Dl2) reference.get();
            }
            return null;
        }
        return (InterfaceC352450Dl2) TypeIntrinsics.asMutableMap(BuyNowStarterHolder.INSTANCE).remove(str);
    }

    public static void LIZIZ(String sessionId, InterfaceC352450Dl2 starter) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(starter, "starter");
        if (ECSettingKeys.getBUY_NOW_STARTER_HOLDER_MEMORY_LEAK()) {
            BuyNowStarterWeakReferenceHolder.INSTANCE.put(sessionId, new WeakReference(starter));
        } else {
            BuyNowStarterHolder.INSTANCE.put(sessionId, starter);
        }
    }
}
