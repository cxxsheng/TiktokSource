package X;

import android.view.ViewGroup;
import android.widget.OverScroller;
import androidx.customview.widget.ViewDragHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hvW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1227030hvW {
    @JvmStatic
    public static final ViewDragHelper LIZ(ViewGroup forParent, InterfaceC1227100hvd interpolatorFactory, ViewDragHelper.Callback callback) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(forParent, "forParent");
        Intrinsics.checkNotNullParameter(interpolatorFactory, "interpolatorFactory");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ViewDragHelper viewDragHelperCreate = ViewDragHelper.create(forParent, callback);
        try {
            Field declaredField = viewDragHelperCreate.getClass().getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            declaredField.set(viewDragHelperCreate, new OverScroller(forParent.getContext(), interpolatorFactory.create()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.pa.beh.bot35", "c", "java/lang/Exception", ProfileManager.VERSION);
        }
        Intrinsics.checkNotNull(viewDragHelperCreate);
        return viewDragHelperCreate;
    }
}
