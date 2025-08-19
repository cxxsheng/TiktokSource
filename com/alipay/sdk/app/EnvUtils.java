package com.alipay.sdk.app;

/* loaded from: classes3.dex */
public class EnvUtils {
    public static EnvEnum mEnv = EnvEnum.ONLINE;

    public enum EnvEnum {
        ONLINE,
        PRE_SANDBOX,
        SANDBOX
    }

    public static EnvEnum geEnv() {
        return mEnv;
    }

    public static boolean isNewSanBox() {
        if (mEnv == EnvEnum.SANDBOX) {
            return true;
        }
        return false;
    }

    public static boolean isPreSandBox() {
        if (mEnv == EnvEnum.PRE_SANDBOX) {
            return true;
        }
        return false;
    }

    public static boolean isSandBox() {
        if (!isPreSandBox() && !isNewSanBox()) {
            return false;
        }
        return true;
    }

    public static void setEnv(EnvEnum envEnum) {
        mEnv = envEnum;
    }
}
