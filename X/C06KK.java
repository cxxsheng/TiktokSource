package X;

import com.ss.android.ugc.aweme.base.common.ServiceCache;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06KK, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06KK {
    public static boolean LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Lazy lazy = ServiceCache.LIZ;
        return ((Boolean) ((InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class)).getLiveSettingValue(key, false)).booleanValue();
    }
}
