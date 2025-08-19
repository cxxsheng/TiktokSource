package X;

import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0GHV, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GHV {
    public final List<UrlModel> LIZ;
    public final Effect LIZIZ;
    public C0GHW LIZJ = new C0GHW();

    public final void LIZ(JSONObject jSONObject) {
        boolean z;
        List<com.ss.android.ugc.effectmanager.common.model.UrlModel> covers;
        com.ss.android.ugc.effectmanager.common.model.UrlModel urlModel;
        C0GHW c0ghw = this.LIZJ;
        String strOptString = jSONObject.optString("model_id");
        if (strOptString == null) {
            strOptString = "";
        }
        c0ghw.getClass();
        c0ghw.LIZ = strOptString;
        this.LIZJ.LIZJ = jSONObject.optBoolean("need_generate_sticker");
        C0GHW c0ghw2 = this.LIZJ;
        String strOptString2 = jSONObject.optString("id");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        c0ghw2.getClass();
        c0ghw2.LIZIZ = strOptString2;
        this.LIZJ.LJII = Boolean.valueOf(jSONObject.optBoolean("is_ugc_lora"));
        this.LIZJ.LJI = jSONObject.optString("lora_resource_type");
        String strOptString3 = jSONObject.optString("loki_param_str");
        Intrinsics.checkNotNull(strOptString3);
        if (strOptString3.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        List<String> url_list = null;
        if (!z) {
            String strOptString4 = new JSONObject(strOptString3).optString("ReferenceImageInfo");
            this.LIZJ.LJFF = strOptString4;
            Intrinsics.checkNotNull(strOptString4);
            try {
                JSONArray jSONArray = new JSONArray(strOptString4);
                ArrayList arrayList = new ArrayList();
                Effect effect = this.LIZIZ;
                if (effect != null && (covers = effect.getCovers()) != null && (urlModel = (com.ss.android.ugc.effectmanager.common.model.UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) covers)) != null) {
                    url_list = urlModel.getUrl_list();
                }
                KtSafeMethodExtensionKt.forEach(jSONArray, new ALambdaS232S0300000_9(this, (C0GHV) url_list, (List<String>) arrayList, (List<AigcRefImageResource>) 40));
                this.LIZJ.LJIIIIZZ = arrayList;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.qu.retry.dat.ReqJsonParser", "parseReferenceImageInfo", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("effect_ugc_extra");
        if (jSONObjectOptJSONObject != null) {
            String strOptString5 = jSONObjectOptJSONObject.optString("ugc_prompt");
            if (StringExtKt.isNotNullOrEmpty(strOptString5) && strOptString5 != null) {
                C0GHW c0ghw3 = this.LIZJ;
                List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strOptString5, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                c0ghw3.getClass();
                Intrinsics.checkNotNullParameter(listSplit$default, "<set-?>");
                c0ghw3.LIZLLL = listSplit$default;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("ugc_tags");
            if (jSONObjectOptJSONObject2 != null) {
                this.LIZJ.LJ = (LoraUgcPrompt) GsonProtectorUtils.fromJson(GsonUtil.getGson(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2), LoraUgcPrompt.class);
            }
        }
        this.LIZJ.LJIIIZ = jSONObject.optString("regenerate_last_task_id");
    }

    public C0GHV(Effect effect, List list, String str) {
        this.LIZ = list;
        this.LIZIZ = effect;
    }
}
