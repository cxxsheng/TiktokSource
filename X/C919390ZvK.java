package X;

import com.bytedance.android.livehostapi.foundation.depend.ITTNetNQEConfigHelper;
import com.bytedance.android.livehostapi.foundation.depend.TTNetNetworkQuality;
import com.bytedance.ttnet.TTNetInit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZvK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919390ZvK implements ITTNetNQEConfigHelper {
    public static final C919390ZvK LIZ = new C919390ZvK();

    @Override // com.bytedance.android.livehostapi.foundation.depend.ITTNetNQEConfigHelper
    public final int getAverageSpeedInKBps() {
        return C20049013Px.LIZLLL();
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.ITTNetNQEConfigHelper
    public final int getEffectiveConnectionType() {
        return TTNetInit.getEffectiveConnectionType();
    }

    @Override // com.bytedance.android.livehostapi.foundation.depend.ITTNetNQEConfigHelper
    public final TTNetNetworkQuality getNetworkQuality() {
        C13B7 networkQuality = TTNetInit.getNetworkQuality();
        Intrinsics.checkNotNullExpressionValue(networkQuality, "getNetworkQuality(...)");
        return new TTNetNetworkQuality(networkQuality.LIZIZ, networkQuality.LIZ, networkQuality.LIZJ);
    }
}
