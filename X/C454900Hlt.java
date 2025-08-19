package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.bpea.cert.token.TokenCert;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0Hlt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454900Hlt implements InterfaceC454930Hlw {
    public static final Map<String, InterfaceC454930Hlw> LIZIZ;
    public InterfaceC454930Hlw LIZ;

    @Override // X.InterfaceC454930Hlw
    public final boolean LIZIZ() {
        return LIZJ().LIZIZ();
    }

    static {
        HashMap map = new HashMap();
        LIZIZ = map;
        map.put("VIVO", new C454880Hlr() { // from class: X.0Hlv
            static {
                TokenCert.with("bpea-live_vivo_check_camera");
            }
        });
        map.put("MEIZU", new C454880Hlr() { // from class: X.0Hlq
            @Override // X.C454880Hlr, X.InterfaceC454930Hlw
            public final boolean LIZIZ() {
                return LiveInfraSettingKeys.LIVE_ENABLE_BY_CHECKER.getValue().booleanValue();
            }

            @Override // X.C454880Hlr, X.InterfaceC454930Hlw
            public final Intent LIZ(Context context) {
                Intent intent = new Intent("com.meizu.safe.security.SHOW_APPSEC");
                intent.addCategory("android.intent.category.DEFAULT");
                intent.putExtra("packageName", context.getPackageName());
                return intent;
            }
        });
        map.put("HUAWEI", new C454880Hlr() { // from class: X.0Hlu
            @Override // X.C454880Hlr, X.InterfaceC454930Hlw
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.C454880Hlr, X.InterfaceC454930Hlw
            public final Intent LIZ(Context context) {
                Intent intent = new Intent();
                intent.putExtra("packageName", context.getPackageName());
                intent.setComponent(new ComponentName("com.android.packageinstaller", "com.android.packageinstaller.permission.ui.ManagePermissionsActivity"));
                return intent;
            }
        });
        map.put("XIAOMI", new C454880Hlr() { // from class: X.0Hls
            @Override // X.C454880Hlr, X.InterfaceC454930Hlw
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.C454880Hlr, X.InterfaceC454930Hlw
            public final Intent LIZ(Context context) {
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setComponent(new ComponentName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity"));
                intent.putExtra("extra_pkgname", context.getPackageName());
                return intent;
            }
        });
        map.put("OPPO", new C454880Hlr() { // from class: X.0Hlp
            @Override // X.C454880Hlr, X.InterfaceC454930Hlw
            public final boolean LIZIZ() {
                if (Build.VERSION.SDK_INT == 23 && LiveInfraSettingKeys.LIVE_ENABLE_BY_CHECKER.getValue().booleanValue()) {
                    return true;
                }
                return false;
            }

            @Override // X.C454880Hlr, X.InterfaceC454930Hlw
            public final Intent LIZ(Context context) {
                String strValueOf;
                Intent intent = new Intent();
                intent.setComponent(new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.permission.PermissionManagerActivity"));
                intent.putExtra("pkg_name", context.getPackageName());
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                int i = applicationInfo.labelRes;
                if (i != 0) {
                    strValueOf = context.getString(i);
                } else {
                    CharSequence charSequence = applicationInfo.nonLocalizedLabel;
                    if (charSequence != null) {
                        strValueOf = charSequence.toString();
                    } else {
                        strValueOf = String.valueOf(context.getPackageManager().getApplicationLabel(applicationInfo));
                    }
                }
                intent.putExtra("app_name", strValueOf);
                intent.putExtra(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, C454860Hlp.class.getSimpleName());
                return intent;
            }
        });
    }

    public final InterfaceC454930Hlw LIZJ() {
        if (this.LIZ == null) {
            this.LIZ = new C454880Hlr();
            String str = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str)) {
                String upperCase = str.toUpperCase();
                Map<String, InterfaceC454930Hlw> map = LIZIZ;
                if (((HashMap) map).containsKey(upperCase)) {
                    this.LIZ = (InterfaceC454930Hlw) ((HashMap) map).get(upperCase);
                }
            }
        }
        return this.LIZ;
    }

    @Override // X.InterfaceC454930Hlw
    public final Intent LIZ(Context context) {
        return LIZJ().LIZ(context);
    }
}
