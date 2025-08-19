package X;

import com.ss.ugc.live.sdk.message.interfaces.UrlSwitcher;
import com.ss.ugc.live.sdk.msg.config.NetworkConfigV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DIZ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DIZ {
    public static final UrlSwitcher LIZ(C1DI3 getUrlSwitcher) {
        Intrinsics.checkNotNullParameter(getUrlSwitcher, "$this$getUrlSwitcher");
        if (!(getUrlSwitcher instanceof NetworkConfigV2)) {
            getUrlSwitcher = null;
        }
        NetworkConfigV2 networkConfigV2 = (NetworkConfigV2) getUrlSwitcher;
        if (networkConfigV2 == null) {
            return null;
        }
        return networkConfigV2.LJIIL();
    }
}
