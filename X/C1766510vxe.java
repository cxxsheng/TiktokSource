package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0vxe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766510vxe {
    public static boolean LIZ;
    public static final List<String> LIZIZ;
    public static final List<String> LIZJ;
    public static final List<String> LIZLLL;
    public static Class<?> LJ;
    public static Method LJFF;
    public static final boolean LJI;
    public static final List<String> LJII;
    public static final List<String> LJIIIIZZ;

    static {
        Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        new C1766500vxd();
        boolean z = true;
        LIZ = true;
        ArrayList arrayList = new ArrayList();
        LIZIZ = arrayList;
        LIZJ = new ArrayList();
        new ArrayList();
        LIZLLL = new ArrayList();
        LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"c++_shared", "ttboringssl", "ttcrypto"});
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"NLEPresetJni", "NLEMediaPublicJni", "NLEMediaJni", "NLETemplateModelJni", "nlepresetJni", "ttvesdk", "effect", "gaia_lib", "AGFX"});
        LJIIIIZZ = listListOf;
        arrayList.addAll(listListOf);
        File file = new File("/data/local/tmp/ve/vehook_conf.json");
        boolean z2 = false;
        if (file.exists()) {
            JSONObject jSONObject = new JSONObject(FilesKt__FileReadWriteKt.readText$default(file, null, 1, null));
            if (!jSONObject.has("enable") || JSONObjectProtectorUtils.getBoolean(jSONObject, "enable")) {
                LIZ = false;
                if (jSONObject.has("exclude_libs")) {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "exclude_libs");
                    int length = jSONArray.length();
                    int i = 0;
                    while (i < length) {
                        int i2 = i + 1;
                        String libraryName = JSONArrayProtectorUtils.getString(jSONArray, i);
                        Intrinsics.checkNotNullExpressionValue(libraryName, "libraryName");
                        if (libraryName.length() > 0 && StringsKt__StringsJVMKt.startsWith$default(libraryName, "lib", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(libraryName, ".so", false, 2, null)) {
                            List<String> list = LIZJ;
                            String strSubstring = libraryName.substring(3, libraryName.length() - 3);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                            ((ArrayList) list).add(strSubstring);
                        }
                        i = i2;
                    }
                }
                if (jSONObject.has("extra_libs")) {
                    JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject, "extra_libs");
                    int length2 = jSONArray2.length();
                    int i3 = 0;
                    while (i3 < length2) {
                        int i4 = i3 + 1;
                        String libraryName2 = JSONArrayProtectorUtils.getString(jSONArray2, i3);
                        Intrinsics.checkNotNullExpressionValue(libraryName2, "libraryName");
                        if (libraryName2.length() > 0 && StringsKt__StringsJVMKt.startsWith$default(libraryName2, "lib", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(libraryName2, ".so", false, 2, null)) {
                            List<String> list2 = LIZIZ;
                            String strSubstring2 = libraryName2.substring(3, libraryName2.length() - 3);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                            ((ArrayList) list2).add(strSubstring2);
                        }
                        i3 = i4;
                    }
                }
                ((ArrayList) LIZJ).addAll(LJII);
            }
        }
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.VEHook");
            LJ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.tecommonenvinitializer.diagnosis.VEHookWrapper$Companion", "checkVEHookIntegration", "java/lang/Throwable", ProfileManager.VERSION);
            LJ = null;
            LJFF = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
            LJFF = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("hook", String[].class, Integer.TYPE);
            if (LJFF == null) {
                z = false;
            }
            z2 = z;
        }
        LJI = z2;
    }
}
