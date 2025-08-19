package X;

import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;

/* renamed from: X.0pB4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1505750pB4 extends C1505760pB5 implements StatefulMethod {
    public final /* synthetic */ IBridgeMethod b;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        this.b.release();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1505750pB4(IBridgeMethod iBridgeMethod) {
        super(iBridgeMethod);
        this.b = iBridgeMethod;
    }
}
