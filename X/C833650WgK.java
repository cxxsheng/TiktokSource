package X;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Process;
import com.bytedance.memoryx.StringBuilderCache;
import java.text.SimpleDateFormat;

/* renamed from: X.0WgK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C833650WgK {
    public static volatile boolean LIZ;
    public static int LIZIZ;

    public static void LIZ(Activity activity, SharedPreferences sharedPreferences, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TIME");
        sb.append(new SimpleDateFormat("yyyyMMddHHmmssSSS").format(Long.valueOf(System.currentTimeMillis())));
        sb.append("PID");
        sb.append(Process.myPid());
        sb.append("TAG");
        sb.append(str);
        sb.append("NAME");
        sb.append(activity.getClass().getName());
        String strRelease = StringBuilderCache.release(sb);
        String string = sharedPreferences.getString("last_front_background_of_main_proc", null);
        if (string != null && !string.isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(string);
            sb2.append("\n");
            sb2.append(strRelease);
            strRelease = StringBuilderCache.release(sb2);
            String[] strArrSplit = strRelease.split("\n");
            if (strArrSplit.length > 128) {
                StringBuilder sb3 = new StringBuilder();
                for (int i = 28; i < strArrSplit.length; i++) {
                    if (strArrSplit[i] != null) {
                        if (sb3.length() > 0) {
                            sb3.append("\n");
                        }
                        sb3.append(strArrSplit[i]);
                    }
                }
                strRelease = sb3.toString();
            }
        }
        sharedPreferences.edit().putString("last_front_background_of_main_proc", strRelease).commit();
    }
}
