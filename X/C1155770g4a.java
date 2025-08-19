package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0g4a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155770g4a {
    public static final /* synthetic */ int LJ = 0;
    public long LIZ = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    public long LIZIZ = 5000;
    public long LIZJ = 5000;
    public int LIZLLL = 1;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchemaProxyPendingSettingsConfig(minTriggerStaticSettingsInterval=");
        sb.append(this.LIZ);
        sb.append(", proxyPendingMs=");
        sb.append(this.LIZIZ);
        sb.append(", proxyPendingMsForDogNotInit=");
        sb.append(this.LIZJ);
        sb.append(", enablePendingProxy=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
