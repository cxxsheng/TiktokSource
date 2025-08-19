package X;

import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dm1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269781Dm1 {
    public final String LIZ;
    public final IWebViewMonitorHelper.Config LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2269781Dm1)) {
            return false;
        }
        C2269781Dm1 c2269781Dm1 = (C2269781Dm1) obj;
        return Intrinsics.areEqual(this.LIZ, c2269781Dm1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2269781Dm1.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        IWebViewMonitorHelper.Config config = this.LIZIZ;
        return iHashCode + (config != null ? config.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfigObj(source=");
        sb.append(this.LIZ);
        sb.append(", config=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2269781Dm1(String str, IWebViewMonitorHelper.Config config) {
        this.LIZ = str;
        this.LIZIZ = config;
    }
}
