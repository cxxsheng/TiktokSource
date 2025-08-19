package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.android.gamecp.common.setting.LiveInfraSettingKeys;
import com.bytedance.bpea.cert.token.TokenCert;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.0wbf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1791320wbf implements InterfaceC1791350wbi {
    public static final Map<String, InterfaceC1791350wbi> LIZIZ;
    public InterfaceC1791350wbi LIZ;

    @Override // X.InterfaceC1791350wbi
    public final boolean LIZIZ() {
        return LIZJ().LIZIZ();
    }

    static {
        HashMap map = new HashMap();
        LIZIZ = map;
        map.put("VIVO", new C1791330wbg() { // from class: X.0wbh
            static {
                TokenCert.with("bpea-live_vivo_check_camera");
            }
        });
        map.put("MEIZU", new C1791330wbg() { // from class: X.0wbc
            @Override // X.C1791330wbg, X.InterfaceC1791350wbi
            public final boolean LIZIZ() {
                return LiveInfraSettingKeys.LIVE_ENABLE_BY_CHECKER.getValue().booleanValue();
            }

            @Override // X.C1791330wbg, X.InterfaceC1791350wbi
            public final Intent LIZ(Context context) {
                Intent intent = new Intent("com.meizu.safe.security.SHOW_APPSEC");
                intent.addCategory("android.intent.category.DEFAULT");
                intent.putExtra("packageName", context.getPackageName());
                return intent;
            }
        });
        map.put("HUAWEI", new C1791330wbg() { // from class: X.0wbd
            @Override // X.C1791330wbg, X.InterfaceC1791350wbi
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.C1791330wbg, X.InterfaceC1791350wbi
            public final Intent LIZ(Context context) {
                Intent intent = new Intent();
                intent.putExtra("packageName", context.getPackageName());
                intent.setComponent(new ComponentName("com.android.packageinstaller", "com.android.packageinstaller.permission.ui.ManagePermissionsActivity"));
                return intent;
            }
        });
        map.put("XIAOMI", new C1791330wbg() { // from class: X.0wbe
            @Override // X.C1791330wbg, X.InterfaceC1791350wbi
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.C1791330wbg, X.InterfaceC1791350wbi
            public final Intent LIZ(Context context) {
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setComponent(new ComponentName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity"));
                intent.putExtra("extra_pkgname", context.getPackageName());
                return intent;
            }
        });
        map.put("OPPO", new C1791330wbg() { // from class: X.0wbb
            @Override // X.C1791330wbg, X.InterfaceC1791350wbi
            public final boolean LIZIZ() {
                if (Build.VERSION.SDK_INT == 23 && LiveInfraSettingKeys.LIVE_ENABLE_BY_CHECKER.getValue().booleanValue()) {
                    return true;
                }
                return false;
            }

            @Override // X.C1791330wbg, X.InterfaceC1791350wbi
            public final Intent LIZ(Context context) {
                String string;
                Intent intent = new Intent();
                intent.setComponent(new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.permission.PermissionManagerActivity"));
                intent.putExtra("pkg_name", context.getPackageName());
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                int i = applicationInfo.labelRes;
                if (i == 0) {
                    string = applicationInfo.nonLocalizedLabel.toString();
                } else {
                    string = context.getString(i);
                }
                intent.putExtra("app_name", string);
                intent.putExtra(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, C1791280wbb.class.getSimpleName());
                return intent;
            }
        });
    }

    public final InterfaceC1791350wbi LIZJ() {
        if (this.LIZ == null) {
            this.LIZ = new C1791330wbg();
            String str = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str)) {
                String upperCase = str.toUpperCase(Locale.getDefault());
                Map<String, InterfaceC1791350wbi> map = LIZIZ;
                if (((HashMap) map).containsKey(upperCase)) {
                    this.LIZ = (InterfaceC1791350wbi) ((HashMap) map).get(upperCase);
                }
            }
        }
        return this.LIZ;
    }

    @Override // X.InterfaceC1791350wbi
    public final Intent LIZ(Context context) {
        return LIZJ().LIZ(context);
    }
}
