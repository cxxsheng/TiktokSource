package X;

import androidx.fragment.app.DialogFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m6F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387440m6F {
    public static final C1387440m6F LIZ = new C1387440m6F();

    public final void LIZ(String fieldName, Object value) {
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            Field declaredField = DialogFragment.class.getDeclaredField(fieldName);
            Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
            declaredField.setAccessible(true);
            declaredField.set(this, value);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.ut.gui15", "sefieuseref1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
