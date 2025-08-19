package X;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FJ0, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1FJ0 {
    public final int LIZ;
    public final View LIZIZ;
    public C1FJ0 LIZJ;

    public void LIZ() {
    }

    public void LIZIZ(boolean z) {
    }

    public boolean LJI() {
        return false;
    }

    public void LJII() {
    }

    public C1FJ0(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = i;
        this.LIZIZ = view;
    }

    public void LIZJ(C1FJ0 disappear, C1FJ0 appear, int i) {
        Intrinsics.checkNotNullParameter(disappear, "disappear");
        Intrinsics.checkNotNullParameter(appear, "appear");
        appear.LIZIZ.setVisibility(0);
    }

    public void LJ(C1FJ0 disappear, C1FJ0 appear, int i) {
        Intrinsics.checkNotNullParameter(disappear, "disappear");
        Intrinsics.checkNotNullParameter(appear, "appear");
        disappear.LIZIZ.setVisibility(8);
    }

    public void LIZLLL(C1FJ0 disappear, C1FJ0 appear, int i, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(disappear, "disappear");
        Intrinsics.checkNotNullParameter(appear, "appear");
        LIZJ(disappear, appear, i);
        if (function0 != null) {
            function0.invoke();
        }
    }

    public void LJFF(C1FJ0 disappear, C1FJ0 appear, int i, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(disappear, "disappear");
        Intrinsics.checkNotNullParameter(appear, "appear");
        LJ(disappear, appear, i);
        function0.invoke();
    }
}
