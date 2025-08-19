package X;

import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;

/* renamed from: X.0pB3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1505740pB3 extends C1505770pB6 implements StatefulMethod {
    public final /* synthetic */ InterfaceC1505790pB8 b;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        this.b.release();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1505740pB3(InterfaceC1505790pB8 interfaceC1505790pB8) {
        super(interfaceC1505790pB8);
        this.b = interfaceC1505790pB8;
    }
}
