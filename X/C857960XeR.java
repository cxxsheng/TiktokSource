package X;

import android.content.Context;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XeR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857960XeR {
    @JvmStatic
    public static String LIZ(int i, Context context) throws Resources.NotFoundException {
        try {
            String resourceEntryName = context.getResources().getResourceEntryName(i);
            Intrinsics.checkExpressionValueIsNotNull(resourceEntryName, "context.resources.getResourceEntryName(viewId)");
            return resourceEntryName;
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.os.cha1.OscarViewOnClickDelegate$Companion", "gres2na", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }
}
