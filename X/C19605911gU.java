package X;

import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11gU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19605911gU implements C120I {
    public final List<C0AED> LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Lazy LJFF;

    @Override // X.C120I
    public final void onComplete(JSONObject result) throws JSONException, NumberFormatException {
        Object objCreateFailure;
        String strLIZ;
        float f;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(result, "result");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJ);
        sb.append("-端模型推理回调的 JSON：");
        sb.append(result);
        C1EWE.LIZIZ(4, "AiDownloadPreviewPredictor", StringBuilderCache.release(sb));
        if (!this.LIZIZ) {
            C1EWE.LIZIZ(6, "AiDownloadPreviewPredictor", "当前房间toolbar开关未开启，只推理,不触发");
            return;
        }
        Object obj = null;
        try {
            if ((!result.isNull("game_predict")) && (jSONObjectOptJSONObject = result.optJSONObject("game_predict")) != null) {
                objCreateFailure = (C434201fl) GsonHelper.get().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject), C434201fl.class);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.ai.aid3", "pagaidfres", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1EWE.LIZIZ(6, "AiDownloadPreviewPredictor", "解析算法推理结果失败: " + thM1869exceptionOrNullimpl);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        C434201fl c434201fl = (C434201fl) obj;
        if (c434201fl != null && (strLIZ = c434201fl.LIZ()) != null) {
            String strLIZIZ = c434201fl.LIZIZ();
            if (strLIZIZ != null) {
                f = Float.parseFloat(strLIZIZ);
            } else {
                f = 0.0f;
            }
            if (f < C19607711gm.LIZ.getValue().LJIIJ()) {
                C1EWE.LIZIZ(6, "AiDownloadPreviewPredictor", "解析算法推理结果,预测值小于配置的最小阈值");
                return;
            }
            InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
            Object obj2 = "";
            if (interfaceC19606011gV != null) {
                String str = (String) ((Map) this.LJFF.getValue()).get(strLIZ);
                if (str == null) {
                    str = "";
                }
                if (strLIZ.length() > 0) {
                    interfaceC19606011gV.setAutoIntroGameIdForPreview(strLIZ, str, this.LIZJ, this.LIZLLL, this.LJ);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("下载概率最高的游戏, id=");
                sb2.append(strLIZ);
                sb2.append(", name=");
                sb2.append(str);
                C1EWE.LIZIZ(4, "AiDownloadPreviewPredictor", StringBuilderCache.release(sb2));
            }
            Object obj3 = ((Map) this.LJFF.getValue()).get(strLIZ);
            if (obj3 != null) {
                obj2 = obj3;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("game_id", strLIZ);
            jSONObject.put("game_name", obj2);
            jSONObject.put("room_id", this.LIZJ);
            jSONObject.put("unique_key", this.LIZLLL);
            jSONObject.put("source", this.LJ);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            GameCPLogger.LIZJ("explain_card_anchor_enable_auto", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            return;
        }
        C1EWE.LIZIZ(6, "AiDownloadPreviewPredictor", "解析算法推理结果失败, gameId 为空");
    }

    public C19605911gU(String roomId, String uniqueKey, String source, List predictList, boolean z) {
        Intrinsics.checkNotNullParameter(predictList, "predictList");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = predictList;
        this.LIZIZ = z;
        this.LIZJ = roomId;
        this.LIZLLL = uniqueKey;
        this.LJ = source;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 29));
    }
}
