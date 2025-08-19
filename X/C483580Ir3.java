package X;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0Ir3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483580Ir3 {
    public static final C483570Ir2 LIZ;

    static {
        if ("VIVO".equals(Build.BRAND.toUpperCase())) {
            LIZ = new C483570Ir2() { // from class: X.0Ir1
                @Override // X.C483570Ir2
                public final String LIZ(Context context) {
                    float fFloatValue;
                    if (!C0IO4.LIZ) {
                        try {
                            fFloatValue = ((Float) C0IO4.LIZ("android.os.FtBuild", "getRomVersion", new Object[0])).floatValue();
                        } catch (ClassNotFoundException | Exception unused) {
                            fFloatValue = 2.5f;
                        }
                        String str = "no";
                        try {
                            str = (String) C0IO4.LIZ("android.os.SystemProperties", FetchV3Method.METHOD_GET, "ro.vivo.product.overseas", "no");
                        } catch (ClassNotFoundException | Exception unused2) {
                        }
                        if ("yes".equals(str) || fFloatValue >= 3.6f) {
                            C0IO4.LIZIZ = true;
                        }
                        C0IO4.LIZ = true;
                    }
                    if (C0IO4.LIZIZ) {
                        return super.LIZ(context);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory());
                    sb.append(context.getString(R.string.__res_0x7f11b7be));
                    return StringBuilderCache.release(sb);
                }
            };
        } else {
            LIZ = new C483570Ir2();
        }
    }

    public static String LIZ(Context context) {
        return LIZ.LIZ(context);
    }
}
