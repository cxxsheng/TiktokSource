package X;

import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16mV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20917216mV {
    public final IBattleConfigSetting LIZ;
    public final IClientAttachedInfo LIZIZ;

    public C20917216mV() {
        this(null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20917216mV)) {
            return false;
        }
        C20917216mV c20917216mV = (C20917216mV) obj;
        return Intrinsics.areEqual(this.LIZ, c20917216mV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20917216mV.LIZIZ);
    }

    public final int hashCode() {
        IBattleConfigSetting iBattleConfigSetting = this.LIZ;
        int iHashCode = (iBattleConfigSetting == null ? 0 : iBattleConfigSetting.hashCode()) * 31;
        IClientAttachedInfo iClientAttachedInfo = this.LIZIZ;
        return iHashCode + (iClientAttachedInfo != null ? iClientAttachedInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomizePlay(selfData=");
        sb.append(this.LIZ);
        sb.append(", clientAttachedInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20917216mV(IBattleConfigSetting iBattleConfigSetting, int i) {
        this.LIZ = (i & 1) != 0 ? null : iBattleConfigSetting;
        this.LIZIZ = null;
    }
}
