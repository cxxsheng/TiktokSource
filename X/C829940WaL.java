package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WaL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829940WaL {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
    }

    public static Drawable LIZIZ(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ContextCompat.getDrawable(context, i);
    }

    public static int LIZJ(int i, String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                return i;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.res2.res55", "pacolsaf2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return i;
    }
}
