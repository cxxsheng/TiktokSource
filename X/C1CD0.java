package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.minigame.merge.miniapp.ad.model.AdType;
import com.minigame.merge.miniapp.ad.service.BdpAdDependService;
import com.minigame.merge.miniapp.ad.service.BdpPangolinAdDependService;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.1CD0, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CD0 implements C1CDQ {
    public volatile C2230851CCy a;

    @Override // X.C1CDQ
    public final AdType getAdType() {
        if (this.a == null) {
            return null;
        }
        return this.a.getAdType();
    }

    @Override // X.C1CDQ
    public final boolean isShowingVideoAd() {
        if (this.a == null) {
            return false;
        }
        return this.a.isShowingVideoAd();
    }

    @Override // X.C1CDQ
    public final boolean onBackPressed() {
        if (this.a == null) {
            return false;
        }
        return this.a.onBackPressed();
    }

    @Override // X.C1CDQ
    public final void LIZ(GameAdModel gameAdModel, AdCallback adCallback) {
        if (this.a == null) {
            adCallback.onNotSupported();
        } else {
            this.a.LJI(gameAdModel, adCallback, null);
        }
    }

    @Override // X.C1CDQ
    public final void createVideoAd(GameAdModel gameAdModel, AdCallback adCallback) {
        if (this.a == null) {
            adCallback.onNotSupported();
        } else {
            this.a.createVideoAd(gameAdModel, adCallback);
        }
    }

    public C1CD0(C1CD6 c1cd6, C1CDR c1cdr) {
        C1CDQ c2230821CCv = BdpManager.getInst().getService(BdpAdDependService.class) instanceof BdpPangolinAdDependService ? new C2230821CCv(c1cd6, c1cdr) : new C2230801CCt(c1cd6, c1cdr);
        AppBrandLogger.i("G_Ad.Video.Throttle", "VideoAdService use Throttle");
        this.a = new C2230851CCy(c2230821CCv, c1cd6, c1cdr);
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("null == mImpl?");
        sb.append(this.a == null);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("MP.ad.Ctrl.Video", objArr);
    }
}
