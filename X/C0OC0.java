package X;

import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;

/* renamed from: X.0OC0, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OC0 {
    public static final Field LIZ;

    static {
        try {
            Field declaredField = ViewPager.LayoutParams.class.getDeclaredField("position");
            LIZ = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.ViewPagerUtils", "<clinit>", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }
}
