package X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import com.bytedance.common.utility.Logger;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1CM7, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CM7 extends C1CM9 {
    public final Drawable LIZIZ(Context context, int i) {
        if (context != null && i != 0) {
            return context.getDrawable(i);
        }
        return null;
    }

    public final Drawable LIZ(int i, Context context) throws Resources.NotFoundException {
        Drawable drawable;
        TypedArray typedArrayObtainStyledAttributes;
        int resourceId = 0;
        if (context != null && (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.__res_0x7f12030e, new int[]{android.R.attr.background})) != null) {
            drawable = typedArrayObtainStyledAttributes.getDrawable(0);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            drawable = null;
        }
        if (drawable == null) {
            if (context == null) {
                return null;
            }
            if (C1CM8.LIZ == null) {
                TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(R.style.__res_0x7f12030e, new int[]{android.R.attr.background});
                if (typedArrayObtainStyledAttributes2 != null) {
                    resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                    typedArrayObtainStyledAttributes2.recycle();
                }
                C1CM8.LIZ = Integer.valueOf(resourceId);
            }
            if (i == C1CM8.LIZ.intValue()) {
                try {
                    return C2232051CHo.LIZJ(context.getResources());
                } catch (Throwable th) {
                    Logger.throwException(th);
                }
            }
            return LIZIZ(context, i);
        }
        return drawable;
    }
}
