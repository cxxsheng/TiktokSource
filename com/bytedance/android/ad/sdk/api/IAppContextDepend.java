package com.bytedance.android.ad.sdk.api;

import android.content.Context;

/* loaded from: classes40.dex */
public interface IAppContextDepend {

    public static final class DefaultImpls {
        public static String getInstallId(IAppContextDepend iAppContextDepend) {
            return null;
        }

        public static String getLanguage(IAppContextDepend iAppContextDepend) {
            return null;
        }

        public static String getLaunchModel(IAppContextDepend iAppContextDepend) {
            return "";
        }

        public static String getManifestVersionCode(IAppContextDepend iAppContextDepend) {
            return null;
        }

        public static String getOpenUdid(IAppContextDepend iAppContextDepend) {
            return null;
        }

        public static String getUuid(IAppContextDepend iAppContextDepend) {
            return null;
        }
    }

    String getAppId();

    String getAppName();

    Context getApplicationContext();

    String getChannel();

    String getDeviceId();

    String getInstallId();

    String getLanguage();

    String getLaunchModel();

    String getMacAddress();

    String getManifestVersionCode();

    String getOpenUdid();

    String getPackageName();

    String getUpdateVersionCode();

    String getUserId();

    String getUuid();

    String getVersionCode();

    String getVersionName();

    boolean isDebug();
}
