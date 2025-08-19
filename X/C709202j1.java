package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.02j1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C709202j1 {
    public static void LIZ(ClassLoader classLoader, String str) {
        if (TextUtils.isEmpty(str)) {
            ALog.e("RegisterDexFileHelper", "tryRegisterDexFile: packageName is empty ");
            return;
        }
        if (classLoader == null) {
            ALog.e("RegisterDexFileHelper", "tryRegisterDexFile: classLoader is null");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dex_opt_v_");
        sb.append(str);
        sb.append(".txt");
        String strRelease = StringBuilderCache.release(sb);
        ArrayList arrayList = new ArrayList();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(ApplicationHolder.getResources().getAssets().open(strRelease)));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                } else {
                    arrayList.add(line);
                }
            }
            bufferedReader.close();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.op.reg8.reg9", "reaclalifass1", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("RegisterDexFileHelper", "readClassListFromAsset failed ", th);
        }
        if (arrayList.isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryRegisterDexFile()  classList is empty called with: packageName = [");
            sb2.append(str);
            sb2.append("], classLoader = [");
            sb2.append(classLoader);
            sb2.append("]");
            ALog.e("RegisterDexFileHelper", StringBuilderCache.release(sb2));
            return;
        }
        System.currentTimeMillis();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (TextUtils.isEmpty(str2)) {
                ALog.e("RegisterDexFileHelper", "tryRegisterDexFile: classname is empty");
            } else {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str2, false, classLoader);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.op.reg8.reg9", "regbprecla", "java/lang/Throwable", ProfileManager.VERSION);
                    ALog.e("RegisterDexFileHelper", "try dex with class failed");
                }
            }
        }
    }
}
