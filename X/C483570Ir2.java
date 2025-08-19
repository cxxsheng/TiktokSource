package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Ir2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C483570Ir2 {
    public String LIZ(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory());
        sb.append("/DCIM/Camera/");
        return StringBuilderCache.release(sb);
    }
}
