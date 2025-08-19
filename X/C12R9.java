package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.hamlet.impl.model.WorldMetaData;
import com.ss.android.ugc.aweme.hamlet.impl.model.WorldMetaResponse;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.12R9, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12R9 implements Callback<WorldMetaResponse> {
    public final /* synthetic */ Function1<WorldMetaData, Unit> a;

    /* JADX WARN: Multi-variable type inference failed */
    public C12R9(Function1<? super WorldMetaData, Unit> function1) {
        this.a = function1;
    }

    @Override // com.bytedance.retrofit2.Callback
    public final void onFailure(Call<WorldMetaResponse> call, Throwable t2) throws JSONException {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(t2, "t");
        LogUtil.LIZJ("WorldController", "getWorldMeta failed", t2);
        WorldTechMonitor.netApiError(call, t2);
        Function1<WorldMetaData, Unit> function1 = this.a;
        if (function1 != null) {
            function1.invoke(null);
        }
    }

    @Override // com.bytedance.retrofit2.Callback
    public final void onResponse(Call<WorldMetaResponse> call, SsResponse<WorldMetaResponse> response) throws JSONException {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        WorldMetaResponse worldMetaResponseBody = response.body();
        Intrinsics.checkNotNullExpressionValue(worldMetaResponseBody, "body(...)");
        WorldMetaResponse worldMetaResponse = worldMetaResponseBody;
        WorldTechMonitor.netApiResponse(call, response);
        if (C12TL.LIZJ()) {
            String strLIZ = C444950HQc.LIZ(response);
            Lazy lazy = LogUtil.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getWorldMeta response:");
            sb.append(C19800512Si.LIZLLL(worldMetaResponse));
            sb.append(", logId:");
            sb.append(strLIZ);
            LogUtil.LIZ("WorldController", StringBuilderCache.release(sb));
        }
        if (worldMetaResponse.isSuccess()) {
            WorldMetaData worldMetaData = new WorldMetaData();
            worldMetaData.setApkVersion(worldMetaResponse.getApkVersion());
            worldMetaData.setApkMd5(worldMetaResponse.getApkMd5());
            worldMetaData.setApkUrl(worldMetaResponse.getApkUrl());
            worldMetaData.setCloudGameId(worldMetaResponse.getCloudGameId());
            worldMetaData.setCloudGameAccelerate(worldMetaResponse.getCloudGameAccelerate());
            Function1<WorldMetaData, Unit> function1 = this.a;
            if (function1 != null) {
                function1.invoke(worldMetaData);
                return;
            }
            return;
        }
        LogUtil.LIZIZ("WorldController", "getWorldMeta failed");
        Function1<WorldMetaData, Unit> function12 = this.a;
        if (function12 == null) {
            return;
        }
        function12.invoke(null);
    }
}
