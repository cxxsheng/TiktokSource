package X;

import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridgeKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16p6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20933316p6 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final IMultiChannelInfoBridge LIZLLL;

    public C20933316p6() {
        this(null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20933316p6)) {
            return false;
        }
        C20933316p6 c20933316p6 = (C20933316p6) obj;
        return this.LIZ == c20933316p6.LIZ && this.LIZIZ == c20933316p6.LIZIZ && this.LIZJ == c20933316p6.LIZJ && Intrinsics.areEqual(this.LIZLLL, c20933316p6.LIZLLL);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        IMultiChannelInfoBridge iMultiChannelInfoBridge = this.LIZLLL;
        return i + (iMultiChannelInfoBridge == null ? 0 : iMultiChannelInfoBridge.hashCode());
    }

    public final String toString() {
        String simpleString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StartEngineParams{needPushStream=");
        sb.append(this.LIZ);
        sb.append(", enableAllRemoteRender=");
        sb.append(this.LIZIZ);
        sb.append(", startForwardStream=");
        sb.append(this.LIZJ);
        sb.append(", ");
        IMultiChannelInfoBridge iMultiChannelInfoBridge = this.LIZLLL;
        if (iMultiChannelInfoBridge != null) {
            simpleString = IMultiChannelInfoBridgeKt.toSimpleString(iMultiChannelInfoBridge);
        } else {
            simpleString = null;
        }
        sb.append(simpleString);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C20933316p6(IMultiChannelInfo iMultiChannelInfo, int i) {
        boolean z;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this(z, z2, (i & 4) != 0, (i & 8) != 0 ? null : iMultiChannelInfo);
    }

    public C20933316p6(boolean z, boolean z2, boolean z3, IMultiChannelInfoBridge iMultiChannelInfoBridge) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = iMultiChannelInfoBridge;
    }
}
