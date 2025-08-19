package X;

import X.AbstractC20793016Ib;
import Y.ARunnableS378S0100000_42;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16Ib, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20793016Ib<E extends AbstractC20793016Ib> implements InterfaceC773000UDv {
    public String LIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJI;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public final Map<String, Object> LIZIZ = new HashMap();
    public C167K LJ = new C167K();
    public C20793116Ic LJFF = new C20793116Ic();
    public boolean LJII = false;
    public final Map<String, String> LJIIL = new HashMap();
    public final Map<String, String> LJIILIIL = new HashMap();
    public final Map<String, String> LJIILJJIL = new HashMap();
    public final Map<String, Object> LJIILL = new HashMap();
    public final Map<String, Set<Object>> LJIILLIIL = new HashMap();
    public final List<ITrackContext> LJIIZILJ = new ArrayList();
    public InterfaceC1067450dm8 LJIJ = null;
    public List<String> LJIJI = null;

    public void LJIIJ() {
    }

    public abstract void LJIIJJI();

    public void LJIJI() {
    }

    public void LJIILJJIL() {
    }

    public final void post() {
        LJIJ();
        ARunnableS378S0100000_42 aRunnableS378S0100000_42 = new ARunnableS378S0100000_42(this, 5);
        LJIILJJIL();
        Worker.postWorker(aRunnableS378S0100000_42);
        LJIJI();
    }

    public final void LJII() throws JSONException {
        JSONObject jSONObject;
        this.LJ.LIZIZ(this.LJIILIIL, this.LIZJ);
        C20793116Ic c20793116Ic = this.LJFF;
        Map<String, String> map = this.LJIILIIL;
        if (map != null) {
            AbstractC781320Ue7.LIZ(c20793116Ic.LJII, "poi_enter_page", map);
            AbstractC781320Ue7.LIZ(c20793116Ic.LJIIIIZZ, "poi_enter_method", map);
            AbstractC781320Ue7.LIZ(c20793116Ic.LJI, "poi_enter_id", map);
            AbstractC781320Ue7.LIZ(c20793116Ic.LIZLLL, "page_poi_id", map);
            AbstractC781320Ue7.LIZ(c20793116Ic.LJ, "page_poi_backend_type", map);
            AbstractC781320Ue7.LIZ(c20793116Ic.LJFF, "page_poi_device_samecity", map);
            try {
                String str = (String) ((HashMap) map).get("life_extra_info");
                ILiveSplitEnterRoomUtils.Utils utils = ILiveSplitEnterRoomUtils.Utils.INSTANCE;
                if (utils.isNotNullOrEmpty(str)) {
                    jSONObject = new JSONObject(str);
                } else {
                    jSONObject = new JSONObject("{}");
                }
                if (utils.isNotNullOrEmpty(c20793116Ic.LIZ)) {
                    jSONObject.put("livehead_room_id", c20793116Ic.LIZ);
                }
                if (utils.isNotNullOrEmpty(c20793116Ic.LIZIZ)) {
                    jSONObject.put("life_poi_video_log_extra", c20793116Ic.LIZIZ);
                }
                String str2 = c20793116Ic.LIZJ;
                if (str2 != null) {
                    int length = str2.length();
                    boolean z = false;
                    if (length == 0) {
                        z = true;
                    }
                    if (!z) {
                        jSONObject.put("is_related_to_hot", ProfileManager.VERSION);
                    } else {
                        jSONObject.put("is_related_to_hot", "0");
                    }
                    jSONObject.put("ac_sentence_id", c20793116Ic.LIZJ);
                }
                AbstractC781320Ue7.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "life_extra_info", map);
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.met2.p.poi92", "hlifexi", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        c20793116Ic.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIIZZ() {
        String str;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        C167K c167k = this.LJ;
        String eventName = this.LIZ;
        Map<String, String> map = this.LJIILIIL;
        c167k.getClass();
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (map != null) {
            String str2 = c167k.LJIILLIIL;
            if (str2 != null && str2.length() != 0) {
                if (Intrinsics.areEqual(eventName, "share_video")) {
                    Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "enter_from"), TuplesKt.to("poi_inner_poi_enter_method", "poi_enter_method"), TuplesKt.to("poi_inner_poi_enter_page", "poi_enter_page"), TuplesKt.to("poi_inner_personal_enter_page", "personal_enter_page"), TuplesKt.to("poi_inner_personal_enter_method", "personal_enter_method"));
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        boolean z = false;
                        for (Map.Entry entry : mapMapOf.entrySet()) {
                            String str3 = (String) entry.getKey();
                            String str4 = (String) entry.getValue();
                            String str5 = (String) ((HashMap) map).get(str3);
                            if (StringExtKt.isNotNullOrEmpty(str5)) {
                                jSONObject.put(str4, str5);
                                z = true;
                            }
                        }
                        if (!z) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = str2;
                        } else {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        }
                        Result.m1866constructorimpl(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.met2.p.bas92", "apptshext1", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        str = objCreateFailure;
                    }
                    if (!Result.m1872isFailureimpl(str)) {
                        str2 = str;
                    }
                }
                AbstractC781320Ue7.LIZ(str2, "life_share_ext", map);
            }
            String str6 = c167k.LJIIZILJ;
            if (str6 != null && str6.length() != 0) {
                AbstractC781320Ue7.LIZ(c167k.LJIIZILJ, "from_user_id", map);
            }
        }
    }

    public void LJIJ() {
        C03B7 c03b7LIZ;
        String str;
        if (C777760UWd.LIZ()) {
            ((HashMap) this.LJIILIIL).put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, getClass().getCanonicalName());
        }
        if (C01JC.LIZ()) {
            String baseEventClass = getClass().getCanonicalName();
            ((HashMap) this.LJIILIIL).put("event_origin_class_name", baseEventClass);
            ((HashMap) this.LJIILIIL).put("event_fun_name", "buildParams");
            ((HashMap) this.LJIILIIL).put("event_fun_descriptor", "()V");
            ((HashMap) this.LJIILIIL).put("event_fun_is_static", "0");
            Intrinsics.checkNotNullParameter(baseEventClass, "baseEventClass");
        }
        ((HashMap) this.LJIILIIL).putAll(this.LJIIL);
        LJIIJ();
        if (TextUtils.equals(this.LIZJ, "homepage_follow") && (str = C140A.LIZ) != null) {
            LIZLLL("feed_order_type", str);
        }
        LJIIJJI();
        ((HashMap) this.LJIILIIL).putAll(this.LJIILJJIL);
        Map map = new HashMap();
        InterfaceC1067450dm8 interfaceC1067450dm8 = this.LJIJ;
        if (interfaceC1067450dm8 == null) {
            LIZLLL("track_node_event", GeckoXAdapter.INVALID_BUCKET_ID);
        } else {
            map = C1067440dm7.LIZIZ(interfaceC1067450dm8, this.LJIJI);
        }
        if (!C234800oh.LIZ() && (c03b7LIZ = C03BC.LIZ(this.LIZ, this.LJIJ, this.LJIIZILJ)) != null) {
            List<String> list = this.LJIJI;
            if (list == null) {
                map.putAll(C1067440dm7.LIZJ(c03b7LIZ, new ArrayList()));
            } else {
                map.putAll(C1067440dm7.LIZJ(c03b7LIZ, list));
            }
        }
        boolean zLIZJ = C1068810doK.LIZJ(map);
        for (Map.Entry entry : map.entrySet()) {
            if (!((HashMap) this.LJIILIIL).containsKey(entry.getKey()) || C1068810doK.LIZIZ((String) entry.getKey()) || zLIZJ) {
                LIZLLL((String) entry.getKey(), String.valueOf(entry.getValue()));
            }
            if (TextUtils.isEmpty((CharSequence) ((HashMap) this.LJIILIIL).get(entry.getKey())) && C1068810doK.LIZ((String) entry.getKey())) {
                LIZLLL((String) entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        if (C234800oh.LIZ()) {
            HashMap map2 = new HashMap();
            C03B7 c03b7LIZ2 = C03BC.LIZ(this.LIZ, this.LJIJ, this.LJIIZILJ);
            if (c03b7LIZ2 != null) {
                List<String> list2 = this.LJIJI;
                if (list2 == null) {
                    map2.putAll(C1067440dm7.LIZJ(c03b7LIZ2, new ArrayList()));
                } else {
                    map2.putAll(C1067440dm7.LIZJ(c03b7LIZ2, list2));
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                LIZLLL((String) entry2.getKey(), String.valueOf(entry2.getValue()));
            }
        }
        if (TextUtils.equals(this.LIZJ, "homepage_mediumvideo") && map.get("boost_task_id") != null) {
            String string = map.get("boost_task_id").toString();
            if (!TextUtils.isEmpty(string)) {
                LIZLLL("boost_task_id", string);
            }
        }
    }

    public final void LIZ(ITrackContext iTrackContext) {
        ((ArrayList) this.LJIIZILJ).add(iTrackContext);
    }

    public final void LIZIZ(Map map) {
        ((HashMap) this.LJIILL).putAll(map);
    }

    public final void LJIIIZ(Map map) {
        ((HashMap) this.LJIIL).putAll(map);
    }

    public E appendExtraParams(Map<String, String> map) {
        ((HashMap) this.LJIILJJIL).putAll(map);
        return this;
    }

    public final void LIZJ(String str) {
        LJ("log_pb", C1972707hK.LIZ.LIZIZ(str), InterfaceC1992507kW.LIZ);
    }

    public static String LJIILL(Aweme aweme) {
        if (aweme.getAuthor() != null) {
            return aweme.getAuthor().getUid();
        }
        return "";
    }

    public AbstractC20793016Ib(String str) {
        this.LIZ = str;
    }

    public void LJIILIIL(Aweme aweme) {
        if (aweme != null) {
            if (TextUtils.isEmpty(this.LJIIJJI)) {
                this.LJIIJJI = LJIILLIIL(9, aweme);
            }
            if (aweme.getVideo() != null && aweme.getVideo().getVideoTag() != null) {
                this.LJIIJ = aweme.getVideo().getVideoTag().getTitle();
            }
            if (TextUtils.isEmpty(this.LJIIJ) && aweme.getNewLabel() == 1) {
                this.LJIIJ = "New";
            }
        }
    }

    public final void LJIIL(Aweme aweme) {
        Object objValueOf;
        boolean z;
        String logExtra;
        String strOptString;
        Long sentenceId;
        Long lValueOf;
        User author;
        this.LJ.LIZJ(aweme);
        C20793116Ic c20793116Ic = this.LJFF;
        c20793116Ic.getClass();
        if (aweme != null && aweme.isLifeItem) {
            try {
                User author2 = aweme.getAuthor();
                if (author2 != null) {
                    objValueOf = Boolean.valueOf(author2.isLive());
                } else {
                    objValueOf = 0L;
                }
                if (Intrinsics.areEqual(objValueOf, (Object) 0L) || (author = aweme.getAuthor()) == null || author.roomId <= 0) {
                    z = false;
                } else {
                    z = true;
                }
                String string = null;
                if (z) {
                    User author3 = aweme.getAuthor();
                    if (author3 != null) {
                        lValueOf = Long.valueOf(author3.roomId);
                    } else {
                        lValueOf = null;
                    }
                    c20793116Ic.LIZ = String.valueOf(lValueOf);
                }
                AnchorInfo anchorInfo = aweme.getAnchorInfo();
                if (anchorInfo == null || (logExtra = anchorInfo.getLogExtra()) == null) {
                    strOptString = null;
                } else {
                    strOptString = new JSONObject(logExtra).optString("life_poi_video_log_extra", "");
                }
                c20793116Ic.LIZIZ = strOptString;
                IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
                if (iPoiServiceLLJJJJLIIL == null || !iPoiServiceLLJJJJLIIL.LJJL(aweme)) {
                    string = "";
                } else {
                    HotListStruct hotListStruct = aweme.getHotListStruct();
                    if (hotListStruct != null && (sentenceId = hotListStruct.getSentenceId()) != null) {
                        string = sentenceId.toString();
                    }
                }
                c20793116Ic.LIZJ = string;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.met2.p.poi92", "aw", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LIZLLL(String str, String str2) {
        LJ(str, str2, InterfaceC1992507kW.LIZ);
    }

    public final void LJFF(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            LJ(str, str2, InterfaceC1992507kW.LIZ);
        }
    }

    public final void LJIJJ(InterfaceC1067450dm8 interfaceC1067450dm8, String... strArr) {
        this.LJIJ = interfaceC1067450dm8;
        this.LJIJI = Arrays.asList(strArr);
    }

    public static String LJIILLIIL(int i, Aweme aweme) {
        JSONObject jSONObjectLIZ = RequestIdService.LJ().LIZ(i, aweme);
        if (jSONObjectLIZ != null) {
            return jSONObjectLIZ.optString("order");
        }
        return "";
    }

    public static String LJIIZILJ(int i, Aweme aweme) {
        JSONObject jSONObjectLIZ = RequestIdService.LJ().LIZ(i, aweme);
        if (jSONObjectLIZ != null) {
            return jSONObjectLIZ.optString("request_id");
        }
        return "";
    }

    public final void LJI(String str, String str2) {
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        if (!((HashMap) this.LJIILIIL).containsKey(str)) {
            ((HashMap) this.LJIILIIL).put(str, c8398039t.LIZ(str2));
        }
    }

    public final void LJ(String str, String str2, InterfaceC1992507kW interfaceC1992507kW) {
        ((HashMap) this.LJIILIIL).put(str, interfaceC1992507kW.LIZ(str2));
    }
}
