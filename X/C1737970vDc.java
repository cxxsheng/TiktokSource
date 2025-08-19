package X;

import Y.ACallableS421S0100000_34;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.fps.ImChatFpsReportSettings;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImChatFpsThreshold;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0vDc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737970vDc {
    public final C1281970jM8 LIZ;
    public final C1281950jM6 LIZIZ;
    public double LIZJ;
    public boolean LIZLLL;

    public C1737970vDc() {
        C1281970jM8 c1281970jM8 = new C1281970jM8();
        c1281970jM8.LIZJ = true;
        this.LIZ = c1281970jM8;
        C1281950jM6 c1281950jM6LIZ = C1282060jMH.LIZ(C1740710vI2.LIZJ());
        c1281950jM6LIZ.LJJI(c1281970jM8);
        this.LIZIZ = c1281950jM6LIZ;
        this.LIZJ = -1.0d;
        ImTask.callInBackground("ImChatFpsHelper_init", new ACallableS421S0100000_34(this, 55));
    }

    public static void LIZ(final C1737970vDc c1737970vDc, final JSONObject jsonObject, final String scene, final SessionInfo sessionInfo, int i, boolean z, int i2) {
        final boolean z2 = z;
        final int i3 = i;
        if ((i2 & 8) != 0) {
            i3 = 0;
        }
        if ((i2 & 16) != 0) {
            z2 = false;
        }
        c1737970vDc.getClass();
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        ImTask.callInBackground("ImChatFpsHelper_calculateAndMob", new Callable() { // from class: X.0vDb
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final Object call() throws NumberFormatException {
                String strValueOf;
                FragmentActivity fragmentActivity;
                C1737970vDc c1737970vDc2 = this.a;
                JSONObject jSONObject = jsonObject;
                String str = scene;
                int i4 = i3;
                SessionInfo sessionInfo2 = sessionInfo;
                boolean z3 = z2;
                c1737970vDc2.getClass();
                Iterator<String> itKeys = jSONObject.keys();
                if (itKeys != null) {
                    int i5 = 0;
                    int i6 = 0;
                    int i7 = 0;
                    int i8 = 0;
                    int i9 = 0;
                    int i10 = 0;
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Intrinsics.checkNotNull(next);
                        int i11 = Integer.parseInt(next);
                        int iOptInt = jSONObject.optInt(next);
                        if (iOptInt > 0) {
                            if (i7 < i11) {
                                i7 = i11;
                            }
                            if (i11 >= 3) {
                                if (i11 < 7) {
                                    i10++;
                                } else {
                                    i9++;
                                }
                            } else {
                                if (i11 != 0) {
                                }
                                i8 += iOptInt;
                            }
                            C961210b0m c961210b0m = (C961210b0m) ImChatFpsThreshold.LIZIZ.getValue();
                            if (c961210b0m == null) {
                                c961210b0m = ImChatFpsThreshold.LIZ;
                            }
                            if (i11 < c961210b0m.LIZIZ()) {
                                i5 += iOptInt;
                            } else {
                                i6 += iOptInt;
                            }
                            i8 += iOptInt;
                        }
                    }
                    long j = DeviceInfo.LJIIL(C1740710vI2.LIZJ()).LIZIZ;
                    long j2 = DeviceInfo.LJIIL(C1740710vI2.LIZJ()).LIZ;
                    int i12 = i5 + i6;
                    if (i12 == 0) {
                        i12 = 1;
                    }
                    c1737970vDc2.LIZIZ.LJJI(c1737970vDc2.LIZ);
                    c1737970vDc2.LIZIZ.LJIIJJI();
                    HashMap map = new HashMap();
                    map.put(Scene.SCENE_SERVICE, str);
                    float f = i12;
                    float f2 = i8;
                    map.put("lost_rate", String.valueOf(f / f2));
                    float f3 = i6;
                    map.put("serious_rate", String.valueOf(f3 / f2));
                    map.put("serious_prop", String.valueOf(f3 / f));
                    map.put("drop_max", String.valueOf(i7));
                    map.put("cpu_rate", String.valueOf(c1737970vDc2.LIZIZ.LJIIL()));
                    map.put("memory_rate", String.valueOf((j2 - j) / j2));
                    map.put("message_size", String.valueOf(i4));
                    String strValueOf2 = String.valueOf(sessionInfo2.getFromHalfScreen());
                    if (strValueOf2 == null) {
                        strValueOf2 = "false";
                    }
                    map.put("is_half", strValueOf2);
                    double d = c1737970vDc2.LIZJ;
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    platformAbility.getPerfOpt().LJIIJJI();
                    if (d > 60) {
                        strValueOf = "60";
                    } else {
                        strValueOf = String.valueOf(((int) (c1737970vDc2.LIZJ * 100)) / 100.0d);
                    }
                    map.put("ui_fps", strValueOf);
                    map.put("drop7", String.valueOf(i9));
                    map.put("drop3", String.valueOf(i10));
                    String enterFromForMob = sessionInfo2.getEnterFromForMob();
                    if (enterFromForMob == null) {
                        enterFromForMob = "";
                    }
                    map.put("enter_from", enterFromForMob);
                    map.put("is_all_cache_size", ProfileManager.VERSION);
                    map.put("is_in_main", String.valueOf(platformAbility.getAwemeMain().isMainActivity(ActivityStack.getTopActivity())));
                    Activity mainActivity = ActivityStack.getMainActivity();
                    if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null) {
                        map.put("current_tab", platformAbility.getAwemeMain().J0(fragmentActivity));
                    }
                    platformAbility.getBullet().LJIILLIIL(sessionInfo2.getConversationId(), map);
                    for (Map.Entry entry : ((LinkedHashMap) C1717280ugF.LIZIZ(String.valueOf(C1754620veT.LJ(sessionInfo2.getConversationId())))).entrySet()) {
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        if (value == null) {
                            value = "";
                        }
                        map.put(key, value);
                    }
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo2.getConversationId());
                    if (conversationLJII != null) {
                        for (Map.Entry entry2 : C1717280ugF.LJ(conversationLJII).entrySet()) {
                            map.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    if (!Intrinsics.areEqual(map.get("is_in_service_mode"), ProfileManager.VERSION) && !Intrinsics.areEqual(map.get("is_service_private"), ProfileManager.VERSION)) {
                        String strValueOf3 = String.valueOf(sessionInfo2.getChatType());
                        if (strValueOf3 == null) {
                            strValueOf3 = GeckoXAdapter.INVALID_BUCKET_ID;
                        }
                        map.put("chat_type", strValueOf3);
                    }
                    for (Map.Entry entry3 : C1711950uXe.LIZ(sessionInfo2.getConversationId(), null).entrySet()) {
                        if (!map.containsKey(entry3.getKey())) {
                            map.put(entry3.getKey(), entry3.getValue());
                        }
                    }
                    for (Map.Entry entry4 : ((LinkedHashMap) C1729010uzA.LJI(C1729010uzA.LIZJ)).entrySet()) {
                        if (!map.containsKey(entry4.getKey())) {
                            map.put(entry4.getKey(), entry4.getValue());
                        }
                    }
                    C1738030vDi c1738030vDi = C1738040vDj.LJ;
                    if (c1738030vDi != null) {
                        map.put("msg_get_count", String.valueOf(c1738030vDi.LIZJ));
                        map.put("conversation_update_count", String.valueOf(c1738030vDi.LIZ));
                        map.put("msg_update_count", String.valueOf(c1738030vDi.LIZIZ));
                    }
                    C1866710yZG.LJFF("im_detail_fps", map);
                    if (Intrinsics.areEqual(str, "message_list") && ImChatFpsReportSettings.LIZ() && c1737970vDc2.LIZJ <= ((C1738300vE9) ImChatFpsReportSettings.LIZIZ.getValue()).LIZIZ()) {
                        Iterator it = ((ArrayList) C1729010uzA.LJ()).iterator();
                        while (it.hasNext()) {
                            Map mutableMap = MapsKt__MapsKt.toMutableMap((Map) it.next());
                            mutableMap.put("fps", String.valueOf(c1737970vDc2.LIZJ));
                            mutableMap.put(Scene.SCENE_SERVICE, str);
                            C1866710yZG.LJFF("im_detail_fps_low_rate", mutableMap);
                        }
                    }
                    if (!Intrinsics.areEqual(str, "chat_room_x")) {
                        PlatformAbility.LIZIZ.getBullet().LJFF(sessionInfo2.getConversationId());
                    }
                    if (z3) {
                        c1737970vDc2.LIZIZ.LJIILL();
                        String conversationId = sessionInfo2.getConversationId();
                        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                        ImPerfMonitor.ImPerfData imPerfDataLJIJ = ImPerfMonitor.LJIJ(conversationId);
                        imPerfDataLJIJ.LIZLLL = null;
                        imPerfDataLJIJ.LJ = null;
                        imPerfDataLJIJ.LIZJ = null;
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }
}
