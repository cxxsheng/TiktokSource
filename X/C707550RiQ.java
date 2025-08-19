package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0RiQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707550RiQ extends C707560RiR {
    public final LifecycleOwner l;

    /* renamed from: m, reason: collision with root package name */
    public final View f2093m;
    public final C707540RiP n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;

    @Override // X.C707560RiR, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C707560RiR
    public final List<AbstractC707570RiS> LJII() {
        return LJJIFFI().LIZJ(LJJ());
    }

    @Override // X.C707560RiR
    public final List<AbstractC707570RiS> LJIIIIZZ() {
        return LJJIFFI().LJIIIIZZ(LJJ());
    }

    @Override // X.C707560RiR
    public final List<AbstractC707570RiS> LJIIJ() {
        return LJJIFFI().LJFF(LJJ());
    }

    @Override // X.C707560RiR
    public final List<AbstractC707570RiS> LJIIJJI() {
        return LJJIFFI().LIZLLL(LJJ());
    }

    @Override // X.C707560RiR
    public final List<AbstractC707570RiS> LJIIL() {
        return LJJIFFI().LIZIZ(LJJ());
    }

    public final List<AbstractC707570RiS> LJJ() {
        return (List) this.p.getValue();
    }

    public final ConcurrentHashMap<Integer, AbstractC707570RiS> LJJI() {
        return (ConcurrentHashMap) this.o.getValue();
    }

    public final InterfaceC707610RiW LJJIFFI() {
        return (InterfaceC707610RiW) this.r.getValue();
    }

    @Override // X.C707560RiR
    public final AbstractC707570RiS LJ(int i) {
        return LJJI().get(Integer.valueOf(i));
    }

    @Override // X.C707560RiR
    public final boolean LJIILIIL(int i) {
        boolean zLJIILIIL = super.LJIILIIL(i);
        if (LJJI().get(Integer.valueOf(i)) != null) {
            List<AbstractC707570RiS> listLJJ = LJJ();
            TypeIntrinsics.asMutableCollection(listLJJ).remove(LJJI().get(Integer.valueOf(i)));
            LJJI().remove(Integer.valueOf(i));
        }
        LJJIFFI().clearCache();
        return zLJIILIIL;
    }

    @Override // X.C707560RiR, X.C1FYZ
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!(!this.a) && motionEvent != null) {
            if (this.n.LJIIJ()) {
                Iterator<AbstractC707570RiS> it = LJJ().iterator();
                while (it.hasNext()) {
                    if (it.next().onTouchEvent(motionEvent)) {
                        return true;
                    }
                }
            } else {
                Iterator<AbstractC707570RiS> it2 = LJJ().iterator();
                while (it2.hasNext()) {
                    it2.next().onTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override // X.C707560RiR
    public final void LJIILJJIL(int i, AbstractC707570RiS abstractC707570RiS) {
        super.LJIILJJIL(i, abstractC707570RiS);
        LJIL(i, abstractC707570RiS);
    }

    @Override // X.C707560RiR
    public final void LJIJJLI(int i, AbstractC707570RiS abstractC707570RiS) {
        super.LJIJJLI(i, abstractC707570RiS);
        LJIL(i, abstractC707570RiS);
    }

    @Override // X.C707560RiR, X.C1FYZ
    public final boolean LIZJ(MotionEvent motionEvent, View view) {
        if (!(!this.a) && motionEvent != null && view != null) {
            List<AbstractC707570RiS> listLJIIIIZZ = LJJIFFI().LJIIIIZZ(LJJ());
            if (this.n.LJIIIZ()) {
                for (AbstractC707570RiS abstractC707570RiS : listLJIIIIZZ) {
                    if (abstractC707570RiS.LIZJ(motionEvent, view)) {
                        LIZLLL("long_press", abstractC707570RiS.scene().LIZ);
                        return true;
                    }
                }
            } else {
                for (AbstractC707570RiS abstractC707570RiS2 : listLJIIIIZZ) {
                    if (abstractC707570RiS2.LIZJ(motionEvent, view)) {
                        LIZLLL("long_press", abstractC707570RiS2.scene().LIZ);
                    }
                }
            }
        }
        return false;
    }

    public final void LJIL(int i, AbstractC707570RiS abstractC707570RiS) {
        if (abstractC707570RiS != null) {
            if (LJJI().get(Integer.valueOf(i)) != null) {
                List<AbstractC707570RiS> listLJJ = LJJ();
                TypeIntrinsics.asMutableCollection(listLJJ).remove(LJJI().get(Integer.valueOf(i)));
            }
            LJJI().put(Integer.valueOf(i), abstractC707570RiS);
            LJJ().add(abstractC707570RiS);
            CollectionsKt__MutableCollectionsJVMKt.sort(LJJ());
        }
        LJJIFFI().clearCache();
    }

    public final Pair<List<AbstractC707570RiS>, String> LJJII(MotionEvent motionEvent, MotionEvent motionEvent2) {
        if (Math.abs(motionEvent2.getX() - motionEvent.getX()) > Math.abs(motionEvent.getY() - motionEvent2.getY())) {
            if (motionEvent2.getX() > motionEvent.getX()) {
                return TuplesKt.to(LJJIFFI().LIZ(LJJ()), "swipe_drag_mix_right");
            }
            return TuplesKt.to(LJJIFFI().LJ(LJJ()), "swipe_drag_mix_left");
        }
        if (motionEvent2.getY() > motionEvent.getY()) {
            return TuplesKt.to(LJJIFFI().LJI(LJJ()), "swipe_drag_mix_down");
        }
        return TuplesKt.to(LJJIFFI().LJII(LJJ()), "swipe_drag_mix_up");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C707550RiQ(Context context, AbstractC2274651Dts owner, C707540RiP gestureOptimizeConfig) {
        super(context, owner, null, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(gestureOptimizeConfig, "gestureOptimizeConfig");
        this.l = owner;
        this.f2093m = null;
        this.n = gestureOptimizeConfig;
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(36));
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(35));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(34));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 55));
    }

    @Override // X.C707560RiR, X.C1FYZ
    public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        if (!(!this.a) && motionEvent != null) {
            Pair<List<AbstractC707570RiS>, String> pairLJJII = LJJII(motionEvent, e2);
            for (AbstractC707580RiT abstractC707580RiT : pairLJJII.getFirst()) {
                if (abstractC707580RiT.onFling(motionEvent, e2, f, f2)) {
                    LIZLLL(pairLJJII.getSecond(), abstractC707580RiT.scene().LIZ);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.C707560RiR, X.C1FYZ
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        if (!(!this.a) && motionEvent != null) {
            Iterator<T> it = LJJII(motionEvent, e2).getFirst().iterator();
            while (it.hasNext()) {
                if (((AbstractC707580RiT) it.next()).onScroll(motionEvent, e2, f, f2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
