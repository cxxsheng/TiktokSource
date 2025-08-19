package X;

import android.os.Bundle;
import android.os.IBinder;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.service.ILiveService;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Alc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C276370Alc {
    public static final boolean LIZ;

    static {
        boolean zBooleanValue;
        Boolean bool;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (bool = (Boolean) liveService.getLiveSettingValue("live_bundle_opt_switch", Boolean.TRUE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        LIZ = zBooleanValue;
    }

    @JvmStatic
    public static final Bundle LIZ(Bundle bundle) {
        BinderC280170Ark binderC280170Ark;
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get("live.intent.extra.ENTER_LIVE_EXTRA");
        if (obj != null && (obj instanceof Bundle)) {
            return (Bundle) obj;
        }
        if (!LIZ) {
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

    @JvmStatic
    public static final Serializable LIZIZ(Bundle bundle) {
        BinderC280170Ark binderC280170Ark;
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get("live.intent.extra.PULL_ORIGIN_STREAM_URL");
        if (obj != null && (obj instanceof Serializable)) {
            return (Serializable) obj;
        }
        if (!LIZ) {
            return null;
        }
        IBinder iBinderLIZ = C445490HSe.LIZ(bundle, "live.intent.extra.PULL_ORIGIN_STREAM_URL");
        if (!(iBinderLIZ instanceof BinderC280170Ark) || (binderC280170Ark = (BinderC280170Ark) iBinderLIZ) == null) {
            return null;
        }
        Object obj2 = binderC280170Ark.a;
        if (!(obj2 instanceof Serializable)) {
            return null;
        }
        return (Serializable) obj2;
    }

    @JvmStatic
    public static final void LIZLLL(Bundle bundle, StreamUrl value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (LIZ) {
            C445490HSe.LIZIZ(bundle, "live.intent.extra.PULL_ORIGIN_STREAM_URL", new BinderC280170Ark(value));
        } else {
            bundle.putSerializable("live.intent.extra.PULL_ORIGIN_STREAM_URL", value);
        }
    }

    @JvmStatic
    public static final void LJ(Bundle bundle, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (LIZ) {
            C445490HSe.LIZIZ(bundle, "live.intent.extra.PULL_STREAM_DATA", new BinderC280170Ark(value));
        } else {
            bundle.putString("live.intent.extra.PULL_STREAM_DATA", value);
        }
    }

    @JvmStatic
    public static final String LIZJ(Bundle bundle, String key) {
        BinderC280170Ark binderC280170Ark;
        Intrinsics.checkNotNullParameter(key, "key");
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(key);
        if (obj != null && (obj instanceof String)) {
            return (String) obj;
        }
        if (!LIZ) {
            return null;
        }
        IBinder iBinderLIZ = C445490HSe.LIZ(bundle, key);
        if (!(iBinderLIZ instanceof BinderC280170Ark) || (binderC280170Ark = (BinderC280170Ark) iBinderLIZ) == null) {
            return null;
        }
        Object obj2 = binderC280170Ark.a;
        if (!(obj2 instanceof String)) {
            return null;
        }
        return (String) obj2;
    }
}
