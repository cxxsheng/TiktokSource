package X;

import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.rewarded_ad.model.AdInfo;
import com.ss.android.ugc.aweme.rewarded_ad.router.RewardedAdRouterUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18rW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21457918rW extends AbsAdRouterHandler {
    public final AdInfo LJJLIIIJJI;

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
    public final String LJI() {
        return AbsAdRouterHandler.LJIJ;
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean LIZ() {
        return C19809812Vx.LIZ(LJFF(), this.LJJLIIIJJI, new Runnable() { // from class: X.18rX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJLIIIJJI.setWeChatMiniAppInfo(null);
                RewardedAdRouterUtils.open(this.a.LJFF(), this.a.LJJLIIIJJI);
            }
        });
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean canHandle() {
        return ExtensionsKt.isNotNullOrEmpty(this.LJJLIIIJJI.getWeChatMiniAppInfo());
    }

    public C21457918rW(AdInfo adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.LJJLIIIJJI = adInfo;
    }
}
