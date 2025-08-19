package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.goldbooster.api.IFeedTaskGuideCardInfoApi;
import com.ss.android.ugc.aweme.goldbooster.api.XTTLogIdInterceptor;

/* renamed from: X.0fgd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1140920fgd {
    public static final IFeedTaskGuideCardInfoApi LIZ = (IFeedTaskGuideCardInfoApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(GoldBoosterKtxKt.LIZ).addInterceptor(new XTTLogIdInterceptor()).build().create(IFeedTaskGuideCardInfoApi.class);
}
