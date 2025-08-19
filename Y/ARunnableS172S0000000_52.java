package Y;

import X.C1IIL;
import X.C2370751HkU;
import X.C2370771HkW;
import X.C2370781HkX;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.apache.commons.io.DirectoryWalker;
import org.apache.commons.io.FileUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class ARunnableS172S0000000_52 implements Runnable {
    public final int $t;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                C1IIL.LIZ;
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS172S0000000_52(int i) {
        this.$t = i;
    }

    public static final void run$1(ARunnableS172S0000000_52 aRunnableS172S0000000_52) {
        ABManager.getInstance().getIntValue(true, "jx_exp_opt_25q2_2", ClientExpManager.jx_exp_opt_25q2_2());
    }

    public static final void run$11(ARunnableS172S0000000_52 aRunnableS172S0000000_52) {
        ABManager.getInstance().getIntValue(true, "legou_new_user_settings_fix_1", ClientExpManager.legou_new_user_settings_fix_1());
    }

    public static final void run$12(ARunnableS172S0000000_52 aRunnableS172S0000000_52) {
        ABManager.getInstance().getIntValue(true, "jx_exp_opt_25q2_3", ClientExpManager.jx_exp_opt_25q2_3());
    }

    public static final void run$13(ARunnableS172S0000000_52 aRunnableS172S0000000_52) {
        ABManager.getInstance().getIntValue(true, "jx_exp_opt_25q2_1", ClientExpManager.jx_exp_opt_25q2_1());
    }

    public static final void run$4(ARunnableS172S0000000_52 aRunnableS172S0000000_52) {
        ABManager.getInstance().getIntValue(true, "legou_new_user_settings_fix_2", ClientExpManager.legou_new_user_settings_fix_2());
    }

    public static final void run$6(ARunnableS172S0000000_52 aRunnableS172S0000000_52) {
        ABManager.getInstance().getIntValue(true, "legou_new_user_settings_fix_4", ClientExpManager.legou_new_user_settings_fix_4());
    }

    public static final void run$7(ARunnableS172S0000000_52 aRunnableS172S0000000_52) {
        ABManager.getInstance().getIntValue(true, "jx_exp_opt_25q2_4", ClientExpManager.jx_exp_opt_25q2_4());
    }

    public static final void run$9(ARunnableS172S0000000_52 aRunnableS172S0000000_52) {
        ABManager.getInstance().getIntValue(true, "legou_new_user_settings_fix_3", ClientExpManager.legou_new_user_settings_fix_3());
    }

    public static final void run$10(ARunnableS172S0000000_52 aRunnableS172S0000000_52) {
        ABManager.getInstance().getIntValue(true, "jingxuan_new_user_first_preload_launch_raw_1111", ClientExpManager.jingxuan_new_user_first_preload_launch_raw_1111());
        ABManager.getInstance().getIntValue(true, "jingxuan_new_user_first_launch_raw_623", ClientExpManager.jingxuan_new_user_first_launch_raw_623());
    }

    public static final void run$3(ARunnableS172S0000000_52 aRunnableS172S0000000_52) {
        ABManager.getInstance().getIntValue(true, "jingxuan_new_user_first_preload_launch_raw_2_1111", ClientExpManager.jingxuan_new_user_first_preload_launch_raw_2_1111());
        ABManager.getInstance().getIntValue(true, "jingxuan_new_user_first_launch_raw_2_623", ClientExpManager.jingxuan_new_user_first_launch_raw_2_623());
    }

    public static final void run$5(ARunnableS172S0000000_52 aRunnableS172S0000000_52) {
        ABManager.getInstance().getIntValue(true, "jingxuan_new_user_first_preload_launch_opt_2_1111", ClientExpManager.jingxuan_new_user_first_preload_launch_opt_2_1111());
        ABManager.getInstance().getIntValue(true, "jingxuan_new_user_first_launch_opt_2_623", ClientExpManager.jingxuan_new_user_first_launch_opt_2_623());
    }

    public static final void run$8(ARunnableS172S0000000_52 aRunnableS172S0000000_52) {
        ABManager.getInstance().getIntValue(true, "jingxuan_new_user_first_preload_launch_opt_1111", ClientExpManager.jingxuan_new_user_first_preload_launch_opt_1111());
        ABManager.getInstance().getIntValue(true, "jingxuan_new_user_first_launch_opt_623", ClientExpManager.jingxuan_new_user_first_launch_opt_623());
    }

    public static final void run$0(ARunnableS172S0000000_52 aRunnableS172S0000000_52) {
        JSONObject jSONObject;
        Gson gson = C2370771HkW.LIZ;
        ArrayList arrayList = new ArrayList();
        arrayList.add("safemode_dialog_show_v2");
        arrayList.add("safemode_dialog_button_exit_v2");
        arrayList.add("safemode_dialog_button_clean_v2");
        arrayList.add("safemode_clean_success_v2");
        arrayList.add("safemode_start_success");
        arrayList.add("safemode_protect_success_v2_1");
        arrayList.add("safemode_protect_success_v2_2");
        arrayList.add("safemode_protect_fail_v2");
        arrayList.add("safemode_protect_other_crash_v2");
        arrayList.add("safemode_kill_process_cancel_v2");
        arrayList.add("safemode_reach_roll_back");
        arrayList.add("safemode_done_roll_back");
        arrayList.add("safemode_roll_back_start_success");
        arrayList.add("safemode_roll_back_protect_fail_same");
        arrayList.add("safemode_roll_back_protect_fail_other");
        arrayList.add("safemode_roll_back_protect_success");
        arrayList.add("safemode_roll_back_protect_success_2");
        arrayList.add("safemode_reach_boot_protect");
        arrayList.add("safemode_in_protect_period");
        arrayList.add("safemode_make_snapshot_fail");
        arrayList.add("safemode_abort_roll_back");
        arrayList.add("safemode_roll_back_fail");
        arrayList.add("safemode_skip_crash");
        arrayList.add("safemode_handle_exception_error");
        arrayList.add("safemode_trigger_handle_exception");
        arrayList.add("safemode_stack_calc_exception");
        arrayList.add("safemode_settings_ab_info");
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_v2_event", 1);
        Iterator it = arrayList.iterator();
        boolean z = false;
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                String str2 = String.format("%s_params", str);
                if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean(str, false)) {
                    String string = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getString(str2, "");
                    if (!TextUtils.isEmpty(string)) {
                        jSONObject = new JSONObject(string);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    C2370781HkX.LJIJI.LIZIZ.report(str, jSONObject);
                    z = true;
                } else {
                    Context context = C2370751HkU.LIZIZ().LJFF;
                    if (context != null) {
                        File file = new File(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath(), "SafeModeReporter"), str);
                        ArrayList arrayList2 = new ArrayList();
                        try {
                            new DirectoryWalker<File>() { // from class: X.1Hkh
                                @Override // org.apache.commons.io.DirectoryWalker
                                public final void handleFile(File file2, int i, Collection<File> collection) {
                                    super.handleFile(file2, i, collection);
                                    collection.add(file2);
                                }
                            }.walk(file, arrayList2);
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.sa.saf19", "lo", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            File file2 = (File) it2.next();
                            try {
                                if (file2.exists()) {
                                    C2370781HkX.LJIJI.LIZIZ.report(str, new JSONObject(FileUtils.readFileToString(file2, Charset.forName("UTF-8"))));
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                }
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.ie.sa.saf", "rale", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                        }
                    }
                }
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.ie.sa.saf", "rale", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
        }
        if (z) {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.clear();
        }
        try {
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("safe_mode_exception_repo", 1);
            C2370781HkX.LJIJI.LIZIZ.reportStack(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.getString("exception_msg", ""), kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.getString("exception_type", ""), kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.getString("exception_stack", ""), kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.getString("log_tye", ""));
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.clear();
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ie.sa.saf", "rsta4", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
    }
}
