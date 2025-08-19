package com.benchmark.strategy.nativePort;

import X.C1293040jdz;
import X.C1787380wVJ;
import X.C1787420wVN;
import android.os.Bundle;
import com.benchmark.ByteBenchBundle;
import com.benchmark.port.BTCFeature;

/* loaded from: classes30.dex */
public class BXDataProviderPort {
    private native int native_getDeviceFeature(int i, long j);

    private boolean ifEnableNativeEnvironment() {
        return C1787380wVJ.LIZJ;
    }

    public void clearRepo(int i) {
        ifEnableNativeEnvironment();
    }

    public void closeRepo(int i) {
        ifEnableNativeEnvironment();
    }

    public void dumpRepo(int i) {
        ifEnableNativeEnvironment();
    }

    public void isOpenRuntimeDecision(boolean z) {
        ifEnableNativeEnvironment();
    }

    public void openRepo(int i) {
        ifEnableNativeEnvironment();
    }

    public Boolean deleteRepo(int i) {
        if (!ifEnableNativeEnvironment()) {
            return Boolean.FALSE;
        }
        return Boolean.FALSE;
    }

    public int init(String str) {
        if (!ifEnableNativeEnvironment()) {
            return -1;
        }
        return 0;
    }

    public void storeDeviceFeatureFloat(String str, float f) {
        ifEnableNativeEnvironment();
    }

    public void storeStrategy(int i, String str) {
        ifEnableNativeEnvironment();
    }

    public String getString(int i, String str) {
        if (!ifEnableNativeEnvironment()) {
            return null;
        }
        return C1787420wVN.LIZJ().LIZIZ(i).LJ(str, "");
    }

    public boolean hasValue(int i, String str) {
        if (!ifEnableNativeEnvironment()) {
            return false;
        }
        return C1787420wVN.LIZJ().LIZIZ(i).LIZ(str);
    }

    public boolean getBoolean(int i, String str, boolean z) {
        if (!ifEnableNativeEnvironment()) {
            return z;
        }
        return C1787420wVN.LIZJ().LIZIZ(i).LJIIJ(str, z);
    }

    public float getFloat(int i, String str, float f) {
        if (!ifEnableNativeEnvironment()) {
            return f;
        }
        return C1787420wVN.LIZJ().LIZIZ(i).LIZJ(f, str);
    }

    public int getInt(int i, String str, int i2) {
        if (!ifEnableNativeEnvironment()) {
            return i2;
        }
        return C1787420wVN.LIZJ().LIZIZ(i).LJII(i2, str);
    }

    public long getLong(int i, String str, long j) {
        if (!ifEnableNativeEnvironment()) {
            return j;
        }
        return C1787420wVN.LIZJ().LIZIZ(i).LJIIIIZZ(j, str);
    }

    public void getDeviceFeature(int i, BTCFeature[] bTCFeatureArr, Bundle bundle) {
        if (!ifEnableNativeEnvironment()) {
            return;
        }
        ByteBenchBundle byteBenchBundleObtain = ByteBenchBundle.obtain();
        native_getDeviceFeature(i, byteBenchBundleObtain.getHandle());
        for (BTCFeature bTCFeature : bTCFeatureArr) {
            int i2 = C1293040jdz.LIZ[bTCFeature.LIZIZ.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        bundle.putBoolean(bTCFeature.LIZ, byteBenchBundleObtain.getBool(bTCFeature.LIZ));
                    }
                } else {
                    bundle.putString(bTCFeature.LIZ, byteBenchBundleObtain.getString(bTCFeature.LIZ));
                }
            } else {
                bundle.putFloat(bTCFeature.LIZ, byteBenchBundleObtain.getFloat(bTCFeature.LIZ));
            }
        }
        byteBenchBundleObtain.recycle();
    }

    public void storeBoolean(int i, String str, boolean z, boolean z2) {
        ifEnableNativeEnvironment();
    }

    public void storeFloat(int i, String str, boolean z, float f) {
        ifEnableNativeEnvironment();
    }

    public void storeInt(int i, String str, boolean z, int i2) {
        ifEnableNativeEnvironment();
    }

    public void storeLong(int i, String str, boolean z, long j) {
        ifEnableNativeEnvironment();
    }

    public void storeString(int i, String str, boolean z, String str2) {
        ifEnableNativeEnvironment();
    }
}
