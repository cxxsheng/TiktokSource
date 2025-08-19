package com.bytedance.android.livehostapi.platform;

import X.InterfaceC278990Apq;
import X.InterfaceC952850anI;
import X.InterfaceC952860anJ;
import X.InterfaceC952870anK;
import android.app.Activity;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.android.livehostapi.business.depend.notification.NotificationData;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public interface IHostActionForSaas {
    void doActionWithToken(String str, String str2, String str3, JSONObject jSONObject, InterfaceC278990Apq<JSONObject> interfaceC278990Apq);

    InterfaceC952850anI getBeautyValueChangeService();

    Activity[] getHostActivityStack();

    Notification getLivePlayNotification(NotificationData notificationData, Context context);

    boolean isGreyMode();

    void openDouyinProfilePage(String str, Map<String, String> map);

    boolean openMarket(Context context, String str);

    void openSignActivity(Context context, Intent intent);

    void openUserProfilePage(String str, Map<String, String> map);

    void popTuringVerifyViewForJSB(Context context, String str, InterfaceC952860anJ interfaceC952860anJ);

    void reportTask(int i, int i2, String str, int i3);

    void requestBlockGc(Context context, int i);

    void startBroadcast(Context context, Bundle bundle);

    void startFeed(Context context, String str);

    void startQrScanCode(Context context, boolean z, boolean z2, InterfaceC952870anK interfaceC952870anK);

    /* renamed from: com.bytedance.android.livehostapi.platform.IHostActionForSaas$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static InterfaceC952850anI $default$getBeautyValueChangeService(IHostActionForSaas iHostActionForSaas) {
            return null;
        }

        public static Activity[] $default$getHostActivityStack(IHostActionForSaas iHostActionForSaas) {
            return null;
        }

        public static Notification $default$getLivePlayNotification(IHostActionForSaas iHostActionForSaas, NotificationData notificationData, Context context) {
            return null;
        }

        public static boolean $default$isGreyMode(IHostActionForSaas iHostActionForSaas) {
            return false;
        }

        public static void $default$openDouyinProfilePage(IHostActionForSaas iHostActionForSaas, String str, Map map) {
        }

        public static boolean $default$openMarket(IHostActionForSaas iHostActionForSaas, Context context, String str) {
            return false;
        }

        public static void $default$openSignActivity(IHostActionForSaas iHostActionForSaas, Context context, Intent intent) {
        }

        public static void $default$openUserProfilePage(IHostActionForSaas iHostActionForSaas, String str, Map map) {
        }

        public static void $default$popTuringVerifyViewForJSB(IHostActionForSaas iHostActionForSaas, Context context, String str, InterfaceC952860anJ interfaceC952860anJ) {
        }

        public static void $default$reportTask(IHostActionForSaas iHostActionForSaas, int i, int i2, String str, int i3) {
        }

        public static void $default$requestBlockGc(IHostActionForSaas iHostActionForSaas, Context context, int i) {
        }

        public static void $default$startBroadcast(IHostActionForSaas iHostActionForSaas, Context context, Bundle bundle) {
        }

        public static void $default$startFeed(IHostActionForSaas iHostActionForSaas, Context context, String str) {
        }

        public static void $default$startQrScanCode(IHostActionForSaas iHostActionForSaas, Context context, boolean z, boolean z2, InterfaceC952870anK interfaceC952870anK) {
        }
    }
}
