package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.sku.SkuExtraData;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DBf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339160DBf {
    public String LIZ;
    public String LIZIZ;
    public String[] LIZJ;
    public String LIZLLL;
    public Float LJ = Float.valueOf(0.0f);
    public Integer LJFF = 0;
    public String LJI;
    public String LJII;
    public Map<String, ? extends Object> LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public SkuParams LJIILIIL;

    public static C339160DBf LIZ(SkuParams oldSkuParams, String str, String skuSessionId) {
        String[] selectSkuKeys;
        Long lValueOf;
        Map<String, String> mapEmptyMap;
        String entranceInfo;
        JSONObject jSONObjectLJIJI;
        Intrinsics.checkNotNullParameter(oldSkuParams, "oldSkuParams");
        Intrinsics.checkNotNullParameter(skuSessionId, "skuSessionId");
        C339160DBf c339160DBf = new C339160DBf();
        c339160DBf.LIZ = str;
        c339160DBf.LIZIZ = String.valueOf(oldSkuParams.getActionType());
        SkuRestoreState skuState = oldSkuParams.getSkuState();
        String transitionTrackerData = null;
        if (skuState != null) {
            selectSkuKeys = skuState.getSelectSkuKeys();
        } else {
            selectSkuKeys = null;
        }
        c339160DBf.LIZJ = selectSkuKeys;
        SkuRestoreState skuState2 = oldSkuParams.getSkuState();
        if (skuState2 != null) {
            lValueOf = Long.valueOf(skuState2.getProductCount());
        } else {
            lValueOf = null;
        }
        c339160DBf.LIZLLL = String.valueOf(lValueOf);
        c339160DBf.LJ = Float.valueOf(oldSkuParams.getMaskAlpha());
        c339160DBf.LJFF = Integer.valueOf(oldSkuParams.getAddToastType());
        c339160DBf.LJI = skuSessionId;
        try {
            if (C339210DBk.LJFF()) {
                mapEmptyMap = MapsKt__MapsKt.toMutableMap(oldSkuParams.getEventParams());
                Gson gson = new Gson();
                SkuExtraData skuExtraData = oldSkuParams.getSkuExtraData();
                if (skuExtraData != null) {
                    transitionTrackerData = skuExtraData.getTransitionTrackerData();
                }
                Map<? extends String, ? extends String> map = (Map) gson.fromJson(transitionTrackerData, new TypeToken<Map<String, ? extends Object>>() { // from class: X.01Sh
                }.getType());
                if (map != null) {
                    mapEmptyMap.putAll(map);
                }
                if (C339210DBk.LJ()) {
                    mapEmptyMap.remove("entrance_info");
                }
            } else {
                mapEmptyMap = oldSkuParams.getEventParams();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.ut.pur.mo.ecm29", "gtracli", "java/lang/Exception", ProfileManager.VERSION);
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        c339160DBf.LJIIIIZZ = mapEmptyMap;
        c339160DBf.LJIIJ = oldSkuParams.getH5Url();
        c339160DBf.LJIIJJI = oldSkuParams.getTrackExtra();
        c339160DBf.LJIIL = String.valueOf(System.currentTimeMillis());
        c339160DBf.LJII = oldSkuParams.getEventParams().get("entrance_info");
        if (!C339210DBk.LJFF() || (jSONObjectLJIJI = C337620D5h.LJIJI(oldSkuParams.getEventParams().get("entrance_info"))) == null) {
            entranceInfo = oldSkuParams.getEntranceInfo();
        } else {
            JSONObject jSONObjectLJIJI2 = C337620D5h.LJIJI(oldSkuParams.getEntranceInfo());
            if (jSONObjectLJIJI2 != null) {
                try {
                    C0NYP.LIZIZ(jSONObjectLJIJI, jSONObjectLJIJI2, true);
                    entranceInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIJI);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.sh.anc.ut.pur.mo.ecm29", "getApiSkuEntranceInfo", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e2);
                    entranceInfo = oldSkuParams.getEntranceInfo();
                }
            } else {
                entranceInfo = oldSkuParams.getEventParams().get("entrance_info");
            }
        }
        c339160DBf.LJIIIZ = entranceInfo;
        c339160DBf.LJIILIIL = oldSkuParams;
        return c339160DBf;
    }
}
