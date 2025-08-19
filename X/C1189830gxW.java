package X;

import android.content.Context;
import android.graphics.Typeface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gxW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189830gxW {
    public static final ConcurrentHashMap<String, C1189840gxX> LIZ = new ConcurrentHashMap<>();

    public static Typeface LIZ(Context context) {
        Typeface typefaceCreateFromAsset;
        Intrinsics.checkNotNullParameter(context, "context");
        C1189840gxX c1189840gxX = LIZ.get("fonts/douyin_number_abc_bold.otf");
        if (c1189840gxX != null) {
            return c1189840gxX.LIZ;
        }
        try {
            typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), "fonts/douyin_number_abc_bold.otf");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ent.p.sea.sea1.lab.dou32", "gfonsy", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            typefaceCreateFromAsset = null;
        }
        LIZ.put("fonts/douyin_number_abc_bold.otf", new C1189840gxX(typefaceCreateFromAsset));
        return typefaceCreateFromAsset;
    }
}
