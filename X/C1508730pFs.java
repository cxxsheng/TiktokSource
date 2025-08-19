package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pFs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1508730pFs extends C1508760pFv {
    public final AtomicInteger LIZJ;
    public InterfaceC1509010pGK LIZLLL;
    public IBDXBridgeContext LJ;
    public String LJFF;
    public String LJI;

    public final void LIZ() {
        this.LIZLLL = null;
        this.LJ = null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XBridgeLifeStorageUpdateCallbackProvider(cnt=");
        sb.append(this.LIZJ);
        sb.append(", domain=");
        sb.append(this.LJFF);
        sb.append(", key=");
        sb.append(this.LJI);
        sb.append(", callbackRef=");
        sb.append(this.LIZLLL);
        sb.append(", bridgeContextRef=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1508730pFs(C1508700pFp updateCallback, IBDXBridgeContext iBDXBridgeContext) {
        super(new WeakReference(updateCallback));
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        this.LIZJ = new AtomicInteger(0);
        this.LIZLLL = updateCallback;
        this.LJ = iBDXBridgeContext;
    }
}
