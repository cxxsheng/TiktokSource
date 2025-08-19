package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.helper.NativeLibHelper;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttmd5.TTMd5;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.LinkedList;
import java.util.List;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1Fl6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320171Fl6 {
    public static volatile boolean LJI;
    public static final Object LJII = new Object();
    public final C2320221FlB LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ = new LinkedList();
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;

    public static boolean LIZIZ(Plugin plugin) {
        String strLJIIL;
        try {
            File file = new File(C458640Hrv.LJII(plugin.a, plugin.c));
            if (!file.exists() || file.list() == null || file.list().length <= 0) {
                return true;
            }
            if (!plugin.x) {
                plugin.LJIIJJI();
            }
            int iLJIIIZ = plugin.LJIIIZ();
            if (iLJIIIZ > 0) {
                strLJIIL = C458640Hrv.LJIIL(iLJIIIZ, plugin.a);
            } else {
                strLJIIL = "";
            }
            File file2 = new File(strLJIIL);
            if (!file2.exists()) {
                return false;
            }
            if (new ZipFile(file2).getEntry(String.format("lib/%s/", NativeLibHelper.getHostAbi())) != null) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.morpheus.mir.do.DiffPatchInfo", "isFullApk", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public C2320171Fl6(C2320221FlB c2320221FlB, JSONObject jSONObject) {
        this.LIZ = c2320221FlB;
        this.LIZIZ = jSONObject.optString("url");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("backup_urls");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                ((LinkedList) this.LIZJ).add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
            }
        }
        this.LIZLLL = jSONObject.optString("md5");
        this.LJ = jSONObject.optString("sha256");
        this.LJFF = jSONObject.optInt("alg");
    }

    public static String LIZ(File file, String str) throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        int iIntValue;
        long jLongValue;
        try {
            Method declaredMethod = TTMd5.class.getDeclaredMethod("parserTTMd5Args", String.class);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{str});
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                Field declaredField = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass().getDeclaredField("sampleCount");
                declaredField.setAccessible(true);
                iIntValue = ((Integer) declaredField.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke)).intValue();
                Field declaredField2 = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass().getDeclaredField("sampleSize");
                declaredField2.setAccessible(true);
                jLongValue = ((Long) declaredField2.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke)).longValue();
            } else {
                iIntValue = -1;
                jLongValue = -1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sampleCount =");
            sb.append(iIntValue);
            sb.append(" sampleSize =");
            sb.append(jLongValue);
            MiraLogger.LIZIZ("DiffPatchInfo", StringBuilderCache.release(sb), null);
            return TTMd5.ttmd5(file, iIntValue, jLongValue);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.morpheus.mir.do.DiffPatchInfo", "getTTMd5", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ERROR: ");
            sb2.append(e);
            MiraLogger.LIZIZ("DiffPatchInfo", StringBuilderCache.release(sb2), null);
            return "";
        }
    }
}
