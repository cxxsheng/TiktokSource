package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.components.AwemeRawAdLynxComponentsKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qiz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565220qiz extends AbsAdRouterHandler {
    public final String LJJLIIIJJI = UGCMonitor.TYPE_PHOTO;
    public final String LJJLIIIJJIZ = "name";
    public final String LJJLIIIJL = MiPushMessage.KEY_TITLE;

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
    public final String LJI() {
        return AbsAdRouterHandler.LJIJI;
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean LIZ() {
        ICommercializeFlowFeedCallback iCommercializeFlowFeedCallback;
        IContextProvider provider;
        C894370Yw4 c894370Yw4;
        WeakReference<ICommercializeFlowFeedCallback> weakReference;
        Aweme awemeLIZLLL = LIZLLL();
        if (awemeLIZLLL == null) {
            return true;
        }
        String str = this.LIZIZ.LJ.LIZ;
        if (str.length() == 0) {
            str = "result_ad";
        }
        ContextProviderFactory contextProviderFactory = this.LIZIZ.LJIIIZ;
        if (contextProviderFactory != null && (provider = contextProviderFactory.getProvider(C894370Yw4.class)) != null && (c894370Yw4 = (C894370Yw4) provider.provideInstance()) != null && (weakReference = c894370Yw4.LIZ) != null) {
            iCommercializeFlowFeedCallback = weakReference.get();
        } else {
            iCommercializeFlowFeedCallback = null;
        }
        return C1565280qj5.LIZIZ(LJFF(), awemeLIZLLL, str, iCommercializeFlowFeedCallback);
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean canHandle() {
        JSONObject jSONObjectLIZ;
        AwemeRawAd awemeRawAdLIZIZ;
        if (!Intrinsics.areEqual(this.LIZIZ.LIZ.LJ, "form") || LJ() == 24 || LJ() == 6 || Intrinsics.areEqual(this.LIZIZ.LJ.LIZIZ, "bg_title") || Intrinsics.areEqual(this.LIZIZ.LJ.LIZIZ, "bg_photo") || Intrinsics.areEqual(this.LIZIZ.LJ.LIZIZ, "bg_name") || Intrinsics.areEqual(this.LIZIZ.LJ.LIZIZ, "other_structure_button") || Intrinsics.areEqual(this.LIZIZ.LJ.LIZIZ, this.LJJLIIIJJI) || Intrinsics.areEqual(this.LIZIZ.LJ.LIZIZ, this.LJJLIIIJJIZ) || Intrinsics.areEqual(this.LIZIZ.LJ.LIZIZ, this.LJJLIIIJL)) {
            return false;
        }
        Aweme awemeLIZLLL = LIZLLL();
        if ((awemeLIZLLL == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) == null || AwemeRawAdLynxComponentsKt.LIZ(awemeRawAdLIZIZ) == null) && ((jSONObjectLIZ = C1565280qj5.LIZ(awemeLIZLLL)) == null || jSONObjectLIZ.optInt("lynx_type", -1) != 19)) {
            return false;
        }
        return true;
    }
}
