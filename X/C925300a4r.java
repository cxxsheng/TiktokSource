package X;

import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.feed.area.api.FeedApi;
import com.ss.android.ugc.aweme.live.Live;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a4r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925300a4r {
    public static final /* synthetic */ C925300a4r LIZ = new C925300a4r();

    public static FeedApi LIZ() {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(Live.getLiveDomain());
        Object objCreate = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).addConverterFactory(new C1290240jZT(C1119570f8C.LIZ)).build().create(FeedApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (FeedApi) objCreate;
    }

    public static C288390BBy LIZIZ() {
        try {
            SsResponse<C288390BBy<FeedItem, FeedExtra>> ssResponseExecute = LIZ().feedDonation(1L, "huawei_xiaoyi_suggestion", "huawei_xiaoyi_suggestion", 3).execute();
            if (ssResponseExecute.isSuccessful()) {
                return ssResponseExecute.body();
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.are1.api.FeedApi$Companion", "getDonationInfo", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
