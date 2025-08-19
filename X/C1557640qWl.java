package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.setting.AdRouterUrlCheckSwitchExp;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.MultiAdRouterHandler;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;

/* renamed from: X.0qWl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557640qWl extends MultiAdRouterHandler {
    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
    public final String LJI() {
        return AbsAdRouterHandler.LJIIIIZZ;
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean canHandle() {
        boolean z;
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        if (TextUtils.isEmpty(LJIIIIZZ())) {
            return false;
        }
        Lazy lazy = AdRouterUrlCheckSwitchExp.LIZIZ;
        if (((C1557620qWj) lazy.getValue()).LIZ() && Uri.parse(LJIIIIZZ()).isOpaque() && !C1557630qWk.LIZ(LJIIIIZZ())) {
            Aweme aweme = this.LIZIZ.LIZ.LIZ;
            if (aweme != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ3.isPreview()) {
                z = true;
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), C817760Vvn.LJFF(R.string.__res_0x7f11029e), null, null, 0, false, null, false, 252, null);
            } else {
                z = false;
            }
            Aweme aweme2 = this.LIZIZ.LIZ.LIZ;
            if (aweme2 == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
                creativeIdStr = "0";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RefactorLocalOpenUrlHandler：Illegal open url, cid is ");
            sb.append(creativeIdStr);
            sb.append(", isPreview ");
            sb.append(z);
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
            Aweme awemeLIZLLL = LIZLLL();
            if (awemeLIZLLL != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "ad_url_check_fail", null);
            c19818112ZcLJ.LIZJ("RefactorLocalOpenUrlHandler", "process_handler");
            c19818112ZcLJ.LIZJ(LJIIIIZZ(), "url");
            c19818112ZcLJ.LJIIIZ();
            if (((C1557620qWj) lazy.getValue()).LIZIZ()) {
                return false;
            }
        }
        if (BdpApiUtils.isAppBrandSchema(LJIIIIZZ())) {
            return false;
        }
        Iterator it = ((List) this.LJJLIIIJJI.getValue()).iterator();
        while (it.hasNext()) {
            if (((AbsAdRouterHandler) it.next()).canHandle()) {
                return true;
            }
        }
        return false;
    }
}
