package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.unbridge.UNBridgeContext;

/* renamed from: X.0JKy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C494570JKy implements C0JL1 {
    public final /* synthetic */ UNBridgeContext LIZ;

    public C494570JKy(UNBridgeContext uNBridgeContext) {
        this.LIZ = uNBridgeContext;
    }

    public final void LIZ(int i, String str) {
        BdpLogger.d("NavigateToVideo", "navigateToVideoView  Fail");
        this.LIZ.callBackFailed(i, str);
    }
}
