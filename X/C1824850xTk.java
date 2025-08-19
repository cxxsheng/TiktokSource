package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.xr.fusion.XrAvCallActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xTk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1824850xTk {
    public static final Field LIZ;

    static {
        try {
            LIZ = View.class.getDeclaredField("mContext");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.xrr6", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            LIZ = null;
        }
    }

    public static void LIZ(Context context, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Field field = LIZ;
            if (field != null) {
                synchronized (View.class) {
                    field.setAccessible(true);
                    field.set(view, context);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.xrr6", "rep", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZJ(Context context, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (view) {
            if (!Intrinsics.areEqual(view.getContext(), context)) {
                LIZ(context, view);
                if (view instanceof ViewGroup) {
                    Iterator<View> it = new C1824890xTo((ViewGroup) view).iterator();
                    while (true) {
                        C1824870xTm c1824870xTm = (C1824870xTm) it;
                        if (!c1824870xTm.hasNext()) {
                            break;
                        } else {
                            LIZJ(context, (View) c1824870xTm.next());
                        }
                    }
                }
            }
        }
    }

    public static void LIZIZ(XrAvCallActivity activity, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(activity, "activity");
        synchronized (view) {
            if (!(view.getContext() instanceof Activity) || !Intrinsics.areEqual(view.getContext(), activity)) {
                LIZ(activity, view);
                if (view instanceof ViewGroup) {
                    Iterator<View> it = new C1824880xTn((ViewGroup) view).iterator();
                    while (true) {
                        C1824860xTl c1824860xTl = (C1824860xTl) it;
                        if (!c1824860xTl.hasNext()) {
                            break;
                        } else {
                            LIZIZ(activity, (View) c1824860xTl.next());
                        }
                    }
                }
            }
        }
    }
}
