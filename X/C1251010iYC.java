package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Message;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iYC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1251010iYC {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Intent LIZIZ(Message message) {
        Object obj = message.obj;
        Intrinsics.checkExpressionValueIsNotNull(obj, "serviceStartCommandMessage.obj");
        return (Intent) C1250890iY0.LIZJ(obj, "args");
    }

    public static C1251120iYN LIZ(Activity activity, Intent intent) {
        if (intent == null) {
            intent = activity.getIntent();
        }
        String str = (String) C1250890iY0.LIZJ(activity, "mReferrer");
        if (str == null) {
            str = "";
        }
        C1251090iYK c1251090iYK = C1251120iYN.LJIIL;
        String name = activity.getClass().getName();
        c1251090iYK.getClass();
        C1251120iYN c1251120iYNLIZ = C1251090iYK.LIZ(activity, intent, name, str);
        c1251120iYNLIZ.LIZJ = false;
        return c1251120iYNLIZ;
    }
}
