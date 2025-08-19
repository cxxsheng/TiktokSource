package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.abtest.IMFakeNetReportSettings;
import com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor;
import com.ss.android.ugc.aweme.im.sdk.chat.net.ExamReportApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareVideoTaskManager;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vdr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1754240vdr implements InterfaceC1739030vFK {
    public long LIZ;

    @Override // X.InterfaceC1739030vFK
    public final void LIZJ() {
        this.LIZ = System.currentTimeMillis();
    }

    public final void LJIILL() {
        C1754210vdo c1754210vdo;
        MessageListPerfMonitor messageListPerfMonitor = MessageListPerfMonitor.LIZ;
        if (Intrinsics.areEqual("ws_connect", MessageListPerfMonitor.LJIIIIZZ) && (c1754210vdo = MessageListPerfMonitor.LIZIZ.get(MessageListPerfMonitor.LJIILJJIL(messageListPerfMonitor))) != null) {
            c1754210vdo.LJIJI = true;
        }
    }

    @Override // X.InterfaceC1739030vFK
    public final void LIZLLL() {
        if (((Boolean) IMFakeNetReportSettings.LIZ.getValue()).booleanValue()) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1856270yIQ settings = platformAbility.getSettings();
            platformAbility.getSettings().LJII();
            if (settings.LJFF("key_switch_net_permission_r") == 1) {
                C1866710yZG.LJFF("im_fake_net_switch", new LinkedHashMap());
            }
        }
    }

    @Override // X.InterfaceC1739030vFK
    public final void LJIIJ(Message message) {
        if (message != null) {
            C1724700usD.LJIIL(message);
        }
    }

    @Override // X.InterfaceC1739030vFK
    public final InterfaceC1711900uXZ LJFF(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        return C1754270vdu.LIZIZ().LJFF(cid);
    }

    @Override // X.InterfaceC1739030vFK
    public final InterfaceC396210FYq LJII(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        return C1754270vdu.LIZIZ().LJII(cid);
    }

    @Override // X.InterfaceC1739030vFK
    public final void LJIIIZ(Map<String, String> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (this.LIZ > 0) {
            linkedHashMap.put("duration", String.valueOf(System.currentTimeMillis() - this.LIZ));
        }
        linkedHashMap.putAll(map);
        C1866710yZG.LJFF("exit_homepage_message", linkedHashMap);
    }

    @Override // X.InterfaceC1739030vFK
    public final void LJ(String str, boolean z) {
        C531270Klm.LJ(str, z);
    }

    public final void LJIIL(Aweme aweme, AbstractC20793016Ib abstractC20793016Ib) {
        PlatformAbility.LIZIZ.getLegacy().LJIJ(aweme, abstractC20793016Ib);
    }

    public final void LJIILIIL(Aweme aweme, Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (C559640LqR.LIZIZ(aweme)) {
            map.put("is_chat_feed", ProfileManager.VERSION);
        } else {
            map.put("is_chat_feed", "0");
        }
    }

    public final void LJIILJJIL(Map map, SharePackage sharePackage) {
        ShareVideoTaskManager shareVideoTaskManagerLJLJJI = IMInternalProxy.get().getShareService().LJLJJI();
        if (shareVideoTaskManagerLJLJJI != null) {
            shareVideoTaskManagerLJLJJI.LIZIZ(sharePackage, map);
        }
    }

    @Override // X.InterfaceC1739030vFK
    public final boolean LIZIZ(String id, String title) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        ConcurrentHashMap<String, Boolean> concurrentHashMap = SessionPageEventUtils.LIZ;
        String strLIZ = SessionPageEventUtils.LIZ("message_move_notice_show", id);
        if (!SessionPageEventUtils.LIZIZ(strLIZ)) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("card_name", title);
            C1866710yZG.LJFF("message_move_notice_show", c1849320y7D.builder());
            SessionPageEventUtils.LJIILLIIL(strLIZ);
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0uWo] */
    @Override // X.InterfaceC1739030vFK
    public final C1711430uWo LIZ(String eventName, String enterFrom, String str) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new IMMobEvent(eventName, enterFrom, str) { // from class: X.0uWo
            public final List<String> LJI;

            @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727300uwP
            public final List<String> LIZIZ() {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(CollectionsKt__CollectionsKt.emptyList());
                List<String> list = this.LJI;
                if (list != null) {
                    arrayList.addAll(list);
                }
                return arrayList;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(eventName, enterFrom, str);
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                this.LJI = null;
            }
        };
    }

    @Override // X.InterfaceC1739030vFK
    public final void LJIIIIZZ(int i, String str, String str2) {
        String str3 = C1848800y6N.LIZ;
        Integer numValueOf = Integer.valueOf(i);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("name", str);
        c1849320y7D.LJI(numValueOf, "final_status");
        c1849320y7D.LJJIFFI("error_msg", str2);
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, "interactive_resource");
        C1866710yZG.LJFF("im_emoticon_network_interactive", c1849320y7D.builder());
    }

    @Override // X.InterfaceC1739030vFK
    public final void LJI(String str, String errMsg, String enterFrom, boolean z) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C531270Klm.LJFF(errMsg, enterFrom);
    }

    public final void LJIIZILJ(String str, String str2, String str3, String str4) {
        HashMap map = new HashMap();
        map.put("enter_from", str3);
        map.put("log_pb", str4);
        C1866710yZG.LJFF("unblock", map);
        C1854620yFl c1854620yFl = (C1854620yFl) C1866710yZG.LJ();
        c1854620yFl.LIZ.setEventName("unblock");
        c1854620yFl.LIZ.setLabelName(str);
        c1854620yFl.LIZ.setValue(str2);
        C1866710yZG.onEvent(c1854620yFl);
    }

    public final void LJIILLIIL(int i, String str, String str2, String str3, String str4) {
        JSONObject jSONObject;
        Integer numValueOf = Integer.valueOf(i);
        HashMap map = new HashMap();
        map.put("enter_from", str3);
        map.put("log_pb", str4);
        map.put("status", numValueOf.toString());
        C1866710yZG.LJFF("block", map);
        if (!TextUtils.isEmpty(str3)) {
            jSONObject = new JSONObject();
            try {
                jSONObject.put("enter_from", str3);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.Logger", "block", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            jSONObject = null;
        }
        C1854620yFl c1854620yFl = (C1854620yFl) C1866710yZG.LJ();
        c1854620yFl.LIZ.setEventName("block");
        c1854620yFl.LIZ.setLabelName(str);
        c1854620yFl.LIZ.setValue(str2);
        c1854620yFl.LIZ.setJsonObject(jSONObject);
        C1866710yZG.onEvent(c1854620yFl);
    }

    @Override // X.InterfaceC1739030vFK
    public final void LJIIJJI(int i, int i2, int i3, String str, boolean z) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJIL(z ? 1 : 0, "is_pass");
        C1866710yZG.LJFF("im_block_finish", c1849320y7D.builder());
        if (i3 == 1) {
            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append('_');
            sb.append(i2);
            String strRelease = StringBuilderCache.release(sb);
            Keva keva = c1754050vdYLJ.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key_im_exam_answer_count");
            sb2.append(strRelease);
            keva.storeInt(StringBuilderCache.release(sb2), c1754050vdYLJ.LJJ(strRelease) + 1);
            ExamReportApi.LIZ.getClass();
            ExamReportApi.Companion.LIZIZ(i, i2, i3, z ? 1 : 0);
            if (!z) {
                return;
            }
        } else {
            C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
            String strValueOf = String.valueOf(i);
            Keva keva2 = c1754050vdYLJ2.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("key_im_exam_answer_count");
            sb3.append(strValueOf);
            keva2.storeInt(StringBuilderCache.release(sb3), c1754050vdYLJ2.LJJ(strValueOf) + 1);
            if (!z) {
                return;
            }
            ExamReportApi.LIZ.getClass();
            ExamReportApi.Companion.LIZIZ(i, i2, i3, z ? 1 : 0);
        }
        C1754050vdY.LJ().LJJZZI(i3, i, -1L);
    }

    public final void LJIJ(String str, boolean z, String str2, String str3, String str4, String str5, Map map) {
        String str6;
        if (z) {
            str6 = "success";
        } else {
            str6 = "failure";
        }
        C1848800y6N.LJJIJ(str, str6, str2, str3, null, null, str4, str5, null, null, null, null, map, 63488);
    }
}
