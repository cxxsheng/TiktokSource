package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.ug.Log;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.IBdpAppInstance;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.RouterType;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.miniapp_distribute.MiniAppDistributeService;
import com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qkr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566380qkr extends AbsAdRouterHandler {
    public final C1566400qkt LJJLIIIJJI = new BdpAppStatusListener() { // from class: X.0qkt
        @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
        public final void onAppConfigDataReady(JSONObject jSONObject) {
        }

        @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
        public final void onAppCreate(IBdpAppInstance instance) {
            Intrinsics.checkNotNullParameter(instance, "instance");
        }

        @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
        public final void onAppExit(int i) {
        }

        @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
        public final boolean onAppFallback(String str) {
            return false;
        }

        @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
        public void onCustomEvent(String event, Bundle bundle) {
            Intrinsics.checkNotNullParameter(event, "event");
        }

        @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
        public final void onLaunchProgress(int i) {
        }

        @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
        public final void onMetaReady(JSONObject jSONObject) {
        }

        @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
        public final BdpStartUpParam onPluginInstalled(BdpStartUpParam bdpStartUpParam) {
            return bdpStartUpParam;
        }

        @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
        public final void onScreenStateChange(int i) {
        }

        @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
        public final void onLaunchFinish(int i, String msg, Bundle bundle) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openMiniApp-onLaunchFinish: code=");
            sb.append(i);
            sb.append(", msg=");
            sb.append(msg);
            Log.d("RefactorMiniAppUrlHandler", StringBuilderCache.release(sb));
            C1565020qif.LIZIZ(String.valueOf(this.LIZ.LIZIZ.LIZ.LIZIZ), RouterType.MINIAPP, MapsKt__MapsKt.hashMapOf(TuplesKt.to("mini_app_code", Integer.valueOf(i)), TuplesKt.to("mini_app_msg", msg)));
        }
    };

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
    public final String LJI() {
        return "mini_pro";
    }

    public final String LJIIJJI() {
        if (!TextUtils.isEmpty(this.LIZIZ.LIZLLL.LIZ)) {
            return this.LIZIZ.LIZLLL.LIZ;
        }
        return this.LIZIZ.LIZJ.LIZ;
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean canHandle() {
        if (TextUtils.isEmpty(LJIIJJI())) {
            return false;
        }
        return BdpApiUtils.isAppBrandSchema(LJIIJJI());
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean LIZ() {
        DistributeType distributeType;
        String strLJIIJJI = LJIIJJI();
        C1554530qRk c1554530qRk = this.LIZIZ.LIZLLL;
        KitType kitType = c1554530qRk.LJ;
        String str = c1554530qRk.LIZLLL;
        if (kitType != null) {
            int i = C1170130gRk.LIZ[kitType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    distributeType = DistributeType.UNKNOWN;
                } else {
                    distributeType = DistributeType.JSB_HYBRID;
                }
            } else {
                distributeType = DistributeType.JSB_LYNX;
            }
            String strLIZ = MiniAppDistributeService.LJ().LIZ(LJIIJJI(), str, distributeType);
            if (strLIZ != null) {
                strLJIIJJI = strLIZ;
            }
        }
        C1554520qRj c1554520qRj = this.LIZIZ;
        String strAppendToAdParams = BdpApiUtils.appendToAdParams(strLJIIJJI, c1554520qRj.LIZ.LIZ, c1554520qRj.LJ.LIZ);
        Intrinsics.checkNotNullExpressionValue(strAppendToAdParams, "appendToAdParams(...)");
        IMiniAppService service = MiniAppServiceProxy.inst().getService();
        if (service != null) {
            Context contextLJFF = LJFF();
            ExtraParams extraParams = new ExtraParams();
            extraParams.setScene(MicroConstants.Scene.AD);
            extraParams.setEnterFrom(this.LIZIZ.LIZLLL.LIZJ);
            if (service.openMiniApp(contextLJFF, strAppendToAdParams, extraParams, this.LJJLIIIJJI)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
