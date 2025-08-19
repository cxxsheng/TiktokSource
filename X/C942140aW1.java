package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aW1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942140aW1 {
    public static Field LIZ;

    public static void LIZ(VerticalViewPager verticalViewPager, int i) {
        Intrinsics.checkNotNullParameter(verticalViewPager, "<this>");
        if (i == 0 && verticalViewPager.getOffscreenPageLimit() != i) {
            try {
                if (LIZ == null) {
                    LIZ = VerticalViewPager.class.getDeclaredField("C");
                }
                Field field = LIZ;
                if (field != null) {
                    field.setAccessible(true);
                }
                Field field2 = LIZ;
                if (field2 != null) {
                    field2.set(verticalViewPager, Integer.valueOf(i));
                    return;
                }
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xt.new10.uti.liv539", "seoff3paglimwitchva", "java/lang/Throwable", ProfileManager.VERSION);
                C932530aGW.LIZLLL("LiveTabViewPagerReflectUtils", "setOffscreenPageLimit error", th);
                return;
            }
        }
        verticalViewPager.setOffscreenPageLimit(i);
    }
}
