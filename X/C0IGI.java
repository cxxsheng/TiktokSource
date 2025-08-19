package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0IGI, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IGI {
    public String LIZ = "";
    public String LIZIZ = "";

    public final void LIZ(Context context) {
        if (context == null) {
            return;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "device_info_file", 4);
        String str = this.LIZIZ;
        if (str == null || str.trim().isEmpty()) {
            this.LIZIZ = sharedPreferences.getString("build_model", "");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init, model = ");
            sb.append(this.LIZIZ);
            C0IFT.LJFF("openSDK_LOG.DeviceInfoUtils", StringBuilderCache.release(sb));
        }
        String str2 = this.LIZ;
        if (str2 == null || str2.trim().isEmpty()) {
            this.LIZ = sharedPreferences.getString("build_device", "");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("init, device = ");
            sb2.append(this.LIZ);
            C0IFT.LJFF("openSDK_LOG.DeviceInfoUtils", StringBuilderCache.release(sb2));
        }
    }
}
