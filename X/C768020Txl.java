package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Txl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768020Txl {
    public final int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final C767620Tx7 LJI;
    public final List<C767620Tx7> LJII;
    public final String LJIIIIZZ;
    public final List<InfiniClipOriginalData> LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C768020Txl)) {
            return false;
        }
        C768020Txl c768020Txl = (C768020Txl) obj;
        return this.LIZ == c768020Txl.LIZ && this.LIZIZ == c768020Txl.LIZIZ && this.LIZJ == c768020Txl.LIZJ && this.LIZLLL == c768020Txl.LIZLLL && this.LJ == c768020Txl.LJ && this.LJFF == c768020Txl.LJFF && Intrinsics.areEqual(this.LJI, c768020Txl.LJI) && Intrinsics.areEqual(this.LJII, c768020Txl.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c768020Txl.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c768020Txl.LJIIIZ);
    }

    public final int hashCode() {
        int i = ((((((((((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        C767620Tx7 c767620Tx7 = this.LJI;
        return ((((((i + (c767620Tx7 == null ? 0 : c767620Tx7.hashCode())) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CropEditPanelState(playControlState=");
        sb.append(this.LIZ);
        sb.append(", playControlAbilityState=");
        sb.append(this.LIZIZ);
        sb.append(", switchToLastState=");
        sb.append(this.LIZJ);
        sb.append(", switchToNextState=");
        sb.append(this.LIZLLL);
        sb.append(", switchBtnsVisibility=");
        sb.append(this.LJ);
        sb.append(", resetBtnState=");
        sb.append(this.LJFF);
        sb.append(", selectedRatio=");
        sb.append(this.LJI);
        sb.append(", ratioList=");
        sb.append(this.LJII);
        sb.append(", selectedClipId=");
        sb.append(this.LJIIIIZZ);
        sb.append(", resourceList=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C768020Txl(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, C767620Tx7 c767620Tx7, List<C767620Tx7> ratioList, String selectedClipId, List<InfiniClipOriginalData> resourceList) {
        Intrinsics.checkNotNullParameter(ratioList, "ratioList");
        Intrinsics.checkNotNullParameter(selectedClipId, "selectedClipId");
        Intrinsics.checkNotNullParameter(resourceList, "resourceList");
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = z5;
        this.LJI = c767620Tx7;
        this.LJII = ratioList;
        this.LJIIIIZZ = selectedClipId;
        this.LJIIIZ = resourceList;
    }

    public static C768020Txl LIZ(C768020Txl c768020Txl, int i, boolean z, boolean z2, boolean z3, boolean z4, C767620Tx7 c767620Tx7, String str, List list, int i2) {
        boolean z5;
        List<C767620Tx7> ratioList;
        List resourceList = list;
        String selectedClipId = str;
        C767620Tx7 c767620Tx72 = c767620Tx7;
        boolean z6 = z3;
        boolean z7 = z2;
        boolean z8 = z;
        boolean z9 = z4;
        int i3 = i;
        if ((i2 & 1) != 0) {
            i3 = c768020Txl.LIZ;
        }
        if ((i2 & 2) != 0) {
            z8 = c768020Txl.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            z7 = c768020Txl.LIZJ;
        }
        if ((i2 & 8) != 0) {
            z6 = c768020Txl.LIZLLL;
        }
        if ((i2 & 16) != 0) {
            z5 = c768020Txl.LJ;
        } else {
            z5 = false;
        }
        if ((i2 & 32) != 0) {
            z9 = c768020Txl.LJFF;
        }
        if ((i2 & 64) != 0) {
            c767620Tx72 = c768020Txl.LJI;
        }
        if ((i2 & 128) != 0) {
            ratioList = c768020Txl.LJII;
        } else {
            ratioList = null;
        }
        if ((i2 & 256) != 0) {
            selectedClipId = c768020Txl.LJIIIIZZ;
        }
        if ((i2 & 512) != 0) {
            resourceList = c768020Txl.LJIIIZ;
        }
        c768020Txl.getClass();
        Intrinsics.checkNotNullParameter(ratioList, "ratioList");
        Intrinsics.checkNotNullParameter(selectedClipId, "selectedClipId");
        Intrinsics.checkNotNullParameter(resourceList, "resourceList");
        return new C768020Txl(i3, z8, z7, z6, z5, z9, c767620Tx72, ratioList, selectedClipId, resourceList);
    }
}
