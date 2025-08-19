package X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: X.1Huj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2377101Huj {
    public final InterfaceC2377141Hun LIZ;

    public C2377101Huj(C2377211Huu c2377211Huu) {
        this.LIZ = c2377211Huu;
    }

    public final InterfaceC2377061Huf LIZIZ(String str) {
        return this.LIZ.LIZ(this, str);
    }

    public static C2377021Hub LIZLLL(Pattern pattern) {
        return new C2377021Hub(pattern, false, false, null, null);
    }

    public static C2377021Hub LJII(Pattern pattern) {
        return new C2377021Hub(pattern, true, false, null, null);
    }

    public static C2377021Hub LJ(Pattern pattern, boolean z) {
        return new C2377021Hub(pattern, z, true, null, null);
    }

    public static C2377031Huc LIZ(String str, InterfaceC2377071Hug... interfaceC2377071HugArr) {
        int length = interfaceC2377071HugArr.length;
        ArrayList arrayList = new ArrayList(length);
        if (length > 0) {
            Collections.addAll(arrayList, interfaceC2377071HugArr);
        }
        return new C2377031Huc(str, arrayList);
    }

    public static C2377001HuZ LJIIIIZZ(String str, InterfaceC2377051Hue... interfaceC2377051HueArr) {
        int length = interfaceC2377051HueArr.length;
        ArrayList arrayList = new ArrayList(length);
        if (length > 0) {
            Collections.addAll(arrayList, interfaceC2377051HueArr);
        }
        return new C2377001HuZ(str, arrayList);
    }

    public static List LJIIIZ(InterfaceC2377061Huf interfaceC2377061Huf, String str) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new C967320bAd(str));
        LIZJ(str, arrayList, interfaceC2377061Huf, 0, 0, false, null);
        return arrayList;
    }

    public static C2377021Hub LJFF(Pattern pattern, boolean z, boolean z2, String str) {
        return new C2377021Hub(pattern, z, z2, str, null);
    }

    public static C2377021Hub LJI(Pattern pattern, boolean z, boolean z2, String str, InterfaceC2377061Huf interfaceC2377061Huf) {
        return new C2377021Hub(pattern, z, z2, str, interfaceC2377061Huf);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0139 A[LOOP:4: B:60:0x0137->B:61:0x0139, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r33, java.util.List r34, X.InterfaceC2377061Huf r35, int r36, int r37, boolean r38, X.InterfaceC2377071Hug r39) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2377101Huj.LIZJ(java.lang.String, java.util.List, X.1Huf, int, int, boolean, X.1Hug):void");
    }
}
