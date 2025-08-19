package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.10i6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19361110i6 {
    public static final HashMap<Integer, C19361110i6> LJIJJLI = new HashMap<>();
    public final boolean LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public Exception LJIIIZ;
    public int LJIJ;
    public int LJIJI;
    public final C19361210i7 LJIJJ;
    public String LIZLLL = "";
    public String LJ = "";
    public final Map<Integer, Long> LJIIJ = new HashMap();
    public final Map<Integer, Long> LJIIJJI = new HashMap();
    public final Map<Integer, Exception> LJIIL = new HashMap();
    public final Map<Integer, Long> LJIILIIL = new HashMap();
    public final Map<Integer, Integer> LJIILJJIL = new HashMap();
    public final Map<Integer, Set<Integer>> LJIILL = new HashMap();
    public final Map<Integer, Long> LJIILLIIL = new HashMap();
    public final Map<Integer, Boolean> LJIIZILJ = new HashMap();

    public final boolean LJ() {
        if ((this.LJIJI & 2) == 2) {
            return true;
        }
        return false;
    }

    public final void LJIILIIL() {
        if ((this.LJIJI & 1) == 1) {
            return;
        }
        this.LJI = System.currentTimeMillis();
        this.LJIJI |= 1;
    }

    public final void LIZJ() {
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        Long lValueOf4;
        int iIntValue;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jLongValue5;
        long jLongValue6;
        long jLongValue7;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.LJFF;
        long j2 = jCurrentTimeMillis - j;
        long j3 = this.LJI;
        long j4 = j3 - j;
        long j5 = this.LJII;
        long j6 = j5 - j3;
        long j7 = this.LJIIIIZZ - j5;
        Long l = (Long) ((HashMap) this.LJIIJ).get(Integer.valueOf(this.LJIJ));
        if (l != null) {
            lValueOf = Long.valueOf(l.longValue() - this.LJFF);
        } else {
            lValueOf = null;
        }
        Long l2 = (Long) ((HashMap) this.LJIIJJI).get(Integer.valueOf(this.LJIJ));
        if (l2 != null) {
            long jLongValue8 = l2.longValue();
            Long l3 = (Long) ((HashMap) this.LJIIJ).get(Integer.valueOf(this.LJIJ));
            if (l3 != null) {
                jLongValue7 = l3.longValue();
            } else {
                jLongValue7 = 0;
            }
            lValueOf2 = Long.valueOf(jLongValue8 - jLongValue7);
        } else {
            lValueOf2 = null;
        }
        Long l4 = (Long) ((HashMap) this.LJIILIIL).get(Integer.valueOf(this.LJIJ));
        if (l4 != null) {
            long jLongValue9 = l4.longValue();
            Long l5 = (Long) ((HashMap) this.LJIIJJI).get(Integer.valueOf(this.LJIJ));
            if (l5 != null) {
                jLongValue6 = l5.longValue();
            } else {
                jLongValue6 = 0;
            }
            lValueOf3 = Long.valueOf(jLongValue9 - jLongValue6);
        } else {
            lValueOf3 = null;
        }
        Long l6 = (Long) ((HashMap) this.LJIILLIIL).get(Integer.valueOf(this.LJIJ));
        if (l6 != null) {
            long jLongValue10 = l6.longValue();
            Long l7 = (Long) ((HashMap) this.LJIILIIL).get(Integer.valueOf(this.LJIJ));
            if (l7 != null) {
                jLongValue5 = l7.longValue();
            } else {
                jLongValue5 = 0;
            }
            lValueOf4 = Long.valueOf(jLongValue10 - jLongValue5);
        } else {
            lValueOf4 = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LJ);
        eventMapBuilderNewBuilder.appendParam("is_self", this.LIZ ? 1 : 0);
        C2261691DXo c2261691DXo = C2261691DXo.LIZ;
        int i = this.LJIJ;
        c2261691DXo.getClass();
        eventMapBuilderNewBuilder.appendParam("tab_type", C2261691DXo.LJIIJ(i));
        eventMapBuilderNewBuilder.appendParam("current_page", this.LIZLLL);
        Integer num = (Integer) ((HashMap) this.LJIILJJIL).get(Integer.valueOf(this.LJIJ));
        boolean zBooleanValue = false;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("image_count", iIntValue);
        eventMapBuilderNewBuilder.appendParam("monitor_type", "all");
        eventMapBuilderNewBuilder.appendParam("total_duration", j2);
        eventMapBuilderNewBuilder.appendParam("before_req_user_duration", j4);
        eventMapBuilderNewBuilder.appendParam("req_user_net_duration", j6);
        eventMapBuilderNewBuilder.appendParam("load_full_user_duration", j7);
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("before_req_tab_duration", jLongValue);
        if (lValueOf2 != null) {
            jLongValue2 = lValueOf2.longValue();
        } else {
            jLongValue2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("req_tab_net_duration", jLongValue2);
        if (lValueOf3 != null) {
            jLongValue3 = lValueOf3.longValue();
        } else {
            jLongValue3 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("tab_render_duration", jLongValue3);
        if (lValueOf4 != null) {
            jLongValue4 = lValueOf4.longValue();
        } else {
            jLongValue4 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("tab_image_load_duration", jLongValue4);
        long j8 = this.LIZJ;
        if (j8 > 0) {
            eventMapBuilderNewBuilder.appendParam("main_click_to_create_duration", j8);
        }
        Boolean bool = (Boolean) ((HashMap) this.LJIIZILJ).get(Integer.valueOf(this.LJIJ));
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        eventMapBuilderNewBuilder.appendParam("tab_use_cache", Boolean.valueOf(zBooleanValue));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_page_load_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.monitorV2.PandaProfileMonitorV2", "com.ss.android.ugc.aweme.profile.panda.monitorV2.PandaProfileMonitorV2", "handleUserTabImageFinish", "()V", "0");
    }

    public final void LJIIIIZZ(Exception exc) {
        if (LJ()) {
            return;
        }
        this.LJII = System.currentTimeMillis();
        this.LJIJI |= 2;
        this.LJIIIZ = exc;
        if (((HashMap) this.LJIIJJI).containsKey(Integer.valueOf(this.LJIJ))) {
            LIZLLL(this.LJIJ);
        }
    }

    public final void LJIIIZ(int i) {
        if (LJ()) {
            return;
        }
        this.LJII = System.currentTimeMillis();
        this.LJIJI |= 2;
        this.LJIJ = i;
        if (((HashMap) this.LJIIJJI).containsKey(Integer.valueOf(i))) {
            LIZLLL(this.LJIJ);
        }
    }

    public C19361110i6(boolean z) {
        this.LIZ = z;
        this.LJIJJ = new C19361210i7(z);
    }

    public final void LJFF(int i) {
        if ((this.LJIJI & 64) != 64) {
            if (!((HashMap) this.LJIILLIIL).containsKey(Integer.valueOf(i))) {
                Integer numValueOf = Integer.valueOf(i);
                ((HashMap) this.LJIILLIIL).put(numValueOf, Long.valueOf(System.currentTimeMillis()));
                if (LJ() && i == this.LJIJ) {
                    this.LJIJI = this.LJIJI | 32 | 64;
                }
                if ((this.LJIJI & 100) == 100) {
                    LIZJ();
                }
            }
        }
    }

    public final void LJIIL(C19361310i8 param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (!((HashMap) this.LJIIJ).containsKey(Integer.valueOf(param.LIZ))) {
            ((HashMap) this.LJIIJ).put(Integer.valueOf(param.LIZ), Long.valueOf(System.currentTimeMillis()));
            ((HashMap) this.LJIIZILJ).put(Integer.valueOf(param.LIZ), Boolean.valueOf(param.LIZJ));
            if (LJ() && this.LJIJ == param.LIZ) {
                this.LJIJI |= 8;
            }
        }
        C19361210i7 c19361210i7 = this.LJIJJ;
        c19361210i7.getClass();
        c19361210i7.LJI.put(Integer.valueOf(param.LIZ + (param.LIZIZ * 31)), Long.valueOf(System.currentTimeMillis()));
    }

    public final void LJIIJ(C19361310i8 param) {
        String str;
        int iIntValue;
        int iCoerceAtMost;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(param, "param");
        C19361210i7 c19361210i7 = this.LJIJJ;
        c19361210i7.getClass();
        if (!param.LJIIIIZZ) {
            JSONObject jSONObject = new JSONObject();
            CollectionType collectionType = param.LJIILIIL;
            if (collectionType != CollectionType.UnSupport) {
                jSONObject.put("sub_tab_name", collectionType.getTabKeyWord());
            }
            if (c19361210i7.LIZ) {
                str = "personal_homepage";
            } else {
                str = "others_homepage";
            }
            jSONObject.put("enter_from", str);
            jSONObject.put("tab_name", C19292310Sw.LIZIZ(param.LIZ));
            jSONObject.put("is_self", c19361210i7.LIZ ? 1 : 0);
            jSONObject.put("max_aweme_index", param.LJI);
            jSONObject.put("total_count", param.LJII);
            jSONObject.put("failed_cover_count", c19361210i7.LIZ(param.LIZ).size());
            jSONObject.put("success_cover_count", c19361210i7.LIZIZ(param.LIZ).size());
            if (param.LJII > 0) {
                Integer num = (Integer) ((HashMap) c19361210i7.LJFF).get(Integer.valueOf(param.LIZ));
                if (num != null) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = 0;
                }
                iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iIntValue2 + 1, param.LJII);
            } else {
                Integer num2 = (Integer) ((HashMap) c19361210i7.LJFF).get(Integer.valueOf(param.LIZ));
                if (num2 != null) {
                    iIntValue = num2.intValue();
                } else {
                    iIntValue = 0;
                }
                iCoerceAtMost = iIntValue + 1;
            }
            jSONObject.put("max_load_cover_index", iCoerceAtMost);
            C19361210i7.LIZLLL("profile_tab_session_info", jSONObject, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(int r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19361110i6.LIZLLL(int):void");
    }

    public final void LJI(C19361310i8 param) throws JSONException {
        String response;
        int i;
        Intrinsics.checkNotNullParameter(param, "param");
        if (!((HashMap) this.LJIIJJI).containsKey(Integer.valueOf(param.LIZ))) {
            ((HashMap) this.LJIIJJI).put(Integer.valueOf(param.LIZ), Long.valueOf(System.currentTimeMillis()));
            ((HashMap) this.LJIIL).put(Integer.valueOf(param.LIZ), param.LIZLLL);
            if (LJ() && (i = this.LJIJ) == param.LIZ) {
                this.LJIJI |= 16;
                LIZLLL(i);
            }
        }
        C19361210i7 c19361210i7 = this.LJIJJ;
        c19361210i7.getClass();
        JSONObject jSONObject = new JSONObject();
        if (!param.LJIIZILJ) {
            jSONObject.put("tab_uid_right", "false");
            jSONObject.put("tar_uid", param.LJIJ);
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (curUserId == null) {
                curUserId = "default";
            }
            jSONObject.put("login_uid", curUserId);
        } else {
            jSONObject.put("tab_uid_right", "true");
        }
        C10RI c10ri = C10RI.LIZ;
        Exception exc = param.LIZLLL;
        c10ri.getClass();
        int iLJI = C10RI.LJI(exc);
        String str = ProfileManager.VERSION;
        if (iLJI == 3002279) {
            Exception exc2 = param.LIZLLL;
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.pan.ut.pan2", "gnet1erori1msbexc", "java/lang/Throwable", ProfileManager.VERSION);
                C10RI.LIZIZ(th);
            }
            if (exc2 instanceof ApiServerException) {
                response = ((ApiServerException) exc2).getResponse();
                Intrinsics.checkNotNullExpressionValue(response, "getResponse(...)");
            } else {
                response = "";
            }
            jSONObject.put("original_err_res", response);
        }
        C2261691DXo c2261691DXo = C2261691DXo.LIZ;
        int i2 = param.LIZ;
        c2261691DXo.getClass();
        jSONObject.put("tab_scene", C2261691DXo.LJIIJ(i2));
        jSONObject.put("tab_error_code", iLJI);
        C10RI c10ri2 = C10RI.LIZ;
        Exception exc3 = param.LIZLLL;
        c10ri2.getClass();
        jSONObject.put("tab_error_msg", C10RI.LJII(exc3));
        jSONObject.put("current_page", c19361210i7.LIZIZ);
        jSONObject.put("enter_from", c19361210i7.LIZJ);
        jSONObject.put("is_self", c19361210i7.LIZ ? 1 : 0);
        jSONObject.put("request_type", C19361210i7.LIZJ(param.LIZIZ));
        if (!param.LJIILJJIL) {
            str = "0";
        }
        jSONObject.put("is_smart_load", str);
        jSONObject.put("smart_tab_id", param.LJIILL);
        jSONObject.put("server_tab_id", param.LJIILLIIL);
        C19361210i7.LIZLLL("profile_tab_error_monitor", jSONObject, true);
    }

    public final void LJII(C19361310i8 param) throws JSONException {
        String str;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(param, "param");
        if (!((HashMap) this.LJIIJJI).containsKey(Integer.valueOf(param.LIZ))) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((HashMap) this.LJIIJJI).put(Integer.valueOf(param.LIZ), Long.valueOf(jCurrentTimeMillis));
            int i3 = param.LIZ;
            if (i3 == 0 && this.LIZIZ) {
                i = 2;
            } else {
                i = 6;
            }
            ((HashMap) this.LJIILJJIL).put(Integer.valueOf(i3), Integer.valueOf(RangesKt___RangesKt.coerceAtMost(param.LJ, i)));
            if (LJ() && (i2 = this.LJIJ) == param.LIZ) {
                this.LJIJI |= 16;
                LIZLLL(i2);
            }
            int i4 = param.LIZ;
            if (i4 == 0 || i4 == 2 || i4 == 16) {
                Integer num = (Integer) ((HashMap) this.LJIILJJIL).get(Integer.valueOf(i4));
                if (num != null && num.intValue() == 0) {
                    this.LJIJI |= 32;
                    ((HashMap) this.LJIILIIL).put(Integer.valueOf(param.LIZ), Long.valueOf(jCurrentTimeMillis));
                    LJFF(param.LIZ);
                }
            }
        }
        C19361210i7 c19361210i7 = this.LJIJJ;
        c19361210i7.getClass();
        JSONObject jSONObject = new JSONObject();
        C2261691DXo c2261691DXo = C2261691DXo.LIZ;
        int i5 = param.LIZ;
        c2261691DXo.getClass();
        jSONObject.put("tab_scene", C2261691DXo.LJIIJ(i5));
        jSONObject.put("current_page", c19361210i7.LIZIZ);
        jSONObject.put("enter_from", c19361210i7.LIZJ);
        jSONObject.put("is_self", c19361210i7.LIZ ? 1 : 0);
        jSONObject.put("request_type", C19361210i7.LIZJ(param.LIZIZ));
        jSONObject.put("count", param.LJ);
        Long l = (Long) ((LinkedHashMap) c19361210i7.LJI).get(Integer.valueOf(param.LIZ + (param.LIZIZ * 31)));
        if (l != null) {
            jSONObject.put("duration", System.currentTimeMillis() - l.longValue());
        }
        jSONObject.put("loading_show_duration", param.LJFF);
        jSONObject.put("load_index", param.LJIIIZ);
        if (param.LJIILJJIL) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject.put("is_smart_load", str);
        jSONObject.put("smart_tab_id", param.LJIILL);
        jSONObject.put("server_tab_id", param.LJIILLIIL);
        jSONObject.put("pre_count", param.LJIIJ);
        jSONObject.put("preload", param.LJIIJJI ? 1 : 0);
        jSONObject.put("just_watched", param.LJIIIIZZ ? 1 : 0);
        jSONObject.put("session_id", 0L);
        jSONObject.put("req_count", param.LJIIL);
        C19361210i7.LIZLLL("profile_tab_load_monitor", jSONObject, false);
    }

    public final void LIZ(String currentActivityName, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(currentActivityName, "currentActivityName");
        this.LIZLLL = currentActivityName;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        this.LJ = str2;
        C19361210i7 c19361210i7 = this.LJIJJ;
        c19361210i7.getClass();
        c19361210i7.LIZIZ = currentActivityName;
        if (str == null) {
            str = "";
        }
        c19361210i7.LIZJ = str;
        ((HashMap) c19361210i7.LIZLLL).clear();
        ((HashMap) c19361210i7.LJ).clear();
        ((HashMap) c19361210i7.LJFF).clear();
        this.LJFF = System.currentTimeMillis();
    }

    public final void LIZIZ(int i, int i2) {
        int iIntValue;
        if ((this.LJIJI & 64) == 64) {
            return;
        }
        Set hashSet = (Set) ((HashMap) this.LJIILL).get(Integer.valueOf(i2));
        if (hashSet == null) {
            hashSet = new HashSet();
            ((HashMap) this.LJIILL).put(Integer.valueOf(i2), hashSet);
        }
        hashSet.add(Integer.valueOf(i));
        int size = hashSet.size();
        Integer num = (Integer) ((HashMap) this.LJIILJJIL).get(Integer.valueOf(i2));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = UserPublishActiveness.INVALID_VALUE;
        }
        if (size >= iIntValue) {
            LJFF(i2);
        }
    }

    public final void LJIILJJIL(int i, int i2, int i3) {
        int iIntValue;
        Integer num = (Integer) ((HashMap) this.LJIILJJIL).get(Integer.valueOf(i));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 6;
        }
        if (i2 >= (iIntValue - 1) + i3) {
            if (!((HashMap) this.LJIILIIL).containsKey(Integer.valueOf(i))) {
                ((HashMap) this.LJIILIIL).put(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis()));
                if (LJ() && this.LJIJ == i) {
                    this.LJIJI |= 32;
                }
                if (i != 0 && i != 2 && i != 16 && (this.LJIJI & 36) == 36) {
                    LIZJ();
                }
            }
            this.LJIJJ.getClass();
        }
    }

    public final void LJIIJJI(int i, int i2, String awemeId, boolean z) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        C19361210i7 c19361210i7 = this.LJIJJ;
        c19361210i7.getClass();
        if (z) {
            c19361210i7.LIZIZ(i2).add(awemeId);
        } else {
            c19361210i7.LIZ(i2).add(awemeId);
        }
        Integer num = (Integer) ((HashMap) c19361210i7.LJFF).get(Integer.valueOf(i2));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (i > iIntValue) {
            ((HashMap) c19361210i7.LJFF).put(Integer.valueOf(i2), Integer.valueOf(i));
        }
    }
}
