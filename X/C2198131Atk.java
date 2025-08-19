package X;

import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.dsp.common.api.ConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.miniluna.api.CheckApi2;
import com.ss.android.ugc.aweme.miniluna.api.LunaHeaderInterceptor;
import com.ss.android.ugc.aweme.miniluna.util.JSONUtil;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Atk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2198131Atk {
    public static final CheckApi2 LIZ;

    static {
        IBuilder iBuilderAddInterceptor = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(C1ACW.LIZ()).addInterceptor(new ConnectMonitorInterceptor()).addInterceptor(new LunaHeaderInterceptor());
        Lazy lazy = JSONUtil.LIZ;
        Object objCreate = iBuilderAddInterceptor.addConverterFactory(GsonConverterFactory.create(JSONUtil.LIZIZ())).build().create(CheckApi2.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (CheckApi2) objCreate;
    }
}
