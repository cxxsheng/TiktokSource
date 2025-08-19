package com.bytedance.android.livehostapi.business;

import X.C1G9D;
import X.C21194017q3;
import X.InterfaceC2399571Ips;
import X.InterfaceC2399581Ipt;
import X.InterfaceC2399591Ipu;
import X.InterfaceC2399601Ipv;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;

/* loaded from: classes50.dex */
public interface IHostWalletForSaas extends C1G9D {

    /* renamed from: com.bytedance.android.livehostapi.business.IHostWalletForSaas$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static InterfaceC2399571Ips $default$getBillingClient(IHostWalletForSaas iHostWalletForSaas, InterfaceC2399601Ipv interfaceC2399601Ipv) {
            return null;
        }

        public static void $default$openBillingProxyActivity(IHostWalletForSaas iHostWalletForSaas, Context context, Bundle bundle) {
        }

        public static void $default$payWithAli(IHostWalletForSaas iHostWalletForSaas, Activity activity, C21194017q3 c21194017q3, InterfaceC2399591Ipu interfaceC2399591Ipu) {
        }

        public static void $default$payWithWX(IHostWalletForSaas iHostWalletForSaas, Context context, C21194017q3 c21194017q3, InterfaceC2399591Ipu interfaceC2399591Ipu) {
        }

        public static void $default$verifyWithAli(IHostWalletForSaas iHostWalletForSaas, Activity activity, String str, InterfaceC2399581Ipt interfaceC2399581Ipt) {
        }
    }

    InterfaceC2399571Ips getBillingClient(InterfaceC2399601Ipv interfaceC2399601Ipv);

    void openBillingProxyActivity(Context context, Bundle bundle);

    void payWithAli(Activity activity, C21194017q3 c21194017q3, InterfaceC2399591Ipu interfaceC2399591Ipu);

    void payWithWX(Context context, C21194017q3 c21194017q3, InterfaceC2399591Ipu interfaceC2399591Ipu);

    void verifyWithAli(Activity activity, String str, InterfaceC2399581Ipt interfaceC2399581Ipt);
}
