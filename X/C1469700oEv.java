package X;

import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0oEv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469700oEv {
    public static SchemaInfo.Host LIZ(String str) {
        for (SchemaInfo.Host host : SchemaInfo.Host.values()) {
            if (StringsKt__StringsJVMKt.equals(host.getValue(), str, true)) {
                return host;
            }
        }
        return null;
    }
}
