package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeMethodHelper;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedRewardModel;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedServiceImpl;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.DrawAdExtraModel;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.IAdDetailFeedService;
import com.ss.android.ugc.aweme.draw.api.IDrawRewardAdBaseService;
import com.ss.android.ugc.aweme.rewarded_ad.draw.DrawRewardAdBaseServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18MY, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18MY extends AbstractC21312918Ma {
    public final IDrawRewardAdBaseService d = DrawRewardAdBaseServiceImpl.LIZ();

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        Context context;
        Integer numValueOf;
        C18MZ params = (C18MZ) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        XBridgeMethodHelper xBridgeMethodHelper = XBridgeMethodHelper.INSTANCE;
        XContextProviderFactory contextProviderFactory = getContextProviderFactory();
        Object objFromJson = null;
        if (contextProviderFactory != null) {
            context = (Context) contextProviderFactory.provideInstance(Context.class);
        } else {
            context = null;
        }
        xBridgeMethodHelper.getClass();
        Activity activityLIZ = XBridgeMethodHelper.LIZ(context);
        if (activityLIZ == null && (activityLIZ = ActivityStack.getTopActivity()) == null) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "open failed", null, 4, null);
            return;
        }
        IAdDetailFeedService iAdDetailFeedServiceLIZLLL = AdDetailFeedServiceImpl.LIZLLL();
        String adFrom = params.getAdFrom();
        String creatorId = params.getCreatorId();
        Number rewardAmount = params.getRewardAmount();
        if (rewardAmount != null) {
            numValueOf = Integer.valueOf(rewardAmount.intValue());
        } else {
            numValueOf = null;
        }
        int iIntValue = params.getRewardType().intValue();
        int iIntValue2 = params.getAdCount().intValue();
        String enterFrom = params.getEnterFrom();
        Gson gson = GsonUtil.getGson();
        Intrinsics.checkNotNullExpressionValue(gson, "getGson(...)");
        Map<String, Object> extra = params.getExtra();
        if (extra != null) {
            try {
                objFromJson = GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, extra), (Class<Object>) DrawAdExtraModel.class);
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.ad.luc68", "fmaornu", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            }
        }
        iAdDetailFeedServiceLIZLLL.LIZ(activityLIZ, new AdDetailFeedRewardModel(adFrom, creatorId, iIntValue, iIntValue2, numValueOf, 0, 0, 0, true, null, null, enterFrom, (DrawAdExtraModel) objFromJson, null), new C18MW(this, callback));
    }
}
