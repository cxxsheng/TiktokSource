package X;

import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qtg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C689050Qtg extends AbstractC707570RiS {
    public final Function0<Boolean> a;
    public final Function0<Boolean> b;
    public final C0RCS c;
    public long d;
    public final long e;

    @Override // X.C1FYZ
    public final C0RCS scene() {
        return this.c;
    }

    public final boolean LJIIL() {
        if (this.a.invoke().booleanValue()) {
            if (System.currentTimeMillis() - this.d < this.e) {
                this.d = System.currentTimeMillis();
                return true;
            }
            this.d = System.currentTimeMillis();
            return this.b.invoke().booleanValue();
        }
        return false;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onDoubleClick(MotionEvent motionEvent) {
        return LJIIL();
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onSingleTapConfirmed(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return LJIIL();
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean LIZJ(MotionEvent motionEvent, View view) {
        return LJIIL();
    }

    public C689050Qtg(Function0<Boolean> canConsume, Function0<Boolean> action, C0RCS scene) {
        Intrinsics.checkNotNullParameter(canConsume, "canConsume");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = canConsume;
        this.b = action;
        this.c = scene;
        this.e = 1000L;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        if (this.a.invoke().booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC707580RiT, X.C1FYZ
    public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
        Intrinsics.checkNotNullParameter(e2, "e2");
        if (motionEvent == null || !this.a.invoke().booleanValue() || Math.abs(motionEvent.getY() - e2.getY()) == Math.abs(motionEvent.getX() - e2.getX())) {
            return false;
        }
        return LJIIL();
    }
}
