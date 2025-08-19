package X;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.exview.drawable.DrawableCreator$Gradient;
import com.ss.android.ugc.exview.drawable.DrawableCreator$Shape;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1CM3, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CM3 {
    public DrawableCreator$Shape LIZ = DrawableCreator$Shape.Rectangle;
    public int LIZIZ = -1;
    public float LIZJ = -1.0f;
    public final float LIZLLL = -1.0f;
    public final float LJ = -1.0f;
    public final float LJFF = -1.0f;
    public final float LJI = -1.0f;
    public int LJII = -1;
    public final float LJIIIIZZ = -1.0f;
    public final float LJIIIZ = -1.0f;
    public final int LJIIJ = -1;
    public final int LJIIJJI = -1;
    public final int LJIIL = -1;
    public final float LJIILIIL = -1.0f;
    public final DrawableCreator$Gradient LJIILJJIL = DrawableCreator$Gradient.Linear;
    public final Rect LJIILL = new Rect();
    public final float LJIILLIIL = -1.0f;
    public final float LJIIZILJ = -1.0f;
    public float LJIJ = -1.0f;
    public int LJIJI = -1;
    public final int LJIJJ = -1;
    public final int LJIJJLI = -1;
    public final int LJIL = -1;
    public final int LJJ = -1;
    public final int LJJI = -1;
    public final int LJJIFFI = -1;
    public final int LJJII = -1;
    public final int LJJIII = -1;
    public final int LJJIIJ = -1;
    public final int LJJIIJZLJL = -1;
    public final int LJJIIZ = -1;
    public final int LJJIIZI = -1;

    public final GradientDrawable LIZ() {
        int i;
        int[] iArr;
        int i2;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(this.LIZ.value);
        int i3 = this.LIZIZ;
        if (i3 != -1) {
            gradientDrawable.setColor(i3);
        }
        float f = this.LIZJ;
        if (f != -1.0f) {
            gradientDrawable.setCornerRadius(f);
        }
        float f2 = this.LIZLLL;
        if (f2 != -1.0f) {
            float f3 = this.LJ;
            if (f3 != -1.0f) {
                float f4 = this.LJFF;
                if (f4 != -1.0f) {
                    float f5 = this.LJI;
                    if (f5 != -1.0f) {
                        gradientDrawable.setCornerRadii(new float[]{f4, f4, f5, f5, f3, f3, f2, f2});
                    }
                }
            }
        }
        if (this.LJIILJJIL == DrawableCreator$Gradient.Linear && (i2 = this.LJII) != -1) {
            int i4 = i2 % 360;
            this.LJII = i4;
            if (i4 % 45 == 0) {
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                if (i4 != 0) {
                    if (i4 != 45) {
                        if (i4 != 90) {
                            if (i4 != 135) {
                                if (i4 != 180) {
                                    if (i4 != 225) {
                                        if (i4 != 270) {
                                            if (i4 == 315) {
                                                orientation = GradientDrawable.Orientation.TL_BR;
                                            }
                                        } else {
                                            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                                        }
                                    } else {
                                        orientation = GradientDrawable.Orientation.TR_BL;
                                    }
                                } else {
                                    orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                                }
                            } else {
                                orientation = GradientDrawable.Orientation.BR_TL;
                            }
                        } else {
                            orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                        }
                    } else {
                        orientation = GradientDrawable.Orientation.BL_TR;
                    }
                }
                gradientDrawable.setOrientation(orientation);
            }
        }
        float f6 = this.LJIIIIZZ;
        if (f6 != -1.0f) {
            float f7 = this.LJIIIZ;
            if (f7 != -1.0f) {
                gradientDrawable.setGradientCenter(f6, f7);
            }
        }
        int i5 = this.LJIIL;
        if (i5 != -1 && (i = this.LJIIJJI) != -1) {
            int i6 = this.LJIIJ;
            if (i6 != -1) {
                iArr = new int[]{i5, i6, i};
            } else {
                iArr = new int[]{i5, i};
            }
            gradientDrawable.setColors(iArr);
        }
        float f8 = this.LJIILIIL;
        if (f8 != -1.0f) {
            gradientDrawable.setGradientRadius(f8);
        }
        gradientDrawable.setGradientType(this.LJIILJJIL.value);
        gradientDrawable.setUseLevel(false);
        if (!this.LJIILL.isEmpty()) {
            try {
                Field field = gradientDrawable.getClass().getField("mPadding");
                field.setAccessible(true);
                field.set(gradientDrawable, this.LJIILL);
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.exv.dra12.dra32", "ggradra1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (NoSuchFieldException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.exv.dra12.dra32", "ggradra1", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        float f9 = this.LJIILLIIL;
        if (f9 != -1.0f) {
            float f10 = this.LJIIZILJ;
            if (f10 != -1.0f) {
                gradientDrawable.setSize((int) f9, (int) f10);
            }
        }
        if (this.LJIJ > 0.0f) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i7 = this.LJIJI;
            if (i7 != -1) {
                gradientDrawable.setStroke((int) this.LJIJ, i7, 0.0f, 0.0f);
            } else {
                if (this.LJJI != -1 && this.LJJIIZ != -1) {
                    arrayList.add(Integer.valueOf(R.attr.state_pressed));
                    arrayList.add(-16842919);
                    arrayList2.add(Integer.valueOf(this.LJJI));
                    arrayList2.add(Integer.valueOf(this.LJJIIZ));
                }
                if (this.LJIJJ != -1 && this.LJJII != -1) {
                    arrayList.add(Integer.valueOf(R.attr.state_checkable));
                    arrayList.add(-16842911);
                    arrayList2.add(Integer.valueOf(this.LJIJJ));
                    arrayList2.add(Integer.valueOf(this.LJJII));
                }
                if (this.LJIJJLI != -1 && this.LJJIII != -1) {
                    arrayList.add(Integer.valueOf(R.attr.state_checked));
                    arrayList.add(-16842912);
                    arrayList2.add(Integer.valueOf(this.LJIJJLI));
                    arrayList2.add(Integer.valueOf(this.LJJIII));
                }
                if (this.LJIL != -1 && this.LJJIIJ != -1) {
                    arrayList.add(Integer.valueOf(R.attr.state_enabled));
                    arrayList.add(-16842910);
                    arrayList2.add(Integer.valueOf(this.LJIL));
                    arrayList2.add(Integer.valueOf(this.LJJIIJ));
                }
                if (this.LJJ != -1 && this.LJJIIJZLJL != -1) {
                    arrayList.add(Integer.valueOf(R.attr.state_selected));
                    arrayList.add(-16842913);
                    arrayList2.add(Integer.valueOf(this.LJJ));
                    arrayList2.add(Integer.valueOf(this.LJJIIJZLJL));
                }
                if (this.LJJIFFI != -1 && this.LJJIIZI != -1) {
                    arrayList.add(Integer.valueOf(R.attr.state_focused));
                    arrayList.add(-16842908);
                    arrayList2.add(Integer.valueOf(this.LJJIFFI));
                    arrayList2.add(Integer.valueOf(this.LJJIIZI));
                }
                int[][] iArr2 = new int[arrayList.size()][];
                int[] iArr3 = new int[arrayList.size()];
                Iterator it = arrayList.iterator();
                int i8 = 0;
                while (it.hasNext()) {
                    iArr2[i8] = new int[]{((Integer) it.next()).intValue()};
                    iArr3[i8] = ((Integer) arrayList2.get(i8)).intValue();
                    i8++;
                }
                gradientDrawable.setStroke((int) this.LJIJ, new ColorStateList(iArr2, iArr3), 0.0f, 0.0f);
                return gradientDrawable;
            }
        }
        return gradientDrawable;
    }
}
