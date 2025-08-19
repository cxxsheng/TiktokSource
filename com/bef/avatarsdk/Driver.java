package com.bef.avatarsdk;

/* loaded from: classes8.dex */
public class Driver {
    public long LIZ;
    public final int LIZIZ = 2;
    public float[] LIZJ;

    private native int nativeDestroy(long j);

    private native int nativeFeedAudioBuffer(long j, int i, byte[] bArr, int i2, int i3);

    private native int nativeGetLipSyncOutput(long j, int i, float[] fArr, double d);

    public final void LIZ() {
        long j = this.LIZ;
        if (j != 0) {
            nativeDestroy(j);
            this.LIZ = 0L;
        }
    }

    public Driver(long j) {
        this.LIZ = j;
    }

    public final float[] LIZJ(double d) {
        int i;
        long j = this.LIZ;
        if (j != 0 && (i = this.LIZIZ) == 2) {
            float[] fArr = this.LIZJ;
            if (fArr != null) {
                nativeGetLipSyncOutput(j, i, fArr, d);
            } else {
                int iNativeGetLipSyncOutput = nativeGetLipSyncOutput(j, i, null, d);
                if (iNativeGetLipSyncOutput > 0) {
                    this.LIZJ = new float[iNativeGetLipSyncOutput];
                }
            }
            return this.LIZJ;
        }
        return null;
    }

    public final int LIZIZ(int i, byte[] bArr) {
        int i2;
        long j = this.LIZ;
        if (j != 0 && (i2 = this.LIZIZ) == 2 && bArr != null) {
            return nativeFeedAudioBuffer(j, i2, bArr, 3, i);
        }
        return -1;
    }
}
