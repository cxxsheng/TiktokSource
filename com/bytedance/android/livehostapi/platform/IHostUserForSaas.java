package com.bytedance.android.livehostapi.platform;

import X.C1485250oe0;
import X.InterfaceC1485260oe1;
import X.InterfaceC20609615dz;
import X.InterfaceC20609915e2;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;

/* loaded from: classes25.dex */
public interface IHostUserForSaas {
    void hostUserFollow(Activity activity, C1485250oe0 c1485250oe0, InterfaceC1485260oe1 interfaceC1485260oe1);

    String hostUserIdentifier();

    void hostUserLogin(Activity activity, InterfaceC20609615dz interfaceC20609615dz);

    void login(FragmentActivity fragmentActivity, InterfaceC20609615dz interfaceC20609615dz, MiddlewareLoginParams middlewareLoginParams);

    void onFollowStatusChanged(int i, String str, boolean z);

    void unFollowWithConfirm(Activity activity, int i, String str, InterfaceC20609915e2 interfaceC20609915e2);

    /* renamed from: com.bytedance.android.livehostapi.platform.IHostUserForSaas$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static String $default$hostUserIdentifier(IHostUserForSaas iHostUserForSaas) {
            return null;
        }

        public static void $default$hostUserLogin(IHostUserForSaas iHostUserForSaas, Activity activity, InterfaceC20609615dz interfaceC20609615dz) {
        }

        public static void $default$login(IHostUserForSaas iHostUserForSaas, FragmentActivity fragmentActivity, InterfaceC20609615dz interfaceC20609615dz, MiddlewareLoginParams middlewareLoginParams) {
        }

        public static void $default$onFollowStatusChanged(IHostUserForSaas iHostUserForSaas, int i, String str, boolean z) {
        }

        public static void $default$unFollowWithConfirm(IHostUserForSaas iHostUserForSaas, Activity activity, int i, String str, InterfaceC20609915e2 interfaceC20609915e2) {
        }
    }
}
