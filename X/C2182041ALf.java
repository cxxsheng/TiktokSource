package X;

import android.view.View;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.closefriends.runtime.textsticker.MomentTextStickerEditText;
import com.ss.android.ugc.aweme.closefriends.runtime.textsticker.view.MomentTextStickerSliderHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ALf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2182041ALf<T extends TextView> {
    public static final /* synthetic */ int LJI = 0;
    public final T LIZ;
    public final MomentTextStickerSliderHelper LIZIZ;
    public final Function1<Float, Unit> LIZJ;
    public final float LIZLLL;
    public float LJ;
    public final ViewOnLayoutChangeListenerC2182061ALh LJFF;

    public float LIZIZ() {
        throw null;
    }

    public float LIZJ() {
        throw null;
    }

    public void LJFF(float f) {
        throw null;
    }

    public void LJ() {
        this.LIZ.removeOnLayoutChangeListener(this.LJFF);
    }

    public void LIZLLL() {
        this.LIZ.addOnLayoutChangeListener(this.LJFF);
        if (ViewCompat.isLaidOut(this.LIZ)) {
            LJI();
        }
    }

    public void LJI() {
        float fLIZJ = LIZJ() / LIZIZ();
        if (fLIZJ != this.LJ) {
            this.LIZJ.invoke(Float.valueOf(fLIZJ));
            this.LJ = fLIZJ;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1ALh] */
    public C2182041ALf(MomentTextStickerEditText textView, MomentTextStickerSliderHelper sizeHelper, Function1 textScaleListener) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(sizeHelper, "sizeHelper");
        Intrinsics.checkNotNullParameter(textScaleListener, "textScaleListener");
        this.LIZ = textView;
        this.LIZIZ = sizeHelper;
        this.LIZJ = textScaleListener;
        this.LIZLLL = 24.0f;
        this.LJFF = new View.OnLayoutChangeListener(this) { // from class: X.1ALh
            public final /* synthetic */ C2182041ALf<TextView> a;

            {
                this.a = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                this.a.LJI();
            }
        };
    }
}
