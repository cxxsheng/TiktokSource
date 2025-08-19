package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feedliveshare.screen.api.IFeedLiveShareProfileApi;

/* renamed from: X.0G5m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414110G5m {
    public static final IFeedLiveShareProfileApi LIZ = (IFeedLiveShareProfileApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(IFeedLiveShareProfileApi.class);
    public static final IFeedLiveShareProfileApi LIZIZ = (IFeedLiveShareProfileApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://webcast-hl.amemv.com").build().create(IFeedLiveShareProfileApi.class);
}
