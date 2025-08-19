package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFeedbackHelper;
import com.bytedance.gamecp.cloudgame_impl.jsb.GetXplayRunningParamResultModel;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.128s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197495128s extends AbstractC1414970moe<JsonObject, GetXplayRunningParamResultModel> {
    public final WeakReference<C19758012Bz> a;

    public C197495128s(WeakReference<C19758012Bz> runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.a = runtime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.1293] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        AnonymousClass1258 anonymousClass1258LJJIJL;
        CloudGameFeedbackHelper cloudGameFeedbackHelper;
        Map<String, Object> mapLJIIJ;
        CGRuntimeProvider cGRuntimeProvider;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            C19758012Bz c19758012Bz = this.a.get();
            if (c19758012Bz != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null) {
                anonymousClass1258LJJIJL = cGRuntimeProvider.LJJIJL();
            } else {
                anonymousClass1258LJJIJL = null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (anonymousClass1258LJJIJL != null && (cloudGameFeedbackHelper = anonymousClass1258LJJIJL.LJIJI) != null && (mapLJIIJ = cloudGameFeedbackHelper.LJIIJ()) != null) {
                linkedHashMap.putAll(mapLJIIJ);
            }
            String json = C19776212Iz.LIZ.create().toJson(linkedHashMap);
            GetXplayRunningParamResultModel getXplayRunningParamResultModel = new GetXplayRunningParamResultModel();
            getXplayRunningParamResultModel.LIZ(GetXplayRunningParamResultModel.Code.Success);
            ?? r1 = new Object() { // from class: X.1293

                @SerializedName("runningParams")
                public JsonObject LIZ;

                public final void LIZ(JsonObject jsonObject) {
                    this.LIZ = jsonObject;
                }
            };
            r1.LIZ(C19776212Iz.LIZLLL.parse(json).getAsJsonObject());
            getXplayRunningParamResultModel.LIZIZ(r1);
            finishWithResult(getXplayRunningParamResultModel);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.js.get83", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C197347123a.LIZIZ("GetXplayRunningMethod", "Error getting running data from JSB", th);
            GetXplayRunningParamResultModel getXplayRunningParamResultModel2 = new GetXplayRunningParamResultModel();
            getXplayRunningParamResultModel2.LIZ(GetXplayRunningParamResultModel.Code.Failed);
            getXplayRunningParamResultModel2.LIZJ("Error in getting running data");
            finishWithResult(getXplayRunningParamResultModel2);
        }
    }
}
