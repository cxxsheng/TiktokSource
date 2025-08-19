package X;

import Y.ARunnableS160S0200000_27;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.initializer.bridge.EventType;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.SifAdSdkServiceImpl;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.common.GlobalListener;
import com.ss.android.ugc.aweme.account.event.AccountEventCode;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppMessageService;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppMessageServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiOpenPageServiceImpl;
import com.ss.android.ugc.aweme.poi.model.AlbumTabListModel;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.search.DownGradeSearchService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16Fn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20786416Fn extends BaseCommonJavaMethod {
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
        C1546420qEf c1546420qEf;
        try {
            C1278570jGe c1278570jGe = new C1278570jGe(null);
            WeakReference<C1546420qEf> weakReference = this.mProviderFactoryRef;
            if (weakReference != null && (c1546420qEf = weakReference.get()) != null) {
                c1278570jGe.LIZ = (Context) c1546420qEf.LIZ(Context.class);
            }
            LJIIIIZZ(jSONObject, c1278570jGe);
            iReturn.onSuccess("");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.BroadcastMethod", "h", "org/json/JSONException", ProfileManager.VERSION);
            iReturn.onFailed(-1, "");
        }
    }

    public static void LJIIIIZZ(JSONObject jSONObject, C1278570jGe c1278570jGe) {
        String string;
        Context context;
        boolean z;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        JSONObject jSONObjectOptJSONObject5;
        JSONObject jSONObject2;
        JSONObject jSONObjectOptJSONObject6;
        List list;
        JSONObject jSONObjectOptJSONObject7;
        JSONObject jSONObject3;
        String string2;
        String string3;
        if (C1275430jBa.LIZ && Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor().execute(new ARunnableS160S0200000_27(jSONObject, c1278570jGe, 8));
            return;
        }
        EventBusWrapper.post(new C895903Vi("notification", jSONObject));
        EventBusWrapper.post(new C1549550qJi(jSONObject));
        EventBusWrapper.post(new C1225040hsJ(jSONObject));
        AccountProxyService.hybridService().getClass();
        if (jSONObject != null) {
            try {
                string = JSONObjectProtectorUtils.getString(jSONObject, "eventName");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.se.hyb36", "ohybro1", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            }
        } else {
            string = null;
        }
        if (TextUtils.equals("find_account_back", string)) {
            if (jSONObject == null) {
                jSONObject3 = null;
            } else {
                jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
            }
            if (jSONObject3 != null) {
                string2 = JSONObjectProtectorUtils.getString(jSONObject3, "platform");
            } else {
                string2 = null;
            }
            if (jSONObject3 != null) {
                string3 = JSONObjectProtectorUtils.getString(jSONObject3, "user_info");
            } else {
                string3 = null;
            }
            C799700VIn.LIZ(new C799710VIo(string2, new JSONObject(string3)));
            GlobalListener.LIZ(4);
        } else {
            Intrinsics.checkNotNull(jSONObject);
            if (TextUtils.equals("rebindPhone_certify_success", JSONObjectProtectorUtils.getString(jSONObject, "eventName"))) {
                C800130VKe.LIZ(new C800980VNl(AccountEventCode.GENERAL_NOTIFY_FINISH_VERIFICATION, ""));
            }
        }
        if (c1278570jGe != null) {
            context = c1278570jGe.LIZ;
        } else {
            context = null;
        }
        ((ISearchService) ServiceManagerExt.getOrDefault((Class<DownGradeSearchService>) ISearchService.class, new DownGradeSearchService())).q(context, jSONObject);
        Rifle.getInstance().dispatchEvent(EventType.BROADCAST, new C1543970qAi(jSONObject, true));
        SifAdSdkServiceImpl.LJIIJJI().LJIIIIZZ(com.bytedance.android.ad.bridges.event.EventType.BROADCAST, new C1513180pN3(jSONObject));
        InterfaceC1574810qyS interfaceC1574810qySLIZ = C1565470qjO.LIZJ.LIZ();
        if (interfaceC1574810qySLIZ != null) {
            interfaceC1574810qySLIZ.dispatchEvent("notification", jSONObject);
        }
        EventBusWrapper.post(new C14AT("notification", jSONObject));
        if (TextUtils.equals(JSONObjectProtectorUtils.getString(jSONObject, "eventName"), "activity_view")) {
            C11F0 c11f0LIZ = C11F0.LIZ();
            JSONObject jSONObject4 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
            c11f0LIZ.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
            try {
                String string4 = JSONObjectProtectorUtils.getString(jSONObject4, "activity_id");
                Date date = new Date();
                date.toString();
                c11f0LIZ.LIZJ.storeString(string4, c11f0LIZ.LIZ.format(date));
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.cou13", "ufirti", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            C11F0 c11f0LIZ2 = C11F0.LIZ();
            if (!c11f0LIZ2.LIZJ.getBoolean("show_bubble", false)) {
                c11f0LIZ2.LIZJ.storeBoolean("show_bubble", false);
            }
            C11F0 c11f0LIZ3 = C11F0.LIZ();
            if (!c11f0LIZ3.LIZJ.getBoolean("show_bar", false)) {
                c11f0LIZ3.LIZJ.storeBoolean("show_bar", false);
            }
            C11F0 c11f0LIZ4 = C11F0.LIZ();
            if (!c11f0LIZ4.LIZJ.getBoolean("show_star", false)) {
                c11f0LIZ4.LIZJ.storeBoolean("show_star", false);
            }
        }
        String strOptString = jSONObject.optString("eventName");
        IMiniAppMessageService iMiniAppMessageServiceLIZ = MiniAppMessageServiceImpl.LIZ();
        if (!TextUtils.isEmpty(strOptString) && iMiniAppMessageServiceLIZ != null) {
            iMiniAppMessageServiceLIZ.sendJsBroadcastEventToMiniApp(strOptString, jSONObject.optJSONObject("data"));
        }
        if (TextUtils.equals(JSONObjectProtectorUtils.getString(jSONObject, "eventName"), "collect_poi")) {
            JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject8 != null) {
                String strOptString2 = jSONObjectOptJSONObject8.optString("poi_id");
                String strOptString3 = jSONObjectOptJSONObject8.optString(Scene.SCENE_SERVICE);
                int iOptInt = jSONObjectOptJSONObject8.optInt("status", 0);
                if (!TextUtils.isEmpty(strOptString2) && TextUtils.equals(strOptString3, "head_info")) {
                    PoiStruct poiStruct = new PoiStruct();
                    poiStruct.poiId = strOptString2;
                    C20744015zf c20744015zf = new C20744015zf(iOptInt, poiStruct, 8);
                    c20744015zf.LIZLLL = jSONObjectOptJSONObject8.optInt("collect_count", 0);
                    c20744015zf.LJ = !jSONObjectOptJSONObject8.optBoolean("disable_recommend", false);
                    c20744015zf.LJFF = jSONObjectOptJSONObject8.optBoolean("collect_guide_new");
                    c20744015zf.LJI = jSONObjectOptJSONObject8.optString("guide_schema");
                    EventBusWrapper.post(c20744015zf);
                    return;
                }
                if (TextUtils.isEmpty(strOptString2) || !TextUtils.equals(strOptString3, "bottom_key_action_bar")) {
                    return;
                }
                PoiStruct poiStruct2 = new PoiStruct();
                poiStruct2.poiId = strOptString2;
                C20744015zf c20744015zf2 = new C20744015zf(iOptInt, poiStruct2, 5);
                c20744015zf2.LIZLLL = jSONObjectOptJSONObject8.optInt("collect_count", 0);
                c20744015zf2.LJ = !jSONObjectOptJSONObject8.optBoolean("disable_recommend", false);
                c20744015zf2.LJFF = jSONObjectOptJSONObject8.optBoolean("collect_guide_new");
                c20744015zf2.LJI = jSONObjectOptJSONObject8.optString("guide_schema");
                EventBusWrapper.post(c20744015zf2);
                return;
            }
            return;
        }
        if (TextUtils.equals(JSONObjectProtectorUtils.getString(jSONObject, "eventName"), "poi_comment_page_back") && (jSONObjectOptJSONObject7 = jSONObject.optJSONObject("data")) != null) {
            String strOptString4 = jSONObjectOptJSONObject7.optString("poiID");
            if (!TextUtils.isEmpty(strOptString4)) {
                EventBusWrapper.post(new C1494905mS(strOptString4));
            }
        }
        if (TextUtils.equals(JSONObjectProtectorUtils.getString(jSONObject, "eventName"), "collect_poi_combo")) {
            JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject9 != null) {
                final String strOptString5 = jSONObjectOptJSONObject9.optString("poi_combo_id");
                final int iOptInt2 = jSONObjectOptJSONObject9.optInt("status", 0);
                if (!TextUtils.isEmpty(strOptString5)) {
                    EventBusWrapper.post(new C20744015zf(iOptInt2, strOptString5) { // from class: X.0cHr
                    });
                    return;
                }
                return;
            }
            return;
        }
        if (TextUtils.equals(JSONObjectProtectorUtils.getString(jSONObject, "eventName"), "click_header_info")) {
            JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject10 != null) {
                String strOptString6 = jSONObjectOptJSONObject10.optString("session_id", "");
                int iOptInt3 = jSONObjectOptJSONObject10.optInt("jump_mode", 0);
                int iOptInt4 = jSONObjectOptJSONObject10.optInt("index", 0);
                boolean zOptBoolean = jSONObjectOptJSONObject10.optBoolean("need_anchor", false);
                JSONObject jSONObjectOptJSONObject11 = jSONObjectOptJSONObject10.optJSONObject("log_params");
                JSONObject jSONObjectOptJSONObject12 = jSONObjectOptJSONObject10.optJSONObject("album_bottom_bar_params");
                boolean zOptBoolean2 = jSONObjectOptJSONObject10.optBoolean("show_share_icon", false);
                String strOptString7 = jSONObjectOptJSONObject10.optString("anchor_pager_type", UGCMonitor.TYPE_PHOTO);
                boolean zOptBoolean3 = jSONObjectOptJSONObject10.optBoolean("show_multi_pager", false);
                boolean zOptBoolean4 = jSONObjectOptJSONObject10.optBoolean("show_more_icon_only", false);
                boolean zOptBoolean5 = jSONObjectOptJSONObject10.optBoolean("show_tag_lab", false);
                List list2 = null;
                String strOptString8 = jSONObjectOptJSONObject10.optString("anchor_tab_id", null);
                try {
                    list2 = GsonUtil.toList(jSONObjectOptJSONObject10.optString("photo_page_tab_list", ""), AlbumTabListModel[].class);
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fe.met.BroadcastMethod", "notifyRnAndH5", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
                EventBusWrapper.post(new C164U(iOptInt4, strOptString6, iOptInt3, jSONObjectOptJSONObject11, zOptBoolean, jSONObjectOptJSONObject12, Boolean.valueOf(zOptBoolean3), Boolean.valueOf(zOptBoolean4), strOptString7, Boolean.valueOf(zOptBoolean2), Boolean.valueOf(zOptBoolean5), strOptString8, list2, Boolean.valueOf(jSONObjectOptJSONObject10.optBoolean("show_single_line_filter_only", false)), Boolean.valueOf(jSONObjectOptJSONObject10.optBoolean("is_home_poi_style", false)), Boolean.valueOf(jSONObjectOptJSONObject10.optBoolean("use_new_style", false))));
                return;
            }
            return;
        }
        if (TextUtils.equals(JSONObjectProtectorUtils.getString(jSONObject, "eventName"), "share_poi")) {
            JSONObject jSONObjectOptJSONObject13 = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject13 != null) {
                EventBusWrapper.post(new C207542163d(jSONObjectOptJSONObject13.optString("session_id", ""), jSONObjectOptJSONObject13.optJSONObject("extra_data")));
                return;
            }
            return;
        }
        if (TextUtils.equals(JSONObjectProtectorUtils.getString(jSONObject, "eventName"), "click_poi_more_button")) {
            JSONObject jSONObjectOptJSONObject14 = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject14 != null) {
                EventBusWrapper.post(new C207549163k(jSONObjectOptJSONObject14.optString("session_id", "")));
                return;
            }
            return;
        }
        if (TextUtils.equals(JSONObjectProtectorUtils.getString(jSONObject, "eventName"), "click_nav_bar_blank")) {
            JSONObject jSONObjectOptJSONObject15 = jSONObject.optJSONObject("data");
            String strOptString9 = jSONObjectOptJSONObject15.optString("photo_page_tab_list", "");
            boolean zOptBoolean6 = jSONObjectOptJSONObject15.optBoolean("show_multi_pager", false);
            try {
                list = GsonUtil.toList(strOptString9, AlbumTabListModel[].class);
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.fe.met.BroadcastMethod", "notifyRnAndH5", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                list = null;
            }
            EventBusWrapper.post(new C164W(jSONObjectOptJSONObject15.optString("session_id", ""), Boolean.valueOf(zOptBoolean6), list));
            return;
        }
        if (TextUtils.equals(JSONObjectProtectorUtils.getString(jSONObject, "eventName"), "poi_nav_back")) {
            JSONObject jSONObjectOptJSONObject16 = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject16 != null) {
                EventBusWrapper.post(new C207548163j(jSONObjectOptJSONObject16.optString("session_id", "")));
                return;
            }
            return;
        }
        if (TextUtils.equals(JSONObjectProtectorUtils.getString(jSONObject, "eventName"), "music_feedback_send_success")) {
            EventBus.getDefault().post(new Object() { // from class: X.16Fs
            });
        }
        if (TextUtils.equals(JSONObjectProtectorUtils.getString(jSONObject, "eventName"), "proAccountUsePhone")) {
            EventBus.getDefault().post(new Object() { // from class: X.16Fu
            });
        }
        if (TextUtils.equals(JSONObjectProtectorUtils.getString(jSONObject, "eventName"), "switchToProAccount")) {
            EventBus.getDefault().post(new Object() { // from class: X.16Fv
            });
        }
        if (TextUtils.equals(JSONObjectProtectorUtils.getString(jSONObject, "eventName"), "poi_event_spu_collect_status")) {
            EventBusWrapper.post(new Object() { // from class: X.16Fr
            });
            EventBusWrapper.post(new C1341480ku7());
        }
        if (TextUtils.equals(JSONObjectProtectorUtils.getString(jSONObject, "eventName"), "movieDetailStateChange")) {
            EventBusWrapper.post(new C1341480ku7());
        }
        if (TextUtils.equals(JSONObjectProtectorUtils.getString(jSONObject, "eventName"), "cps_join")) {
            EventBusWrapper.post(new Object() { // from class: X.16Ft
            });
        }
        if (TextUtils.equals(JSONObjectProtectorUtils.getString(jSONObject, "eventName"), "poi_feed_hide_lynx_view")) {
            JSONObject jSONObject5 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
            EventBusWrapper.post(new C0LOQ(jSONObject5.optInt("position"), jSONObject5.optInt("status")));
        }
        if (TextUtils.equals(jSONObject.optString("eventName"), "anchor_TCM_content") && (jSONObjectOptJSONObject6 = jSONObject.optJSONObject("data")) != null) {
            String strOptString10 = jSONObjectOptJSONObject6.optString("starAtlasHashTag");
            InterfaceC20786616Fp interfaceC20786616Fp = C20786716Fq.LIZ;
            if (interfaceC20786616Fp != null) {
                interfaceC20786616Fp.setStarAtlasHashTag(strOptString10);
            }
            String strOptString11 = jSONObjectOptJSONObject6.optString("campaignInfo");
            InterfaceC20786616Fp interfaceC20786616Fp2 = C20786716Fq.LIZ;
            if (interfaceC20786616Fp2 != null) {
                interfaceC20786616Fp2.setStarAtlasContent(strOptString11);
            }
        }
        if (TextUtils.equals(JSONObjectProtectorUtils.getString(jSONObject, "eventName"), "userBlockSuccess")) {
            ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getContactService().onBlockUserSuccessEvent();
        }
        if (TextUtils.equals(JSONObjectProtectorUtils.getString(jSONObject, "eventName"), "poi_evaluation_delete")) {
            JSONObject jSONObject6 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
            String strOptString12 = jSONObject6.optString("aweme_id");
            String strOptString13 = jSONObject6.optString("rate_id");
            if ((context instanceof Activity) && !TextUtils.isEmpty(strOptString12) && !TextUtils.isEmpty(strOptString13)) {
                PoiOpenPageServiceImpl.LJIIJJI().LJIIJ((Activity) context, strOptString12, strOptString13);
            }
        }
        if (TextUtils.equals(JSONObjectProtectorUtils.getString(jSONObject, "eventName"), "poi_comment_delete")) {
            EventBusWrapper.post(new C0LR7("", JSONObjectProtectorUtils.getJSONObject(jSONObject, "data").optString("rate_id")));
        }
        if (TextUtils.equals(JSONObjectProtectorUtils.getString(jSONObject, "eventName"), "poi_evaluation_card_status_change")) {
            JSONObject jSONObject7 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
            int iOptInt5 = jSONObject7.optInt("status");
            String strOptString14 = jSONObject7.optString("rate_id");
            if (!TextUtils.isEmpty(strOptString14)) {
                EventBusWrapper.post(new C411320Fxn(iOptInt5, strOptString14));
            }
        }
        if (TextUtils.equals(JSONObjectProtectorUtils.getString(jSONObject, "eventName"), "live_local_life_member_status_change") && (jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data")) != null) {
            final int iOptInt6 = jSONObject2.optInt("enter_status");
            EventBusWrapper.post(new Object(iOptInt6) { // from class: X.02uK
                public final int LIZ;

                public final Object[] LIZ() {
                    return new Object[]{Integer.valueOf(this.LIZ)};
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof C779302uK) {
                        return CheckNpe.checkEqual(((C779302uK) obj).LIZ(), LIZ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZ());
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("LiveLifeMemberStatusChangeEvent:%s", LIZ());
                }

                {
                    this.LIZ = iOptInt6;
                }
            });
        }
        if (TextUtils.equals(strOptString, "app_mix_update") && (jSONObjectOptJSONObject5 = jSONObject.optJSONObject("data")) != null) {
            final String strOptString15 = jSONObjectOptJSONObject5.optString("mix_id");
            if (!TextUtils.isEmpty(strOptString15)) {
                EventBusWrapper.post(new AbstractC20800816Lb(strOptString15) { // from class: X.16Ld
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(strOptString15);
                        Intrinsics.checkNotNullParameter(strOptString15, "mixId");
                    }
                });
            }
        }
        if (TextUtils.equals(strOptString, "app_mix_delete") && (jSONObjectOptJSONObject4 = jSONObject.optJSONObject("data")) != null) {
            final String strOptString16 = jSONObjectOptJSONObject4.optString("mix_id");
            if (!TextUtils.isEmpty(strOptString16)) {
                EventBusWrapper.post(new AbstractC20800816Lb(strOptString16) { // from class: X.16Lc
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(strOptString16);
                        Intrinsics.checkNotNullParameter(strOptString16, "mixId");
                    }
                });
            }
        }
        if (TextUtils.equals(strOptString, "app_mix_create")) {
            EventBusWrapper.post(C20800716La.LIZIZ);
        }
        if (TextUtils.equals(strOptString, "profile_lesson_entrance_subtitle") && (jSONObjectOptJSONObject3 = jSONObject.optJSONObject("data")) != null) {
            final String strOptString17 = jSONObjectOptJSONObject3.optString("subtitle");
            final String strOptString18 = jSONObjectOptJSONObject3.optString("new_subtitle");
            EventBusWrapper.post(new Object(strOptString17, strOptString18) { // from class: X.0L2s
                public final String LIZ;
                public final String LIZIZ;

                public final Object[] LIZ() {
                    return new Object[]{this.LIZ, this.LIZIZ};
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof C540790L2s) {
                        return CheckNpe.checkEqual(((C540790L2s) obj).LIZ(), LIZ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZ());
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("LessonEntrySubtitleEvent:%s,%s", LIZ());
                }

                {
                    Intrinsics.checkNotNullParameter(strOptString17, "subtitle");
                    Intrinsics.checkNotNullParameter(strOptString18, "newTitle");
                    this.LIZ = strOptString17;
                    this.LIZIZ = strOptString18;
                }
            });
        }
        if (TextUtils.equals(strOptString, "diamond_update_height") && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data")) != null) {
            EventBusWrapper.post(new C988940bjV(jSONObjectOptJSONObject2.optDouble("height"), jSONObjectOptJSONObject2.optInt("type"), C992510bpG.LIZ(jSONObjectOptJSONObject2.optInt("nearby_request_mode", -1)), jSONObjectOptJSONObject2.optInt("page_type", -1)));
        }
        if (TextUtils.equals(strOptString, "nearby_send_bytesync_msg") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null) {
            C2401111IsM.LIZIZ.LLLLII(new C984160bbn(jSONObjectOptJSONObject));
        }
        if (TextUtils.equals(strOptString, "AGGREGATED_PAGE_STATUS")) {
            if (jSONObject.optJSONObject("data").optInt("status") != 0) {
                z = true;
            } else {
                z = false;
            }
            EventBusWrapper.post(new C1573400qwB(z));
        }
    }
}
