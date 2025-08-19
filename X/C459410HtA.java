package X;

import O.O;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.lang.reflect.Field;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HtA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459410HtA {
    public static volatile String LIZ;
    public static final Map<String, Integer> LIZIZ;
    public static final Map<String, Field> LIZJ;

    public static String LIZLLL() {
        if (LIZ == null) {
            synchronized (C459410HtA.class) {
                if (LIZ == null) {
                    LIZ = LJFF();
                }
            }
        }
        return LIZ;
    }

    public static int LJ() {
        Integer num = (Integer) ((HashMap) LIZIZ).get(LIZLLL());
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    static {
        HashMap map = new HashMap();
        LIZIZ = map;
        LIZJ = new HashMap();
        map.put("armeabi", 32);
        map.put("armeabi-v7a", 32);
        map.put("arm64-v8a", 64);
        map.put("x86", 32);
        map.put("x86_64", 64);
        map.put("mips", 32);
        map.put("mips64", 64);
        LIZ = LJFF();
    }

    public static String LIZJ() {
        try {
            StringBuilder sb = new StringBuilder();
            if (Build.SUPPORTED_ABIS.length > 0) {
                int i = 0;
                while (true) {
                    String[] strArr = Build.SUPPORTED_ABIS;
                    if (i >= strArr.length) {
                        break;
                    }
                    sb.append(strArr[i]);
                    if (i != strArr.length - 1) {
                        sb.append(", ");
                    }
                    i++;
                }
            } else {
                sb = new StringBuilder(Build.CPU_ABI);
            }
            TextUtils.isEmpty(sb.toString());
            return sb.toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.abi1", "gcpabi", "java/lang/Exception", ProfileManager.VERSION);
            return "unknown";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0088 A[Catch: all -> 0x0099, TryCatch #5 {all -> 0x0099, blocks: (B:7:0x0048, B:10:0x005d, B:19:0x0077, B:21:0x0088, B:15:0x006a, B:17:0x0071), top: B:57:0x0048, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJFF() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C459410HtA.LJFF():java.lang.String");
    }

    public static Map<String, List<ZipEntry>> LIZIZ(ZipFile zipFile) {
        boolean zMatches;
        String[] strArrSplit;
        HashMap map = new HashMap();
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^lib/[^/]+/lib[^/]+.so$");
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            if (!zipEntryNextElement.isDirectory()) {
                try {
                    zMatches = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(zipEntryNextElement.getName()).matches();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.abi1", "getAllSoZipEntries", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    zMatches = false;
                }
                if (zMatches && (strArrSplit = zipEntryNextElement.getName().split(File.separator)) != null && strArrSplit.length >= 2) {
                    String str = strArrSplit[strArrSplit.length - 2];
                    if (((HashMap) LIZIZ).containsKey(str)) {
                        if (map.get(str) == null) {
                            map.put(str, new LinkedList());
                        }
                        ((List) map.get(str)).add(zipEntryNextElement);
                    }
                }
            }
        }
        return map;
    }

    public static Object LJI(Object obj) throws NoSuchFieldException, SecurityException {
        Field declaredField;
        if (obj != null) {
            Class<?> superclass = obj.getClass();
            if (!TextUtils.isEmpty("primaryCpuAbi")) {
                new StringBuilder();
                String strC = O.C(superclass.toString(), "#primaryCpuAbi");
                Map<String, Field> map = LIZJ;
                synchronized (map) {
                    declaredField = (Field) ((HashMap) map).get(strC);
                }
                if (declaredField == null) {
                    while (true) {
                        if (superclass != null) {
                            try {
                                declaredField = superclass.getDeclaredField("primaryCpuAbi");
                                if (!declaredField.isAccessible()) {
                                    declaredField.setAccessible(true);
                                }
                                Map<String, Field> map2 = LIZJ;
                                synchronized (map2) {
                                    ((HashMap) map2).put(strC, declaredField);
                                }
                                break;
                            } catch (NoSuchFieldException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.abi1", "gfie", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                                superclass = superclass.getSuperclass();
                            }
                        } else {
                            declaredField = null;
                            break;
                        }
                    }
                } else if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                if (declaredField == null) {
                    return null;
                }
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField.get(obj);
            }
            throw new IllegalArgumentException("The field name must not be blank");
        }
        throw new IllegalArgumentException("target object must not be null");
    }

    public static void LIZ(String str, String str2, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.ah.uti.abi1", "acat", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
