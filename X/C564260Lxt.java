package X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.0Lxt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C564260Lxt extends ViewOutlineProvider {
    public final /* synthetic */ View LIZ;
    public final /* synthetic */ boolean LIZIZ;
    public final /* synthetic */ boolean LIZJ;
    public final /* synthetic */ boolean LIZLLL;
    public final /* synthetic */ boolean LJ;
    public final /* synthetic */ float LJFF;

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        int width = this.LIZ.getWidth();
        int height = this.LIZ.getHeight();
        int i = ((this.LIZIZ ? 1 : 0) << 3) + ((this.LIZJ ? 1 : 0) << 2) + ((this.LIZLLL ? 1 : 0) << 1) + (this.LJ ? 1 : 0);
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 8) {
                                if (i != 10) {
                                    if (i != 12) {
                                        if (i == 15 && outline != null) {
                                            outline.setRoundRect(0, 0, width, height, this.LJFF);
                                            return;
                                        }
                                        return;
                                    }
                                    if (outline == null) {
                                        return;
                                    }
                                    float f = this.LJFF;
                                    outline.setRoundRect(0, 0, width, (int) (height + f), f);
                                    return;
                                }
                                if (outline == null) {
                                    return;
                                }
                                float f2 = this.LJFF;
                                outline.setRoundRect(0, 0, (int) (width + f2), height, f2);
                                return;
                            }
                            if (outline == null) {
                                return;
                            }
                            float f3 = this.LJFF;
                            outline.setRoundRect(0, 0, (int) (width + f3), (int) (height + f3), f3);
                            return;
                        }
                        if (outline == null) {
                            return;
                        }
                        float f4 = this.LJFF;
                        outline.setRoundRect((int) (0 - f4), 0, width, height, f4);
                        return;
                    }
                    if (outline == null) {
                        return;
                    }
                    float f5 = this.LJFF;
                    outline.setRoundRect((int) (0 - f5), 0, width, (int) (height + f5), f5);
                    return;
                }
                if (outline == null) {
                    return;
                }
                float f6 = this.LJFF;
                outline.setRoundRect(0, (int) (0 - f6), width, height, f6);
                return;
            }
            if (outline == null) {
                return;
            }
            float f7 = this.LJFF;
            outline.setRoundRect(0, (int) (0 - f7), (int) (width + f7), height, f7);
            return;
        }
        if (outline == null) {
            return;
        }
        float f8 = 0;
        float f9 = this.LJFF;
        outline.setRoundRect((int) (f8 - f9), (int) (f8 - f9), width, height, f9);
    }

    public C564260Lxt(float f, View view, boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = view;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = f;
    }
}
