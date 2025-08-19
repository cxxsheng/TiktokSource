package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11XA, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11XA {
    public C11UI LIZ;
    public C11XF LIZIZ;
    public C11XE LIZJ;
    public long LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public String LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILLIIL;
    public JSONObject LJJIIJZLJL;
    public int LJJIIZ;
    public int LJJIIZI;
    public long LJJIJ;
    public long LJJIJIIJI;
    public long LJJIJIL;
    public long LJJIJL;
    public long LJJIJLIJ;
    public int LJJIL;
    public String LJJJ;
    public boolean LJJJIL;
    public transient boolean LJJJJI;
    public boolean LJJJJZ;
    public boolean LJJJJZI;
    public boolean LJJJLIIL;
    public boolean LJJJLL;
    public boolean LJJJLZIJ;
    public boolean LJJJZ;
    public boolean LJJL;
    public long LJJLIIIJ;
    public int LJJLIIIJILLIZJL;
    public int LJJLIIIJJI;
    public int LJJLIIIJJIZ;
    public int LJJLIIIJL;
    public String LJJLIIIJLLLLLLLZ;
    public boolean LJJLIL;
    public JSONObject LJJLJ;
    public boolean LJJLJLI;
    public boolean LJJLL;
    public int LJJZ;
    public boolean LJJZZI;
    public boolean LJJZZIII;
    public boolean LJLI;
    public long LJLIIIL;
    public boolean LJLIIL;
    public boolean LJLIL;
    public int LIZLLL = 1;
    public boolean LJIILL = true;
    public final AtomicBoolean LJIIZILJ = new AtomicBoolean(false);
    public final AtomicBoolean LJIJ = new AtomicBoolean(false);
    public final AtomicBoolean LJIJI = new AtomicBoolean(false);
    public final AtomicBoolean LJIJJ = new AtomicBoolean(false);
    public final AtomicBoolean LJIJJLI = new AtomicBoolean(false);
    public final AtomicBoolean LJIL = new AtomicBoolean(false);
    public final AtomicBoolean LJJ = new AtomicBoolean(false);
    public final AtomicBoolean LJJI = new AtomicBoolean(false);
    public final AtomicBoolean LJJIFFI = new AtomicBoolean(false);
    public final AtomicBoolean LJJII = new AtomicBoolean(false);
    public final AtomicBoolean LJJIII = new AtomicBoolean(false);
    public final AtomicBoolean LJJIIJ = new AtomicBoolean(false);
    public int LJJIJIIJIL = 0;
    public int LJJIZ = 2;
    public boolean LJJJI = false;
    public long LJJJJ = -1;
    public transient boolean LJJJJIZL = false;
    public transient boolean LJJJJJ = false;
    public long LJJJJJL = -1;
    public long LJJJJL = -1;
    public long LJJJJLI = -1;
    public long LJJJJLL = -1;
    public boolean LJJLI = false;
    public int LJJLIIIIJ = 0;
    public int LJJLIIIJLJLI = 0;
    public int LJJLIIJ = 0;
    public long LJL = 0;
    public boolean LJLILLLLZI = true;

    public final C11WT LIZIZ() {
        return new C11WT(this.LIZ.getComplianceData());
    }

    public final String LIZJ() {
        C11UK c11uk = this.LIZ.LJII;
        if (c11uk != null) {
            return c11uk.LIZIZ;
        }
        return null;
    }

    public final boolean LIZLLL() {
        C11UI c11ui = this.LIZ;
        if (c11ui == null || this.LIZIZ == null || this.LIZJ == null || (c11ui.LIZJ && c11ui.LIZ <= 0)) {
            return true;
        }
        return false;
    }

    public C11XA() {
    }

    public final JSONObject LJI() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            int i = 1;
            jSONObject.put("native_download_model_v2", 1);
            jSONObject.put("mDownloadStatus", this.LIZLLL);
            jSONObject.put("mTimeStamp", this.LJ);
            jSONObject.put("mDownloadId", this.LJFF);
            jSONObject.put("mScene", this.LJJIIZ);
            jSONObject.put("hasDoingInstallFinishEvent", this.LJIIZILJ.get());
            jSONObject.put("hasSendInstallFinish", this.LJIJ.get());
            jSONObject.put("hasDoRebootMarketInstallFinishCheck", this.LJIJI.get());
            jSONObject.put("hasSendDownloadFailedFinally", this.LJIJJ.get());
            jSONObject.put("has_send_install_finish_correct", this.LJIJJLI.get());
            jSONObject.put("has_send_install_finish_hijack", this.LJIL.get());
            jSONObject.put("has_send_install_finish_correct_in_install_correct", this.LJJ.get());
            jSONObject.put("need_generate_install_finish_hijack_param", this.LJJI.get());
            jSONObject.put("has_real_start_download", this.LJJIFFI.get());
            jSONObject.put("has_intercept_click_start_by_no_wifi", this.LJJII.get());
            jSONObject.put("has_insert_append_info_in_apk", this.LJJIII.get());
            jSONObject.put("unfinished_push_retain_timestamp", this.LJJJJJL);
            jSONObject.put("is_listening_install_finish", this.LJJJJI);
            jSONObject.put("uninstalled_push_retain_timestamp", this.LJJJJL);
            jSONObject.put("uninstalled_order_download_push_retain_timestamp", this.LJJJJLI);
            jSONObject.put("uninstalled_order_download_message_retain_timestamp", this.LJJJJLL);
            jSONObject.put("mLastFailedErrCode", this.LJIIL);
            jSONObject.put("mLastFailedErrMsg", this.LJIILIIL);
            jSONObject.put("mDownloadFailedTimes", this.LJI);
            long j = this.LJIIIIZZ;
            if (j == 0) {
                j = this.LJ;
            }
            jSONObject.put("mRecentDownloadResumeTime", j);
            jSONObject.put("mClickPauseTimes", this.LJII);
            jSONObject.put("mJumpInstallTime", this.LJIIIZ);
            jSONObject.put("mFirstJumpInstallTime", this.LJIIJ);
            jSONObject.put("mLastFailedResumeCount", this.LJIIJJI);
            jSONObject.put("mIsUpdateDownload", this.LJIILJJIL);
            jSONObject.put("downloadFinishReason", this.LJJJ);
            jSONObject.put("clickDownloadTime", this.LJJIJ);
            jSONObject.put("clickDownloadSize", this.LJJIJIIJI);
            jSONObject.put("installAfterCleanSpace", this.LJIILLIIL);
            jSONObject.put("funnelType", this.LJJIIZI);
            if (!this.LJIILL) {
                i = 0;
            }
            jSONObject.put("enable_pause", i);
            jSONObject.putOpt("jump_install_count", Integer.valueOf(this.LJJIJIIJIL));
            jSONObject.put("download_failed_send_count", this.LJJLIIIJILLIZJL);
            jSONObject.put("install_failed_send_count", this.LJJLIIIJJI);
            jSONObject.put("market_event_send_count", this.LJJLIIIJJIZ);
            jSONObject.put("applink_event_send_count", this.LJJLIIIJL);
            jSONObject.putOpt("download_pause_timestamp", Long.valueOf(this.LJJIJIL));
            jSONObject.putOpt("download_finish_timestamp", Long.valueOf(this.LJJIJL));
            jSONObject.putOpt("market_install_finish_check_start_timestamp", Long.valueOf(this.LJJIJLIJ));
            jSONObject.putOpt("install_correct_timestamp", Long.valueOf(this.LJJLIIIJ));
            jSONObject.putOpt("is_action_manually", Integer.valueOf(this.LJJIZ));
            jSONObject.putOpt("install_finish_hijack_app_data", this.LJJIIJZLJL);
            jSONObject.putOpt("has_do_random_click_start_percent", Boolean.valueOf(this.LJJIIJ.get()));
            jSONObject.putOpt("random_click_start_percent", Integer.valueOf(this.LJJLIIJ));
            jSONObject.putOpt("mSendInstallFinishWay", Integer.valueOf(this.LJJLIIIJLJLI));
            jSONObject.putOpt("mBeforeInstallFailedCodes", this.LJJLIIIJLLLLLLLZ);
            jSONObject.putOpt("is_from_game_union_live", Boolean.valueOf(this.LJJLI));
            jSONObject.putOpt("enable_applink_sdk", Boolean.valueOf(this.LJJLIL));
            jSONObject.putOpt("cancel_download_extra_json", this.LJJLJ);
            jSONObject.putOpt("is_force_cancel_download", Boolean.valueOf(this.LJJLJLI));
            jSONObject.putOpt("enable_segment_download", Boolean.valueOf(this.LJLIIL));
            jSONObject.putOpt("enable_download_process_chain_opt", Boolean.valueOf(this.LJLIL));
            jSONObject.putOpt("package_download_from_rollback", Boolean.valueOf(this.LJJLL));
            jSONObject.putOpt("package_download_rollback_scene", Integer.valueOf(this.LJJZ));
            jSONObject.putOpt("jump_rollback_landing_page_result", Boolean.valueOf(this.LJJZZI));
            jSONObject.putOpt("market_download_off_shelf", Boolean.valueOf(this.LJJZZIII));
            jSONObject.putOpt("first_market_open_success_timestamp", Long.valueOf(this.LJL));
            jSONObject.putOpt("checking_market_download_push_retain", Boolean.valueOf(this.LJLI));
            jSONObject.putOpt("show_market_download_push_timestamp", Long.valueOf(this.LJLIIIL));
            jSONObject.putOpt("market_install_finish_check_rounds", Integer.valueOf(this.LJJIL));
            jSONObject.put("ad_download_model", this.LIZ.LIZIZ());
            jSONObject.put("ad_download_event_config", this.LIZIZ.LIZ());
            jSONObject.put("ad_download_controller", this.LIZJ.LIZJ());
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.downloadad.api.mo.NativeDownloadModel", "tj", "java/lang/Exception", ProfileManager.VERSION);
            C11XO.LIZJ().monitorException(e, "NativeDownloadModel toJson");
            return jSONObject;
        }
    }

    public static C11XA LIZ(JSONObject jSONObject) {
        boolean z;
        C11XA c11xa = new C11XA();
        try {
            c11xa.LIZLLL = jSONObject.optInt("mDownloadStatus");
            long jLJ = C11UP.LJ(jSONObject, "mTimeStamp");
            if (jLJ > 0) {
                c11xa.LJ = jLJ;
            }
            c11xa.LJFF = jSONObject.optInt("mDownloadId");
            c11xa.LJJIIZ = jSONObject.optInt("mScene");
            c11xa.LJIIZILJ.set(jSONObject.optBoolean("hasDoingInstallFinishEvent"));
            c11xa.LJIJ.set(jSONObject.optBoolean("hasSendInstallFinish"));
            c11xa.LJIJI.set(jSONObject.optBoolean("hasDoRebootMarketInstallFinishCheck"));
            c11xa.LJIJJ.set(jSONObject.optBoolean("hasSendDownloadFailedFinally"));
            c11xa.LJIJJLI.set(jSONObject.optBoolean("has_send_install_finish_correct"));
            c11xa.LJIL.set(jSONObject.optBoolean("has_send_install_finish_hijack"));
            c11xa.LJJI.set(jSONObject.optBoolean("need_generate_install_finish_hijack_param"));
            c11xa.LJJIFFI.set(jSONObject.optBoolean("has_real_start_download"));
            c11xa.LJJII.set(jSONObject.optBoolean("has_intercept_click_start_by_no_wifi"));
            c11xa.LJJ.set(jSONObject.optBoolean("has_send_install_finish_correct_in_install_correct"));
            c11xa.LJJIII.set(jSONObject.optBoolean("has_insert_append_info_in_apk"));
            c11xa.LJJIIJ.set(jSONObject.optBoolean("has_do_random_click_start_percent"));
            c11xa.LJJJJI = jSONObject.optBoolean("is_listening_install_finish");
            c11xa.LJJJJJL = jSONObject.optLong("unfinished_push_retain_timestamp");
            c11xa.LJJJJL = jSONObject.optLong("uninstalled_push_retain_timestamp");
            c11xa.LJJJJLI = jSONObject.optLong("uninstalled_order_download_push_retain_timestamp");
            c11xa.LJJJJLL = jSONObject.optLong("uninstalled_order_download_message_retain_timestamp");
            c11xa.LJIIL = jSONObject.optInt("mLastFailedErrCode");
            c11xa.LJIILIIL = jSONObject.optString("mLastFailedErrMsg");
            c11xa.LJI = jSONObject.optInt("mDownloadFailedTimes", 0);
            c11xa.LJIIIIZZ = C11UP.LJ(jSONObject, "mRecentDownloadResumeTime");
            c11xa.LJII = jSONObject.optInt("mClickPauseTimes");
            c11xa.LJIIIZ = C11UP.LJ(jSONObject, "mJumpInstallTime");
            c11xa.LJIIJ = C11UP.LJ(jSONObject, "mFirstJumpInstallTime");
            c11xa.LJIIJJI = jSONObject.optInt("mLastFailedResumeCount");
            c11xa.LJJJ = jSONObject.optString("downloadFinishReason");
            c11xa.LJJIJIIJI = jSONObject.optLong("clickDownloadSize");
            c11xa.LJJIJ = jSONObject.optLong("clickDownloadTime");
            c11xa.LJIILJJIL = jSONObject.optBoolean("mIsUpdateDownload");
            c11xa.LJIILLIIL = jSONObject.optBoolean("installAfterCleanSpace");
            c11xa.LJJIIZI = jSONObject.optInt("funnelType", 1);
            if (jSONObject.optInt("enable_pause", 1) == 1) {
                z = true;
            } else {
                z = false;
            }
            c11xa.LJIILL = z;
            c11xa.LJJLIIIJILLIZJL = jSONObject.optInt("download_failed_send_count", 0);
            c11xa.LJJLIIIJJI = jSONObject.optInt("install_failed_send_count", 0);
            c11xa.LJJLIIIJJIZ = jSONObject.optInt("market_event_send_count", 0);
            c11xa.LJJLIIIJL = jSONObject.optInt("applink_event_send_count", 0);
            c11xa.LJJIJIIJIL = jSONObject.optInt("jump_install_count", 0);
            c11xa.LJJIJIL = jSONObject.optLong("download_pause_timestamp", 0L);
            c11xa.LJJIJL = jSONObject.optLong("download_finish_timestamp", 0L);
            c11xa.LJJIJLIJ = jSONObject.optLong("market_install_finish_check_start_timestamp", 0L);
            c11xa.LJJLIIIJ = jSONObject.optLong("install_correct_timestamp");
            c11xa.LJJIZ = jSONObject.optInt("is_action_manually", 1);
            c11xa.LJJIIJZLJL = jSONObject.optJSONObject("install_finish_hijack_app_data");
            c11xa.LJJLIIJ = jSONObject.optInt("random_click_start_percent");
            c11xa.LJJLIIIJLJLI = jSONObject.optInt("mSendInstallFinishWay");
            c11xa.LJJLIIIJLLLLLLLZ = jSONObject.optString("mBeforeInstallFailedCodes");
            c11xa.LJJLI = jSONObject.optBoolean("is_from_game_union_live");
            c11xa.LJJLIL = jSONObject.optBoolean("enable_applink_sdk");
            c11xa.LJJLJ = jSONObject.optJSONObject("cancel_download_extra_json");
            c11xa.LJJLJLI = jSONObject.optBoolean("is_force_cancel_download");
            c11xa.LJLIIL = jSONObject.optBoolean("enable_segment_download");
            c11xa.LJLIL = jSONObject.optBoolean("enable_download_process_chain_opt");
            c11xa.LJJLL = jSONObject.optBoolean("package_download_from_rollback");
            c11xa.LJJZ = jSONObject.optInt("package_download_rollback_scene");
            c11xa.LJJZZI = jSONObject.optBoolean("jump_rollback_landing_page_result");
            c11xa.LJJZZIII = jSONObject.optBoolean("market_download_off_shelf");
            c11xa.LJL = jSONObject.optLong("first_market_open_success_timestamp");
            c11xa.LJLI = jSONObject.optBoolean("checking_market_download_push_retain");
            c11xa.LJLIIIL = jSONObject.optLong("show_market_download_push_timestamp");
            c11xa.LJJIL = jSONObject.optInt("market_install_finish_check_rounds");
            if (jSONObject.optInt("native_download_model_v2") == 1) {
                LJFF(c11xa, jSONObject);
                return c11xa;
            }
            LJ(c11xa, jSONObject);
            return c11xa;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.downloadad.api.mo.NativeDownloadModel", "fj", "java/lang/Exception", ProfileManager.VERSION);
            C11XO.LIZJ().monitorException(e, "NativeDownloadModel fromJson");
            return c11xa;
        }
    }

    public static void LJ(C11XA c11xa, JSONObject jSONObject) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        C11P8 c11p8 = new C11P8();
        c11p8.LIZ.LIZ = C11UP.LJ(jSONObject, "mId");
        c11p8.LIZ.LIZIZ = C11UP.LJ(jSONObject, "mExtValue");
        c11p8.LIZ.LJ = jSONObject.optString("mLogExtra");
        c11p8.LIZ.LJFF = jSONObject.optString("mPackageName");
        boolean z6 = true;
        c11p8.LIZ.LIZJ = jSONObject.optBoolean("mIsAd", true);
        c11p8.LIZ.LJJI = jSONObject.optInt(NativeDownloadModel.JsonKey.VERSION_CODE);
        c11p8.LIZ.LJJIFFI = jSONObject.optString(NativeDownloadModel.JsonKey.VERSION_NAME);
        c11p8.LIZ.LJIIJ = jSONObject.optString("mDownloadUrl");
        c11p8.LIZ.LJII = new C11UK(jSONObject.optString("mOpenUrl"), jSONObject.optString("webUrl"));
        c11p8.LIZ.LIZLLL = jSONObject.optInt("mModelType");
        c11p8.LIZ.LJIILIIL = jSONObject.optString("mAppName");
        c11p8.LIZ.LJI = jSONObject.optString("mAppIcon");
        c11p8.LIZ.LJIILJJIL = jSONObject.optString("mOriginMimeType");
        c11p8.LIZ.LJIIIZ = jSONObject.optJSONObject("mExtras");
        c11p8.LIZ.LJJIJIL = jSONObject.optInt("call_scene", 0);
        c11p8.LIZ.LJJJJI = jSONObject.optString("compliance_data");
        c11p8.LIZ.LJIJJ = jSONObject.optJSONObject("mDownloadSettings");
        if (jSONObject.optInt("mIgnoreIntercept", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        c11p8.LIZ.LJJIJLIJ = z;
        c11p8.LIZ.LJJIL = jSONObject.optLong("installed_date");
        c11p8.LIZ.LJJIZ = jSONObject.optLong("download_start_date");
        c11p8.LIZ.LJJJ = jSONObject.optLong("download_finish_date");
        if (jSONObject.optInt("is_from_download_management", 0) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        c11p8.LIZ.LJJIJL = z2;
        c11p8.LIZ.LJJJJL = jSONObject.optString("download_handler_taskkey");
        c11p8.LIZ.LJJIJIIJI = jSONObject.optBoolean("distinct_directory");
        c11p8.LIZ.LJJJJJL = jSONObject.optJSONObject("taskkey_object");
        c11p8.LIZ.LJIJJLI = jSONObject.optString("file_path");
        String strOptString = jSONObject.optString("order_id");
        C11UI c11ui = c11p8.LIZ;
        c11ui.LJJJJLI = strOptString;
        c11xa.LIZ = c11ui;
        C11PC c11pc = new C11PC();
        c11pc.LIZ.LJIIJ = jSONObject.optBoolean("mIsV3Event");
        c11pc.LIZ.LIZ = jSONObject.optString("mEventTag");
        c11pc.LIZ.LJIIJJI = jSONObject.optString("mEventRefer");
        c11pc.LIZ.LJIILIIL = jSONObject.optJSONObject("mEventExtra");
        c11pc.LIZ.LJIIIIZZ = jSONObject.optInt("mDownloadScene");
        c11pc.LIZ.LJIILJJIL = jSONObject.optJSONObject("mParamsJson");
        c11pc.LIZ.LJIIL = jSONObject.opt("mExtraEventObject");
        if (jSONObject.optInt("has_shown_pkg_info") == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        c11pc.LIZ.LJIILL = z3;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("app_pkg_info");
        C11XF c11xf = c11pc.LIZ;
        c11xf.LJIILLIIL = jSONObjectOptJSONObject;
        c11xa.LIZIZ = c11xf;
        C11PB c11pb = new C11PB();
        c11pb.LIZ.LIZJ = jSONObject.optBoolean("mEnableBackDialog");
        c11pb.LIZ.LIZ = jSONObject.optInt("mLinkMode");
        c11pb.LIZ.LIZIZ = jSONObject.optInt("mDownloadMode");
        c11pb.LIZ.LJII = jSONObject.optBoolean("enableShowComplianceDialog", true);
        c11pb.LIZ.LJIIIIZZ = jSONObject.optBoolean("isAutoDownloadOnCardShow");
        if (jSONObject.optInt("enable_new_activity", 1) == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        c11pb.LIZ.LJIIIZ = z4;
        if (jSONObject.optInt("enable_ah", 1) == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        c11pb.LIZ.LJIIJ = z5;
        if (jSONObject.optInt("enable_am", 1) != 1) {
            z6 = false;
        }
        c11pb.LIZ.LJIIJJI = z6;
        c11pb.LIZ.LJIILIIL = jSONObject.optBoolean("enable_download_handler_taskkey");
        boolean zOptBoolean = jSONObject.optBoolean("enable_click_start_opt_for_game_union");
        C11XE c11xe = c11pb.LIZ;
        c11xe.LJIILL = zOptBoolean;
        c11xa.LIZJ = c11xe;
    }

    public static void LJFF(C11XA c11xa, JSONObject jSONObject) {
        C11XF c11xf;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        c11xa.LIZ = C11UI.LIZ(jSONObject.optJSONObject("ad_download_model"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ad_download_event_config");
        boolean z18 = true;
        C11XE c11xe = null;
        if (jSONObjectOptJSONObject == null) {
            c11xf = null;
        } else {
            C11PC c11pc = new C11PC();
            try {
                c11pc.LIZ.LIZ = jSONObjectOptJSONObject.optString("click_button_tag");
                c11pc.LIZ.LIZIZ = jSONObjectOptJSONObject.optString("click_item_tag");
                c11pc.LIZ.LIZJ = jSONObjectOptJSONObject.optString("click_label");
                c11pc.LIZ.LIZLLL = jSONObjectOptJSONObject.optString("click_start_label");
                c11pc.LIZ.LJFF = jSONObjectOptJSONObject.optString("click_continue_label");
                c11pc.LIZ.LJ = jSONObjectOptJSONObject.optString("click_pause_label");
                c11pc.LIZ.LJI = jSONObjectOptJSONObject.optString("click_install_label");
                c11pc.LIZ.LJII = jSONObjectOptJSONObject.optString("storage_deny_label");
                c11pc.LIZ.LJIIJJI = jSONObjectOptJSONObject.optString("refer");
                c11pc.LIZ.LJIIIIZZ = jSONObjectOptJSONObject.optInt("download_scene");
                if (jSONObjectOptJSONObject.optInt("enable_click_event") == 1) {
                    z = true;
                } else {
                    z = false;
                }
                c11pc.LIZ.LJIIIZ = z;
                if (jSONObjectOptJSONObject.optInt("enable_v3_event") == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c11pc.LIZ.LJIIJ = z2;
                c11pc.LIZ.LJIILIIL = jSONObjectOptJSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
                c11pc.LIZ.LJIILJJIL = jSONObjectOptJSONObject.optJSONObject("params_json");
                c11pc.LIZ.LJIIL = jSONObjectOptJSONObject.opt("extra_event_object");
                if (jSONObjectOptJSONObject.optInt("has_shown_pkg_info") == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c11pc.LIZ.LJIILL = z3;
                c11pc.LIZ.LJIILLIIL = jSONObjectOptJSONObject.optJSONObject("app_pkg_info");
                if (jSONObjectOptJSONObject.optInt("default_event_config_sign") == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                c11pc.LIZ.LJIIZILJ = z4;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.downloadad.api.do.AppDownloadEventConfig", "fj", "java/lang/Exception", ProfileManager.VERSION);
                C11XO.LIZJ().monitorException(e, "AdDownloadEventConfig fromJson");
            }
            c11xf = c11pc.LIZ;
        }
        c11xa.LIZIZ = c11xf;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("ad_download_controller");
        if (jSONObjectOptJSONObject2 != null) {
            C11PB c11pb = new C11PB();
            try {
                c11pb.LIZ.LIZ = jSONObjectOptJSONObject2.optInt("link_mode");
                c11pb.LIZ.LIZIZ = jSONObjectOptJSONObject2.optInt("download_mode");
                if (jSONObjectOptJSONObject2.optInt("enable_back_dialog") == 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                c11pb.LIZ.LIZJ = z5;
                if (jSONObjectOptJSONObject2.optInt("add_to_manage") == 1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                c11pb.LIZ.LIZLLL = z6;
                if (jSONObjectOptJSONObject2.optInt("use_new_webview") == 1) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                c11pb.LIZ.LJ = z7;
                c11pb.LIZ.LJFF = jSONObjectOptJSONObject2.optInt("intercept_flag");
                if (jSONObjectOptJSONObject2.optInt("enable_show_compliance_dialog", 1) == 1) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                c11pb.LIZ.LJII = z8;
                if (jSONObjectOptJSONObject2.optInt("is_auto_download_on_card_show") == 1) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                c11pb.LIZ.LJIIIIZZ = z9;
                if (jSONObjectOptJSONObject2.optInt("enable_new_activity", 1) == 1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                c11pb.LIZ.LJIIIZ = z10;
                if (jSONObjectOptJSONObject2.optInt("enable_ah", 1) == 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                c11pb.LIZ.LJIIJ = z11;
                if (jSONObjectOptJSONObject2.optInt("enable_am", 1) == 1) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                c11pb.LIZ.LJIIJJI = z12;
                c11pb.LIZ.LJI = jSONObjectOptJSONObject2.optJSONObject(MiPushMessage.KEY_EXTRA);
                if (jSONObjectOptJSONObject2.optInt("enable_compliance_dialog_in_feed", 1) == 1) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                c11pb.LIZ.LJIIL = z13;
                if (jSONObjectOptJSONObject2.optInt("enable_oppo_auto_download", 1) == 1) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                c11pb.LIZ.LJIILJJIL = z14;
                if (jSONObjectOptJSONObject2.optInt("enable_download_handler_taskkey", 1) == 1) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                c11pb.LIZ.LJIILIIL = z15;
                if (jSONObjectOptJSONObject2.optInt("enable_click_start_opt_for_game_union", 0) == 1) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                c11pb.LIZ.LJIILL = z16;
                if (jSONObjectOptJSONObject2.optInt("enable_special_show_compliance_dialog", 0) == 1) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                c11pb.LIZ.LJIILLIIL = z17;
                if (jSONObjectOptJSONObject2.optInt("default_controller_sign", 0) != 1) {
                    z18 = false;
                }
                c11pb.LIZ.LJIIZILJ = z18;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.g.downloadad.api.do.AppDownloadController", "fj", "java/lang/Exception", ProfileManager.VERSION);
                C11XO.LIZJ().monitorException(e2, "AdDownloadController fromJson");
            }
            c11xe = c11pb.LIZ;
        }
        c11xa.LIZJ = c11xe;
    }

    public C11XA(C11UM c11um, C11Z4 c11z4, C11Z1 c11z1, int i) {
        this.LIZIZ = (C11XF) c11z4;
        this.LIZJ = (C11XE) c11z1;
        this.LIZ = (C11UI) c11um;
        this.LJFF = i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJ = jCurrentTimeMillis;
        this.LJIIIIZZ = jCurrentTimeMillis;
    }
}
