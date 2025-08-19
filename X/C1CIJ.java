package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.core.graphics.ColorUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1CIJ, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CIJ implements C1CIM {
    public final int[] LIZ = {R.drawable.__res_0x7f080027, R.drawable.__res_0x7f080025, R.drawable.__res_0x7f080000};
    public final int[] LIZIZ = {R.drawable.__res_0x7f08000b, R.drawable.__res_0x7f0802e6, R.drawable.__res_0x7f080011, R.drawable.__res_0x7f08000d, R.drawable.__res_0x7f08000e, R.drawable.__res_0x7f080010, R.drawable.__res_0x7f08000f};
    public final int[] LIZJ = {R.drawable.__res_0x7f080024, R.drawable.__res_0x7f080026, R.drawable.__res_0x7f0802d9, R.drawable.__res_0x7f0802ee, R.drawable.__res_0x7f0802ef, R.drawable.__res_0x7f0802f0, R.drawable.__res_0x7f0802f1};
    public final int[] LIZLLL = {R.drawable.__res_0x7f0802dc, R.drawable.__res_0x7f0802d8, R.drawable.__res_0x7f080021};
    public final int[] LJ = {R.drawable.__res_0x7f0802ec, R.drawable.__res_0x7f080028};
    public final int[] LJFF = {R.drawable.__res_0x7f0802ce, R.drawable.__res_0x7f0802d4, R.drawable.__res_0x7f0802cf, R.drawable.__res_0x7f0802d5};

    public static boolean LIZ(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList LIZIZ(int i, Context context) {
        int iLIZJ = C1CIK.LIZJ(R.attr.colorControlHighlight, context);
        return new ColorStateList(new int[][]{C1CIK.LIZIZ, C1CIK.LIZLLL, C1CIK.LIZJ, C1CIK.LJFF}, new int[]{C1CIK.LIZIZ(R.attr.__res_0x7f0403cf, context), ColorUtils.compositeColors(iLIZJ, i), ColorUtils.compositeColors(iLIZJ, i), i});
    }

    public final ColorStateList LIZLLL(int i, Context context) {
        if (i == R.drawable.__res_0x7f080007) {
            return AppCompatResources.getColorStateList(context, R.color.__res_0x7f0602b7);
        }
        if (i == R.drawable.__res_0x7f080023) {
            return AppCompatResources.getColorStateList(context, R.color.__res_0x7f0602ba);
        }
        if (i == R.drawable.__res_0x7f080022) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListLIZLLL = C1CIK.LIZLLL(R.attr.__res_0x7f0402e3, context);
            if (colorStateListLIZLLL != null && colorStateListLIZLLL.isStateful()) {
                int[] iArr3 = C1CIK.LIZIZ;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListLIZLLL.getColorForState(iArr3, 0);
                iArr[1] = C1CIK.LJ;
                iArr2[1] = C1CIK.LIZJ(R.attr.colorControlActivated, context);
                iArr[2] = C1CIK.LJFF;
                iArr2[2] = colorStateListLIZLLL.getDefaultColor();
            } else {
                iArr[0] = C1CIK.LIZIZ;
                iArr2[0] = C1CIK.LIZIZ(R.attr.__res_0x7f0402e3, context);
                iArr[1] = C1CIK.LJ;
                iArr2[1] = C1CIK.LIZJ(R.attr.colorControlActivated, context);
                iArr[2] = C1CIK.LJFF;
                iArr2[2] = C1CIK.LIZJ(R.attr.__res_0x7f0402e3, context);
            }
            return new ColorStateList(iArr, iArr2);
        }
        if (i == R.drawable.__res_0x7f0802d3) {
            return LIZIZ(C1CIK.LIZJ(R.attr.__res_0x7f0403cf, context), context);
        }
        if (i == R.drawable.__res_0x7f0802cd) {
            return LIZIZ(0, context);
        }
        if (i == R.drawable.__res_0x7f0802d2) {
            return LIZIZ(C1CIK.LIZJ(R.attr.colorAccent, context), context);
        }
        if (i != R.drawable.__res_0x7f0802e8 && i != R.drawable.__res_0x7f0802e9) {
            if (LIZ(i, this.LIZIZ)) {
                return C1CIK.LIZLLL(R.attr.colorControlNormal, context);
            }
            if (LIZ(i, this.LJ)) {
                return AppCompatResources.getColorStateList(context, R.color.__res_0x7f0602b5);
            }
            if (LIZ(i, this.LJFF)) {
                return AppCompatResources.getColorStateList(context, R.color.__res_0x7f0602b4);
            }
            if (i == R.drawable.__res_0x7f0802e5) {
                return AppCompatResources.getColorStateList(context, R.color.__res_0x7f0602b8);
            }
            return null;
        }
        return AppCompatResources.getColorStateList(context, R.color.__res_0x7f0602b9);
    }

    public static void LJ(Drawable drawable, int i, PorterDuff.Mode mode) {
        if (C0XNE.LIZ(drawable)) {
            drawable = drawable.mutate();
        }
        if (mode == null) {
            mode = AppCompatDrawableManager.DEFAULT_MODE;
        }
        drawable.setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(i, mode));
    }

    public static LayerDrawable LIZJ(C1CII c1cii, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable drawableLJFF = c1cii.LJFF(context, R.drawable.__res_0x7f0802ea);
        Drawable drawableLJFF2 = c1cii.LJFF(context, R.drawable.__res_0x7f0802eb);
        if ((drawableLJFF instanceof BitmapDrawable) && drawableLJFF.getIntrinsicWidth() == dimensionPixelSize && drawableLJFF.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableLJFF;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            drawableLJFF.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableLJFF.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if (!(drawableLJFF2 instanceof BitmapDrawable) || drawableLJFF2.getIntrinsicWidth() != dimensionPixelSize || drawableLJFF2.getIntrinsicHeight() != dimensionPixelSize) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
            drawableLJFF2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableLJFF2.draw(canvas2);
            drawableLJFF2 = new BitmapDrawable(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, drawableLJFF2, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }
}
