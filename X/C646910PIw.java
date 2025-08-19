package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.hybrid_impl.jsb.GameGetGeckoInfoResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PIw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C646910PIw extends AbstractC667290Pzg<C646930PIy, GameGetGeckoInfoResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0PIx] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        long jLongValue;
        C646930PIy params = (C646930PIy) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Long geckoLatestChannelVersion = HostProxy.getHostService().getBrowserService().getGeckoLatestChannelVersion(params.LIZ());
        if (geckoLatestChannelVersion != null) {
            jLongValue = geckoLatestChannelVersion.longValue();
        } else {
            jLongValue = 0;
        }
        ?? r2 = new Object() { // from class: X.0PIx

            @SerializedName("geckoVersion")
            public Number LIZ;

            @SerializedName("geckoVersionString")
            public String LIZIZ;

            public final void LIZ(Number number) {
                this.LIZ = number;
            }

            public final void LIZIZ(String str) {
                this.LIZIZ = str;
            }
        };
        r2.LIZ(Long.valueOf(jLongValue));
        r2.LIZIZ(String.valueOf(jLongValue));
        GameGetGeckoInfoResultModel gameGetGeckoInfoResultModel = new GameGetGeckoInfoResultModel();
        gameGetGeckoInfoResultModel.LIZ(GameGetGeckoInfoResultModel.Code.Success);
        gameGetGeckoInfoResultModel.LIZIZ(r2);
        finishWithResult(gameGetGeckoInfoResultModel);
    }
}
