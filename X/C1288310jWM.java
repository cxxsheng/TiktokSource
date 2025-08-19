package X;

import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.common.BPEACertAuthEntry;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jWM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288310jWM {
    @JvmStatic
    public static final void LIZ(Fragment fragment, String[] permissions, TokenCert tokenCert) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        if (LiveInfraSettingKeys.LIVE_EZPERMISSION_REQUEST.getValue().booleanValue()) {
            BPEACertAuthEntry.Companion.checkSDKCert(tokenCert, new String[]{"permission"}, "PermissionUtils", "requestPermission");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_fragmentRequestPermissions(fragment, permissions, 1000);
    }
}
