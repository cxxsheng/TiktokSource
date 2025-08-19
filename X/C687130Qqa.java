package X;

import android.view.View;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qqa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C687130Qqa {
    public final UIEvent<Pair<CameraShootMode, Integer>> LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final UIEvent<Triple<String, Boolean, View>> LJ;
    public final UIEvent<Triple<String, Boolean, View>> LJFF;
    public final UIEvent<Triple<Boolean, String, String>> LJI;
    public final UIEvent<Pair<InterfaceC687120QqZ, Boolean>> LJII;
    public final UIEvent<Unit> LJIIIIZZ;
    public final UIEvent<Triple<String, Boolean, View>> LJIIIZ;

    public C687130Qqa() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C687130Qqa)) {
            return false;
        }
        C687130Qqa c687130Qqa = (C687130Qqa) obj;
        return Intrinsics.areEqual(this.LIZ, c687130Qqa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c687130Qqa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c687130Qqa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c687130Qqa.LIZLLL) && Intrinsics.areEqual(this.LJ, c687130Qqa.LJ) && Intrinsics.areEqual(this.LJFF, c687130Qqa.LJFF) && Intrinsics.areEqual(this.LJI, c687130Qqa.LJI) && Intrinsics.areEqual(this.LJII, c687130Qqa.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c687130Qqa.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c687130Qqa.LJIIIZ);
    }

    public final int hashCode() {
        UIEvent<Pair<CameraShootMode, Integer>> uIEvent = this.LIZ;
        int iHashCode = (uIEvent == null ? 0 : uIEvent.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        UIEvent<Triple<String, Boolean, View>> uIEvent2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (uIEvent2 == null ? 0 : uIEvent2.hashCode())) * 31;
        UIEvent<Triple<String, Boolean, View>> uIEvent3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (uIEvent3 == null ? 0 : uIEvent3.hashCode())) * 31;
        UIEvent<Triple<Boolean, String, String>> uIEvent4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (uIEvent4 == null ? 0 : uIEvent4.hashCode())) * 31;
        UIEvent<Pair<InterfaceC687120QqZ, Boolean>> uIEvent5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (uIEvent5 == null ? 0 : uIEvent5.hashCode())) * 31;
        UIEvent<Unit> uIEvent6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (uIEvent6 == null ? 0 : uIEvent6.hashCode())) * 31;
        UIEvent<Triple<String, Boolean, View>> uIEvent7 = this.LJIIIZ;
        return iHashCode9 + (uIEvent7 != null ? uIEvent7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewBottomTabStates(landingShootMode=");
        sb.append(this.LIZ);
        sb.append(", bottomTabEndMargin=");
        sb.append(this.LIZIZ);
        sb.append(", bottomTabStartMargin=");
        sb.append(this.LIZJ);
        sb.append(", bottomTabBgColor=");
        sb.append(this.LIZLLL);
        sb.append(", bottomTabTopLeftViewEvent=");
        sb.append(this.LJ);
        sb.append(", bottomTabTopRightViewEvent=");
        sb.append(this.LJFF);
        sb.append(", bottomTabTag=");
        sb.append(this.LJI);
        sb.append(", asyncRegisterShootModeUIEvent=");
        sb.append(this.LJII);
        sb.append(", rearrangeTabListEvent=");
        sb.append(this.LJIIIIZZ);
        sb.append(", bottomTabTextTopRightViewEvent=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C687130Qqa(int i) {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public static C687130Qqa LIZ(C687130Qqa c687130Qqa, UIEvent uIEvent, UIEvent uIEvent2, UIEvent uIEvent3, UIEvent uIEvent4, UIEvent uIEvent5, int i) {
        Integer num;
        Integer num2;
        Integer num3;
        UIEvent<Triple<String, Boolean, View>> uIEvent6;
        UIEvent uIEvent7 = uIEvent5;
        UIEvent uIEvent8 = uIEvent3;
        UIEvent uIEvent9 = uIEvent2;
        UIEvent uIEvent10 = uIEvent4;
        UIEvent uIEvent11 = uIEvent;
        if ((i & 1) != 0) {
            uIEvent11 = c687130Qqa.LIZ;
        }
        UIEvent<Pair<InterfaceC687120QqZ, Boolean>> uIEvent12 = null;
        if ((i & 2) != 0) {
            num = c687130Qqa.LIZIZ;
        } else {
            num = null;
        }
        if ((i & 4) != 0) {
            num2 = c687130Qqa.LIZJ;
        } else {
            num2 = null;
        }
        if ((i & 8) != 0) {
            num3 = c687130Qqa.LIZLLL;
        } else {
            num3 = null;
        }
        if ((i & 16) != 0) {
            uIEvent6 = c687130Qqa.LJ;
        } else {
            uIEvent6 = null;
        }
        if ((i & 32) != 0) {
            uIEvent9 = c687130Qqa.LJFF;
        }
        if ((i & 64) != 0) {
            uIEvent8 = c687130Qqa.LJI;
        }
        if ((i & 128) != 0) {
            uIEvent12 = c687130Qqa.LJII;
        }
        if ((i & 256) != 0) {
            uIEvent10 = c687130Qqa.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            uIEvent7 = c687130Qqa.LJIIIZ;
        }
        c687130Qqa.getClass();
        return new C687130Qqa(uIEvent11, num, num2, num3, uIEvent6, uIEvent9, uIEvent8, uIEvent12, uIEvent10, uIEvent7);
    }

    public C687130Qqa(UIEvent<Pair<CameraShootMode, Integer>> uIEvent, Integer num, Integer num2, Integer num3, UIEvent<Triple<String, Boolean, View>> uIEvent2, UIEvent<Triple<String, Boolean, View>> uIEvent3, UIEvent<Triple<Boolean, String, String>> uIEvent4, UIEvent<Pair<InterfaceC687120QqZ, Boolean>> uIEvent5, UIEvent<Unit> uIEvent6, UIEvent<Triple<String, Boolean, View>> uIEvent7) {
        this.LIZ = uIEvent;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = uIEvent2;
        this.LJFF = uIEvent3;
        this.LJI = uIEvent4;
        this.LJII = uIEvent5;
        this.LJIIIIZZ = uIEvent6;
        this.LJIIIZ = uIEvent7;
    }
}
