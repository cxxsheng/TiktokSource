package X;

import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IMultiAnchorExtra;
import com.bytedance.android.livesdk.link.model.ISwitchSceneData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16kj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20906216kj {
    public final int LIZ;
    public final boolean LIZIZ;
    public final IBattleConfigSetting LIZJ;
    public final int LIZLLL;
    public final IMultiAnchorExtra LJ;
    public final ISwitchSceneData LJFF;

    public C20906216kj() {
        this(0, false, null, 0, null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20906216kj)) {
            return false;
        }
        C20906216kj c20906216kj = (C20906216kj) obj;
        return this.LIZ == c20906216kj.LIZ && this.LIZIZ == c20906216kj.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20906216kj.LIZJ) && this.LIZLLL == c20906216kj.LIZLLL && Intrinsics.areEqual(this.LJ, c20906216kj.LJ) && Intrinsics.areEqual(this.LJFF, c20906216kj.LJFF);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        IBattleConfigSetting iBattleConfigSetting = this.LIZJ;
        int iHashCode = (((i + (iBattleConfigSetting == null ? 0 : iBattleConfigSetting.hashCode())) * 31) + this.LIZLLL) * 31;
        IMultiAnchorExtra iMultiAnchorExtra = this.LJ;
        int iHashCode2 = (iHashCode + (iMultiAnchorExtra == null ? 0 : iMultiAnchorExtra.hashCode())) * 31;
        ISwitchSceneData iSwitchSceneData = this.LJFF;
        return iHashCode2 + (iSwitchSceneData != null ? iSwitchSceneData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Extra(multiPkMode=");
        sb.append(this.LIZ);
        sb.append(", firstFrameOpt=");
        sb.append(this.LIZIZ);
        sb.append(", battleConfigSetting=");
        sb.append(this.LIZJ);
        sb.append(", inviterFromScene=");
        sb.append(this.LIZLLL);
        sb.append(", multiAnchorExtra=");
        sb.append(this.LJ);
        sb.append(", switchSceneData=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20906216kj(int i, boolean z, IBattleConfigSetting iBattleConfigSetting, int i2, IMultiAnchorExtra iMultiAnchorExtra, ISwitchSceneData iSwitchSceneData, int i3) {
        i = (i3 & 1) != 0 ? 0 : i;
        z = (i3 & 2) != 0 ? false : z;
        iBattleConfigSetting = (i3 & 4) != 0 ? null : iBattleConfigSetting;
        i2 = (i3 & 8) != 0 ? 0 : i2;
        iMultiAnchorExtra = (i3 & 16) != 0 ? null : iMultiAnchorExtra;
        iSwitchSceneData = (i3 & 32) != 0 ? null : iSwitchSceneData;
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = iBattleConfigSetting;
        this.LIZLLL = i2;
        this.LJ = iMultiAnchorExtra;
        this.LJFF = iSwitchSceneData;
    }
}
