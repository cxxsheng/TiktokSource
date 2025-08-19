package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pFt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1508740pFt extends C1508750pFu {
    public IBDXBridgeContext bridgeContextRef;
    public InterfaceC1508950pGE callbackRef;
    public AtomicInteger cnt;
    public String domain;
    public String key;

    public final AtomicInteger LJ() {
        return this.cnt;
    }

    public final void LIZLLL() {
        this.callbackRef = null;
        this.bridgeContextRef = null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XBridgeLifeStorageUpdateCallbackProvider(cnt=");
        sb.append(this.cnt);
        sb.append(", domain=");
        sb.append(this.domain);
        sb.append(", key=");
        sb.append(this.key);
        sb.append(", callbackRef=");
        sb.append(this.callbackRef);
        sb.append(", bridgeContextRef=");
        sb.append(this.bridgeContextRef);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1508740pFt(C1508690pFo updateCallback, IBDXBridgeContext iBDXBridgeContext) {
        super(new WeakReference(updateCallback));
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        this.cnt = new AtomicInteger(0);
        this.callbackRef = updateCallback;
        this.bridgeContextRef = iBDXBridgeContext;
    }
}
