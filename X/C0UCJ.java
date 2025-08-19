package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UCJ, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UCJ {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final InterfaceC1373650lk0 LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final UIEvent<Boolean> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UCJ)) {
            return false;
        }
        C0UCJ c0ucj = (C0UCJ) obj;
        return this.LIZ == c0ucj.LIZ && this.LIZIZ == c0ucj.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0ucj.LIZJ) && this.LIZLLL == c0ucj.LIZLLL && this.LJ == c0ucj.LJ && Intrinsics.areEqual(this.LJFF, c0ucj.LJFF);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        InterfaceC1373650lk0 interfaceC1373650lk0 = this.LIZJ;
        return ((((((i + (interfaceC1373650lk0 == null ? 0 : interfaceC1373650lk0.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplateEntranceState(entranceShow=");
        sb.append(this.LIZ);
        sb.append(", clickable=");
        sb.append(this.LIZIZ);
        sb.append(", showCurrentTemplate=");
        sb.append(this.LIZJ);
        sb.append(", aboveThumbs=");
        sb.append(this.LIZLLL);
        sb.append(", aboveThumbsAnim=");
        sb.append(this.LJ);
        sb.append(", showMusicBeatLoading=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UCJ(boolean z, boolean z2, InterfaceC1373650lk0 interfaceC1373650lk0, boolean z3, boolean z4, UIEvent<Boolean> showMusicBeatLoading) {
        Intrinsics.checkNotNullParameter(showMusicBeatLoading, "showMusicBeatLoading");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = interfaceC1373650lk0;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = showMusicBeatLoading;
    }

    public static C0UCJ LIZ(C0UCJ c0ucj, boolean z, boolean z2, InterfaceC1373650lk0 interfaceC1373650lk0, boolean z3, boolean z4, UIEvent uIEvent, int i) {
        UIEvent showMusicBeatLoading = uIEvent;
        boolean z5 = z4;
        boolean z6 = z3;
        InterfaceC1373650lk0 interfaceC1373650lk02 = interfaceC1373650lk0;
        boolean z7 = z2;
        boolean z8 = z;
        if ((i & 1) != 0) {
            z8 = c0ucj.LIZ;
        }
        if ((i & 2) != 0) {
            z7 = c0ucj.LIZIZ;
        }
        if ((i & 4) != 0) {
            interfaceC1373650lk02 = c0ucj.LIZJ;
        }
        if ((i & 8) != 0) {
            z6 = c0ucj.LIZLLL;
        }
        if ((i & 16) != 0) {
            z5 = c0ucj.LJ;
        }
        if ((i & 32) != 0) {
            showMusicBeatLoading = c0ucj.LJFF;
        }
        c0ucj.getClass();
        Intrinsics.checkNotNullParameter(showMusicBeatLoading, "showMusicBeatLoading");
        return new C0UCJ(z8, z7, interfaceC1373650lk02, z6, z5, showMusicBeatLoading);
    }
}
