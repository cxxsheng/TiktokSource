package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unbridge.UNBridgeContext;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.MiscModule;

/* renamed from: X.0JKY, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JKY implements InterfaceC488930Izg {
    public final /* synthetic */ UNBridgeContext LIZ;
    public final /* synthetic */ MiscModule LIZIZ;

    public C0JKY(MiscModule miscModule, UNBridgeContext uNBridgeContext) {
        this.LIZIZ = miscModule;
        this.LIZ = uNBridgeContext;
    }

    public final void LIZ(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openIMCustomer onFailed, errorCode:");
        sb.append(i);
        sb.append(", errMsg:");
        sb.append(str);
        BdpLogger.d("MiscModule", StringBuilderCache.release(sb));
        this.LIZ.callBackFailed(i, str);
    }
}
