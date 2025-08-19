package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SIh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723200SIh {
    public final C723250SIm LIZ;
    public final UIEvent<String[]> LIZIZ;
    public final UIEvent<String[]> LIZJ;
    public final UIEvent<Unit> LIZLLL;
    public final UIEvent<Pair<String, Integer>> LJ;
    public final UIEvent<Pair<String, String>> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C723200SIh)) {
            return false;
        }
        C723200SIh c723200SIh = (C723200SIh) obj;
        return Intrinsics.areEqual(this.LIZ, c723200SIh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c723200SIh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c723200SIh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c723200SIh.LIZLLL) && Intrinsics.areEqual(this.LJ, c723200SIh.LJ) && Intrinsics.areEqual(this.LJFF, c723200SIh.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        UIEvent<String[]> uIEvent = this.LIZIZ;
        int iHashCode2 = (iHashCode + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31;
        UIEvent<String[]> uIEvent2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (uIEvent2 == null ? 0 : uIEvent2.hashCode())) * 31;
        UIEvent<Unit> uIEvent3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (uIEvent3 == null ? 0 : uIEvent3.hashCode())) * 31;
        UIEvent<Pair<String, Integer>> uIEvent4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (uIEvent4 == null ? 0 : uIEvent4.hashCode())) * 31;
        UIEvent<Pair<String, String>> uIEvent5 = this.LJFF;
        return iHashCode5 + (uIEvent5 != null ? uIEvent5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomBarState(functionBarConfig=");
        sb.append(this.LIZ);
        sb.append(", enableFunctionEvent=");
        sb.append(this.LIZIZ);
        sb.append(", disableFunctionEvent=");
        sb.append(this.LIZJ);
        sb.append(", expandAudioFuncItem=");
        sb.append(this.LIZLLL);
        sb.append(", replaceFuncItemIcon=");
        sb.append(this.LJ);
        sb.append(", replaceFuncItemContentDesc=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C723200SIh(C723250SIm functionBarConfig, UIEvent<String[]> uIEvent, UIEvent<String[]> uIEvent2, UIEvent<Unit> uIEvent3, UIEvent<Pair<String, Integer>> uIEvent4, UIEvent<Pair<String, String>> uIEvent5) {
        Intrinsics.checkNotNullParameter(functionBarConfig, "functionBarConfig");
        this.LIZ = functionBarConfig;
        this.LIZIZ = uIEvent;
        this.LIZJ = uIEvent2;
        this.LIZLLL = uIEvent3;
        this.LJ = uIEvent4;
        this.LJFF = uIEvent5;
    }

    public static C723200SIh LIZ(C723200SIh c723200SIh, UIEvent uIEvent, UIEvent uIEvent2, UIEvent uIEvent3, UIEvent uIEvent4, UIEvent uIEvent5, int i) {
        C723250SIm functionBarConfig;
        UIEvent uIEvent6 = uIEvent5;
        UIEvent uIEvent7 = uIEvent4;
        UIEvent uIEvent8 = uIEvent3;
        UIEvent uIEvent9 = uIEvent2;
        UIEvent uIEvent10 = uIEvent;
        if ((i & 1) != 0) {
            functionBarConfig = c723200SIh.LIZ;
        } else {
            functionBarConfig = null;
        }
        if ((i & 2) != 0) {
            uIEvent10 = c723200SIh.LIZIZ;
        }
        if ((i & 4) != 0) {
            uIEvent9 = c723200SIh.LIZJ;
        }
        if ((i & 8) != 0) {
            uIEvent8 = c723200SIh.LIZLLL;
        }
        if ((i & 16) != 0) {
            uIEvent7 = c723200SIh.LJ;
        }
        if ((i & 32) != 0) {
            uIEvent6 = c723200SIh.LJFF;
        }
        c723200SIh.getClass();
        Intrinsics.checkNotNullParameter(functionBarConfig, "functionBarConfig");
        return new C723200SIh(functionBarConfig, uIEvent10, uIEvent9, uIEvent8, uIEvent7, uIEvent6);
    }
}
