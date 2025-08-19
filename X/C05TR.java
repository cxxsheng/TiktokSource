package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.05TR, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05TR {
    public static final Drawable LIZ(Context context, Integer num, Float f) {
        Object obj;
        boolean z;
        Object obj2;
        Drawable drawable;
        float fFloatValue;
        Object obj3 = null;
        if (context == null || num == null) {
            return null;
        }
        num.intValue();
        try {
            if (num.intValue() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                num = null;
            }
            if (num != null && (drawable = AppCompatResources.getDrawable(context, num.intValue())) != null) {
                if (f == null) {
                    fFloatValue = 1.0f;
                } else {
                    fFloatValue = f.floatValue();
                }
                drawable.setBounds(0, 0, (int) (drawable.getIntrinsicWidth() * fFloatValue), (int) (drawable.getIntrinsicHeight() * fFloatValue));
                obj2 = drawable;
            } else {
                obj2 = null;
            }
            Result.m1866constructorimpl(obj2);
            obj = obj2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.h.com83", "busca8dra1fres4", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj3 = obj;
        }
        return (Drawable) obj3;
    }
}
