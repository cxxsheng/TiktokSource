package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;

/* renamed from: X.0RIi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public interface InterfaceC697730RIi {
    boolean LIZ(Activity activity, String str);

    void LIZIZ();

    void LIZJ(FragmentActivity fragmentActivity, PermissionResultListener permissionResultListener, String[] strArr, TokenCert tokenCert);

    boolean LIZLLL(Context context, String str);

    void LJ(Context context);

    void onRequestPermissionsResult(FragmentActivity fragmentActivity, int i, String[] strArr, int[] iArr);
}
