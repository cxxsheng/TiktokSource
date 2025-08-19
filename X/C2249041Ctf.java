package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Ctf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249041Ctf implements InterfaceC1271760j5f {
    public final Context a;
    public final String b;
    public final Class<? extends Activity> c;
    public C2249051Ctg d;
    public boolean e;

    @Override // X.InterfaceC1271760j5f
    public final boolean open(String str) {
        return LIZJ(null, null, str);
    }

    @Override // X.InterfaceC1271760j5f
    public final boolean LIZIZ(Activity activity, String str) {
        return LIZJ(activity, null, str);
    }

    @Override // X.InterfaceC1271760j5f
    public final boolean LIZ(Activity activity, View view, String str) {
        return LIZJ(activity, view, str);
    }

    public C2249041Ctf(Context context, String str, Class<? extends Activity> cls) {
        this.a = context;
        this.b = str;
        this.c = cls;
    }

    public final boolean LIZJ(Activity activity, View view, String str) throws JSONException {
        Context context;
        Intent intent;
        HashMap map;
        C2249051Ctg c2249051Ctg;
        int i;
        int i2;
        int i3;
        int i4;
        if (activity != null) {
            context = activity;
        } else {
            context = this.a;
        }
        boolean z = false;
        if (context == null) {
            return false;
        }
        if (this.e) {
            if (!SmartRouter.canOpen(str)) {
                try {
                    if (TextUtils.isEmpty(str)) {
                        str = "empty url";
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("service", "in_app_router_no_matched");
                    jSONObject.put("open_url", str);
                    MonitorUtils.monitorCommonLog("common_log", jSONObject);
                    return false;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ro.act62", "mo", "java/lang/Exception", ProfileManager.VERSION);
                    return false;
                }
            }
            if (this.d == null) {
                if (view == null) {
                    SmartRouter.buildRoute(context, str).open();
                } else {
                    Intent intentBuildIntent = SmartRouter.buildRoute(context, str).buildIntent();
                    if (intentBuildIntent == null) {
                        return false;
                    }
                    C1EAQ c1eaqLIZJ = ActivityOptionsCompat.LIZJ(view, view.getWidth() / 2, view.getHeight() / 2, 0, 0);
                    if (activity == null) {
                        intentBuildIntent.addFlags(268435456);
                    }
                    ContextCompat.startActivity(context, intentBuildIntent, c1eaqLIZJ.toBundle());
                    return true;
                }
            } else {
                Intent intentBuildIntent2 = SmartRouter.buildRoute(context, str).buildIntent();
                if (intentBuildIntent2 == null) {
                    return false;
                }
                C2249051Ctg c2249051Ctg2 = this.d;
                int i5 = c2249051Ctg2.LJ;
                intentBuildIntent2.addFlags(c2249051Ctg2.LIZLLL);
                if (activity == null) {
                    intentBuildIntent2.addFlags(268435456);
                }
                if (i5 == 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intentBuildIntent2);
                } else if (1 == i5) {
                    if (activity != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intentBuildIntent2, this.d.LIZJ);
                        C2249051Ctg c2249051Ctg3 = this.d;
                        i3 = c2249051Ctg3.LIZ;
                        if (i3 != -1 && (i4 = c2249051Ctg3.LIZIZ) != -1) {
                            activity.overridePendingTransition(i3, i4);
                            return true;
                        }
                    }
                }
                if (activity != null) {
                    C2249051Ctg c2249051Ctg32 = this.d;
                    i3 = c2249051Ctg32.LIZ;
                    if (i3 != -1) {
                        activity.overridePendingTransition(i3, i4);
                        return true;
                    }
                }
            }
            return true;
        }
        if (!TextUtils.isEmpty(null)) {
            intent = new Intent();
            intent.setClassName(context, (String) null);
        } else {
            intent = new Intent(context, this.c);
        }
        List<String> listLIZ = C022H.LIZ(this.b);
        List<String> listLIZ2 = C022H.LIZ(str);
        int size = listLIZ.size();
        for (int i6 = 1; i6 < size; i6++) {
            if (i6 < size) {
                intent.putExtra(listLIZ.get(i6).substring(1), listLIZ2.get(i6));
            }
        }
        if (TextUtils.isEmpty(str)) {
            map = new HashMap();
        } else {
            Uri uri = Uri.parse(str);
            map = new HashMap();
            for (String str2 : uri.getQueryParameterNames()) {
                if (!TextUtils.isEmpty(uri.getQueryParameter(str2))) {
                    map.put(str2, str2);
                }
            }
        }
        for (String str3 : map.keySet()) {
            String strLIZIZ = C022H.LIZIZ(str, (String) map.get(str3));
            C2249061Cth.LIZLLL();
            C1B0I c1b0i = C2249061Cth.LJFF.LIZ;
            if (c1b0i != null) {
                if (C1B0I.LIZ(str3, c1b0i.LIZ)) {
                    intent.putExtra(str3, Integer.parseInt(strLIZIZ));
                } else if (C1B0I.LIZ(str3, c1b0i.LIZIZ)) {
                    intent.putExtra(str3, Long.parseLong(strLIZIZ));
                } else if (C1B0I.LIZ(str3, null)) {
                    intent.putExtra(str3, Boolean.parseBoolean(strLIZIZ));
                } else if (C1B0I.LIZ(str3, null)) {
                    intent.putExtra(str3, Short.parseShort(strLIZIZ));
                } else if (C1B0I.LIZ(str3, null)) {
                    intent.putExtra(str3, Float.parseFloat(strLIZIZ));
                } else if (C1B0I.LIZ(str3, null)) {
                    intent.putExtra(str3, Double.parseDouble(strLIZIZ));
                } else if (C1B0I.LIZ(str3, null)) {
                    intent.putExtra(str3, Byte.parseByte(strLIZIZ));
                } else if (C1B0I.LIZ(str3, null)) {
                    intent.putExtra(str3, strLIZIZ.charAt(0));
                } else {
                    C1B0I.LIZ(str3, c1b0i.LIZJ);
                    intent.putExtra(str3, strLIZIZ);
                }
            }
        }
        C2249061Cth.LIZLLL();
        C1B0I c1b0i2 = C2249061Cth.LJFF.LIZ;
        ArrayList<String> arrayList = c1b0i2.LIZ;
        if (arrayList != null && !arrayList.isEmpty()) {
            arrayList.clear();
        }
        ArrayList<String> arrayList2 = c1b0i2.LIZIZ;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            arrayList2.clear();
        }
        if (activity == null) {
            intent.addFlags(268435456);
        }
        C2249051Ctg c2249051Ctg4 = this.d;
        if (c2249051Ctg4 == null) {
            if (view == null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                return true;
            }
            ContextCompat.startActivity(activity, intent, ActivityOptionsCompat.LIZJ(view, view.getWidth() / 2, view.getHeight() / 2, 0, 0).toBundle());
            return true;
        }
        int i7 = c2249051Ctg4.LJ;
        intent.addFlags(c2249051Ctg4.LIZLLL);
        if (i7 == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        } else {
            if (1 != i7) {
                if (activity != null && (i = (c2249051Ctg = this.d).LIZ) != -1 && (i2 = c2249051Ctg.LIZIZ) != -1) {
                    activity.overridePendingTransition(i, i2);
                }
            } else if (activity != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, this.d.LIZJ);
            }
            return z;
        }
        z = true;
        if (activity != null) {
            activity.overridePendingTransition(i, i2);
        }
        return z;
    }
}
