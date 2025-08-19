package X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.util.Arrays;
import pub.devrel.easypermissions.RationaleDialogFragmentCompat;

/* renamed from: X.15gR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class DialogInterfaceOnClickListenerC20624815gR implements DialogInterface.OnClickListener {
    public final Object a;
    public final C20625215gV b;
    public final InterfaceC697402h7 c;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        AbstractC20624915gS c20624315gM;
        if (i == -1) {
            Object obj = this.a;
            if (obj instanceof Fragment) {
                final Fragment fragment = (Fragment) obj;
                AbstractC20624515gO<Fragment> abstractC20624515gO = new AbstractC20624515gO<Fragment>(fragment) { // from class: X.15gP
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC20624915gS
                    public final Context LIZIZ() {
                        return ((Fragment) this.LIZ).getActivity();
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC20624515gO
                    public final FragmentManager LJ() {
                        return ((Fragment) this.LIZ).getChildFragmentManager();
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC20624915gS
                    public final boolean LIZJ(String str) {
                        return ((Fragment) this.LIZ).shouldShowRequestPermissionRationale(str);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC20624915gS
                    public final void LIZ(int i2, String... strArr) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_fragmentRequestPermissions((Fragment) this.LIZ, strArr, i2);
                    }
                };
                C20625215gV c20625215gV = this.b;
                abstractC20624515gO.LIZ(c20625215gV.LIZLLL, c20625215gV.LJFF);
                return;
            }
            if (obj instanceof android.app.Fragment) {
                final android.app.Fragment fragment2 = (android.app.Fragment) obj;
                AbstractC20624415gN<android.app.Fragment> abstractC20624415gN = new AbstractC20624415gN<android.app.Fragment>(fragment2) { // from class: X.15gL
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC20624915gS
                    public final Context LIZIZ() {
                        return ((android.app.Fragment) this.LIZ).getActivity();
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC20624415gN
                    public final android.app.FragmentManager LJ() {
                        return ((android.app.Fragment) this.LIZ).getChildFragmentManager();
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC20624915gS
                    public final boolean LIZJ(String str) {
                        android.app.Fragment fragment3 = (android.app.Fragment) this.LIZ;
                        if (!HeliosOptimize.shouldSkip(102610, fragment3)) {
                            Object[] objArr = {str};
                            if (!HeliosOptimize.shouldSkip(102610, fragment3, objArr)) {
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Z");
                                extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-994061988));
                                extraInfo.setHashTokenValue(-994061988);
                                extraInfo.psm = 0;
                                Result resultPreInvoke = heliosApiHook.preInvoke(102610, "android/app/Fragment", "shouldShowRequestPermissionRationale", fragment3, objArr, "boolean", extraInfo);
                                if (resultPreInvoke.isIntercept()) {
                                    return ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                                }
                            }
                        }
                        return fragment3.shouldShowRequestPermissionRationale(str);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.AbstractC20624915gS
                    public final void LIZ(int i2, String... strArr) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_PermissionLancet_requestPermissionsFragment((android.app.Fragment) this.LIZ, strArr, i2);
                    }
                };
                C20625215gV c20625215gV2 = this.b;
                abstractC20624415gN.LIZ(c20625215gV2.LIZLLL, c20625215gV2.LJFF);
                return;
            }
            if (obj instanceof Activity) {
                Activity activity = (Activity) obj;
                if (activity instanceof AppCompatActivity) {
                    c20624315gM = new C20624715gQ((AppCompatActivity) activity);
                } else {
                    c20624315gM = new C20624315gM(activity);
                }
                C20625215gV c20625215gV3 = this.b;
                c20624315gM.LIZ(c20625215gV3.LIZLLL, c20625215gV3.LJFF);
                return;
            }
            throw new RuntimeException("Host must be an Activity or Fragment!");
        }
        InterfaceC697402h7 interfaceC697402h7 = this.c;
        if (interfaceC697402h7 == null) {
            return;
        }
        Arrays.asList(this.b.LJFF);
        interfaceC697402h7.J3();
    }

    public DialogInterfaceOnClickListenerC20624815gR(DialogFragmentC20625115gU dialogFragmentC20625115gU, C20625215gV c20625215gV, InterfaceC697402h7 interfaceC697402h7) {
        Object activity;
        if (dialogFragmentC20625115gU.getParentFragment() != null) {
            activity = dialogFragmentC20625115gU.getParentFragment();
        } else {
            activity = dialogFragmentC20625115gU.getActivity();
        }
        this.a = activity;
        this.b = c20625215gV;
        this.c = interfaceC697402h7;
    }

    public DialogInterfaceOnClickListenerC20624815gR(RationaleDialogFragmentCompat rationaleDialogFragmentCompat, C20625215gV c20625215gV, InterfaceC697402h7 interfaceC697402h7) {
        Object activity;
        if (rationaleDialogFragmentCompat.getParentFragment() != null) {
            activity = rationaleDialogFragmentCompat.getParentFragment();
        } else {
            activity = rationaleDialogFragmentCompat.getActivity();
        }
        this.a = activity;
        this.b = c20625215gV;
        this.c = interfaceC697402h7;
    }
}
