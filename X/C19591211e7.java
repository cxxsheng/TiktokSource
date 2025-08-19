package X;

import android.content.Context;
import android.os.Build;
import androidx.collection.RenamedSimpleArrayMap;
import androidx.core.content.PermissionChecker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11e7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19591211e7 {
    public static final RenamedSimpleArrayMap<String, Integer> LIZ;

    static {
        RenamedSimpleArrayMap<String, Integer> renamedSimpleArrayMap = new RenamedSimpleArrayMap<>(8);
        LIZ = renamedSimpleArrayMap;
        renamedSimpleArrayMap.put("com.android.voicemail.permission.ADD_VOICEMAIL", 14);
        renamedSimpleArrayMap.put("android.permission.BODY_SENSORS", 20);
        renamedSimpleArrayMap.put("android.permission.BODY_SENSORS_BACKGROUND", 33);
        renamedSimpleArrayMap.put("android.permission.READ_CALL_LOG", 16);
        renamedSimpleArrayMap.put("android.permission.READ_EXTERNAL_STORAGE", 16);
        renamedSimpleArrayMap.put("android.permission.USE_SIP", 9);
        renamedSimpleArrayMap.put("android.permission.WRITE_CALL_LOG", 16);
        renamedSimpleArrayMap.put("android.permission.SYSTEM_ALERT_WINDOW", 23);
        renamedSimpleArrayMap.put("android.permission.WRITE_SETTINGS", 23);
        renamedSimpleArrayMap.put("android.permission.READ_MEDIA_IMAGES", 33);
        renamedSimpleArrayMap.put("android.permission.READ_MEDIA_VIDEO", 33);
        renamedSimpleArrayMap.put("android.permission.READ_MEDIA_AUDIO", 33);
        renamedSimpleArrayMap.put("android.permission.READ_MEDIA_VISUAL_USER_SELECTED", 34);
    }

    public static boolean LIZ(Context context, String... strArr) {
        for (String str : strArr) {
            Integer num = LIZ.get(str);
            if ((num != null && Build.VERSION.SDK_INT < num.intValue()) || PermissionChecker.LIZIZ(context, str) == 0) {
                try {
                } catch (RuntimeException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.co.per.PermissionUtils", "hasSelfPermission", "java/lang/RuntimeException", ProfileManager.VERSION);
                }
            }
            return false;
        }
        return true;
    }
}
