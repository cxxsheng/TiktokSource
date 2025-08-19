package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.fps.ImChatFpsReportSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.im.fps.ImChatFpsReportUseDropFrameExperiment;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import com.ss.android.ugc.im.performer.ImReportUseJarvisExperiment;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vDa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737950vDa extends C1737980vDd {
    public static volatile int LJIILIIL;
    public final SessionInfo LJIIJJI;
    public C1729330uzg LJIIL;

    @Override // X.C1737980vDd
    public final void LIZJ() {
        super.LIZJ();
        C1729030uzC c1729030uzC = C1729010uzA.LIZIZ;
        C1729010uzA.LIZJ = c1729030uzC;
        c1729030uzC.LIZIZ = System.currentTimeMillis();
        C1729010uzA.LIZLLL = false;
        C1738060vDl.LIZIZ = C1738060vDl.LIZ;
        C576660Mcn.LIZIZ = C576660Mcn.LIZ;
        C1729330uzg c1729330uzg = this.LJIIL;
        if (c1729330uzg != null) {
            c1729330uzg.LJIIJ = c1729330uzg.LJIIL;
            c1729330uzg.LJIIJJI = c1729330uzg.LJIILIIL;
        }
        if (ImChatFpsReportUseDropFrameExperiment.LIZ()) {
            ImDropMonitor.LJIIJ = true;
        }
    }

    @Override // X.C1737980vDd
    public final void LIZIZ() {
        super.LIZIZ();
        C1738100vDp.LIZ = false;
        C1738100vDp.LIZIZ = 0;
        C1729010uzA.LIZIZ = new C1729030uzC();
        C1729010uzA.LIZLLL = true;
        C1738060vDl.LIZ = new C1738070vDm();
        C576660Mcn.LIZ = new ArrayList();
        C1729330uzg c1729330uzg = this.LJIIL;
        if (c1729330uzg != null) {
            c1729330uzg.LJIIL = new ConcurrentHashMap<>();
            c1729330uzg.LJIILIIL = new ConcurrentHashMap<>();
        }
        if (ImChatFpsReportUseDropFrameExperiment.LIZ()) {
            List<Long> list = ImDropMonitor.LIZ;
            final SessionInfo sessionInfo = this.LJIIJJI;
            ImDropMonitor.LIZLLL(new AbstractC1738130vDs(sessionInfo) { // from class: X.0v10
                public final SessionInfo LJ;

                @Override // X.AbstractC1738130vDs
                public final void LIZ() {
                    String str;
                    super.LIZ();
                    Map<String, String> map = this.LIZIZ;
                    if (this.LJ.isThreadChat()) {
                        str = "thread";
                    } else if (ConversationExtKt.LLJJJ(this.LJ)) {
                        str = "ai_private";
                    } else if (this.LJ.isConsultChat()) {
                        str = "consult";
                    } else if (this.LJ.isSingleChat()) {
                        str = "private";
                    } else if (this.LJ.isGroupChat()) {
                        str = "group";
                    } else {
                        str = "unknown";
                    }
                    map.put("chat_type", str);
                    this.LIZIZ.put("is_in_incentive_chat", String.valueOf(C1855070yGU.LIZIZ.LIZJ().LIZLLL(this.LJ.getConversationId())));
                    this.LIZIZ.put("streak_state", String.valueOf(C20553215Nv.LIZIZ.LJIJJ(this.LJ.getConversationId()).getState()));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("message_list");
                    Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                    this.LJ = sessionInfo;
                }
            });
        }
    }

    public final void LJ() {
        this.LJ.LJIILL();
        if (ImChatFpsReportUseDropFrameExperiment.LIZ()) {
            List<Long> list = ImDropMonitor.LIZ;
            C1710930uW0.LJ.clear();
            C1738190vDy.LJ.clear();
            C1738210vE0.LIZLLL.clear();
            ((ArrayList) ImDropMonitor.LIZ).clear();
            ((ArrayList) ImDropMonitor.LIZIZ).clear();
            LinkedList<C1738210vE0> linkedList = ImDropMonitor.LIZJ;
            synchronized (linkedList) {
                linkedList.clear();
            }
            ImDropMonitor.LIZLLL = null;
            ImDropMonitor.LJ.clear();
            ImDropMonitor.LJFF.clear();
            ImDropMonitor.LJI.clear();
            ImDropMonitor.LJII = null;
            ImDropMonitor.LJIIIIZZ = 0L;
        }
    }

    public final void LIZLLL(RecyclerView recyclerView) {
        C1729330uzg c1729330uzg;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.RecycledViewPool recycledViewPool = recyclerView.getRecycledViewPool();
        if (recycledViewPool instanceof C1729330uzg) {
            c1729330uzg = (C1729330uzg) recycledViewPool;
        } else {
            c1729330uzg = null;
        }
        this.LJIIL = c1729330uzg;
    }

    @Override // X.C1737980vDd
    public final void LIZ(Map<String, String> params) {
        String conversationId;
        Map map;
        C1738180vDx c1738180vDxLIZ;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(params, "params");
        String enterFromForMob = this.LJIIJJI.getEnterFromForMob();
        if (enterFromForMob == null) {
            enterFromForMob = "";
        }
        HashMap map2 = (HashMap) params;
        map2.put("enter_from", enterFromForMob);
        map2.put("is_all_cache_size", ProfileManager.VERSION);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        map2.put("is_in_main", String.valueOf(platformAbility.getAwemeMain().isMainActivity(ActivityStack.getTopActivity())));
        Activity mainActivity = ActivityStack.getMainActivity();
        if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null) {
            map2.put("current_tab", platformAbility.getAwemeMain().J0(fragmentActivity));
        }
        map2.put("stay_time", String.valueOf(System.currentTimeMillis() - this.LJIIJJI.getMessageRelatedRecorder().getEnterTime()));
        platformAbility.getBullet().LJIILLIIL(this.LJIIJJI.getConversationId(), params);
        for (Map.Entry entry : ((LinkedHashMap) C1717280ugF.LIZIZ(String.valueOf(C1754620veT.LJ(this.LJIIJJI.getConversationId())))).entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                value = "";
            }
            map2.put(key, value);
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LJIIJJI.getConversationId());
        if (conversationLJII != null) {
            for (Map.Entry entry2 : C1717280ugF.LJ(conversationLJII).entrySet()) {
                map2.put(entry2.getKey(), entry2.getValue());
            }
        }
        if (!Intrinsics.areEqual(map2.get("is_in_service_mode"), ProfileManager.VERSION) && !Intrinsics.areEqual(map2.get("is_service_private"), ProfileManager.VERSION)) {
            String strValueOf = String.valueOf(this.LJIIJJI.getChatType());
            if (strValueOf == null) {
                strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            map2.put("chat_type", strValueOf);
        }
        SessionInfo sessionInfo = this.LJIIJJI;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        for (Map.Entry entry3 : C1711950uXe.LIZ(conversationId, null).entrySet()) {
            if (!map2.containsKey(entry3.getKey())) {
                map2.put(entry3.getKey(), entry3.getValue());
            }
        }
        for (Map.Entry entry4 : ((LinkedHashMap) C1729010uzA.LJI(C1729010uzA.LIZJ)).entrySet()) {
            if (!map2.containsKey(entry4.getKey())) {
                map2.put(entry4.getKey(), entry4.getValue());
            }
        }
        for (Map.Entry entry5 : MapsKt__MapsKt.mapOf(TuplesKt.to("execute_average", String.valueOf(C1738060vDl.LIZIZ.LIZ)), TuplesKt.to("execute_max", String.valueOf(C1738060vDl.LIZIZ.LIZIZ)), TuplesKt.to("execute_times", String.valueOf(C1738060vDl.LIZIZ.LIZJ))).entrySet()) {
            if (!map2.containsKey(entry5.getKey())) {
                map2.put(entry5.getKey(), entry5.getValue());
            }
        }
        C1729330uzg c1729330uzg = this.LJIIL;
        if (c1729330uzg != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Collection<C1729390uzm> collectionValues = c1729330uzg.LJIIJ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it = collectionValues.iterator();
            int i = 0;
            while (it.hasNext()) {
                i += ((C1729390uzm) it.next()).LIZ;
            }
            Collection<C1729390uzm> collectionValues2 = c1729330uzg.LJIIJ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
            Iterator<T> it2 = collectionValues2.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                i2 += ((C1729390uzm) it2.next()).LIZIZ;
            }
            Collection<C1729390uzm> collectionValues3 = c1729330uzg.LJIIJJI.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues3, "<get-values>(...)");
            Iterator<T> it3 = collectionValues3.iterator();
            int i3 = 0;
            while (it3.hasNext()) {
                i3 += ((C1729390uzm) it3.next()).LIZ;
            }
            Collection<C1729390uzm> collectionValues4 = c1729330uzg.LJIIJJI.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues4, "<get-values>(...)");
            Iterator<T> it4 = collectionValues4.iterator();
            int i4 = 0;
            while (it4.hasNext()) {
                i4 += ((C1729390uzm) it4.next()).LIZIZ;
            }
            int i5 = i + i2;
            if (i5 != 0) {
                linkedHashMap.put("pool_cache_hit_count", String.valueOf(i));
                linkedHashMap.put("pool_cache_miss_count", String.valueOf(i2));
                linkedHashMap.put("pool_cache_hit_rate", String.valueOf((i * 100) / i5));
            }
            int i6 = i3 + i4;
            if (i6 != 0) {
                linkedHashMap.put("nita_cache_hit_count", String.valueOf(i3));
                linkedHashMap.put("nita_cache_miss_count", String.valueOf(i4));
                linkedHashMap.put("nita_cache_hit_rate", String.valueOf((i3 * 100) / i6));
            }
            for (Map.Entry entry6 : linkedHashMap.entrySet()) {
                if (!map2.containsKey(entry6.getKey())) {
                    map2.put(entry6.getKey(), entry6.getValue());
                }
            }
        }
        List<C407210FrA> list = C576660Mcn.LIZIZ;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        long jMax = 0;
        long jMax2 = 0;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        for (C407210FrA c407210FrA : list) {
            if (Intrinsics.areEqual(c407210FrA.LIZLLL, "message_parse")) {
                long j6 = c407210FrA.LIZIZ;
                j2 += j6;
                j++;
                jMax = Math.max(j6, jMax);
                if (c407210FrA.LIZJ) {
                    j3++;
                }
            } else {
                long j7 = c407210FrA.LIZIZ;
                j5 += j7;
                j4++;
                jMax2 = Math.max(j7, jMax2);
            }
        }
        if (j > 0) {
            linkedHashMap2.put("parse_total", String.valueOf(j2));
            linkedHashMap2.put("parse_average", String.valueOf(j2 / j));
            linkedHashMap2.put("parse_max", String.valueOf(jMax));
            linkedHashMap2.put("parse_time", String.valueOf(j));
            linkedHashMap2.put("parse_cache_rate", String.valueOf((j3 * 100) / j));
        }
        if (j4 > 0) {
            linkedHashMap2.put("ref_parse_total", String.valueOf(j5));
            linkedHashMap2.put("ref_parse_average", String.valueOf(j5 / j4));
            linkedHashMap2.put("ref_parse_max", String.valueOf(jMax2));
        }
        for (Map.Entry entry7 : linkedHashMap2.entrySet()) {
            if (!map2.containsKey(entry7.getKey())) {
                map2.put(entry7.getKey(), entry7.getValue());
            }
        }
        C1738030vDi c1738030vDi = C1738040vDj.LJ;
        if (c1738030vDi != null) {
            map2.put("msg_get_count", String.valueOf(c1738030vDi.LIZJ));
            map2.put("conversation_update_count", String.valueOf(c1738030vDi.LIZ));
            map2.put("msg_update_count", String.valueOf(c1738030vDi.LIZIZ));
            map2.put("refresh_count", String.valueOf(c1738030vDi.LIZLLL));
        }
        map2.put("schedule_time_count", String.valueOf(C1738100vDp.LIZIZ));
        C1866520yYx.LIZIZ(params, this.LJFF);
        LinkedHashMap linkedHashMap3 = null;
        this.LJFF = null;
        if (ImChatFpsReportUseDropFrameExperiment.LIZ() && (c1738180vDxLIZ = ImDropMonitor.LIZ()) != null) {
            C1738180vDx.LIZJ(c1738180vDxLIZ, this.LJI);
            c1738180vDxLIZ.LIZIZ();
        }
        map2.put("playing_emoji_count", String.valueOf(LJIILIIL));
        C1866710yZG.LJFF("im_detail_fps", params);
        if (ImChatFpsReportSettings.LIZ() && (this.LJI <= ((C1738300vE9) ImChatFpsReportSettings.LIZIZ.getValue()).LIZIZ() || C522410KUa.LIZIZ(0, (String) map2.get("drop_max")) >= 5)) {
            List<Map<String, String>> listLJ = C1729010uzA.LJ();
            C1729330uzg c1729330uzg2 = this.LJIIL;
            if (c1729330uzg2 != null) {
                linkedHashMap3 = new LinkedHashMap();
                for (Map.Entry<String, C1729390uzm> entry8 : c1729330uzg2.LJIIJ.entrySet()) {
                    String key2 = entry8.getKey();
                    Object linkedHashMap4 = linkedHashMap3.get(key2);
                    if (linkedHashMap4 == null) {
                        linkedHashMap4 = new LinkedHashMap();
                        linkedHashMap3.put(key2, linkedHashMap4);
                    }
                    Map map3 = (Map) linkedHashMap4;
                    if (entry8.getValue().LIZ + entry8.getValue().LIZIZ != 0) {
                        map3.put("pool_cache_hit_count", String.valueOf(entry8.getValue().LIZ));
                        map3.put("pool_cache_miss_count", String.valueOf(entry8.getValue().LIZIZ));
                        map3.put("pool_cache_miss_rate", String.valueOf((entry8.getValue().LIZ * 100) / (entry8.getValue().LIZ + entry8.getValue().LIZIZ)));
                    }
                }
                for (Map.Entry<String, C1729390uzm> entry9 : c1729330uzg2.LJIIJJI.entrySet()) {
                    String key3 = entry9.getKey();
                    Object linkedHashMap5 = linkedHashMap3.get(key3);
                    if (linkedHashMap5 == null) {
                        linkedHashMap5 = new LinkedHashMap();
                        linkedHashMap3.put(key3, linkedHashMap5);
                    }
                    Map map4 = (Map) linkedHashMap5;
                    if (entry9.getValue().LIZ + entry9.getValue().LIZIZ != 0) {
                        map4.put("nita_cache_hit_count", String.valueOf(entry9.getValue().LIZ));
                        map4.put("nita_cache_miss_count", String.valueOf(entry9.getValue().LIZIZ));
                        map4.put("nita_cache_miss_rate", String.valueOf((entry9.getValue().LIZ * 100) / (entry9.getValue().LIZ + entry9.getValue().LIZIZ)));
                    }
                }
            }
            Iterator it5 = ((ArrayList) listLJ).iterator();
            while (it5.hasNext()) {
                Map map5 = (Map) it5.next();
                Map mutableMap = MapsKt__MapsKt.toMutableMap(map5);
                mutableMap.put("fps", String.valueOf(this.LJI));
                mutableMap.put(Scene.SCENE_SERVICE, this.LIZIZ);
                if (linkedHashMap3 != null && (map = (Map) linkedHashMap3.get(map5.get("key"))) != null) {
                    mutableMap.putAll(map);
                }
                C1866710yZG.LJFF("im_detail_fps_low_rate", mutableMap);
            }
        }
        PlatformAbility.LIZIZ.getBullet().LJFF(this.LJIIJJI.getConversationId());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1737950vDa(FpsTracer fpsTracer, SessionInfo sessionInfo) {
        C16GM c16gmLJJIJLIJ;
        Intrinsics.checkNotNullParameter(fpsTracer, "fpsTracer");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (ImReportUseJarvisExperiment.LIZIZ().LIZ() && new SecureRandom().nextInt(1000) < ImReportUseJarvisExperiment.LIZIZ().LIZLLL()) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1866480yYt perfOpt = platformAbility.getPerfOpt();
            platformAbility.getPerfOpt().LJIJJLI();
            c16gmLJJIJLIJ = perfOpt.LJJIJLIJ(10504);
        } else {
            c16gmLJJIJLIJ = null;
        }
        super(fpsTracer, "message_list", c16gmLJJIJLIJ);
        this.LJIIJJI = sessionInfo;
    }
}
