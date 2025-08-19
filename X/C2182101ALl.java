package X;

import android.view.View;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ALl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2182101ALl<T extends TextView> {
    public static final /* synthetic */ int LJII = 0;
    public final T LIZ;
    public final C2182111ALm LIZIZ;
    public final Function1<Float, Unit> LIZJ;
    public float LIZLLL;
    public float LJ;
    public final List<InterfaceC2182151ALq> LJFF;
    public final ViewOnLayoutChangeListenerC2182141ALp LJI;

    public float LIZIZ() {
        throw null;
    }

    public float LIZJ() {
        throw null;
    }

    public void LJFF(float f) {
        throw null;
    }

    public void LJI(float f) {
        throw null;
    }

    public void LJ() {
        this.LIZ.removeOnLayoutChangeListener(this.LJI);
    }

    public void LIZLLL() {
        this.LIZ.addOnLayoutChangeListener(this.LJI);
        if (ViewCompat.isLaidOut(this.LIZ)) {
            LJII();
        }
    }

    public void LJII() {
        float fLIZJ = LIZJ() / LIZIZ();
        if (fLIZJ != this.LJ) {
            this.LIZJ.invoke(Float.valueOf(fLIZJ));
            this.LJ = fLIZJ;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1ALp] */
    public C2182101ALl(T textView, C2182111ALm sizeHelper, Function1<? super Float, Unit> textScaleListener) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(sizeHelper, "sizeHelper");
        Intrinsics.checkNotNullParameter(textScaleListener, "textScaleListener");
        this.LIZ = textView;
        this.LIZIZ = sizeHelper;
        this.LIZJ = textScaleListener;
        this.LIZLLL = C740940SvB.LIZ;
        this.LJFF = new ArrayList();
        this.LJI = new View.OnLayoutChangeListener(this) { // from class: X.1ALp
            public final /* synthetic */ C2182101ALl<T> a;

            {
                this.a = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                this.a.LJII();
            }
        };
    }
}
