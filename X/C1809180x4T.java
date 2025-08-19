package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.business.extra.launchapp.manager.LaunchAppStrategyManager;
import com.minigame.merge.miniapp.business.extra.launchapp.strategy.ObtainAppStrategy;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0x4T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1809180x4T extends AbstractC1809190x4U {
    public final /* synthetic */ ObtainAppStrategy LIZ;

    public C1809180x4T(ObtainAppStrategy obtainAppStrategy) {
        this.LIZ = obtainAppStrategy;
    }

    @Override // X.AbstractC1809190x4U
    public final void LIZ(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code:");
        sb.append(i);
        sb.append("message:");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        AppBrandLogger.d("ObtainAppStrategy", "onDownloadFail", strRelease);
        InterfaceC1805020wxl interfaceC1805020wxl = this.LIZ.LJ;
        if (interfaceC1805020wxl != null) {
            interfaceC1805020wxl.LIZ(LaunchAppStrategyManager.ResultType.DOWNLOAD_FAIL, strRelease);
        }
        C1809200x4V.LIZIZ(this.LIZ.LIZJ, "fail", strRelease);
    }
}
