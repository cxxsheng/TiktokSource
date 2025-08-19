package X;

import Y.AObjectS517S0100000_39;
import android.content.Context;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Bx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19757812Bx implements IXPlayApiForLive.IResolutionInfo, IXPlayApiForLive.VirtualResolutionInfo {
    public final Function0<IXPlayApiForLive.IResolutionInfo> LIZ;

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IResolutionInfo
    public final String getId() {
        return GeckoXAdapter.INVALID_BUCKET_ID;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.VirtualResolutionInfo
    public final int getVirtualType() {
        return 1;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IResolutionInfo
    public final long getBitRate() {
        IXPlayApiForLive.IResolutionInfo iResolutionInfoInvoke = this.LIZ.invoke();
        if (iResolutionInfoInvoke != null) {
            return iResolutionInfoInvoke.getBitRate();
        }
        return 0L;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.IResolutionInfo
    public final String getName() {
        Context appContext = HostProxy.getHostService().getHostContext().getAppContext();
        if (appContext != null) {
            return appContext.getString(R.string.__res_0x7f113587);
        }
        return null;
    }

    public C19757812Bx(AObjectS517S0100000_39 getter) {
        Intrinsics.checkNotNullParameter(getter, "getter");
        this.LIZ = getter;
    }
}
