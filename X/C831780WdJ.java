package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WdJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C831780WdJ {
    @JvmStatic
    public static final Drawable LIZ(Context context, int i, int i2) {
        Drawable drawable;
        if (context == null) {
            return null;
        }
        try {
            drawable = ContextCompat.getDrawable(context, i);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ext1.dra48", "gtin1dra1", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            drawable = null;
        }
        if (drawable == null) {
            return null;
        }
        Drawable drawableMutate = drawable.mutate();
        DrawableCompat.wrap(drawableMutate);
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "wrap(...)");
        DrawableCompat.setTint(drawableMutate, i2);
        return drawableMutate;
    }
}
