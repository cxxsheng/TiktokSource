package Y;

import X.AnonymousClass1208;
import X.C0AED;
import X.C19605911gU;
import X.C19606211gX;
import X.C19606711gc;
import X.C19607711gm;
import X.C19607811gn;
import X.C1EWE;
import X.C646030PFm;
import X.InterfaceC19606011gV;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.ai.AiDownloadPredictor;
import com.bytedance.android.gamecp.business.download.ai.AiDownloadPreviewPredictor;
import com.bytedance.android.gamecp.business.download.ai.AiUserPortraitUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.downloadlib.utils.ToolUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS613S0200000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AActionS207S0300000_39 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.functions.Action
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public static final void run$1(AActionS207S0300000_39 aActionS207S0300000_39) throws JSONException {
        Integer numValueOf;
        Long lValueOf;
        long jLongValue;
        Long roomId;
        String str;
        AiDownloadPreviewPredictor aiDownloadPreviewPredictor = (AiDownloadPreviewPredictor) aActionS207S0300000_39.l0;
        List<? extends C0AED> list = (List) aActionS207S0300000_39.l1;
        Map map = (Map) aActionS207S0300000_39.l2;
        aiDownloadPreviewPredictor.getClass();
        if (!C19606711gc.LIZ(true)) {
            ArrayList arrayList = new ArrayList();
            for (C0AED c0aed : list) {
                if (!map.containsKey(c0aed.c)) {
                    arrayList.add(c0aed);
                }
            }
            list = arrayList;
        }
        AiDownloadPreviewPredictor aiDownloadPreviewPredictor2 = (AiDownloadPreviewPredictor) aActionS207S0300000_39.l0;
        Map map2 = (Map) aActionS207S0300000_39.l2;
        aiDownloadPreviewPredictor2.getClass();
        Iterator it = list.iterator();
        while (true) {
            String str2 = "";
            if (!it.hasNext()) {
                break;
            }
            C0AED c0aed2 = (C0AED) it.next();
            String str3 = c0aed2.c;
            if (str3 != null) {
                str2 = str3;
            }
            C0AED c0aed3 = (C0AED) map2.get(str2);
            if (c0aed3 == null || (str = c0aed3.b) == null) {
                str = "download";
            }
            c0aed2.b = str;
        }
        JSONObject jSONObjectLIZ = ((AiDownloadPreviewPredictor) aActionS207S0300000_39.l0).LIZ(list);
        ((ArrayList) ((AiDownloadPreviewPredictor) aActionS207S0300000_39.l0).l).clear();
        AiDownloadPreviewPredictor aiDownloadPreviewPredictor3 = (AiDownloadPreviewPredictor) aActionS207S0300000_39.l0;
        for (C0AED c0aed4 : list) {
            List<String> list2 = aiDownloadPreviewPredictor3.l;
            String str4 = c0aed4.c;
            if (str4 == null) {
                str4 = "";
            }
            ((ArrayList) list2).add(str4);
        }
        if (list.isEmpty()) {
            C1EWE.LIZIZ(6, "AiDownloadPreviewPredictor", "游戏已经全部下载，不进行下载预测");
            ((AiDownloadPreviewPredictor) aActionS207S0300000_39.l0).LIZJ();
            return;
        }
        Room roomLIZIZ = ((AiDownloadPreviewPredictor) aActionS207S0300000_39.l0).LIZIZ();
        String ownerUserId = null;
        if (roomLIZIZ != null) {
            numValueOf = Integer.valueOf(roomLIZIZ.getUserCount());
        } else {
            numValueOf = null;
        }
        jSONObjectLIZ.put("g_game_promote_room_audience_num", numValueOf);
        if (roomLIZIZ != null) {
            lValueOf = Long.valueOf(roomLIZIZ.getDiggCount());
        } else {
            lValueOf = null;
        }
        jSONObjectLIZ.put("g_game_promote_room_likes_num", lValueOf);
        if (roomLIZIZ != null && (roomId = roomLIZIZ.getRoomId()) != null) {
            jLongValue = roomId.longValue();
        } else {
            jLongValue = 0;
        }
        jSONObjectLIZ.put("room_id", jLongValue);
        if (roomLIZIZ != null) {
            ownerUserId = roomLIZIZ.getOwnerUserId();
        }
        jSONObjectLIZ.put("anchor_id", ownerUserId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("传递给端模型的 JSON：");
        sb.append(jSONObjectLIZ);
        C1EWE.LIZIZ(4, "AiDownloadPreviewPredictor", StringBuilderCache.release(sb));
        AiDownloadPreviewPredictor aiDownloadPreviewPredictor4 = (AiDownloadPreviewPredictor) aActionS207S0300000_39.l0;
        if (aiDownloadPreviewPredictor4.f == null) {
            AiDownloadPreviewPredictor aiDownloadPreviewPredictor5 = (AiDownloadPreviewPredictor) aActionS207S0300000_39.l0;
            aiDownloadPreviewPredictor4.f = new C19605911gU(aiDownloadPreviewPredictor5.b, aiDownloadPreviewPredictor5.c, aiDownloadPreviewPredictor5.d, list, aiDownloadPreviewPredictor5.g);
        }
        AiDownloadPreviewPredictor aiDownloadPreviewPredictor6 = (AiDownloadPreviewPredictor) aActionS207S0300000_39.l0;
        C19605911gU c19605911gU = aiDownloadPreviewPredictor6.f;
        if (c19605911gU != null) {
            if (aiDownloadPreviewPredictor6.i) {
                aiDownloadPreviewPredictor6.i = false;
                aiDownloadPreviewPredictor6.h = true;
            }
            if (HostProxy.getHostService().getHostBusiness().isEnablePersonalRecommend()) {
                JSONObject jSONObject = AiUserPortraitUtils.LIZ;
                Disposable disposableLIZ = AiUserPortraitUtils.LIZ(3, jSONObjectLIZ, new ALambdaS510S0200000_37(jSONObjectLIZ, c19605911gU, 8), new ALambdaS613S0200000_37(jSONObjectLIZ, c19605911gU, 2));
                if (disposableLIZ != null) {
                    AnonymousClass1208.LIZ(disposableLIZ, aiDownloadPreviewPredictor6.e);
                }
            } else {
                HostProxy.getHostService().getAiService().LJL(jSONObjectLIZ, c19605911gU);
            }
            aiDownloadPreviewPredictor6.j.postDelayed(aiDownloadPreviewPredictor6.k, (long) (C19607711gm.LIZ.getValue().LJIIIZ() * 60 * 1000));
        }
    }

    public static final void run$0(AActionS207S0300000_39 aActionS207S0300000_39) throws JSONException {
        String str;
        AiDownloadPredictor aiDownloadPredictor = (AiDownloadPredictor) aActionS207S0300000_39.l0;
        List<? extends C0AED> list = (List) aActionS207S0300000_39.l1;
        Map map = (Map) aActionS207S0300000_39.l2;
        aiDownloadPredictor.getClass();
        if (!C19606711gc.LIZ(false)) {
            ArrayList arrayList = new ArrayList();
            for (C0AED c0aed : list) {
                if (!map.containsKey(c0aed.c)) {
                    arrayList.add(c0aed);
                }
            }
            list = arrayList;
        }
        AiDownloadPredictor aiDownloadPredictor2 = (AiDownloadPredictor) aActionS207S0300000_39.l0;
        Map map2 = (Map) aActionS207S0300000_39.l2;
        aiDownloadPredictor2.getClass();
        for (C0AED c0aed2 : list) {
            if (map2.get(c0aed2.c) == null && ToolUtils.isInstalledApp(aiDownloadPredictor2.a, c0aed2.p)) {
                c0aed2.b = "launch";
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fillWithDownloadStatus localMap 为空, 手动判断是否安装, 游戏下载状态 = ");
                sb.append(c0aed2.b);
                GameCPLogger.LIZ("AiDownloadPredictor", StringBuilderCache.release(sb));
            } else {
                C0AED c0aed3 = (C0AED) map2.get(c0aed2.c);
                if (c0aed3 == null || (str = c0aed3.b) == null) {
                    str = "download";
                }
                c0aed2.b = str;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fillWithDownloadStatus localMap 不为空 游戏下载状态 = ");
                sb2.append(c0aed2.b);
                GameCPLogger.LIZ("AiDownloadPredictor", StringBuilderCache.release(sb2));
            }
        }
        JSONObject jSONObjectLIZ = ((AiDownloadPredictor) aActionS207S0300000_39.l0).LIZ(list);
        ((ArrayList) ((AiDownloadPredictor) aActionS207S0300000_39.l0).p).clear();
        AiDownloadPredictor aiDownloadPredictor3 = (AiDownloadPredictor) aActionS207S0300000_39.l0;
        for (C0AED c0aed4 : list) {
            List<String> list2 = aiDownloadPredictor3.p;
            String str2 = c0aed4.c;
            if (str2 == null) {
                str2 = "";
            }
            ((ArrayList) list2).add(str2);
        }
        JSONObject jSONObject = new JSONObject();
        ((AiDownloadPredictor) aActionS207S0300000_39.l0).getClass();
        jSONObject.put("user_id", HostProxy.getHostService().getUserService().getCurrentUser().getId());
        jSONObject.put("list_size", list.size());
        jSONObject.put("predict_list", jSONObjectLIZ);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        GameCPLogger.LIZJ("explain_card_calculate_trigger_predict", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (list.isEmpty()) {
            ((AiDownloadPredictor) aActionS207S0300000_39.l0).LJII();
            return;
        }
        AiDownloadPredictor aiDownloadPredictor4 = (AiDownloadPredictor) aActionS207S0300000_39.l0;
        if (aiDownloadPredictor4.f == null) {
            aiDownloadPredictor4.f = new C19606211gX(list, ((AiDownloadPredictor) aActionS207S0300000_39.l0).h);
        }
        AiDownloadPredictor aiDownloadPredictor5 = (AiDownloadPredictor) aActionS207S0300000_39.l0;
        C19606211gX c19606211gX = aiDownloadPredictor5.f;
        if (c19606211gX != null) {
            long j = aiDownloadPredictor5.g;
            c19606211gX.LIZLLL = j;
            InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
            if (interfaceC19606011gV != null) {
                interfaceC19606011gV.reportAiTaskEvent(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "start"), TuplesKt.to("timeInterval", String.valueOf(j))));
            }
            InterfaceC19606011gV interfaceC19606011gV2 = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
            if (interfaceC19606011gV2 != null) {
                interfaceC19606011gV2.reportFullLinkEvent(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "ai invoke"), TuplesKt.to("from", "android"), TuplesKt.to("time_interval", String.valueOf(j))));
            }
            if (aiDownloadPredictor5.j) {
                aiDownloadPredictor5.j = false;
                aiDownloadPredictor5.i = true;
            }
            if (HostProxy.getHostService().getHostBusiness().isEnablePersonalRecommend()) {
                JSONObject jSONObject2 = AiUserPortraitUtils.LIZ;
                Disposable disposableLIZ = AiUserPortraitUtils.LIZ(1, jSONObjectLIZ, new ALambdaS510S0200000_37(jSONObjectLIZ, c19606211gX, 7), new ALambdaS613S0200000_37(jSONObjectLIZ, c19606211gX, 1));
                if (disposableLIZ != null) {
                    AnonymousClass1208.LIZ(disposableLIZ, aiDownloadPredictor5.e);
                }
            } else {
                HostProxy.getHostService().getAiService().LJL(jSONObjectLIZ, c19606211gX);
            }
            long jLJIILIIL = (long) (C19607811gn.LIZ.getValue().LJIILIIL() * 60 * 1000);
            aiDownloadPredictor5.g = jLJIILIIL / 1000;
            aiDownloadPredictor5.f5393m.postDelayed(aiDownloadPredictor5.n, jLJIILIIL);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AActionS207S0300000_39(Object obj, AiDownloadPredictor aiDownloadPredictor, List<C0AED> list, Map<String, C0AED> map) {
        this.$t = map;
        this.l0 = obj;
        this.l1 = aiDownloadPredictor;
        this.l2 = list;
    }
}
