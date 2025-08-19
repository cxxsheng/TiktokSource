package X;

import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleSelfData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16m4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20914516m4 {
    public final IBattleSelfData LIZ;
    public final int LIZIZ;
    public final IBattleConfigSetting LIZJ;

    public C20914516m4() {
        this(null, 0, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20914516m4)) {
            return false;
        }
        C20914516m4 c20914516m4 = (C20914516m4) obj;
        return Intrinsics.areEqual(this.LIZ, c20914516m4.LIZ) && this.LIZIZ == c20914516m4.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20914516m4.LIZJ);
    }

    public final int hashCode() {
        IBattleSelfData iBattleSelfData = this.LIZ;
        int iHashCode = (((iBattleSelfData == null ? 0 : iBattleSelfData.hashCode()) * 31) + this.LIZIZ) * 31;
        IBattleConfigSetting iBattleConfigSetting = this.LIZJ;
        return iHashCode + (iBattleConfigSetting != null ? iBattleConfigSetting.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomizePkData(selfData=");
        sb.append(this.LIZ);
        sb.append(", selfOptId=");
        sb.append(this.LIZIZ);
        sb.append(", configSetting=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20914516m4(IBattleSelfData iBattleSelfData, int i, int i2) {
        iBattleSelfData = (i2 & 1) != 0 ? null : iBattleSelfData;
        i = (i2 & 2) != 0 ? 0 : i;
        this.LIZ = iBattleSelfData;
        this.LIZIZ = i;
        this.LIZJ = null;
    }
}
