package X;

import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;

/* renamed from: X.0Kmf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C531820Kmf {
    public final Boolean LIZ;

    public C531820Kmf(String str, String str2, C531760KmZ c531760KmZ) {
        Boolean boolValueOf;
        c531760KmZ.getClass();
        IHostContextDepend hostContextDepend = XBaseRuntime.INSTANCE.getHostContextDepend();
        if (hostContextDepend != null) {
            boolValueOf = Boolean.valueOf(hostContextDepend.isBoeEnable());
        } else {
            boolValueOf = null;
        }
        this.LIZ = boolValueOf;
    }
}
