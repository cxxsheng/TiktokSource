package X;

import android.os.Bundle;
import android.os.IBinder;
import com.bytedance.android.livelite.utils.LiveBundleOptUtils;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ArV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280020ArV {
    public static final Bundle LIZ(Bundle bundle) {
        BinderC280170Ark binderC280170Ark;
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Lazy lazy = LiveBundleOptUtils.LIZ;
        Object obj = bundle.get("live.intent.extra.ENTER_LIVE_EXTRA");
        if (obj != null && (obj instanceof Bundle)) {
            return (Bundle) obj;
        }
        if (!((Boolean) LiveBundleOptUtils.LIZ.getValue()).booleanValue()) {
            return null;
        }
        IBinder iBinderLIZ = C445490HSe.LIZ(bundle, "live.intent.extra.ENTER_LIVE_EXTRA");
        if (!(iBinderLIZ instanceof BinderC280170Ark) || (binderC280170Ark = (BinderC280170Ark) iBinderLIZ) == null) {
            return null;
        }
        Object obj2 = binderC280170Ark.a;
        if (!(obj2 instanceof Bundle)) {
            return null;
        }
        return (Bundle) obj2;
    }
}
