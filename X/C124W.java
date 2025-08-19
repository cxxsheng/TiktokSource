package X;

import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.service.IHostLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.api.BootConfigResponse;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGQueueProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ttnet.TTNetInit;
import com.coremedia.iso.boxes.FreeBox;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.124W, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C124W extends C123Y {
    public CloudGameInternalDataProvider d;
    public final C197394124v h;
    public final C197381124i i;
    public final C197382124j j;
    public final C197398124z k;
    public final C197383124k l;

    /* renamed from: m, reason: collision with root package name */
    public final C197386124n f3999m;
    public final C197384124l n;
    public final C197376124d o;
    public final C197397124y p;
    public final String b = "CGTrackerProvider";
    public final ConcurrentHashMap<String, String> c = new ConcurrentHashMap<>();
    public final List<C197378124f> e = new ArrayList();
    public final C124X f = new C124X(this);
    public final C197379124g g = new C197379124g(this);

    public final Map<String, String> LJJJJZI() {
        ConcurrentHashMap<String, String> concurrentHashMap = this.c;
        concurrentHashMap.put("network_level", String.valueOf(TTNetInit.getEffectiveConnectionType()));
        return concurrentHashMap;
    }

    public final void LJJLIIJ() {
        C124X c124x = this.f;
        c124x.getClass();
        QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZ, c124x.LJIIIIZZ);
        c124x.LIZ.LJL("dygame_tech_osdk_init_success", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration_cg_start", String.valueOf(System.currentTimeMillis() - c124x.LJFF))));
    }

    public final void clear() {
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear tracker provider common params, current instance: ");
        sb.append(hashCode());
        C197347123a.LIZLLL(str, StringBuilderCache.release(sb));
        this.c.clear();
        this.d = null;
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            ((C197378124f) it.next()).LIZ();
        }
    }

    @Override // X.C123Y, com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider
    public final void onRemove() {
        this.a = null;
        Iterator<C197378124f> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
        this.c.clear();
        this.d = null;
    }

    public C124W() {
        new C197378124f(this) { // from class: X.124m
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "cgTracker");
            }
        };
        this.h = new C197394124v(this);
        this.i = new C197381124i(this);
        this.j = new C197382124j(this);
        this.k = new C197398124z(this);
        this.l = new C197383124k(this);
        this.f3999m = new C197386124n(this);
        this.n = new C197384124l(this);
        this.o = new C197376124d(this);
        this.p = new C197397124y(this);
    }

    public final void LJJLIL(String button) {
        Intrinsics.checkNotNullParameter(button, "button");
        C124X c124x = this.f;
        c124x.getClass();
        c124x.LIZ.LJL("livesdk_cg_no_action_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("button", button)));
    }

    public final void LJJZ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C197394124v c197394124v = this.h;
        c197394124v.getClass();
        c197394124v.LIZ.LJL("livesdk_cg_indulge_prevent", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, reason)));
    }

    public final void LJJZZIII(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        C197398124z c197398124z = this.k;
        c197398124z.getClass();
        c197398124z.LIZ.LJL("livesdk_cg_network_remind_window_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("network_status", status)));
    }

    public final void LJLIL(String button) {
        Intrinsics.checkNotNullParameter(button, "button");
        C124X c124x = this.f;
        c124x.getClass();
        c124x.LIZ.LJL("livesdk_cg_no_action", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("button", button)));
    }

    public final void LJLILLLLZI(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        C197384124l c197384124l = this.n;
        c197384124l.getClass();
        c197384124l.LIZ.LJL("livesdk_cg_queue_start", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", status)));
    }

    public final void LJLJJL(String button) {
        Intrinsics.checkNotNullParameter(button, "button");
        C124X c124x = this.f;
        c124x.getClass();
        c124x.LIZ.LJL("livesdk_cg_launch_fail", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("button", button)));
    }

    public final void LJJLIIIJILLIZJL(boolean z) {
        C124W c124w = this.j.LIZ;
        Pair[] pairArr = new Pair[2];
        String str = ProfileManager.VERSION;
        pairArr[0] = TuplesKt.to("result", ProfileManager.VERSION);
        if (!z) {
            str = "0";
        }
        pairArr[1] = TuplesKt.to("is_upload_album_media", str);
        c124w.LJL("dygame_tech_cg_open_editor", MapsKt__MapsKt.mapOf(pairArr));
        C197347123a.LIZJ("open editor");
    }

    public final void LJJLIIIJLJLI(Map<String, String> map) {
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCommonParams param ");
        sb.append(map);
        sb.append(", current trackerProvider: ");
        sb.append(hashCode());
        C1EWE.LIZIZ(4, str, StringBuilderCache.release(sb));
        if (map != null && !map.isEmpty()) {
            this.c.putAll(map);
        }
    }

    public final void LJJLJ(CloudGameCloseReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C124X c124x = this.f;
        c124x.getClass();
        if (!reason.isOpenGameFail()) {
            c124x.LJ();
        }
        if (!reason.getForbidTrack()) {
            c124x.LJI(reason.getFrom());
        }
    }

    public final void LJLJI(String addFrom) {
        Intrinsics.checkNotNullParameter(addFrom, "addFrom");
        C197381124i c197381124i = this.i;
        c197381124i.getClass();
        c197381124i.LIZ.LJL("livesdk_cg_add_request", MapsKt__MapsKt.mapOf(TuplesKt.to("add_from", addFrom), TuplesKt.to("game_type", "cloud_game")));
    }

    public final void LJJJLIIL(AnonymousClass1248 anonymousClass1248) {
        boolean zAreEqual;
        String str;
        String string;
        if (anonymousClass1248 != null) {
            zAreEqual = Intrinsics.areEqual(anonymousClass1248.LIZJ, Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            Boolean bool = anonymousClass1248.LIZIZ;
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool2)) {
                this.h.LIZ.LJL("livesdk_cg_gp_register", MapsKt__MapsKt.emptyMap());
            }
            boolean zAreEqual2 = Intrinsics.areEqual(anonymousClass1248.LIZ, bool2);
            boolean zAreEqual3 = Intrinsics.areEqual(anonymousClass1248.LIZIZ, bool2);
            C197394124v c197394124v = this.h;
            c197394124v.LIZIZ = 1;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (zAreEqual2) {
                linkedHashMap.put("login_type", "no_login");
            } else {
                linkedHashMap.put("login_type", "need_login");
            }
            if (zAreEqual3) {
                linkedHashMap.put("if_new_login", ProfileManager.VERSION);
            } else {
                linkedHashMap.put("if_new_login", "0");
            }
            linkedHashMap.put("duration", String.valueOf(c197394124v.LIZ.f.LIZJ()));
            c197394124v.LIZ.LJL("livesdk_cg_gp_login", linkedHashMap);
            return;
        }
        Integer num = null;
        if (anonymousClass1248 != null) {
            str = anonymousClass1248.LJ;
            num = anonymousClass1248.LIZLLL;
        } else {
            str = null;
        }
        C197394124v c197394124v2 = this.h;
        C124W c124w = c197394124v2.LIZ;
        Pair[] pairArr = new Pair[3];
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("fail_msg", str);
        if (num != null && (string = num.toString()) != null) {
            str2 = string;
        }
        pairArr[1] = TuplesKt.to("fail_code", str2);
        pairArr[2] = TuplesKt.to("duration", String.valueOf(c197394124v2.LIZ.f.LIZJ()));
        c124w.LJL("dygame_tech_cg_gp_login_failed", MapsKt__MapsKt.mapOf(pairArr));
        C124X c124x = this.f;
        c124x.getClass();
        QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZ, c124x.LJIIIZ);
    }

    public final void LJJJLL(AnonymousClass1249 anonymousClass1249) {
        boolean zAreEqual;
        String str;
        String string;
        if (anonymousClass1249 != null) {
            zAreEqual = Intrinsics.areEqual(anonymousClass1249.LIZJ, Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            LJJL(anonymousClass1249.LJI, anonymousClass1249.LJII);
            Boolean bool = anonymousClass1249.LJFF;
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool2)) {
                this.h.LIZ.LJL("livesdk_cg_osdk_register", MapsKt__MapsKt.emptyMap());
            }
            boolean zAreEqual2 = Intrinsics.areEqual(anonymousClass1249.LIZ, bool2);
            boolean zAreEqual3 = Intrinsics.areEqual(anonymousClass1249.LJFF, bool2);
            C197394124v c197394124v = this.h;
            c197394124v.LIZIZ = 2;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (zAreEqual2) {
                linkedHashMap.put("login_type", "no_login");
            } else {
                linkedHashMap.put("login_type", "need_login");
            }
            if (zAreEqual3) {
                linkedHashMap.put("if_new_login", ProfileManager.VERSION);
            } else {
                linkedHashMap.put("if_new_login", "0");
            }
            linkedHashMap.put("duration", String.valueOf(c197394124v.LIZ.f.LIZJ()));
            c197394124v.LIZ.LJL("livesdk_cg_osdk_login", linkedHashMap);
            C124X c124x = this.f;
            c124x.getClass();
            QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZ, c124x.LJIIIZ);
            c124x.LIZ.LJL("dygame_tech_osdk_login_success", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("duration_cg_start", String.valueOf(System.currentTimeMillis() - c124x.LJFF))));
            return;
        }
        Integer num = null;
        if (anonymousClass1249 != null) {
            str = anonymousClass1249.LJ;
            num = anonymousClass1249.LIZLLL;
        } else {
            str = null;
        }
        C197394124v c197394124v2 = this.h;
        C124W c124w = c197394124v2.LIZ;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        linkedHashMap2.put("fail_msg", str);
        if (num != null && (string = num.toString()) != null) {
            str2 = string;
        }
        linkedHashMap2.put("fail_code", str2);
        linkedHashMap2.put("duration", String.valueOf(c197394124v2.LIZ.f.LIZJ()));
        c124w.LJL("dygame_tech_cg_osdk_login_failed", linkedHashMap2);
        C124X c124x2 = this.f;
        c124x2.getClass();
        QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZ, c124x2.LJIIIZ);
    }

    public final void LJJLI(IXPlayApiForLive.CloudGameState cloudGameState) {
        String initLogId;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i;
        Unit unit;
        String strLJI;
        C124M c124mLIZJ;
        C1EWE.LIZIZ(4, this.b, "初始化埋点公参中xplay参数");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cloudGameState != null) {
            initLogId = cloudGameState.getInitLogId();
        } else {
            initLogId = null;
        }
        linkedHashMap.put("init_logid", initLogId);
        if (cloudGameState != null) {
            str = cloudGameState.LJFF;
        } else {
            str = null;
        }
        linkedHashMap.put("pod_dc", str);
        if (cloudGameState != null) {
            str2 = cloudGameState.LJI;
        } else {
            str2 = null;
        }
        linkedHashMap.put("pod_id", str2);
        if (cloudGameState != null) {
            str3 = cloudGameState.LJII;
        } else {
            str3 = null;
        }
        linkedHashMap.put("pod_plan_id", str3);
        if (cloudGameState != null) {
            str4 = cloudGameState.LJIIIIZZ;
        } else {
            str4 = null;
        }
        linkedHashMap.put("pod_product_id", str4);
        if (cloudGameState != null) {
            str5 = cloudGameState.LJIIJJI;
        } else {
            str5 = null;
        }
        linkedHashMap.put("pod_device_model", str5);
        if (cloudGameState != null) {
            str6 = cloudGameState.LJIIL;
        } else {
            str6 = null;
        }
        linkedHashMap.put("pod_gpu_info", str6);
        if (cloudGameState != null) {
            i = cloudGameState.LJIIIZ;
        } else {
            i = -1;
        }
        linkedHashMap.put("supplier_sdk_type", String.valueOf(i));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        LJJLIIIJLJLI(linkedHashMap2);
        ArrayList arrayList = new ArrayList(linkedHashMap2.size());
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            CloudGameInternalDataProvider cloudGameInternalDataProvider = this.d;
            if (cloudGameInternalDataProvider != null && (strLJI = cloudGameInternalDataProvider.LJI()) != null && (c124mLIZJ = C197348123b.LIZJ(strLJI)) != null) {
                c124mLIZJ.LJJJJJL(entry2.getValue(), (String) entry2.getKey());
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            arrayList.add(unit);
        }
    }

    public final void LJJJZ(BootConfigResponse bootConfigResponse) {
        Object objLIZ;
        String strLJIJI;
        Object objLIZ2;
        boolean zAreEqual;
        Object obj;
        Object objLIZ3;
        Object objLIZ4;
        String str;
        String str2;
        Unit unit;
        C197407125i c197407125i;
        BootConfigResponse bootConfigResponse2;
        C1EWE.LIZIZ(4, this.b, "初始化埋点公参中bootconfig参数");
        CloudGameInternalDataProvider cloudGameInternalDataProvider = this.d;
        if (cloudGameInternalDataProvider != null) {
            CloudGameInternalDataProvider.LJIJJLI(cloudGameInternalDataProvider, null, bootConfigResponse, null, 5);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CloudGameInternalDataProvider cloudGameInternalDataProvider2 = this.d;
        if (cloudGameInternalDataProvider2 != null) {
            objLIZ = cloudGameInternalDataProvider2.j.LIZ(cloudGameInternalDataProvider2, CloudGameInternalDataProvider.V[7]);
        } else {
            objLIZ = null;
        }
        linkedHashMap.put("cg_gameid", objLIZ);
        CloudGameInternalDataProvider cloudGameInternalDataProvider3 = this.d;
        if (cloudGameInternalDataProvider3 != null) {
            strLJIJI = cloudGameInternalDataProvider3.LJIJI();
        } else {
            strLJIJI = null;
        }
        linkedHashMap.put("promote_game_id", strLJIJI);
        CloudGameInternalDataProvider cloudGameInternalDataProvider4 = this.d;
        if (cloudGameInternalDataProvider4 != null) {
            objLIZ2 = cloudGameInternalDataProvider4.A.LIZ(cloudGameInternalDataProvider4, CloudGameInternalDataProvider.V[25]);
        } else {
            objLIZ2 = null;
        }
        linkedHashMap.put("click_id_nature", objLIZ2);
        CloudGameInternalDataProvider cloudGameInternalDataProvider5 = this.d;
        if (cloudGameInternalDataProvider5 != null) {
            zAreEqual = Intrinsics.areEqual(cloudGameInternalDataProvider5.B.LIZ(cloudGameInternalDataProvider5, CloudGameInternalDataProvider.V[26]), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        String str3 = ProfileManager.VERSION;
        if (!zAreEqual) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("if_new_launch", obj);
        CloudGameInternalDataProvider cloudGameInternalDataProvider6 = this.d;
        if (cloudGameInternalDataProvider6 != null) {
            objLIZ3 = cloudGameInternalDataProvider6.o.LIZ(cloudGameInternalDataProvider6, CloudGameInternalDataProvider.V[13]);
        } else {
            objLIZ3 = null;
        }
        linkedHashMap.put("obj_frame_rate", String.valueOf(objLIZ3));
        CloudGameInternalDataProvider cloudGameInternalDataProvider7 = this.d;
        if (cloudGameInternalDataProvider7 != null) {
            objLIZ4 = cloudGameInternalDataProvider7.p.LIZ(cloudGameInternalDataProvider7, CloudGameInternalDataProvider.V[14]);
        } else {
            objLIZ4 = null;
        }
        linkedHashMap.put("obj_resolution", String.valueOf(objLIZ4));
        CloudGameInternalDataProvider cloudGameInternalDataProvider8 = this.d;
        if (cloudGameInternalDataProvider8 == null || (bootConfigResponse2 = cloudGameInternalDataProvider8.c) == null || (str = bootConfigResponse2.s) == null) {
            str = "";
        }
        linkedHashMap.put("cg_user_type", str);
        Integer num = bootConfigResponse.x;
        if (num != null) {
            linkedHashMap.put("block_init_type", String.valueOf(num.intValue()));
        }
        CloudGameInternalDataProvider cloudGameInternalDataProvider9 = this.d;
        if (cloudGameInternalDataProvider9 != null && Intrinsics.areEqual(cloudGameInternalDataProvider9.s.LIZ(cloudGameInternalDataProvider9, CloudGameInternalDataProvider.V[17]), Boolean.TRUE)) {
            str2 = FreeBox.TYPE;
        } else {
            str2 = "time_limited";
        }
        linkedHashMap.put("game_type", str2);
        C126Z c126z = bootConfigResponse.z;
        if (c126z != null) {
            linkedHashMap.put("time_remain", String.valueOf(c126z.LIZLLL));
        }
        C126Z c126z2 = bootConfigResponse.z;
        if (c126z2 != null) {
            linkedHashMap.put("vip_available_days", String.valueOf(c126z2.LJI));
        }
        C126Z c126z3 = bootConfigResponse.z;
        if (c126z3 != null) {
            if (!c126z3.LJFF) {
                str3 = "0";
            }
            linkedHashMap.put("enjoy_card_has_bought", str3);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        LJJLIIIJLJLI(linkedHashMap2);
        ArrayList arrayList = new ArrayList(linkedHashMap2.size());
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            C19758012Bz c19758012Bz = this.a;
            if (c19758012Bz != null && (c197407125i = (C197407125i) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(C197407125i.class))) != null) {
                c197407125i.LJJJJJL(entry2.getValue(), (String) entry2.getKey());
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            arrayList.add(unit);
        }
    }

    public final void LJJLIIIJLLLLLLLZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.c.put(key, value);
    }

    public final void LJJLJLI(String factorName, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(factorName, "factorName");
        C197376124d c197376124d = this.o;
        c197376124d.getClass();
        C124W c124w = c197376124d.LIZ;
        Pair[] pairArr = new Pair[2];
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[0] = TuplesKt.to("realHit", str);
        pairArr[1] = TuplesKt.to("tuningParameters", factorName);
        c124w.LJL("livesdk_cg_feature_hit", MapsKt__MapsKt.mapOf(pairArr));
    }

    public final void LJJLL(int i, String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C197398124z c197398124z = this.k;
        c197398124z.getClass();
        c197398124z.LIZ.LJL("livesdk_cg_detection_abnormal_window_click", MapsKt__MapsKt.mapOf(TuplesKt.to("abnormal_reason", C197398124z.LIZJ(i)), TuplesKt.to("btn_type", action)));
    }

    public final void LJJZZI(String status, String action) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(action, "action");
        C197398124z c197398124z = this.k;
        c197398124z.getClass();
        c197398124z.LIZ.LJL("livesdk_cg_network_remind_window_click", MapsKt__MapsKt.mapOf(TuplesKt.to("network_status", status), TuplesKt.to("btn_type", action)));
    }

    public final void LJL(String key, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(extra, "extra");
        IHostLogService logService = HostProxy.getHostService().getLogService();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(LJJJJZI());
        linkedHashMap.putAll(extra);
        logService.logV3(key, linkedHashMap);
    }

    public final void LJLIIL(String button, String str) {
        Intrinsics.checkNotNullParameter(button, "button");
        C197379124g c197379124g = this.g;
        c197379124g.getClass();
        C124W c124w = c197379124g.LIZ;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("button", button);
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("definition", str);
        c124w.LJL("livesdk_cg_button_click", MapsKt__MapsKt.mapOf(pairArr));
    }

    public final void LJLI(String windowType, String btnType) {
        C197422125x c197422125xLJJJJZI;
        boolean z;
        String str;
        CGQueueProvider cGQueueProvider;
        Intrinsics.checkNotNullParameter(windowType, "windowType");
        Intrinsics.checkNotNullParameter(btnType, "btnType");
        C124X c124x = this.f;
        c124x.getClass();
        C19758012Bz c19758012Bz = c124x.LIZ.a;
        if (c19758012Bz != null && (cGQueueProvider = (CGQueueProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGQueueProvider.class))) != null) {
            c197422125xLJJJJZI = cGQueueProvider.LJJJJZI();
        } else {
            c197422125xLJJJJZI = null;
        }
        if (c197422125xLJJJJZI != null) {
            z = true;
        } else {
            z = false;
        }
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("window_type", windowType);
        pairArr[1] = TuplesKt.to("btn_type", btnType);
        if (z) {
            str = "queue";
        } else {
            str = "other";
        }
        pairArr[2] = TuplesKt.to("quit_status", str);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (btnType.length() > 0) {
            mapMutableMapOf.put("download_btn_type", btnType);
        }
        c124x.LIZ.LJL("livesdk_cg_quit_window_click", mapMutableMapOf);
    }

    public final void LJLIIIL(String windowType, String str) {
        C197422125x c197422125xLJJJJZI;
        boolean z;
        String str2;
        CGQueueProvider cGQueueProvider;
        Intrinsics.checkNotNullParameter(windowType, "windowType");
        C124X c124x = this.f;
        c124x.getClass();
        C19758012Bz c19758012Bz = c124x.LIZ.a;
        if (c19758012Bz != null && (cGQueueProvider = (CGQueueProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGQueueProvider.class))) != null) {
            c197422125xLJJJJZI = cGQueueProvider.LJJJJZI();
        } else {
            c197422125xLJJJJZI = null;
        }
        if (c197422125xLJJJJZI != null) {
            z = true;
        } else {
            z = false;
        }
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("window_type", windowType);
        if (z) {
            str2 = "queue";
        } else {
            str2 = "other";
        }
        pairArr[1] = TuplesKt.to("quit_status", str2);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (str != null && str.length() > 0) {
            mapMutableMapOf.put("download_btn_type", str);
        }
        c124x.LIZ.LJL("livesdk_cg_quit_window_show", mapMutableMapOf);
    }

    public final void LJLJJI(boolean z, boolean z2) {
        Object obj;
        C197379124g c197379124g = this.g;
        c197379124g.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - c197379124g.LIZIZ;
        C124W c124w = c197379124g.LIZ;
        Pair[] pairArr = new Pair[3];
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("pic", obj);
        if (!z2) {
            str = "0";
        }
        pairArr[1] = TuplesKt.to("sound", str);
        pairArr[2] = TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis));
        c124w.LJL("livesdk_cg_sound_pic_duration", MapsKt__MapsKt.mapOf(pairArr));
        c197379124g.LIZIZ = System.currentTimeMillis();
    }

    public final void LJJL(Long l, String str) {
        Object obj;
        String string;
        Unit unit;
        String strLJI;
        C124M c124mLIZJ;
        C1EWE.LIZIZ(4, this.b, "初始化埋点公参中sdkopenid");
        CloudGameInternalDataProvider cloudGameInternalDataProvider = this.d;
        if (cloudGameInternalDataProvider != null) {
            cloudGameInternalDataProvider.C.LIZ(cloudGameInternalDataProvider, CloudGameInternalDataProvider.V[27], str);
        }
        CloudGameInternalDataProvider cloudGameInternalDataProvider2 = this.d;
        if (cloudGameInternalDataProvider2 != null) {
            cloudGameInternalDataProvider2.D.LIZ(cloudGameInternalDataProvider2, CloudGameInternalDataProvider.V[28], l);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CloudGameInternalDataProvider cloudGameInternalDataProvider3 = this.d;
        if (cloudGameInternalDataProvider3 != null) {
            C124Z c124z = cloudGameInternalDataProvider3.C;
            KProperty<Object> property = CloudGameInternalDataProvider.V[27];
            c124z.getClass();
            Intrinsics.checkNotNullParameter(property, "property");
            if (c124z.LIZ == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getValue() property=");
                sb.append(property.getName());
                sb.append(" value = ");
                sb.append(c124z.LIZ);
                C197347123a.LIZLLL("CloudGameCommonParams", StringBuilderCache.release(sb));
            }
            obj = c124z.LIZ;
        } else {
            obj = null;
        }
        linkedHashMap.put("sdk_open_id", obj);
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        linkedHashMap.put("passport_uid", string);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        LJJLIIIJLJLI(linkedHashMap2);
        ArrayList arrayList = new ArrayList(linkedHashMap2.size());
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            CloudGameInternalDataProvider cloudGameInternalDataProvider4 = this.d;
            if (cloudGameInternalDataProvider4 != null && (strLJI = cloudGameInternalDataProvider4.LJI()) != null && (c124mLIZJ = C197348123b.LIZJ(strLJI)) != null) {
                c124mLIZJ.LJJJJJL(entry2.getValue(), (String) entry2.getKey());
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            arrayList.add(unit);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x023e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLZIJ(com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 1241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C124W.LJJJLZIJ(com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam, boolean):void");
    }

    public final void LJJLIIIJJIZ(int i, String failReason, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        C197382124j c197382124j = this.j;
        c197382124j.getClass();
        C124W c124w = c197382124j.LIZ;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("cover_type", String.valueOf(i));
        pairArr[1] = TuplesKt.to("fail_reason", failReason);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[2] = TuplesKt.to("success", str);
        c124w.LJL("dygame_tech_cg_map_play_cover_create_start", MapsKt__MapsKt.mapOf(pairArr));
    }

    public final void LJJLIIIIJ(Integer num, String str, boolean z) {
        int iIntValue;
        String str2;
        C197382124j c197382124j = this.j;
        c197382124j.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            linkedHashMap.put("result", ProfileManager.VERSION);
        } else {
            linkedHashMap.put("result", "0");
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            linkedHashMap.put("error_code", String.valueOf(iIntValue));
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            linkedHashMap.put("error_msg", str2);
        }
        c197382124j.LIZ.LJL("dygame_tech_cg_share_anchor_info", linkedHashMap);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get anchor info, errorCode: ");
        sb.append(num);
        sb.append(", errorMsg: ");
        sb.append(str);
        C197347123a.LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJJLIIIJ(String str, Integer num, String str2, boolean z) {
        String str3;
        int iIntValue;
        C197382124j c197382124j = this.j;
        c197382124j.getClass();
        Pair[] pairArr = new Pair[1];
        String str4 = "";
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        pairArr[0] = TuplesKt.to("file_path", str3);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (z) {
            mapMutableMapOf.put("result", ProfileManager.VERSION);
        } else {
            mapMutableMapOf.put("result", "0");
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            mapMutableMapOf.put("error_code", String.valueOf(iIntValue));
            if (str2 != null) {
                str4 = str2;
            }
            mapMutableMapOf.put("error_msg", str4);
        }
        c197382124j.LIZ.LJL("dygame_tech_cg_download_video", mapMutableMapOf);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("download video, path: ");
        sb.append(str);
        sb.append(" errorCode: ");
        sb.append(num);
        sb.append(", errorMsg: ");
        sb.append(str2);
        C197347123a.LIZJ(StringBuilderCache.release(sb));
    }

    public final void LJJLIIIJJI(String str, boolean z, long j, long j2, Integer num, String str2) {
        String str3;
        int iIntValue;
        C197382124j c197382124j = this.j;
        c197382124j.getClass();
        Pair[] pairArr = new Pair[3];
        String str4 = "";
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        pairArr[0] = TuplesKt.to("url", str3);
        pairArr[1] = TuplesKt.to("duration", String.valueOf(j));
        pairArr[2] = TuplesKt.to("size", String.valueOf(j2));
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (z) {
            mapMutableMapOf.put("result", ProfileManager.VERSION);
        } else {
            mapMutableMapOf.put("result", "0");
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            mapMutableMapOf.put("error_code", String.valueOf(iIntValue));
            if (str2 != null) {
                str4 = str2;
            }
            mapMutableMapOf.put("error_msg", str4);
        }
        c197382124j.LIZ.LJL("dygame_tech_cg_record_result", mapMutableMapOf);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("record result, url: ");
        sb.append(str);
        sb.append(", duration: ");
        sb.append(j);
        sb.append(", errorCode: ");
        sb.append(num);
        sb.append(", errorMsg: ");
        sb.append(str2);
        C197347123a.LIZJ(StringBuilderCache.release(sb));
    }
}
