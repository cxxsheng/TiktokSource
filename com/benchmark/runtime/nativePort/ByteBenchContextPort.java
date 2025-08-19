package com.benchmark.runtime.nativePort;

import X.C1787380wVJ;
import X.C2268001Dj9;
import com.benchmark.ByteBenchBundle;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;

/* loaded from: classes30.dex */
public class ByteBenchContextPort {
    private native void native_init(long j);

    private native void native_initAsync();

    public final void LIZIZ() {
        if (!C1787380wVJ.LIZJ) {
            return;
        }
        native_initAsync();
    }

    public final void LIZ(C2268001Dj9 c2268001Dj9) {
        if (!C1787380wVJ.LIZJ) {
            return;
        }
        ByteBenchBundle byteBenchBundleObtain = ByteBenchBundle.obtain();
        byteBenchBundleObtain.setString("device_model", c2268001Dj9.LIZIZ);
        byteBenchBundleObtain.setInt("status", c2268001Dj9.LIZJ);
        byteBenchBundleObtain.setInt("appid", c2268001Dj9.LIZLLL);
        byteBenchBundleObtain.setString("app_name", c2268001Dj9.LJ);
        byteBenchBundleObtain.setLong("update_version_code", c2268001Dj9.LJI);
        byteBenchBundleObtain.setString(Constants.EXTRA_KEY_APP_VERSION, c2268001Dj9.LJFF);
        byteBenchBundleObtain.setString("did", c2268001Dj9.LJII);
        byteBenchBundleObtain.setString("uid", c2268001Dj9.LJIIIIZZ);
        byteBenchBundleObtain.setBool("is_open_runtime_decision", c2268001Dj9.LJIILJJIL);
        byteBenchBundleObtain.setString("workspace", c2268001Dj9.LJIILLIIL);
        byteBenchBundleObtain.setString("base_url", c2268001Dj9.LJIIZILJ);
        byteBenchBundleObtain.setBool("is_low_disk_memory", c2268001Dj9.LJIIJJI);
        ByteBenchBundle byteBenchBundleObtain2 = ByteBenchBundle.obtain();
        Map<String, String> map = c2268001Dj9.LJIIIZ;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                byteBenchBundleObtain2.setString(entry.getKey(), entry.getValue());
            }
            byteBenchBundleObtain.setBundle("libraInfo", byteBenchBundleObtain2);
        }
        native_init(byteBenchBundleObtain.getHandle());
        byteBenchBundleObtain.recycle();
        byteBenchBundleObtain2.recycle();
    }
}
