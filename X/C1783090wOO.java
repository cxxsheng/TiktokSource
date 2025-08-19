package X;

import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import android.util.Size;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wOO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783090wOO {
    public static int LIZIZ(String str) throws IllegalArgumentException {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9)).intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.med.ut.med13", "gmeddu", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("MediaEditUtil", "", e);
            return 0;
        }
    }

    public static String LIZ(String str) {
        String strRelease;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        File file = new File(str);
        String name = file.getName();
        int iLastIndexOf = name.lastIndexOf(".");
        if (iLastIndexOf > 0) {
            name = name.substring(0, iLastIndexOf);
        }
        if (name.indexOf("-edited") > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(name);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(System.currentTimeMillis());
            sb.append(".mp4");
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(name);
            sb2.append("-edited");
            sb2.append(".mp4");
            strRelease = StringBuilderCache.release(sb2);
        }
        return new File(file.getParentFile(), strRelease).getAbsolutePath();
    }

    public static Size LIZJ(String str) throws IllegalArgumentException {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 18);
            String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 19);
            if (Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 24)).intValue() == 90) {
                return new Size(Integer.valueOf(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2).intValue(), Integer.valueOf(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata).intValue());
            }
            return new Size(Integer.valueOf(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata).intValue(), Integer.valueOf(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2).intValue());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.med.ut.med13", "gvisi", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("MediaEditUtil", "", e);
            return null;
        }
    }

    public static void LIZLLL(BdpAppContext bdpAppContext, int i, long j) throws JSONException {
        int i2;
        if (i != -1007) {
            if (i != -1005) {
                if (i != 0) {
                    if (i != -1001) {
                        if (i != -1000) {
                            i2 = -2001;
                        } else {
                            i2 = -2003;
                        }
                    } else {
                        i2 = -2000;
                    }
                } else {
                    i2 = 0;
                }
            } else {
                i2 = -2002;
            }
        } else {
            i2 = -2004;
        }
        JSONObject jSONObject = new JSONObject();
        if (j > 0) {
            try {
                jSONObject.put("duration", j);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.med.ut.med13", "moedsta", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.eWithThrowable("MediaEditUtil", "", e);
            }
        }
        C486640Ivz.LIZJ(bdpAppContext, null, null, "mp_vesdk_edit", i2, jSONObject);
    }
}
