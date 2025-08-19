package X;

import android.text.TextUtils;
import com.bytedance.ttnet.TTNetInit;

/* renamed from: X.0yz6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882730yz6 {
    public static String LIZ() {
        String hostSuffix = TTNetInit.getTTNetDepend().getHostSuffix();
        if (hostSuffix != null && !TextUtils.isEmpty(hostSuffix)) {
            return hostSuffix;
        }
        throw new IllegalArgumentException("hostSuffix is not init !!!");
    }
}
