package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.02Pk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C625702Pk {
    public static List<String> LIZ(Application application, String str) {
        ArrayList arrayList;
        String str2;
        String string;
        String str3;
        ClassLoader classLoader;
        if (str == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            String[] strArrSplit = str.split("Caused by:");
            int length = strArrSplit.length;
            if (strArrSplit.length > 1) {
                str2 = strArrSplit[length - 1];
            } else {
                str2 = strArrSplit[0];
            }
            for (String str4 : str2.split("\tat ")) {
                if (str4 == null) {
                    string = null;
                } else {
                    String[] strArrSplit2 = str4.split("\\.");
                    StringBuffer stringBuffer = new StringBuffer();
                    if (strArrSplit2.length > 3) {
                        int length2 = strArrSplit2.length - 2;
                        int i = length2 - 1;
                        for (int i2 = 0; i2 < length2; i2++) {
                            stringBuffer.append(strArrSplit2[i2]);
                            if (i2 < i) {
                                stringBuffer.append(".");
                            }
                        }
                    }
                    string = stringBuffer.toString();
                }
                arrayList.add(string);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str5 = (String) it.next();
                if (str5 != null) {
                    try {
                        classLoader = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str5).getClassLoader();
                    } catch (ClassNotFoundException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.ai.plu26", "gcla8", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                        classLoader = null;
                    }
                    if (classLoader != null && !arrayList2.contains(classLoader)) {
                        arrayList2.add(classLoader);
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            String string2 = it2.next().toString();
            if (string2.contains("mira")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(application).getPath());
                String str6 = File.separator;
                sb.append(str6);
                sb.append("plugins");
                sb.append(str6);
                String str7 = string2.split(StringBuilderCache.release(sb))[1];
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str6);
                sb2.append("version");
                str3 = str7.split(StringBuilderCache.release(sb2))[0];
            } else {
                str3 = null;
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
        }
        return arrayList3;
    }
}
