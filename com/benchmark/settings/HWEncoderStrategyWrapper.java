package com.benchmark.settings;

import X.C1787310wVC;
import com.benchmark.ByteBenchBundle;
import com.benchmark.mediacodec.TEMediaCodecEncodeSettings;

/* loaded from: classes30.dex */
public class HWEncoderStrategyWrapper {
    public long mStrategyHandle;

    private native TEMediaCodecEncodeSettings native_getSetting(long j, TEMediaCodecEncodeSettings tEMediaCodecEncodeSettings);

    private native String native_getVideoOutputPath(long j);

    private native String native_getYUVPath(long j);

    private native void native_update(long j, long j2);

    public String getVideoOutputPath() {
        return native_getVideoOutputPath(this.mStrategyHandle);
    }

    public String getYUVPath() {
        return native_getYUVPath(this.mStrategyHandle);
    }

    public TEMediaCodecEncodeSettings getSettings() {
        return native_getSetting(this.mStrategyHandle, new TEMediaCodecEncodeSettings());
    }

    public HWEncoderStrategyWrapper(long j) {
        this.mStrategyHandle = j;
    }

    public void update(C1787310wVC c1787310wVC, C1787310wVC c1787310wVC2, int i) {
        ByteBenchBundle byteBenchBundleObtain = ByteBenchBundle.obtain();
        byte[] bArr = c1787310wVC.LIZIZ;
        if (bArr != null) {
            byteBenchBundleObtain.setInt("encode_frame_size", bArr.length);
        } else {
            byteBenchBundleObtain.setInt("encode_frame_size", 0);
        }
        byteBenchBundleObtain.setLong("pts", c1787310wVC.LIZLLL);
        byteBenchBundleObtain.setBool("key_frame", c1787310wVC.LJFF);
        byteBenchBundleObtain.setBool("end_frame", c1787310wVC.LJI);
        native_update(this.mStrategyHandle, byteBenchBundleObtain.getHandle());
        byteBenchBundleObtain.recycle();
    }
}
