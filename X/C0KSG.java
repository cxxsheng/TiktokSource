package X;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IPermissionDepend;
import com.bytedance.ies.android.base.runtime.depend.IPermissionRequestCallback;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "com.bytedance.android.ad.sdk.api.permission.IAdPermissionDepend", imports = {}))
/* renamed from: X.0KSG, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KSG {
    public static final C0KSG LIZ = new C0KSG();

    public static boolean LIZ(Context context, String... permissions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        for (String str : permissions) {
            if (ContextCompat.checkSelfPermission(context, str) != 0) {
                return false;
            }
        }
        return true;
    }

    public static void LIZJ(Activity activity, final C0JYF c0jyf, final String... permissions) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        try {
            IPermissionDepend iPermissionDepend = C1544500qBZ.LJIIIIZZ;
            if (iPermissionDepend != null) {
                if (!iPermissionDepend.requestPermission(activity, new IPermissionRequestCallback() { // from class: X.0Jey
                    @Override // com.bytedance.ies.android.base.runtime.depend.IPermissionRequestCallback
                    public final void onPermissionsGrant(String[] strArr) {
                        ArrayList arrayList = new ArrayList();
                        for (String str : permissions) {
                            if (strArr != null && !ArraysKt___ArraysKt.contains(strArr, str)) {
                                arrayList.add(str);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            C0JYF c0jyf2 = c0jyf;
                            if (c0jyf2 != null) {
                                c0jyf2.LIZ((String[]) arrayList.toArray(new String[0]));
                                return;
                            }
                            return;
                        }
                        C0JYF c0jyf3 = c0jyf;
                        if (c0jyf3 == null) {
                            return;
                        }
                        c0jyf3.onAllGranted();
                    }
                }, (String[]) Arrays.copyOf(permissions, permissions.length))) {
                    LIZ.getClass();
                    LIZIZ(activity, c0jyf, permissions);
                }
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            LIZIZ(activity, c0jyf, permissions);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.ba.ru.per.PermissionUtils", "reper4", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(Activity activity, C0JYF c0jyf, String[] strArr) {
        if (LIZ(activity, (String[]) Arrays.copyOf(strArr, strArr.length))) {
            c0jyf.onAllGranted();
            return;
        }
        if (activity.isFinishing()) {
            c0jyf.LIZ(strArr);
            return;
        }
        Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("base_permission_fragment");
        Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.ies.android.base.runtime.permission.PermissionFragment");
        C0KSH c0ksh = (C0KSH) fragmentFindFragmentByTag;
        c0ksh.getClass();
        c0ksh.a = c0jyf;
        LIZ.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_PermissionLancet_requestPermissionsFragment(c0ksh, strArr, (strArr.hashCode() ^ 31) & 65535);
    }
}
