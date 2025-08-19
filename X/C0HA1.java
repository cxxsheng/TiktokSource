package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.usergrowth.data.deviceinfo.HostCommonServices;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;

/* renamed from: X.0HA1, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HA1 {
    public static String LIZJ;
    public static volatile C0HA1 LIZLLL;
    public InterfaceC443100HIz LIZ;
    public final String[] LIZIZ = {"com.huawei.android.launcher", "com.oppo.launcher", "com.android.launcher", "com.bbk.launcher2", "com.vivo.launcher", "com.miui.miuilite", "com.miui.home", "com.miui.miuihome", "com.miui.miuihome2", "com.miui.mihome", "com.miui.mihome2", "com.i.miui.launcher"};

    public static C0HA1 LIZ() {
        if (LIZLLL == null) {
            synchronized (C0HA1.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C0HA1();
                }
            }
        }
        return LIZLLL;
    }

    public static String LIZIZ(Context context) {
        ActivityInfo activityInfo;
        if (context == null) {
            return null;
        }
        if (TextUtils.isEmpty(LIZJ)) {
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.HOME");
            ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
            if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null) {
                if ("android".equals(activityInfo.packageName)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("IconLocationGetter -> ");
                    sb.append(resolveInfoResolveActivity.activityInfo.packageName);
                    HostCommonServices.LJ(StringBuilderCache.release(sb));
                    LIZJ = "";
                } else {
                    LIZJ = resolveInfoResolveActivity.activityInfo.packageName;
                }
            } else {
                HostCommonServices.LJ("IconLocationGetter -> res == null || res.activityInfo == null");
                LIZJ = "";
            }
        }
        return LIZJ;
    }
}
