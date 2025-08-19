package X;

import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.dsp.common.api.ConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.miniluna.api.IMusicLunaApi;
import com.ss.android.ugc.aweme.miniluna.api.LunaHeaderInterceptor;
import com.ss.android.ugc.aweme.miniluna.util.JSONUtil;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Atj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2198121Atj {
    public static final IMusicLunaApi LIZ;

    static {
        IBuilder iBuilderAddInterceptor = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(C1ACW.LIZ()).addInterceptor(new ConnectMonitorInterceptor()).addInterceptor(new LunaHeaderInterceptor());
        Lazy lazy = JSONUtil.LIZ;
        Object objCreate = iBuilderAddInterceptor.addConverterFactory(GsonConverterFactory.create(JSONUtil.LIZIZ())).build().create(IMusicLunaApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (IMusicLunaApi) objCreate;
    }
}
