package com.bdcaijing.tfccsmsdk;

import android.os.Looper;
import com.GlobalProxyLancet;

/* loaded from: classes35.dex */
public class Tfcc {
    public static int LIZIZ;
    public final int LIZ;

    private native String tfccDecrypt(int i, int i2, String str, String str2);

    private native String tfccDecryptSymmetric(int i, String str, String str2, int i2, int i3, String str3);

    private native String tfccDecryptWithSM(int i, int i2, String str, String str2);

    private native void tfccDestory(int i);

    private native String tfccEncrypt(int i, int i2, String str, String str2);

    private native String tfccEncryptSymmetric(int i, String str, String str2, int i2, int i3, String str3);

    private native String tfccEncryptWithSM(int i, int i2, String str, String str2);

    public enum VXErrorCode {
        VXERR_OK(0),
        VXERR_INVAL_ARGS(-1),
        VXERR_DEC_RESPONSE(-3),
        VXERR_OUTOFMEMORY(-4),
        VXERR_NO_SYMKEY(-5),
        VXERR_SYMKEY_EXPIRED(-6),
        VXERR_CANCELED(-7),
        VXERR_NETQUERY(-8),
        VXERR_ENC_REQUEST_ASYMM(-9),
        VXERR_ENC_REQUEST_SYMM(-10),
        VXERR_DEC_DATA_FORMAT(-11),
        VXERR_ENC_REQUEST_PENDING(-12),
        VXERR_WRONG_THREAD(-13),
        VXERR_COMPRESS_DATA_FAILED(-20),
        VXERR_UNCOMPRESS_DATA_FAILED(-21),
        VXERR_UNKNOWN_EXCEPTION(-100);

        public int mCode;

        public int toInt() {
            return this.mCode;
        }

        @Override // java.lang.Enum
        public String toString() {
            return String.valueOf(this.mCode);
        }

        VXErrorCode(int i) {
            this.mCode = i;
        }
    }

    static {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("cjtfccsm");
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void finalize() throws Throwable {
        tfccDestory(this.LIZ);
        super.finalize();
    }

    public Tfcc() {
        synchronized (Tfcc.class) {
            int i = LIZIZ;
            LIZIZ = i + 1;
            this.LIZ = i;
        }
    }

    public final String LIZ(String str, String str2, int[] iArr) {
        boolean z;
        String strTfccDecryptWithSM;
        if (str != null && !str.isEmpty()) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                iArr[0] = VXErrorCode.VXERR_WRONG_THREAD.toInt();
                return null;
            }
            if (str2 != null) {
                try {
                    strTfccDecryptWithSM = tfccDecryptWithSM(this.LIZ, 1, str, str2);
                } catch (Throwable unused) {
                    iArr[0] = VXErrorCode.VXERR_UNKNOWN_EXCEPTION.toInt();
                    return null;
                }
            } else {
                strTfccDecryptWithSM = null;
            }
            if (iArr != null && iArr.length > 0) {
                iArr[0] = 0;
                return strTfccDecryptWithSM;
            }
            return strTfccDecryptWithSM;
        }
        iArr[0] = VXErrorCode.VXERR_INVAL_ARGS.toInt();
        return null;
    }

    public final String LIZIZ(String str, String str2, int[] iArr) {
        boolean z;
        String strTfccEncryptWithSM;
        if (str != null && !str.isEmpty()) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                iArr[0] = VXErrorCode.VXERR_WRONG_THREAD.toInt();
                return null;
            }
            if (str2 != null) {
                try {
                    strTfccEncryptWithSM = tfccEncryptWithSM(this.LIZ, 1, str, str2);
                } catch (Throwable unused) {
                    iArr[0] = VXErrorCode.VXERR_UNKNOWN_EXCEPTION.toInt();
                    return null;
                }
            } else {
                strTfccEncryptWithSM = null;
            }
            if (iArr != null && iArr.length > 0) {
                iArr[0] = 0;
                return strTfccEncryptWithSM;
            }
            return strTfccEncryptWithSM;
        }
        iArr[0] = VXErrorCode.VXERR_INVAL_ARGS.toInt();
        return null;
    }
}
