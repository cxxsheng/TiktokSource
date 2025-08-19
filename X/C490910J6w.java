package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unbridge.UNBridgeContext;

/* renamed from: X.0J6w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C490910J6w implements C0J71 {
    public final /* synthetic */ UNBridgeContext LIZ;

    public C490910J6w(UNBridgeContext uNBridgeContext) {
        this.LIZ = uNBridgeContext;
    }

    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openSetting fail:");
        sb.append(str);
        BdpLogger.i("AccountModule", StringBuilderCache.release(sb));
        this.LIZ.callBackFailed(-1, str);
    }
}
