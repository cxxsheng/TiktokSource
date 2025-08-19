package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.collections.MapsKt__MapsKt;

@ABKey("search_lynx_async_load_blacklist")
/* renamed from: X.033E, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C033E {
    public static final C033D LIZ;

    static {
        C033D c033d = new C033D(MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap());
        C033D c033d2 = (C033D) ABManager.getInstance().getValueSafely(true, "search_lynx_async_load_blacklist", 31744, C033D.class, c033d);
        if (c033d2 != null) {
            c033d = c033d2;
        }
        LIZ = c033d;
    }
}
