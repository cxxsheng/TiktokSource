package X;

import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.appdownloader.listener.BdpDownloadResponse;
import com.bytedance.bdp.app.miniapp.appdownloader.task.BdpDownloadTask;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.core.IAppInfo;
import org.json.JSONObject;

/* renamed from: X.12Ju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19778312Ju {
    public static String LIZ(BdpDownloadResponse bdpDownloadResponse, String str) {
        BdpDownloadTask bdpDownloadTask;
        JSONObject jSONObject;
        if (bdpDownloadResponse == null || (bdpDownloadTask = bdpDownloadResponse.a) == null || (jSONObject = bdpDownloadTask.h) == null) {
            return "";
        }
        return jSONObject.optString(str);
    }

    public static void LIZJ(IAppInfo iAppInfo, String str, String str2) {
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_app_install_result", iAppInfo);
        builder.kv("result_type", str);
        if (str2 == null) {
            str2 = "";
        }
        builder.kv("product_type", str2);
        builder.build().flush();
    }

    public static void LIZIZ(IAppInfo iAppInfo, BdpDownloadResponse bdpDownloadResponse, String str, int i, String str2) {
        JSONObject jSONObject;
        String strOptString;
        boolean z;
        BdpDownloadTask bdpDownloadTask;
        String str3;
        BdpDownloadTask bdpDownloadTask2;
        BdpDownloadTask bdpDownloadTask3;
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_app_download_result", iAppInfo);
        builder.kv("result_type", str);
        builder.kv("code", Integer.valueOf(i));
        builder.kv("msg", str2);
        JSONObject jSONObject2 = null;
        if (bdpDownloadResponse != null && (bdpDownloadTask3 = bdpDownloadResponse.a) != null) {
            jSONObject = bdpDownloadTask3.h;
        } else {
            jSONObject = null;
        }
        if (jSONObject != null) {
            strOptString = jSONObject.optString("use_downloader");
        } else {
            strOptString = "default";
        }
        builder.kv("use_downloader", strOptString);
        if (bdpDownloadResponse != null && (bdpDownloadTask2 = bdpDownloadResponse.a) != null) {
            z = bdpDownloadTask2.i;
        } else {
            z = false;
        }
        builder.kv("download_in_main_process", Boolean.valueOf(z));
        String str4 = "";
        if (bdpDownloadResponse != null && (bdpDownloadTask = bdpDownloadResponse.a) != null && (str3 = bdpDownloadTask.j) != null) {
            str4 = str3;
        }
        builder.kv("product_type", str4);
        if (bdpDownloadResponse != null) {
            jSONObject2 = bdpDownloadResponse.e;
        }
        builder.addKVJsonObject(jSONObject2);
        String strLIZ = LIZ(bdpDownloadResponse, "location");
        if (!TextUtils.isEmpty(strLIZ)) {
            builder.kv("location", strLIZ);
        }
        String strLIZ2 = LIZ(bdpDownloadResponse, "item_id");
        if (!TextUtils.isEmpty(strLIZ2)) {
            builder.kv("item_id", strLIZ2);
        }
        String strLIZ3 = LIZ(bdpDownloadResponse, "groupId");
        if (!TextUtils.isEmpty(strLIZ3)) {
            builder.kv("groupId", strLIZ3);
        }
        String strLIZ4 = LIZ(bdpDownloadResponse, "searchId");
        if (!TextUtils.isEmpty(strLIZ4)) {
            builder.kv("searchId", strLIZ4);
        }
        String strLIZ5 = LIZ(bdpDownloadResponse, "pageEnterFrom");
        if (!TextUtils.isEmpty(strLIZ5)) {
            builder.kv("pageEnterFrom", strLIZ5);
        }
        String strLIZ6 = LIZ(bdpDownloadResponse, "daoliuClick");
        if (!TextUtils.isEmpty(strLIZ6)) {
            builder.kv("daoliuClick", strLIZ6);
        }
        String strLIZ7 = LIZ(bdpDownloadResponse, "isAlert");
        if (!TextUtils.isEmpty(strLIZ7)) {
            builder.kv("isAlert", strLIZ7);
        }
        String strLIZ8 = LIZ(bdpDownloadResponse, "daoliuGroupId");
        if (!TextUtils.isEmpty(strLIZ8)) {
            builder.kv("daoliuGroupId", strLIZ8);
        }
        String strLIZ9 = LIZ(bdpDownloadResponse, "enter_micro_pattern");
        if (!TextUtils.isEmpty(strLIZ9)) {
            builder.kv("enter_micro_pattern", strLIZ9);
        }
        builder.build().flush();
    }
}
