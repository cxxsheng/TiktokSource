package X;

import android.app.Activity;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0erX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1109240erX {
    public static final C1109240erX LIZ = new C1109240erX();
    public static final List<C1109260erZ> LIZIZ;
    public static C1025390cgI LIZJ;
    public static WeakReference<Activity> LIZLLL;
    public static WeakReference<DuxPopupNotice> LJ;

    static {
        List<C1109260erZ> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        LIZIZ = listSynchronizedList;
        LIZJ = new C1025390cgI("recommend");
    }

    public static void LIZ() {
        List<C1109260erZ> list = LIZIZ;
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            List<C1109260erZ> list2 = LIZIZ;
            if (LIZIZ(list2.get(i), false)) {
                list2.remove(i);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x038b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(X.C1109260erZ r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 1175
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1109240erX.LIZIZ(X.0erZ, boolean):boolean");
    }
}
