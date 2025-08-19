package androidx.dynamicanimation.animation;

import android.util.FloatProperty;

/* loaded from: classes43.dex */
public abstract class FloatPropertyCompat<T> {
    public final String mPropertyName;

    public abstract float getValue(T t2);

    public abstract void setValue(T t2, float f);

    public FloatPropertyCompat(String str) {
        this.mPropertyName = str;
    }

    public static <T> FloatPropertyCompat<T> createFloatPropertyCompat(final FloatProperty<T> floatProperty) {
        final String name = floatProperty.getName();
        return new FloatPropertyCompat<T>(name) { // from class: X.1CSx
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(T t2) {
                return ((Float) floatProperty.get(t2)).floatValue();
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(T t2, float f) {
                floatProperty.setValue(t2, f);
            }
        };
    }
}
