package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.utility.ICustomToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XfW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C858630XfW {
    @JvmStatic
    public static final void LIZ(int i) {
        Context contextLJI = C1621630sBy.LJI();
        if (contextLJI != null) {
            String string = contextLJI.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            LIZIZ(string);
        }
    }

    @JvmStatic
    public static final void LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof ICustomToast) {
            DmtToast.makeNeutralToast(currentActivity, str).show();
            return;
        }
        Context contextLJI = C1621630sBy.LJI();
        if (contextLJI == null) {
            return;
        }
        DmtToast.makeNeutralToast(contextLJI, str).show();
    }
}
