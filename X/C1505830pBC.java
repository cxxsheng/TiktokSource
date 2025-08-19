package X;

import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;

/* renamed from: X.0pBC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1505830pBC extends C1505800pB9 implements StatefulMethod {
    public final /* synthetic */ InterfaceC1505810pBA b;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        this.b.release();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1505830pBC(AbstractC1505850pBE abstractC1505850pBE) {
        super(abstractC1505850pBE);
        this.b = abstractC1505850pBE;
    }
}
