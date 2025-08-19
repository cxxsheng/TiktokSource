package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.collection.RenamedArrayMap;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import java.util.ArrayList;

/* renamed from: X.1CIB, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CIB extends Drawable.ConstantState {
    public VectorDrawableCompat LIZ;
    public AnimatorSet LIZIZ;
    public ArrayList<Animator> LIZJ;
    public RenamedArrayMap<Animator, String> LIZLLL;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }

    public C1CIB(C1CIG c1cig) {
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        throw new IllegalStateException("No constant state support for SDK < 24.");
    }
}
