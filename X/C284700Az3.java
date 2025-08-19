package X;

import android.os.Parcel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pson.PsonException;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0Az3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284700Az3 {
    public static TransmitHandler LIZ;
    public static boolean LIZIZ;
    public static final byte[] LIZJ = new byte[0];

    public static void LIZJ(final Exception exc) {
        TransmitHandler transmitHandler = LIZ;
        if (transmitHandler == null) {
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "PsonUtil_tryThrowPsonException_handler");
            transmitHandler = transmitHandler2;
            LIZ = transmitHandler;
        }
        transmitHandler.post(new Runnable() { // from class: X.0Az4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                throw new RuntimeException(exc);
            }
        });
    }

    public static JSONObject LIZ(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return (JSONObject) C898703Wk.LIZ(parcelObtain);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pson.PsonUtil", "readFromPsonBytes", "java/lang/Exception", ProfileManager.VERSION);
            if (LIZIZ) {
                LIZJ(e);
            }
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }

    public static byte[] LIZIZ(JSONObject jSONObject) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                C898703Wk.LIZIZ(parcelObtain, jSONObject);
                byte[] bArrMarshall = parcelObtain.marshall();
                if (LIZIZ) {
                    if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZ(bArrMarshall)))) {
                        throw new PsonException("toPsonString error debug result not equal origin");
                    }
                }
                return bArrMarshall;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pson.PsonUtil", "toPsonBytes", "java/lang/Exception", ProfileManager.VERSION);
                if (LIZIZ) {
                    LIZJ(e);
                }
                parcelObtain.recycle();
                return LIZJ;
            }
        } finally {
            parcelObtain.recycle();
        }
    }
}
