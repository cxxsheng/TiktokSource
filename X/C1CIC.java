package X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* renamed from: X.1CIC, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CIC extends Drawable.ConstantState {
    public final Drawable.ConstantState LIZ;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.LIZ.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.LIZ.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        C1CI9 c1ci9 = new C1CI9();
        Drawable drawableNewDrawable = this.LIZ.newDrawable();
        c1ci9.a = drawableNewDrawable;
        drawableNewDrawable.setCallback(c1ci9.d);
        return c1ci9;
    }

    public C1CIC(Drawable.ConstantState constantState) {
        this.LIZ = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        C1CI9 c1ci9 = new C1CI9();
        Drawable drawableNewDrawable = this.LIZ.newDrawable(resources);
        c1ci9.a = drawableNewDrawable;
        drawableNewDrawable.setCallback(c1ci9.d);
        return c1ci9;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        C1CI9 c1ci9 = new C1CI9();
        Drawable drawableNewDrawable = this.LIZ.newDrawable(resources, theme);
        c1ci9.a = drawableNewDrawable;
        drawableNewDrawable.setCallback(c1ci9.d);
        return c1ci9;
    }
}
