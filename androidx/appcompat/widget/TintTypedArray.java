package androidx.appcompat.widget;

import X.C1CMR;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.res.ResourcesCompat;

/* loaded from: classes14.dex */
public class TintTypedArray {
    public final Context LIZ;
    public final TypedArray LIZIZ;
    public TypedValue LIZJ;

    public void recycle() {
        this.LIZIZ.recycle();
    }

    public final String LJ(int i) {
        return this.LIZIZ.getString(i);
    }

    public CharSequence getText(int i) {
        return this.LIZIZ.getText(i);
    }

    public boolean hasValue(int i) {
        return this.LIZIZ.hasValue(i);
    }

    public final Drawable LIZIZ(int i) {
        int resourceId;
        if (this.LIZIZ.hasValue(i) && (resourceId = this.LIZIZ.getResourceId(i, 0)) != 0) {
            return AppCompatDrawableManager.get().getDrawable(this.LIZ, resourceId, true);
        }
        return null;
    }

    public Drawable getDrawable(int i) {
        int resourceId;
        if (this.LIZIZ.hasValue(i) && (resourceId = this.LIZIZ.getResourceId(i, 0)) != 0) {
            return AppCompatResources.getDrawable(this.LIZ, resourceId);
        }
        return this.LIZIZ.getDrawable(i);
    }

    public ColorStateList getColorStateList(int i) {
        int resourceId;
        ColorStateList colorStateList;
        if (this.LIZIZ.hasValue(i) && (resourceId = this.LIZIZ.getResourceId(i, 0)) != 0 && (colorStateList = AppCompatResources.getColorStateList(this.LIZ, resourceId)) != null) {
            return colorStateList;
        }
        return this.LIZIZ.getColorStateList(i);
    }

    public TintTypedArray(Context context, TypedArray typedArray) {
        this.LIZ = context;
        this.LIZIZ = typedArray;
    }

    public final int LIZ(int i, int i2) {
        return this.LIZIZ.getDimensionPixelOffset(i, i2);
    }

    public final float LIZJ(float f, int i) {
        return this.LIZIZ.getFloat(i, f);
    }

    public boolean getBoolean(int i, boolean z) {
        return this.LIZIZ.getBoolean(i, z);
    }

    public int getColor(int i, int i2) {
        return this.LIZIZ.getColor(i, i2);
    }

    public int getDimensionPixelSize(int i, int i2) {
        return this.LIZIZ.getDimensionPixelSize(i, i2);
    }

    public int getInt(int i, int i2) {
        return this.LIZIZ.getInt(i, i2);
    }

    public int getResourceId(int i, int i2) {
        return this.LIZIZ.getResourceId(i, i2);
    }

    public static TintTypedArray obtainStyledAttributes(Context context, int i, int[] iArr) {
        return new TintTypedArray(context, context.obtainStyledAttributes(i, iArr));
    }

    public static TintTypedArray obtainStyledAttributes(Context context, AttributeSet attributeSet, int[] iArr) {
        return new TintTypedArray(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public final Typeface LIZLLL(int i, int i2, C1CMR c1cmr) {
        int resourceId = this.LIZIZ.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.LIZJ == null) {
            this.LIZJ = new TypedValue();
        }
        return ResourcesCompat.getFont(this.LIZ, resourceId, this.LIZJ, i2, c1cmr);
    }

    public static TintTypedArray obtainStyledAttributes(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new TintTypedArray(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }
}
