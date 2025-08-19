package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.02Qo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C628702Qo {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(String directoryPath) {
        Intrinsics.checkNotNullParameter(directoryPath, "directoryPath");
        if (!StringsKt__StringsJVMKt.startsWith$default(directoryPath, "gecko_", false, 2, null) || directoryPath.length() <= 6) {
            return false;
        }
        return true;
    }

    public static List LIZLLL(String str) {
        if (!LIZIZ(str)) {
            return new ArrayList();
        }
        String str2 = null;
        String strSubstring = str.substring(StringsKt__StringsKt.indexOf$default((CharSequence) str, "gecko_", 0, false, 6, (Object) null) + 6);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        if (TextUtils.isEmpty(strSubstring)) {
            return new ArrayList();
        }
        Map<String, String> accessKeyDirs = GeckoGlobalManager.inst().getAccessKeyDirs();
        if (accessKeyDirs != null) {
            str2 = accessKeyDirs.get(strSubstring);
        }
        if (TextUtils.isEmpty(str2)) {
            return new ArrayList();
        }
        File file = new File(str2, strSubstring);
        if (file.exists() && !file.isFile()) {
            Map map = (Map) SettingsManager.getInstance().getValueSafely("gecko_auto_clean_approved_channel_list", Map.class, C014D.LIZ);
            if (map != null) {
                List list = (List) map.get(strSubstring);
                if (list != null && !list.isEmpty()) {
                    File[] fileArrListFiles = file.listFiles();
                    Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "listFiles(...)");
                    ArrayList arrayList = new ArrayList();
                    for (File file2 : fileArrListFiles) {
                        if (!list.contains(file2.getName())) {
                            arrayList.add(file2);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((File) it.next()).getAbsolutePath());
                    }
                    return arrayList2;
                }
            }
            return new ArrayList();
        }
        return new ArrayList();
    }

    public static void LIZJ(File file, long j) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("channel", file.getName());
            jSONObject.put("absolutePath", file.getAbsolutePath());
            jSONObject.put("expiryDays", j);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("gecko_expire_auto_clean", jSONObject, "com.aweme.storage.autoclean.GeckoExpireAutoClean", "com.aweme.storage.autoclean.GeckoExpireAutoClean", "onEvent", "(Ljava/io/File;J)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.aw.sto1.aut3.gec10", "oe", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZ(long j, String directoryPath) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(directoryPath, "directoryPath");
        try {
            ArrayList arrayList = (ArrayList) LIZLLL(directoryPath);
            if (arrayList.isEmpty()) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                File file = new File((String) it.next());
                C629802Qz.LIZIZ(file, j);
                if (file.isDirectory() && ((fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0)) {
                    FilesKt__UtilsKt.deleteRecursively(file);
                    LIZJ(file, j);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.aw.sto1.aut3.gec10", "deleteExpiredFiles$storage_release", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
