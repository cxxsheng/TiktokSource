package com.bytedance.android.livehostapi.foundation;

import X.C2318331Fi8;
import X.InterfaceC2318341Fi9;
import android.content.Context;
import com.bytedance.android.live.base.IService;

/* loaded from: classes47.dex */
public interface IHostContextForSaas extends IService {

    /* renamed from: com.bytedance.android.livehostapi.foundation.IHostContextForSaas$-CC, reason: invalid class name */
    /* loaded from: classes49.dex */
    public final /* synthetic */ class CC {
        public static String $default$clientKey(IHostContextForSaas iHostContextForSaas) {
            return "";
        }

        public static boolean $default$enableLynxProfileAB(IHostContextForSaas iHostContextForSaas) {
            return false;
        }

        public static String $default$getBtmJsbVersion(IHostContextForSaas iHostContextForSaas) {
            return null;
        }

        public static C2318331Fi8 $default$getDeepLinkConfig(IHostContextForSaas iHostContextForSaas) {
            return null;
        }

        public static String $default$getHostEffectAccessKey(IHostContextForSaas iHostContextForSaas) {
            return null;
        }

        public static String $default$getPlayActivityName(IHostContextForSaas iHostContextForSaas) {
            return null;
        }

        public static String $default$getXTTicket(IHostContextForSaas iHostContextForSaas, InterfaceC2318341Fi9 interfaceC2318341Fi9) {
            return "";
        }

        public static boolean $default$hasLocation(IHostContextForSaas iHostContextForSaas) {
            return false;
        }

        public static boolean $default$isSettingEnableForTargetKey(IHostContextForSaas iHostContextForSaas, String str) {
            return false;
        }

        public static void $default$loadVESDKForSaas(IHostContextForSaas iHostContextForSaas, Context context) {
        }

        public static boolean $default$skipSecSdkCheck(IHostContextForSaas iHostContextForSaas) {
            return false;
        }
    }

    String clientKey();

    boolean enableLynxProfileAB();

    String getBtmJsbVersion();

    C2318331Fi8 getDeepLinkConfig();

    String getHostEffectAccessKey();

    String getPlayActivityName();

    String getXTTicket(InterfaceC2318341Fi9 interfaceC2318341Fi9);

    boolean hasLocation();

    boolean isSettingEnableForTargetKey(String str);

    void loadVESDKForSaas(Context context);

    boolean skipSecSdkCheck();
}
