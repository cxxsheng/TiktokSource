package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UgPrivacySecurityOptSettings;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.backflow.command.utils.ShareCommandImageKeva;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.language.RegionHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0zRk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900490zRk {
    public static String LIZ(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            return "";
        }
        if (C3064010p.LIZ()) {
            CrashlyticsWrapper.log(4, C1900480zRj.LIZ, "ShareCommandImageUtilV2#getLastDownloadVideo");
            String string = ShareCommandImageKeva.LIZ().getString("sp_share_video_key", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context.getApplicationContext(), "share_command", 0);
        if (sharedPreferences == null) {
            return "";
        }
        return sharedPreferences.getString("sp_share_video_key", "");
    }

    public static void LIZIZ(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isUselessImg()这个图片或者视频已经识别过了: filePath = [");
        sb.append(str);
        sb.append("], isVideo ");
        sb.append(z);
        CrashlyticsWrapper.log(4, "CommandObserver", StringBuilderCache.release(sb));
        C20648415kF.LIZIZ(9, new JSONObject());
        C0T8S.LIZ(false);
    }

    public static void LIZLLL(Context context, String str) {
        if (C3064010p.LIZ()) {
            C1900480zRj.LIZIZ(str);
            return;
        }
        C1900480zRj.LIZIZ(str);
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context.getApplicationContext(), "share_command", 0);
        String string = sharedPreferences.getString("img_command_list", null);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (!TextUtils.isEmpty(string)) {
            linkedHashSet.addAll(Arrays.asList(string.split(Constants.ACCEPT_TIME_SEPARATOR_SP)));
        }
        if (linkedHashSet.size() >= 5) {
            Iterator it = linkedHashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (next != null) {
                    linkedHashSet.remove(next);
                    break;
                }
            }
        }
        linkedHashSet.add(str);
        StringBuilder sb = new StringBuilder();
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sharedPreferences.edit().putString("img_command_list", sb.toString()).apply();
    }

    public static boolean LIZJ(Uri uri, String str, Context context, boolean z) {
        File file = new File(str);
        HashMap map = new HashMap(1);
        if (!file.exists()) {
            map.put("msg", "file no exits");
            C1155710g4U.LIZ("is useless img", map);
            return true;
        }
        if (System.currentTimeMillis() - file.lastModified() > 1800000) {
            map.put("msg", "time out 30");
            C1155710g4U.LIZ("is useless img", map);
            C20648415kF.LIZIZ(0, new JSONObject());
            return true;
        }
        if (!z && !ABManager.getInstance().getBooleanValue(true, "reflow_image_opt", 31744, false)) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(UGFileUtilsKt.getBitMapStream(uri), null, options);
            if (RegionHelper.LJ()) {
                if (options.outHeight > 3000 || options.outWidth > 1243) {
                    map.put("msg", "height or width big");
                    C1155710g4U.LIZ("is useless img", map);
                    C20648415kF.LIZIZ(7, new JSONObject());
                    return true;
                }
            } else if (options.outHeight > 2437 || options.outWidth > 1243) {
                map.put("msg", "height or width big");
                C1155710g4U.LIZ("is useless img", map);
                C20648415kF.LIZIZ(7, new JSONObject());
                return true;
            }
        }
        String string = KevaSpAopHook.getSharedPreferences(context.getApplicationContext(), "share_command", 0).getString("img_command_list", null);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (!TextUtils.isEmpty(string)) {
            linkedHashSet.addAll(Arrays.asList(string.split(Constants.ACCEPT_TIME_SEPARATOR_SP)));
        }
        if (UgPrivacySecurityOptSettings.LIZ()) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                if (str.contains((String) it.next())) {
                    LIZIZ(str, z);
                    return true;
                }
            }
        }
        if (linkedHashSet.contains(str)) {
            LIZIZ(str, z);
            return true;
        }
        if (!z || (!str.contains(LIZ(context)) && !LIZ(context).contains(str))) {
            return false;
        }
        C0T8S.LIZ(false);
        return true;
    }
}
