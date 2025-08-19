package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Wr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21595419Wr {
    public static C21596019Wx LIZ;
    public static Integer LIZLLL;
    public static C21595519Ws LJ;
    public static boolean LJI;
    public static final Stack<Pair<String, String>> LIZIZ = new Stack<>();
    public static String LIZJ = "";
    public static final AtomicInteger LJFF = new AtomicInteger(0);

    public static Pair LJ() {
        Stack<Pair<String, String>> stack = LIZIZ;
        if (!stack.isEmpty()) {
            return stack.peek();
        }
        return null;
    }

    public static void LIZ() {
        LIZ = null;
        LJI = false;
        LIZJ = "";
        LIZLLL = null;
        C21595519Ws c21595519Ws = LJ;
        if (c21595519Ws != null) {
            QmiHandler.removeCallbacks2(c21595519Ws.c, c21595519Ws.h);
        }
        LJ = null;
        LJFF.set(0);
        QmiHandler.removeCallbacks2(C21594919Wm.LIZIZ, C21594919Wm.LIZJ);
    }

    public static C1801670wsM LIZIZ() {
        Integer numValueOf;
        C21596019Wx c21596019Wx = LIZ;
        if (c21596019Wx != null) {
            numValueOf = Integer.valueOf(c21596019Wx.LIZIZ);
        } else {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return null;
        }
        if (numValueOf.intValue() == 2) {
            return LIZLLL("506");
        }
        if (numValueOf.intValue() == 1) {
            return LIZLLL("506");
        }
        if (numValueOf.intValue() != 3) {
            return null;
        }
        return LIZLLL("511");
    }

    public static C1801670wsM LIZJ() {
        Integer numValueOf;
        C21596019Wx c21596019Wx = LIZ;
        if (c21596019Wx == null || (numValueOf = Integer.valueOf(c21596019Wx.LIZIZ)) == null) {
            return null;
        }
        if (numValueOf.intValue() == 2) {
            return LIZLLL("502");
        }
        if (numValueOf.intValue() != 1) {
            return null;
        }
        return LIZLLL("501");
    }

    public static C1801670wsM LIZLLL(String missionType) {
        List<C1801670wsM> list;
        Intrinsics.checkNotNullParameter(missionType, "missionType");
        C21596019Wx c21596019Wx = LIZ;
        if (c21596019Wx != null && (list = c21596019Wx.LIZJ) != null) {
            for (C1801670wsM c1801670wsM : list) {
                if (Intrinsics.areEqual(c1801670wsM.LIZ, missionType)) {
                    return c1801670wsM;
                }
            }
            return null;
        }
        return null;
    }

    public static String LJFF(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Stack<Pair<String, String>> stack = LIZIZ;
        if (stack.isEmpty() || !Intrinsics.areEqual(type, stack.peek().getFirst())) {
            return "";
        }
        return stack.peek().getSecond();
    }
}
