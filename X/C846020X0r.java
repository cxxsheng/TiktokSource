package X;

import android.R;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import androidx.appcompat.widget.TintTypedArray;

/* renamed from: X.0X0r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C846020X0r {
    public static final int[] LIZJ = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public final ProgressBar LIZ;
    public Bitmap LIZIZ;

    public C846020X0r(ProgressBar progressBar) {
        this.LIZ = progressBar;
    }

    public void LIZ(AttributeSet attributeSet, int i) {
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(this.LIZ.getContext(), attributeSet, LIZJ, i, 0);
        Drawable drawableLIZIZ = tintTypedArrayObtainStyledAttributes.LIZIZ(0);
        if (drawableLIZIZ != null) {
            ProgressBar progressBar = this.LIZ;
            if (drawableLIZIZ instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) drawableLIZIZ;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable drawableLIZIZ2 = LIZIZ(animationDrawable.getFrame(i2), true);
                    drawableLIZIZ2.setLevel(10000);
                    animationDrawable2.addFrame(drawableLIZIZ2, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                drawableLIZIZ = animationDrawable2;
            }
            progressBar.setIndeterminateDrawable(drawableLIZIZ);
        }
        Drawable drawableLIZIZ3 = tintTypedArrayObtainStyledAttributes.LIZIZ(1);
        if (drawableLIZIZ3 != null) {
            this.LIZ.setProgressDrawable(LIZIZ(drawableLIZIZ3, false));
        }
        tintTypedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Drawable LIZIZ(Drawable drawable, boolean z) {
        boolean z2;
        if (drawable instanceof InterfaceC846030X0s) {
            InterfaceC846030X0s interfaceC846030X0s = (InterfaceC846030X0s) drawable;
            Drawable drawableLIZIZ = interfaceC846030X0s.LIZIZ();
            if (drawableLIZIZ != null) {
                interfaceC846030X0s.LIZ(LIZIZ(drawableLIZIZ, z));
            }
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i = 0; i < numberOfLayers; i++) {
                    int id = layerDrawable.getId(i);
                    Drawable drawable2 = layerDrawable.getDrawable(i);
                    if (id != 16908301 && id != 16908303) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    drawableArr[i] = LIZIZ(drawable2, z2);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i2 = 0; i2 < numberOfLayers; i2++) {
                    layerDrawable2.setId(i2, layerDrawable.getId(i2));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (this.LIZIZ == null) {
                    this.LIZIZ = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                if (z) {
                    return new ClipDrawable(shapeDrawable, 3, 1);
                }
                return shapeDrawable;
            }
        }
        return drawable;
    }
}
