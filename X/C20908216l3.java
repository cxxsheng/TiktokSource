package X;

import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16l3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20908216l3 {
    public static final /* synthetic */ int LIZJ = 0;
    public final IMultiRtcInfoBridge LIZ;
    public final IMultiLiveCoreInfoBridge LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20908216l3)) {
            return false;
        }
        C20908216l3 c20908216l3 = (C20908216l3) obj;
        return Intrinsics.areEqual(this.LIZ, c20908216l3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20908216l3.LIZIZ);
    }

    public final int hashCode() {
        IMultiRtcInfoBridge iMultiRtcInfoBridge = this.LIZ;
        int iHashCode = (iMultiRtcInfoBridge == null ? 0 : iMultiRtcInfoBridge.hashCode()) * 31;
        IMultiLiveCoreInfoBridge iMultiLiveCoreInfoBridge = this.LIZIZ;
        return iHashCode + (iMultiLiveCoreInfoBridge != null ? iMultiLiveCoreInfoBridge.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkmicRtcLiveCoreData(rtcInfo=");
        sb.append(this.LIZ);
        sb.append(", liveCoreInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20908216l3(IMultiRtcInfoBridge iMultiRtcInfoBridge, IMultiLiveCoreInfoBridge iMultiLiveCoreInfoBridge) {
        this.LIZ = iMultiRtcInfoBridge;
        this.LIZIZ = iMultiLiveCoreInfoBridge;
    }
}
