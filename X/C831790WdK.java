package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0WdK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C831790WdK {
    public static Drawable LIZ(Context context, int i, int i2) {
        try {
            Drawable drawable = ContextCompat.getDrawable(context, i);
            if (drawable == null) {
                return null;
            }
            Drawable drawableMutate = drawable.mutate();
            DrawableCompat.wrap(drawableMutate);
            DrawableCompat.setTint(drawableMutate, i2);
            return drawableMutate;
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.ut.dra48", "gtin1dra1", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            return null;
        }
    }
}
