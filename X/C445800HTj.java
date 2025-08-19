package X;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HTj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445800HTj {
    public final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Float> LIZIZ = new ConcurrentHashMap<>();

    public static float LIZ(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(context.getContentResolver().openInputStream(Uri.parse(str)), null, options);
            return options.outHeight / options.outWidth;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.opt.poi121", "gres2rat1", "java/lang/Exception", ProfileManager.VERSION);
            HostServiceUtilsKt.LIZ().LIZ(e);
            return 1.0f;
        }
    }
}
