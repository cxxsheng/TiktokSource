package X;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.BaseOperateResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.DataFetchResult;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS62S1000000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0JKZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JKZ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(BdpAppContext bdpAppContext, boolean z, C494410JKi favoriteListener) {
        String appId;
        Intrinsics.checkNotNullParameter(favoriteListener, "favoriteListener");
        if (bdpAppContext == null || (appId = bdpAppContext.getAppInfo().getAppId()) == null) {
            return;
        }
        if (!z) {
            Chain<DataFetchResult<FavoriteService.AddFavoriteResult>> chainAddToFavorites = ((FavoriteService) bdpAppContext.getService(FavoriteService.class)).addToFavorites(appId, new FavoriteService.AddFavoriteConfig(true, true, false, 4, null));
            chainAddToFavorites.runOnCPU();
            chainAddToFavorites.onLifecycleOnlyDestroy(bdpAppContext);
            chainAddToFavorites.map(new ALambdaS948S0100000_11((InterfaceC494520JKt) favoriteListener, 485)).start(new ALambdaS62S1000000_11(appId, 2));
            return;
        }
        Chain<DataFetchResult<JSONObject>> chainRemoveFromFavorites = ((FavoriteService) bdpAppContext.getService(FavoriteService.class)).removeFromFavorites(appId);
        chainRemoveFromFavorites.runOnCPU();
        chainRemoveFromFavorites.onLifecycleOnlyDestroy(bdpAppContext);
        chainRemoveFromFavorites.map(new ALambdaS948S0100000_11((InterfaceC494520JKt) favoriteListener, 486)).start(new ALambdaS62S1000000_11(appId, 3));
    }

    public static void LIZIZ(BdpAppContext bdpAppContext, JSONObject jsonObject, final C494420JKj favoriteListener) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(favoriteListener, "favoriteListener");
        String type = jsonObject.optString("type", "bar");
        String strOptString = jsonObject.optString(MiPushMessage.KEY_CONTENT, "");
        String position = jsonObject.optString("position", "bottom");
        if (bdpAppContext == null) {
            return;
        }
        FavoriteService favoriteService = (FavoriteService) bdpAppContext.getService(FavoriteService.class);
        Intrinsics.checkNotNullExpressionValue(type, "type");
        Intrinsics.checkNotNullExpressionValue(position, "position");
        Chain<BaseOperateResult> chainShowFavoriteGuide = favoriteService.showFavoriteGuide(type, position, strOptString, new FavoriteService.ShowFavoriteGuideCallback() { // from class: X.0JKr
            @Override // com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService.ShowFavoriteGuideCallback
            public final void callBack(SandboxJsonObject sandboxJsonObject) {
                favoriteListener.onSuccess();
            }
        });
        chainShowFavoriteGuide.runOnCPU();
        chainShowFavoriteGuide.onLifecycleOnlyDestroy(bdpAppContext);
        chainShowFavoriteGuide.map(new ALambdaS230S1100000_11(type, favoriteListener, 77)).start(new ALambdaS895S0100000_11(bdpAppContext, 89));
    }
}
