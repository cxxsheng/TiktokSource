package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.infra.FeatureLiveEcomTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.12tc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19942112tc extends C19948612uf implements InterfaceC19936012sd {
    public static final C19942112tc b = new C19942112tc();
    public static boolean c = true;

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureLiveEcomTypeConfig fTypeLiveEcom;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeLiveEcom = features.getFTypeLiveEcom()) != null && fTypeLiveEcom.getEnable()) {
            C19942412tf.LJIIJ = true;
            if (c) {
                c = false;
                C595102Dq.LIZ().LJIIJ(C19955712vo.a);
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener("app_enter_background", b);
            }
        }
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        new C19948612uf() { // from class: X.12vn
            /* JADX WARN: Removed duplicated region for block: B:76:0x0569  */
            @Override // X.C19948612uf
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL(com.ss.ugc.clientai.core.api.SmartServiceConfig r39, com.ss.ugc.clientai.core.api.SmartInputData r40) {
                /*
                    Method dump skipped, instructions count: 2014
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19955612vn.LIZLLL(com.ss.ugc.clientai.core.api.SmartServiceConfig, com.ss.ugc.clientai.core.api.SmartInputData):void");
            }
        }.LIZLLL(config, inputData);
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "app_enter_background")) {
            C19942312te c19942312te = C19942412tf.LJII;
            if (C19942412tf.LJIIJ && C19942212td.LIZIZ && System.currentTimeMillis() - 0 >= PageSessionHandleDelay.DEFAULT) {
                C19935612sZ c19935612sZ = C19942412tf.LJIIIZ;
                if (c19935612sZ.LIZ.size() != C19942212td.LIZ) {
                    C19942212td.LIZ = c19935612sZ.LIZ.size();
                    try {
                        ArrayList<String> arrayListLIZJ = c19935612sZ.LIZJ(10, null, false);
                        JSONObject jSONObject = new JSONObject();
                        JSONObject jSONObject2 = new JSONObject();
                        JSONArray jSONArray = new JSONArray();
                        Iterator<String> it = arrayListLIZJ.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            String next = it.next();
                            if (next != null) {
                                C19942312te c19942312te2 = C19942412tf.LJII;
                                C19942412tf c19942412tfLIZ = C19942312te.LIZ(next);
                                if (c19942412tfLIZ != null) {
                                    Intrinsics.checkNotNullParameter(c19942312te2, "<this>");
                                    jSONObject2.put(next, c19942412tfLIZ.LJIIIIZZ());
                                    jSONArray.put(next);
                                }
                            }
                        }
                        jSONObject.put("keys", jSONArray);
                        jSONObject.put("map", jSONObject2);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        C199926134f.LJIILIIL("f_live_ecom_save_content", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("saveContent rangeInfoList:");
                        sb.append(arrayListLIZJ);
                        sb.append(" saveJson:");
                        sb.append(jSONObject);
                        StringBuilderCache.release(sb);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.fea.pro16.eco.eco16", "sacon2", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }
    }
}
