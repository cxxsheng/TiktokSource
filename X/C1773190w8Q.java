package X;

import android.content.Context;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0w8Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1773190w8Q {
    public static final /* synthetic */ KProperty<Object>[] LIZ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1773190w8Q.class, "hook", "getHook()Lcom/ss/android/ugc/tools/view/widget/CukaieToast$ToastHook;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1773190w8Q.class, "appLaunchHandler", "getAppLaunchHandler()Lcom/ss/android/ugc/tools/launcher/IAppLaunchHandler;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        LIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
    }

    @JvmStatic
    public static CukaieToast LIZ(int i, int i2, Context context) {
        String string;
        if (context != null) {
            string = context.getString(i);
        } else {
            string = null;
        }
        return new CukaieToast(context, string, i2, 2);
    }

    public static CukaieToast LIZJ(C1773190w8Q c1773190w8Q, Context context, String str) {
        c1773190w8Q.getClass();
        return new CukaieToast(context, str, 0, 2);
    }

    public static CukaieToast LIZLLL(C1773190w8Q c1773190w8Q, Context context, String str) {
        c1773190w8Q.getClass();
        return new CukaieToast(context, str, 0, 3);
    }
}
