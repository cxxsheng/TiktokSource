package androidx.appcompat.content.res;

import X.C1CII;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import java.util.WeakHashMap;

/* loaded from: classes43.dex */
public final class AppCompatResources {
    public static final Object LIZ;

    static {
        new ThreadLocal();
        new WeakHashMap(0);
        LIZ = new Object();
    }

    public static ColorStateList getColorStateList(Context context, int i) {
        return context.getColorStateList(i);
    }

    public static Drawable getDrawable(Context context, int i) {
        return C1CII.LIZLLL().LJFF(context, i);
    }
}
