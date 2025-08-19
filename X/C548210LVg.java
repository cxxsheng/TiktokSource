package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LVg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548210LVg {
    public final Map<C548310LVq, C548190LVe> LIZ = new LinkedHashMap();

    public final C548190LVe LIZ(C548310LVq key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            return (C548190LVe) ((LinkedHashMap) this.LIZ).get(key);
        }
        throw new RuntimeException("Main Thread Only");
    }
}
