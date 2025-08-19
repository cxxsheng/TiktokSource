package X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.security.keystore.KeyGenParameterSpec;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kite_device.soter.SoterExportResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import org.json.JSONObject;

/* renamed from: X.0I6K, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I6K {
    public static volatile C0I6N LIZ;
    public static C0I6Q LIZIZ;
    public static volatile boolean LIZJ;
    public static final C0I6J LIZLLL = new ServiceConnection() { // from class: X.0I6J
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public final void onNullBinding(ComponentName componentName) {
            C0HQY.LIZ("[soter] ", "service# Sorter onNullBinding");
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            C0I6K.LIZ = null;
            C0I6K.LIZJ = false;
            C0HQY.LIZ("[soter] ", "service# disconnect");
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            C0I6N c0i6n;
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            if (iBinder == null) {
                c0i6n = null;
            } else {
                try {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.tencent.soter.soterserver.ISoterService");
                    if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof C0I6N)) {
                        c0i6n = (C0I6N) iInterfaceQueryLocalInterface;
                    } else {
                        c0i6n = new C0I6N(iBinder) { // from class: X.0I6L
                            public final IBinder a;

                            @Override // android.os.IInterface
                            public final IBinder asBinder() {
                                return this.a;
                            }

                            @Override // X.C0I6N
                            public final int LJJJJIZL() {
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("com.tencent.soter.soterserver.ISoterService");
                                    parcelObtain.writeInt(0);
                                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
                                    parcelObtain2.readException();
                                    return parcelObtain2.readInt();
                                } finally {
                                    parcelObtain2.recycle();
                                    parcelObtain.recycle();
                                }
                            }

                            @Override // X.C0I6N
                            public final boolean LJJLIL() {
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("com.tencent.soter.soterserver.ISoterService");
                                    boolean z = false;
                                    parcelObtain.writeInt(0);
                                    this.a.transact(3, parcelObtain, parcelObtain2, 0);
                                    parcelObtain2.readException();
                                    if (parcelObtain2.readInt() != 0) {
                                        z = true;
                                    }
                                    return z;
                                } finally {
                                    parcelObtain2.recycle();
                                    parcelObtain.recycle();
                                }
                            }

                            @Override // X.C0I6N
                            public final SoterExportResult LJZI() {
                                SoterExportResult soterExportResultCreateFromParcel;
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("com.tencent.soter.soterserver.ISoterService");
                                    parcelObtain.writeInt(0);
                                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                                    parcelObtain2.readException();
                                    if (parcelObtain2.readInt() != 0) {
                                        soterExportResultCreateFromParcel = SoterExportResult.CREATOR.createFromParcel(parcelObtain2);
                                    } else {
                                        soterExportResultCreateFromParcel = null;
                                    }
                                    return soterExportResultCreateFromParcel;
                                } finally {
                                    parcelObtain2.recycle();
                                    parcelObtain.recycle();
                                }
                            }

                            {
                                this.a = iBinder;
                            }
                        };
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
            C0I6K.LIZ = c0i6n;
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0I6I
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((C0I6H) C0I6K.LIZIZ).LIZ();
                }
            }));
        }
    };
    public static boolean LJ = false;
    public static String LJFF;

    public static String LIZ() {
        String string;
        if (!LIZ.LJJLIL()) {
            LIZ.LJJJJIZL();
        }
        SoterExportResult soterExportResultLJZI = LIZ.LJZI();
        if (soterExportResultLJZI == null || soterExportResultLJZI.a != 0) {
            return "";
        }
        byte[] bArr = soterExportResultLJZI.b;
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 0, bArr2, 0, 4);
        int i = 0;
        int i2 = 0;
        do {
            i2 += (bArr2[i] & 255) << (i * 8);
            i++;
        } while (i < 4);
        byte[] bArr3 = new byte[i2];
        if (bArr.length < i2 + 4) {
            return "";
        }
        System.arraycopy(bArr, 4, bArr3, 0, i2);
        JSONObject jSONObject = new JSONObject(new String(bArr3));
        if (jSONObject.has("pub_key")) {
            return JSONObjectProtectorUtils.getString(jSONObject, "cpu_id");
        }
        if (!jSONObject.has("certs")) {
            string = "";
        } else {
            string = JSONArrayProtectorUtils.getString(JSONObjectProtectorUtils.getJSONArray(jSONObject, "certs"), 0);
            if (string == null) {
                return "";
            }
        }
        if (C0HQY.LJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GetDeviceidByAsk certs: ");
            sb.append(string);
            C0HQY.LIZ("[soter] ", StringBuilderCache.release(sb));
        }
        String str = new String(C21751219xj.LIZIZ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(string.getBytes()))));
        if (C0HQY.LJ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("GetDeviceidByAsk result: ");
            sb2.append(str);
            C0HQY.LIZ("[soter] ", StringBuilderCache.release(sb2));
        }
        return JSONObjectProtectorUtils.getString(new JSONObject(str), "cpu_id");
    }

    public static String LIZIZ() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        boolean z = false;
        try {
            KeyStore keyStore = KeyStore.getInstance(LJFF);
            keyStore.load(null);
            if (keyStore.getCertificate("Abc1") != null) {
                z = true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.soter.Soter", "hasAskProvider", "java/lang/Exception", ProfileManager.VERSION);
            C0HQY.LIZIZ("[soter] ", "hasAskProvider exception: " + e.getMessage());
        }
        if (!z) {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", LJFF);
            keyPairGenerator.initialize(new KeyGenParameterSpec.Builder("Abc1.addcounter.auto_signed_when_get_pubkey_attk", 16).setDigests("SHA-256").setSignaturePaddings("PSS").build());
            keyPairGenerator.generateKeyPair();
        }
        KeyStore keyStore2 = KeyStore.getInstance(LJFF);
        keyStore2.load(null);
        X509Certificate x509Certificate = (X509Certificate) keyStore2.getCertificate("Abc1");
        if (C0HQY.LJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("askCertificate: ");
            sb.append(x509Certificate);
            C0HQY.LIZ("[soter] ", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("GetDeviceidByAsk: ");
            sb2.append(new String(C21751219xj.LIZIZ(x509Certificate)));
            C0HQY.LIZ("[soter] ", StringBuilderCache.release(sb2));
        }
        return JSONObjectProtectorUtils.getString(new JSONObject(new String(C21751219xj.LIZIZ(x509Certificate))), "cpu_id");
    }
}
