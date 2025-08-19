package X;

import com.bytedance.android.live.liveinteract.animation.InteractAnimationController;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QGU, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QGU {
    public final String LIZ;
    public final C671740QGj LIZIZ;
    public InterfaceC1891990zE2 LIZJ;
    public volatile long LIZLLL;

    public final void LIZLLL() {
        this.LIZJ = null;
        for (CopyOnWriteArrayList<InterfaceC671790QGo> copyOnWriteArrayList : this.LIZIZ.LIZJ.LIZ.values()) {
            if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                Iterator<InterfaceC671790QGo> it = copyOnWriteArrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    it.next().LIZJ();
                }
            }
        }
    }

    public final void LIZJ() {
        LIZLLL();
        C671740QGj c671740QGj = this.LIZIZ;
        Iterator<InterfaceC671790QGo> it = c671740QGj.LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().recycle();
        }
        c671740QGj.LJII.clear();
        c671740QGj.LIZIZ.clear();
        C671780QGn c671780QGn = c671740QGj.LIZJ;
        for (CopyOnWriteArrayList<InterfaceC671790QGo> copyOnWriteArrayList : c671780QGn.LIZ.values()) {
            if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                Iterator<InterfaceC671790QGo> it2 = copyOnWriteArrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    it2.next().recycle();
                }
            }
        }
        c671780QGn.LIZ.clear();
    }

    public final C671750QGk LIZIZ(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C671750QGk c671750QGk = new C671750QGk(this);
        c671750QGk.LJ = data;
        return c671750QGk;
    }

    public final void LIZ(InterfaceC1891990zE2 interfaceC1891990zE2) {
        this.LIZJ = interfaceC1891990zE2;
        for (CopyOnWriteArrayList<InterfaceC671790QGo> copyOnWriteArrayList : this.LIZIZ.LIZJ.LIZ.values()) {
            if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                Iterator<InterfaceC671790QGo> it = copyOnWriteArrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    it.next().LJ(interfaceC1891990zE2);
                }
            }
        }
    }

    public C0QGU(String id, InteractAnimationController animationController) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(animationController, "animationController");
        this.LIZ = id;
        C671740QGj c671740QGj = new C671740QGj(animationController);
        this.LIZIZ = c671740QGj;
        c671740QGj.LJFF = id;
    }
}
