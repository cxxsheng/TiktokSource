package X;

import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wq1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C839660Wq1 {
    public static final void LIZ(RecyclerView recyclerView, boolean z) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        int scaledMinimumFlingVelocity = ViewConfiguration.get(recyclerView.getContext()).getScaledMinimumFlingVelocity();
        if (z) {
            scaledMinimumFlingVelocity *= 3;
        }
        try {
            Field declaredField = RecyclerView.class.getDeclaredField("mMinFlingVelocity");
            Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
            declaredField.setAccessible(true);
            declaredField.set(recyclerView, Integer.valueOf(scaledMinimumFlingVelocity));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.mul.vie28", "des9", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
