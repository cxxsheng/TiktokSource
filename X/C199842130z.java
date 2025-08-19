package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.impl.related.SmartRelatedRecommendPreloadConfig;
import com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.Calendar;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.130z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199842130z extends SmartService implements InterfaceC19961812wn {
    public static final /* synthetic */ int l = 0;
    public boolean e;
    public SmartRelatedRecommendPreloadConfig f;
    public SmartService g;
    public int h;
    public boolean i;
    public C131T j;
    public float k;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIIZ() {
        SmartService smartService = this.g;
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    public C199842130z() {
        super("smart_related_rec_preload");
        this.k = 0.5f;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService;
        if (this.i || (smartService = this.g) == null) {
            return null;
        }
        return smartService.LJII();
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.g;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        String aid;
        Object obj;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        JSONObject jSONObject = monitorData.LIZJ;
        Aweme awemeLIZ = C199875132g.LIZ(monitorData.LIZIZ);
        if (awemeLIZ != null) {
            aid = awemeLIZ.getAid();
        } else {
            aid = null;
        }
        AbstractC19939512tC abstractC19939512tCLJ = C19939612tD.LJ(aid);
        String str = "true";
        if (C19948712ug.LJ(abstractC19939512tCLJ, "title_mask_clk", 0) > 0) {
            obj = "true";
        } else {
            obj = "false";
        }
        jSONObject.put("ss_result", obj);
        JSONObject jSONObject2 = monitorData.LJFF;
        if (jSONObject2.has("threshold")) {
            double dOptDouble = jSONObject2.optDouble("threshold", 0.0d);
            double dOptDouble2 = jSONObject.optDouble("f_result", 0.0d);
            if (dOptDouble2 < dOptDouble) {
                str = "false";
            }
            jSONObject.put("s_result", str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("threshold:");
            sb.append(dOptDouble);
            sb.append(" score:");
            sb.append(dOptDouble2);
            sb.append(" s_result:");
            sb.append(jSONObject.opt("s_result"));
            StringBuilderCache.release(sb);
        }
        jSONObject2.put("title_mask_clk_btn", C19948712ug.LJ(abstractC19939512tCLJ, "title_mask_clk_btn", 0));
        return false;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, SmartInputData smartInputData, final SmartService.Callback callback) {
        SmartRelatedRecommendPreloadConfig smartRelatedRecommendPreloadConfig;
        int i;
        SmartService smartService;
        if (smartInputData != null && enable() && (smartRelatedRecommendPreloadConfig = this.f) != null) {
            PortraitFilterConfig filters = smartRelatedRecommendPreloadConfig.getFilters();
            if (filters != null) {
                PortraitFilterConfig.Companion.getClass();
                if (!C1760140vnN.LIZ(filters)) {
                    this.i = true;
                } else {
                    this.i = false;
                }
            }
            int i2 = smartRelatedRecommendPreloadConfig.skipCount;
            if (i2 > 0 && (i = this.h) < i2) {
                int i3 = i + 1;
                this.h = i3;
                if (i3 == i2 && (smartService = this.g) != null) {
                    smartService.LJIIIZ();
                }
            }
            final Map<String, Object> mapImportantMap = smartInputData.importantMap();
            SmartService smartService2 = this.g;
            if (smartService2 != null) {
                smartService2.LJIIJJI(j, smartInputData, new SmartService.Callback() { // from class: X.1311
                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                    public final void onSmartResult(SmartOutputData smartOutputData) {
                        float fLIZIZ;
                        C131T c131t;
                        Number number;
                        Object extData = null;
                        if (smartOutputData != null) {
                            extData = smartOutputData.getExtData("threshold");
                        }
                        if ((extData instanceof Number) && (number = (Number) extData) != null) {
                            fLIZIZ = number.floatValue();
                        } else {
                            Calendar calendar = C19975512z0.LIZ;
                            C199842130z c199842130z = this.LIZ;
                            fLIZIZ = C19975512z0.LIZIZ(c199842130z.f, c199842130z.k);
                        }
                        if (smartOutputData != null) {
                            smartOutputData.LIZJ().put("threshold", Float.valueOf(fLIZIZ));
                            if (smartOutputData.getValue() != null && (c131t = this.LIZ.j) != null) {
                                Map<String, Object> map = mapImportantMap;
                                ConcurrentHashMap<String, Object> concurrentHashMapLIZLLL = c131t.LIZLLL();
                                concurrentHashMapLIZLLL.put("threshold", Float.valueOf(fLIZIZ));
                                concurrentHashMapLIZLLL.put("enter_from", map.get("enter_from"));
                                concurrentHashMapLIZLLL.put("trigger_type", map.get("trigger_type"));
                                concurrentHashMapLIZLLL.put("title_spread", map.get("title_spread"));
                            }
                        }
                        SmartService.Callback callback2 = callback;
                        if (callback2 != null) {
                            callback2.onSmartResult(smartOutputData);
                        }
                    }
                });
                return;
            }
            return;
        }
        if (callback != null) {
            callback.onSmartResult(null);
        }
    }
}
