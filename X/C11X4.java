package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.11X4, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11X4 {
    public static final String LIZ = C11X4.class.getSimpleName();

    public static JSONObject LJIIIZ() {
        C11PA c11pa = (C11PA) C19565611Zz.LIZ(C11PA.class);
        if (c11pa != null) {
            return c11pa.getTTDownloaderAdSettings().optJSONObject("ad");
        }
        return new JSONObject();
    }

    public static long LJIIJ() {
        C11PA c11pa = (C11PA) C19565611Zz.LIZ(C11PA.class);
        if (c11pa != null) {
            long jOptLong = c11pa.getTTDownloaderAdSettings().optLong("next_install_min_interval");
            if (jOptLong != 0) {
                return jOptLong;
            }
        }
        return ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    }

    public static boolean LJIIIIZZ(int i) {
        if (DownloadSetting.obtain(i).optInt("clean_space_switch", 0) != 1) {
            return false;
        }
        return true;
    }

    public static DownloadSetting LJIIL(C11UM c11um) {
        return DownloadSetting.obtain(LJIILJJIL(c11um));
    }

    public static boolean LJFF(C11XA c11xa) {
        C11PA c11pa = (C11PA) C19565611Zz.LIZ(C11PA.class);
        if (c11xa != null) {
            if (LJIILIIL(c11xa).optInt("enable_special_applink_opt", 0) == 1) {
                return true;
            }
            return false;
        }
        if (c11pa != null && c11pa.getTTDownloaderAdSettings().optInt("enable_special_applink_opt", 0) == 1) {
            return true;
        }
        return false;
    }

    public static int LJIIJJI(C11XA c11xa) {
        if (!c11xa.LIZ.LIZJ) {
            if (LJIIIZ() == null) {
                return 2;
            }
            return LJIILIIL(c11xa).optInt("cancel_pause_optimise_show_dialog_count", 2);
        }
        return LJIILIIL(c11xa).optInt("cancel_pause_optimise_show_dialog_count", 2);
    }

    public static DownloadSetting LJIILIIL(C11XA c11xa) {
        if (c11xa == null) {
            return DownloadSetting.obtainGlobal();
        }
        int i = c11xa.LJFF;
        if (i != 0) {
            return DownloadSetting.obtain(i);
        }
        C11UI c11ui = c11xa.LIZ;
        if (c11ui.LIZJ) {
            return DownloadSetting.obtain(LJIIIZ());
        }
        JSONObject jSONObject = c11ui.LJIJJ;
        if (jSONObject != null) {
            return DownloadSetting.obtain(jSONObject);
        }
        return DownloadSetting.obtainGlobal();
    }

    public static JSONObject LJIILJJIL(C11UM c11um) {
        if (c11um == null) {
            return null;
        }
        if (c11um.isAd()) {
            return C11UP.LIZLLL(LJIIIZ(), c11um.getDownloadSettings());
        }
        return c11um.getDownloadSettings();
    }

    public static boolean LJIILL(C11XA c11xa) {
        String strOptString;
        JSONObject jSONObject;
        if (c11xa != null && (jSONObject = c11xa.LIZ.LJIIIZ) != null) {
            strOptString = jSONObject.optString("product_type");
        } else {
            strOptString = "";
        }
        if ((DownloadSetting.obtain(c11xa.LJFF).optInt("cancel_pause_optimise_disable_game_live", 0) != 1 && LJIILIIL(c11xa).optInt("cancel_pause_optimise_disable_game_live", 0) != 1) || c11xa.LIZ.LJJIJIL != 8 || !TextUtils.equals(strOptString, "live_union")) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(C11XA c11xa) {
        C11PA c11pa = (C11PA) C19565611Zz.LIZ(C11PA.class);
        try {
            if (c11xa.LJJLI) {
                JSONObject jSONObjectLJIIIZ = LJIIIZ();
                if (jSONObjectLJIIIZ != null) {
                    if (jSONObjectLJIIIZ.optInt("cancel_pause_optimise_switch", 0) == 1) {
                        return true;
                    }
                    return false;
                }
                if (LJIILIIL(c11xa).optInt("cancel_pause_optimise_switch", 0) == 1) {
                    return true;
                }
                return false;
            }
            if (!c11xa.LIZ.LIZJ) {
                JSONObject jSONObjectLJIIIZ2 = LJIIIZ();
                if (jSONObjectLJIIIZ2 != null && jSONObjectLJIIIZ2.optInt("cancel_pause_optimise_switch", 0) == 1) {
                    return true;
                }
                return false;
            }
            if (DownloadSetting.obtain(c11xa.LJFF).optInt("cancel_pause_optimise_switch", 0) == 1) {
                return true;
            }
            if (c11pa != null && c11pa.getTTDownloaderAdSettings().optInt("cancel_pause_optimise_switch", 0) == 1) {
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.DownloadSettingUtils", "checkJumpManagementOpen", "java/lang/Exception", ProfileManager.VERSION);
            C1303280juV.LIZ.monitorException(true, true, e, "check jump management open error");
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZJ(X.C11XA r9) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11X4.LIZJ(X.11XA):org.json.JSONObject");
    }

    public static boolean LJ(C11XA c11xa, String str) {
        JSONArray jSONArrayOptJSONArray;
        C11PA c11pa = (C11PA) C19565611Zz.LIZ(C11PA.class);
        if (c11xa == null) {
            if (c11pa != null) {
                jSONArrayOptJSONArray = c11pa.getTTDownloaderAdSettings().optJSONArray("special_applink_open_url_scheme_white_list");
            } else {
                jSONArrayOptJSONArray = null;
            }
        } else {
            jSONArrayOptJSONArray = LJIILIIL(c11xa).optJSONArray("special_applink_open_url_scheme_white_list");
        }
        return LJII(jSONArrayOptJSONArray, str, false);
    }

    public static boolean LJI(C11XA c11xa, String str) {
        JSONArray jSONArrayOptJSONArray;
        C11PA c11pa = (C11PA) C19565611Zz.LIZ(C11PA.class);
        if (c11xa == null) {
            if (c11pa != null) {
                jSONArrayOptJSONArray = c11pa.getTTDownloaderAdSettings().optJSONArray("special_applink_package_name_white_list");
            } else {
                jSONArrayOptJSONArray = null;
            }
        } else {
            jSONArrayOptJSONArray = LJIILIIL(c11xa).optJSONArray("special_applink_package_name_white_list");
        }
        return LJII(jSONArrayOptJSONArray, str, false);
    }

    public static boolean LIZ(C11UI c11ui, JSONObject jSONObject) {
        boolean z;
        JSONObject jSONObjectLJIILJJIL = LJIILJJIL(c11ui);
        boolean z2 = false;
        if (jSONObjectLJIILJJIL == null) {
            return false;
        }
        if (jSONObjectLJIILJJIL.optInt("ad_segment_download_switch", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        C11ZL.LJJIIJ(jSONObject, "ad_segment_download_switch", Boolean.valueOf(z));
        String str = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前是否命中分块下载的开关:");
        sb.append(z);
        C11W1.LJ(str, "checkEnableSegmentDownload", StringBuilderCache.release(sb));
        if (!z) {
            return false;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectLJIILJJIL.optJSONArray("ad_segment_download_white_list");
        C11ZL.LJJIIJ(jSONObject, "ad_segment_download_white_list", jSONArrayOptJSONArray);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("获取到的分块下载包名白名单为:");
        sb2.append(jSONArrayOptJSONArray);
        C11W1.LJ(str, "checkEnableSegmentDownload", StringBuilderCache.release(sb2));
        if (jSONObjectLJIILJJIL.optInt("enable_package_name_fuzzy_mapping", 0) == 1) {
            z2 = true;
        }
        return LJII(jSONArrayOptJSONArray, c11ui.LJFF, z2);
    }

    public static boolean LIZLLL(C11UI c11ui, JSONObject jSONObject) {
        boolean z;
        JSONObject jSONObjectLJIILJJIL = LJIILJJIL(c11ui);
        if (jSONObjectLJIILJJIL == null) {
            return false;
        }
        if (jSONObjectLJIILJJIL.optInt("ad_package_download_max_priority_switch", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        C11ZL.LJJIIJ(jSONObject, "ad_package_download_priority_switch", Boolean.valueOf(z));
        String str = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前是否命中提高下载优先级的开关:");
        sb.append(z);
        C11W1.LJ(str, "checkPackageDownloadPriority", StringBuilderCache.release(sb));
        if (z) {
            return true;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectLJIILJJIL.optJSONArray("ad_package_download_max_priority_white_list");
        C11ZL.LJJIIJ(jSONObject, "ad_package_download_priority_white_list", jSONArrayOptJSONArray);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("获取到提高下载优先级的白名单为:");
        sb2.append(jSONArrayOptJSONArray);
        C11W1.LJ(str, "checkPackageDownloadPriority", StringBuilderCache.release(sb2));
        return LJII(jSONArrayOptJSONArray, c11ui.LJFF, false);
    }

    public static boolean LJII(JSONArray jSONArray, String str, boolean z) {
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i);
                if (z) {
                    String[] strArrSplit = str.split("\\.");
                    String[] strArrSplit2 = strOptString.split("\\.");
                    int length = strArrSplit.length;
                    int length2 = strArrSplit2.length;
                    if (length == length2) {
                        return TextUtils.equals(str.replaceAll("\\d+$", ""), strOptString);
                    }
                    if (length > length2 && TextUtils.equals(strArrSplit[length - 1], "bytedance")) {
                        return TextUtils.equals(str.substring(0, (length - 9) - 2), strOptString);
                    }
                } else if (TextUtils.equals(strOptString, str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
