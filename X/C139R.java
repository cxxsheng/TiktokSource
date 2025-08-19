package X;

import android.graphics.PointF;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.139R, reason: invalid class name */
/* loaded from: classes36.dex */
public class C139R extends C139P {
    @Override // X.C139P
    public int LJI() {
        return this.LJIILLIIL * 6;
    }

    public C139R(int i) {
        super(i);
    }

    @Override // X.C139P
    public final boolean LJ(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getPointerCount() <= 1) {
            return true;
        }
        return false;
    }

    @Override // X.C139P
    public final C962240b2R LIZJ(C139E result) {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(result, "result");
        Iterator it = ((ArrayList) result.LIZJ).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C139F) next).LIZ == 1) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C139F c139f = (C139F) next;
        if (c139f != null) {
            float f = c139f.LIZJ;
            Iterator it2 = ((ArrayList) result.LIZJ).iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (((C139F) next2).LIZ == 2) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            C139F c139f2 = (C139F) next2;
            if (c139f2 != null) {
                return new C962240b2R(f, c139f2.LIZJ, 0.0f, 0.0f);
            }
        }
        return null;
    }

    @Override // X.C139P
    public void LIZLLL(PointF result, int i) {
        Intrinsics.checkNotNullParameter(result, "result");
        int i2 = i * 6;
        result.x = LJFF()[i2];
        result.y = LJFF()[i2 + 1];
    }

    @Override // X.C139P
    public float[] LIZIZ(long j, List dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        float[] fArrLJFF = LJFF();
        float size = dataList.size();
        int i = this.LJIILLIIL;
        float f = size / i;
        for (int i2 = 0; i2 < i; i2++) {
            C139U c139u = (C139U) dataList.get((int) (i2 * f));
            int i3 = i2 * 6;
            fArrLJFF[i3] = c139u.LIZ;
            fArrLJFF[i3 + 1] = c139u.LIZIZ;
            fArrLJFF[i3 + 2] = c139u.LIZJ - j;
            fArrLJFF[i3 + 3] = this.LIZLLL;
            fArrLJFF[i3 + 4] = this.LJ;
            fArrLJFF[i3 + 5] = this.LJFF;
        }
        return fArrLJFF;
    }
}
