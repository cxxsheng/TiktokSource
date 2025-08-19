package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* renamed from: X.0IOZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IOZ {
    public String LIZ;

    public static void LIZ(C469900IOb c469900IOb) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create scene ");
            sb.append(c469900IOb.LIZ);
            TTVideoEngineLog.i("PreloadConfig", StringBuilderCache.release(sb));
        }
        if (!TextUtils.isEmpty(c469900IOb.LIZ)) {
            int i = DataLoaderHelper.LJJLIL;
            C0IQ1.LIZ.getClass();
            C0IOV.LIZ.LJIIIZ().createScene(c469900IOb.LIZIZ());
        }
    }

    public final void LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("move to scene ");
            sb.append(str);
            TTVideoEngineLog.i("PreloadConfig", StringBuilderCache.release(sb));
        }
        String str2 = this.LIZ;
        if (str2 != null && str2.equals(str)) {
            return;
        }
        this.LIZ = str;
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.getClass();
        C0IOV.LIZ.LJIIIZ().switchToScene(str);
    }
}
