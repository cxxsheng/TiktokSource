package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImNetMonitorReportSettings;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.api.ProfileCardInfoApi;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImNetMonitorInterceptor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.166U, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C166U {
    public static final ProfileCardInfoApi LIZ;

    static {
        ProfileCardInfoApi profileCardInfoApi;
        if (ImNetMonitorReportSettings.LIZ()) {
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(PlatformAbility.LIZIZ.getLegacy().LIZIZ()).addInterceptor(new ImNetMonitorInterceptor()).build().create(ProfileCardInfoApi.class);
            Intrinsics.checkNotNull(objCreate);
            profileCardInfoApi = (ProfileCardInfoApi) objCreate;
        } else {
            Object objCreate2 = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(PlatformAbility.LIZIZ.getLegacy().LIZIZ()).build().create(ProfileCardInfoApi.class);
            Intrinsics.checkNotNull(objCreate2);
            profileCardInfoApi = (ProfileCardInfoApi) objCreate2;
        }
        LIZ = profileCardInfoApi;
    }
}
