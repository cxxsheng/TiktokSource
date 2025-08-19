package X;

import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;

/* renamed from: X.0KVx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C522900KVx extends BaseBridgeCall<String> {
    public final String LJJIJL;
    public final PlatformType LJJIJLIJ;
    public final String LJJIL;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
    public final PlatformType LIZJ() {
        return this.LJJIJLIJ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
    public final String LIZLLL() {
        return this.LJJIL;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
    public final String getParams() {
        return this.LJJIJL;
    }

    public C522900KVx() {
        super("fakeBridgeCall");
        this.LJJIJL = "fakeBridgeCall";
        this.LJJIJLIJ = PlatformType.LYNX;
        this.LJJIL = "fakeBridgeCall";
    }
}
