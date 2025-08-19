package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.api.IRefreshPublishGuideRequest;

/* renamed from: X.0fJL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1126480fJL {
    public static final IRefreshPublishGuideRequest LIZ = (IRefreshPublishGuideRequest) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.API_URL_PREFIX_API).build().create(IRefreshPublishGuideRequest.class);
}
