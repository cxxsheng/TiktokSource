package X;

import android.graphics.RectF;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16vF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20971416vF {
    public static final int LIZ(List<C20971516vG> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        if (it.hasNext()) {
            C20971516vG c20971516vG = (C20971516vG) it.next();
            int i = c20971516vG.LIZLLL + c20971516vG.LJFF;
            while (it.hasNext()) {
                C20971516vG c20971516vG2 = (C20971516vG) it.next();
                int i2 = c20971516vG2.LJFF + c20971516vG2.LIZLLL;
                if (i < i2) {
                    i = i2;
                }
            }
            return i - LJ(list);
        }
        throw new NoSuchElementException();
    }

    public static final boolean LIZIZ(C20977616wF c20977616wF) {
        Intrinsics.checkNotNullParameter(c20977616wF, "<this>");
        List<C20971516vG> list = c20977616wF.LIZ;
        boolean z = false;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((C20971516vG) it.next()).LIZ, "mock_game_uid")) {
                    z = true;
                }
            }
        }
        return z;
    }

    public static final int LIZLLL(List<C20971516vG> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        if (it.hasNext()) {
            int i = ((C20971516vG) it.next()).LIZJ;
            while (it.hasNext()) {
                int i2 = ((C20971516vG) it.next()).LIZJ;
                if (i > i2) {
                    i = i2;
                }
            }
            return i;
        }
        throw new NoSuchElementException();
    }

    public static final int LJ(List<C20971516vG> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        if (it.hasNext()) {
            int i = ((C20971516vG) it.next()).LIZLLL;
            while (it.hasNext()) {
                int i2 = ((C20971516vG) it.next()).LIZLLL;
                if (i > i2) {
                    i = i2;
                }
            }
            return i;
        }
        throw new NoSuchElementException();
    }

    public static final int LJFF(List<C20971516vG> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        if (it.hasNext()) {
            C20971516vG c20971516vG = (C20971516vG) it.next();
            int i = c20971516vG.LIZJ + c20971516vG.LJ;
            while (it.hasNext()) {
                C20971516vG c20971516vG2 = (C20971516vG) it.next();
                int i2 = c20971516vG2.LJ + c20971516vG2.LIZJ;
                if (i < i2) {
                    i = i2;
                }
            }
            return i - LIZLLL(list);
        }
        throw new NoSuchElementException();
    }

    public static final boolean LIZJ(C20977616wF c20977616wF, C20977616wF c20977616wF2) {
        Intrinsics.checkNotNullParameter(c20977616wF, "<this>");
        if (c20977616wF2 == null) {
            return false;
        }
        RectF rectF = c20977616wF.LIZIZ;
        RectF rectF2 = c20977616wF2.LIZIZ;
        if (rectF.left != rectF2.left || rectF.top != rectF2.top || rectF.right != rectF2.right || rectF.bottom != rectF2.bottom) {
            return false;
        }
        return true;
    }
}
