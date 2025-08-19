package X;

import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.dsp.common.api.ConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.miniluna.api.LunaHeaderInterceptor;
import com.ss.android.ugc.aweme.miniluna.api.ShareApi;
import com.ss.android.ugc.aweme.miniluna.util.JSONUtil;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ato, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2198171Ato {
    public static final /* synthetic */ C2198171Ato LIZ = new C2198171Ato();
    public static final ShareApi LIZIZ;

    static {
        IBuilder iBuilderAddInterceptor = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).addInterceptor(new ConnectMonitorInterceptor()).addInterceptor(new LunaHeaderInterceptor());
        Lazy lazy = JSONUtil.LIZ;
        Object objCreate = iBuilderAddInterceptor.addConverterFactory(GsonConverterFactory.create(JSONUtil.LIZIZ())).build().create(ShareApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZIZ = (ShareApi) objCreate;
    }
}
