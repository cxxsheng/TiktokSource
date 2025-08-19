package X;

import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.backflow.command.utils.ShareCommandImageKeva;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.language.RegionHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0zRj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900480zRj {
    public static final String LIZ = C1900480zRj.class.getSimpleName();

    public static void LIZIZ(String str) {
        String str2 = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareCommandImageUtilV2 >>> saveImgFileName >>> command=");
        sb.append(str);
        CrashlyticsWrapper.log(4, str2, StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String string = ShareCommandImageKeva.LIZ().getString("img_command_list", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (!TextUtils.isEmpty(string)) {
            linkedHashSet.addAll(Arrays.asList(string.split(Constants.ACCEPT_TIME_SEPARATOR_SP)));
        }
        if (linkedHashSet.size() >= 5) {
            Iterator it = linkedHashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (!TextUtils.isEmpty((String) it.next())) {
                    it.remove();
                    break;
                }
            }
        }
        linkedHashSet.add(str);
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            sb2.append((String) it2.next());
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String shareImgCommand = sb2.toString();
        Intrinsics.checkNotNullParameter(shareImgCommand, "shareImgCommand");
        ShareCommandImageKeva.LIZ().storeString("img_command_list", shareImgCommand);
    }

    public static boolean LIZ(Uri uri, String str, boolean z) {
        String str2 = LIZ;
        CrashlyticsWrapper.log(4, str2, "ShareCommandImageUtilV2#isUselessImg");
        File file = new File(str);
        if (!file.exists()) {
            return true;
        }
        if (System.currentTimeMillis() - file.lastModified() > 1800000) {
            C20648415kF.LIZIZ(0, new JSONObject());
            return true;
        }
        if (!z && !ABManager.getInstance().getBooleanValue(true, "reflow_image_opt", 31744, false)) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(UGFileUtilsKt.getBitMapStream(uri), null, options);
            if (RegionHelper.LJ()) {
                if (options.outHeight > 3000 || options.outWidth > 1243) {
                    C20648415kF.LIZIZ(7, new JSONObject());
                    return true;
                }
            } else if (options.outHeight > 2437 || options.outWidth > 1243) {
                C20648415kF.LIZIZ(7, new JSONObject());
                return true;
            }
        }
        String string = ShareCommandImageKeva.LIZ().getString("img_command_list", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (!TextUtils.isEmpty(string)) {
            linkedHashSet.addAll(Arrays.asList(string.split(Constants.ACCEPT_TIME_SEPARATOR_SP)));
        }
        if (linkedHashSet.contains(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isUselessImg()这个图片或者视频已经识别过了: filePath = [");
            sb.append(str);
            sb.append("], isVideo ");
            sb.append(z);
            CrashlyticsWrapper.log(4, str2, StringBuilderCache.release(sb));
            C20648415kF.LIZIZ(9, new JSONObject());
            C0T8S.LIZ(true);
            return true;
        }
        if (z) {
            CrashlyticsWrapper.log(4, str2, "ShareCommandImageUtilV2#getLastDownloadVideo");
            String string2 = ShareCommandImageKeva.LIZ().getString("sp_share_video_key", "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (TextUtils.equals(str, string2)) {
                C0T8S.LIZ(true);
                return true;
            }
        }
        return false;
    }
}
