package X;

import com.bytedance.dux.picker.WheelView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* renamed from: X.0kXK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327350kXK {
    public static final /* synthetic */ int LIZ = 0;

    public static C1327380kXN LIZJ() {
        return new C1327380kXN(Calendar.getInstance().get(1), Calendar.getInstance().get(2) + 1, Calendar.getInstance().get(5));
    }

    public static boolean LIZLLL(int i) {
        if ((i % 4 != 0 || i % 100 == 0) && i % 400 != 0) {
            return false;
        }
        return true;
    }

    public static List LIZ(int i, int i2, String str) {
        ArrayList arrayList = new ArrayList();
        if (i <= i2) {
            while (true) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append(str);
                arrayList.add(StringBuilderCache.release(sb));
                if (i == i2) {
                    break;
                }
                i++;
            }
        }
        return arrayList;
    }

    public static boolean LJ(int i, int i2, int i3) {
        C1327380kXN c1327380kXNLIZJ = LIZJ();
        int i4 = c1327380kXNLIZJ.LIZ;
        int i5 = c1327380kXNLIZJ.LIZIZ;
        int i6 = c1327380kXNLIZJ.LIZJ;
        if (i <= i4) {
            if (i == i4) {
                if (i2 <= i5) {
                    if (i2 == i5 && i3 > i6) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZIZ(int r3, boolean r4, boolean r5) {
        /*
            r2 = 1
            if (r3 == r2) goto L31
            r0 = 2
            if (r3 == r0) goto L29
            r0 = 3
            if (r3 == r0) goto L31
            r0 = 5
            if (r3 == r0) goto L31
            r0 = 10
            if (r3 == r0) goto L31
            r0 = 12
            if (r3 == r0) goto L31
            r0 = 7
            if (r3 == r0) goto L31
            r0 = 8
            if (r3 == r0) goto L31
            r1 = 30
        L1d:
            if (r4 == 0) goto L26
            java.lang.String r0 = "日"
        L21:
            java.util.List r0 = LIZ(r2, r1, r0)
            return r0
        L26:
            java.lang.String r0 = ""
            goto L21
        L29:
            if (r5 == 0) goto L2e
            r1 = 29
            goto L1d
        L2e:
            r1 = 28
            goto L1d
        L31:
            r1 = 31
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1327350kXK.LIZIZ(int, boolean, boolean):java.util.List");
    }

    public static void LJFF(List list, int i, int i2, int i3, int i4, boolean z) {
        if (list.size() != 3) {
            return;
        }
        C1327380kXN c1327380kXNLIZJ = LIZJ();
        int i5 = c1327380kXNLIZJ.LIZ;
        int i6 = c1327380kXNLIZJ.LIZIZ;
        int i7 = c1327380kXNLIZJ.LIZJ;
        if (i > i5) {
            ((WheelView) list.get(0)).setCurrentIndex(i5 - i4, true);
        }
        if (i2 > i6) {
            ((WheelView) list.get(1)).setCurrentIndex(i6 - 1, true);
            ((WheelView) list.get(2)).setEntries(LIZIZ(i6, z, LIZLLL(i5)));
        }
        if (i3 > i7) {
            ((WheelView) list.get(2)).setCurrentIndex(i7 - 1, true);
        }
    }
}
