package Y;

import X.C108X;
import X.C108Y;
import X.C115H;
import X.C1388370m7k;
import X.C19353510gs;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.anchor.api.AnchorApi;
import com.ss.android.ugc.aweme.anchor.api.resp.AnchorSelectionResponse;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.framework.storage.util.SceneType;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public class ACallableS59S0101000_38 implements Callable {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS59S0101000_38 aCallableS59S0101000_38) {
        int i = aCallableS59S0101000_38.i1;
        if (i == 4) {
            boolean z = C115H.LIZ;
            C115H.LIZIZ((SceneType) aCallableS59S0101000_38.l0, i);
        } else {
            SceneType sceneType = (SceneType) aCallableS59S0101000_38.l0;
            Intrinsics.checkNotNullParameter(sceneType, "sceneType");
            Keva kevaLIZ = C19353510gs.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("is_last_full_failed_");
            sb.append(sceneType);
            if (kevaLIZ.getBoolean(StringBuilderCache.release(sb), false)) {
                boolean z2 = C115H.LIZ;
                C115H.LIZIZ((SceneType) aCallableS59S0101000_38.l0, 3);
            } else {
                boolean z3 = C115H.LIZ;
                C115H.LIZIZ((SceneType) aCallableS59S0101000_38.l0, aCallableS59S0101000_38.i1);
            }
        }
        if (!C115H.LIZ) {
            WsServiceManager.INSTANCE.getWsChannelBridgeService().registerDataReceiveListenerForTargetData(C115H.LJ, C115H.LJFF);
            new C1388370m7k(true).LIZ(AFLambdaS336S0000000_38.get$arr$(OpenOptimizeTakePhotoMaxW.OPTION_W), null);
            C115H.LIZ = true;
        }
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS59S0101000_38 aCallableS59S0101000_38) throws ExecutionException, JSONException, InterruptedException {
        IRetrofit iRetrofit = AnchorApi.LIZ;
        int i = ((C108X) aCallableS59S0101000_38.l0).a;
        int i2 = aCallableS59S0101000_38.i1;
        ArrayList arrayList = new ArrayList();
        C108X c108x = (C108X) aCallableS59S0101000_38.l0;
        int type = AnchorBusinessType.MICRO_APP.getTYPE();
        JSONObject jSONObject = new JSONObject();
        int i3 = 1;
        jSONObject.put("talent_promote_test", 1);
        if ((c108x.e != 2 || !c108x.g) && (Intrinsics.areEqual(c108x.b, "mp_record") || Intrinsics.areEqual(c108x.b, "microapp_upload_video"))) {
            i3 = 2;
        }
        jSONObject.put("enter_from", i3);
        int i4 = c108x.c;
        if (i4 != -1) {
            jSONObject.put("media_type", i4);
        }
        jSONObject.put("pai_douyin_test", c108x.e);
        jSONObject.put(Constants.APP_ID, c108x.f);
        jSONObject.put("task_param", c108x.d);
        arrayList.add(new C108Y(type, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
        AnchorSelectionResponse anchorSelectionResponse = ((AnchorApi.RealApi) AnchorApi.LIZ.create(AnchorApi.RealApi.class)).getAnchorSelectionResponse(i, 0, i2, 20, GsonUtil.toJson(arrayList), "{\"anchor_recommend_optimize_experiment\":1}").get();
        Intrinsics.checkNotNullExpressionValue(anchorSelectionResponse, "get(...)");
        return anchorSelectionResponse;
    }

    public ACallableS59S0101000_38(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
