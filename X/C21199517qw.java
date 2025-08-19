package X;

import com.bytedance.android.live.recharge.platform.core.config.RechargeConfigKey;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17qw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21199517qw {
    public final HashMap<RechargeConfigKey, Object> LIZ = new HashMap<>();
    public final ConcurrentHashMap<Class<?>, AnonymousClass0783> LIZIZ = new ConcurrentHashMap<>();

    public final void LIZ(RechargeConfigKey key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ.put(key, obj);
    }
}
