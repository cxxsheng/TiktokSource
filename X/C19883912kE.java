package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.dsp.common.api.ConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.dsp.common.api.IMusicDspApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12kE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19883912kE {
    public static final IMusicDspApi LIZ;

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).addInterceptor(new ConnectMonitorInterceptor()).build().create(IMusicDspApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (IMusicDspApi) objCreate;
    }
}
