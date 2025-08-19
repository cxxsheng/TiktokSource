package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.edit.pintop.MFPinTopComponent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BYW, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BYW {
    public final InterfaceC2210911BYg LIZ;
    public final InterfaceC2210901BYf LIZIZ;
    public final InterfaceC1223740hqD LIZJ;
    public final InterfaceC2210981BYn LIZLLL;
    public final Map<String, Object> LJ;
    public final InterfaceC983050ba0 LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BYW)) {
            return false;
        }
        C1BYW c1byw = (C1BYW) obj;
        return Intrinsics.areEqual(this.LIZ, c1byw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1byw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1byw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1byw.LIZLLL) && Intrinsics.areEqual(this.LJ, c1byw.LJ) && Intrinsics.areEqual(this.LJFF, c1byw.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        InterfaceC2210901BYf interfaceC2210901BYf = this.LIZIZ;
        int iHashCode2 = (iHashCode + (interfaceC2210901BYf == null ? 0 : interfaceC2210901BYf.hashCode())) * 31;
        InterfaceC1223740hqD interfaceC1223740hqD = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (interfaceC1223740hqD == null ? 0 : interfaceC1223740hqD.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        Map<String, Object> map = this.LJ;
        return ((iHashCode3 + (map != null ? map.hashCode() : 0)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PinTopPopViewInfo(owner=");
        sb.append(this.LIZ);
        sb.append(", wrappedPinTopListener=");
        sb.append(this.LIZIZ);
        sb.append(", pinTopUIListener=");
        sb.append(this.LIZJ);
        sb.append(", pinTopTaskListener=");
        sb.append(this.LIZLLL);
        sb.append(", mobExtra=");
        sb.append(this.LJ);
        sb.append(", pinTopTask=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1BYW(MFPinTopComponent owner, InterfaceC2210901BYf interfaceC2210901BYf, InterfaceC1223740hqD interfaceC1223740hqD, C2210921BYh pinTopTaskListener, Map map, InterfaceC983050ba0 pinTopTask) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(pinTopTaskListener, "pinTopTaskListener");
        Intrinsics.checkNotNullParameter(pinTopTask, "pinTopTask");
        this.LIZ = owner;
        this.LIZIZ = interfaceC2210901BYf;
        this.LIZJ = interfaceC1223740hqD;
        this.LIZLLL = pinTopTaskListener;
        this.LJ = map;
        this.LJFF = pinTopTask;
    }
}
