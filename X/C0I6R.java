package X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.bytedance.badger.f.j;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.ByteArrayInputStream;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import org.json.JSONObject;

/* renamed from: X.0I6R, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I6R {
    public static volatile C0I6Y LIZ;
    public static InterfaceC465220I6b LIZIZ;
    public static volatile boolean LIZJ;
    public static final C0I6S LIZLLL = new ServiceConnection() { // from class: X.0I6S
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public final void onNullBinding(ComponentName componentName) {
            InterfaceC465250I6e interfaceC465250I6e = C465240I6d.LIZ;
            if (interfaceC465250I6e != null) {
                interfaceC465250I6e.d("service# Sorter onNullBinding");
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            C0I6R.LIZ = null;
            C0I6R.LIZJ = false;
            InterfaceC465250I6e interfaceC465250I6e = C465240I6d.LIZ;
            if (interfaceC465250I6e != null) {
                interfaceC465250I6e.d("service# disconnect");
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            C0I6Y c0i6y;
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            if (iBinder == null) {
                c0i6y = null;
            } else {
                try {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.tencent.soter.soterserver.ISoterService");
                    if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof C0I6Y)) {
                        c0i6y = (C0I6Y) iInterfaceQueryLocalInterface;
                    } else {
                        c0i6y = new C0I6Y(iBinder) { // from class: X.0I6T
                            public final IBinder a;

                            {
                                this.a = iBinder;
                            }

                            @Override // X.C0I6Y
                            public final boolean a() {
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("com.tencent.soter.soterserver.ISoterService");
                                    parcelObtain.writeInt(0);
                                    this.a.transact(3, parcelObtain, parcelObtain2, 0);
                                    parcelObtain2.readException();
                                    return parcelObtain2.readInt() != 0;
                                } finally {
                                    parcelObtain2.recycle();
                                    parcelObtain.recycle();
                                }
                            }

                            @Override // android.os.IInterface
                            public final IBinder asBinder() {
                                return this.a;
                            }

                            @Override // X.C0I6Y
                            public final int b() {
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

                            @Override // X.C0I6Y
                            public final j c() {
                                j jVar;
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("com.tencent.soter.soterserver.ISoterService");
                                    parcelObtain.writeInt(0);
                                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                                    parcelObtain2.readException();
                                    if (parcelObtain2.readInt() != 0) {
                                        j.d.getClass();
                                        jVar = new j(parcelObtain2);
                                    } else {
                                        jVar = null;
                                    }
                                    return jVar;
                                } finally {
                                    parcelObtain2.recycle();
                                    parcelObtain.recycle();
                                }
                            }
                        };
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
            C0I6R.LIZ = c0i6y;
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0I6V
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((C0I6X) C0I6R.LIZIZ).LIZ();
                }
            }));
        }
    };
    public static boolean LJ;
    public static String LJFF;

    public static String LIZ() {
        String string;
        if (!LIZ.a()) {
            LIZ.b();
        }
        j jVarC = LIZ.c();
        if (jVarC == null || jVarC.a != 0) {
            return "";
        }
        byte[] bArr = jVarC.b;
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
        return JSONObjectProtectorUtils.getString(new JSONObject(new String(C21751119xi.LIZIZ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(string.getBytes()))))), "cpu_id");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ() {
        /*
            boolean r0 = X.C0I6R.LJ
            r6 = 1
            r7 = 0
            java.lang.String r5 = "Soter"
            if (r0 != 0) goto L4d
            java.lang.String r0 = "android.security.keystore.SoterKeyStoreProvider"
            java.lang.Class r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.reflect.InvocationTargetException -> L34 java.lang.NoSuchMethodException -> L38 java.lang.ClassNotFoundException -> L3c java.lang.IllegalAccessException -> L40 java.lang.Throwable -> L47
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.reflect.InvocationTargetException -> L34 java.lang.NoSuchMethodException -> L38 java.lang.ClassNotFoundException -> L3c java.lang.IllegalAccessException -> L40 java.lang.Throwable -> L47
            java.lang.String r0 = "soter provider: "
            r1.append(r0)     // Catch: java.lang.reflect.InvocationTargetException -> L34 java.lang.NoSuchMethodException -> L38 java.lang.ClassNotFoundException -> L3c java.lang.IllegalAccessException -> L40 java.lang.Throwable -> L47
            r1.append(r2)     // Catch: java.lang.reflect.InvocationTargetException -> L34 java.lang.NoSuchMethodException -> L38 java.lang.ClassNotFoundException -> L3c java.lang.IllegalAccessException -> L40 java.lang.Throwable -> L47
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.reflect.InvocationTargetException -> L34 java.lang.NoSuchMethodException -> L38 java.lang.ClassNotFoundException -> L3c java.lang.IllegalAccessException -> L40 java.lang.Throwable -> L47
            X.C465240I6d.LIZIZ(r5, r0)     // Catch: java.lang.reflect.InvocationTargetException -> L34 java.lang.NoSuchMethodException -> L38 java.lang.ClassNotFoundException -> L3c java.lang.IllegalAccessException -> L40 java.lang.Throwable -> L47
            java.lang.String r1 = "install"
            java.lang.Class[] r0 = new java.lang.Class[r7]     // Catch: java.lang.reflect.InvocationTargetException -> L34 java.lang.NoSuchMethodException -> L38 java.lang.ClassNotFoundException -> L3c java.lang.IllegalAccessException -> L40 java.lang.Throwable -> L47
            java.lang.reflect.Method r2 = r2.getMethod(r1, r0)     // Catch: java.lang.reflect.InvocationTargetException -> L34 java.lang.NoSuchMethodException -> L38 java.lang.ClassNotFoundException -> L3c java.lang.IllegalAccessException -> L40 java.lang.Throwable -> L47
            r2.setAccessible(r6)     // Catch: java.lang.reflect.InvocationTargetException -> L34 java.lang.NoSuchMethodException -> L38 java.lang.ClassNotFoundException -> L3c java.lang.IllegalAccessException -> L40 java.lang.Throwable -> L47
            java.lang.Object[] r1 = new java.lang.Object[r7]     // Catch: java.lang.reflect.InvocationTargetException -> L34 java.lang.NoSuchMethodException -> L38 java.lang.ClassNotFoundException -> L3c java.lang.IllegalAccessException -> L40 java.lang.Throwable -> L47
            r0 = 0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r0, r1)     // Catch: java.lang.reflect.InvocationTargetException -> L34 java.lang.NoSuchMethodException -> L38 java.lang.ClassNotFoundException -> L3c java.lang.IllegalAccessException -> L40 java.lang.Throwable -> L47
            goto L4b
        L34:
            java.lang.String r0 = "soter: InvocationTargetException"
            goto L43
        L38:
            java.lang.String r0 = "soter: function not found"
            goto L43
        L3c:
            java.lang.String r0 = "soter: no SoterProvider found"
            goto L43
        L40:
            java.lang.String r0 = "soter: cannot access"
        L43:
            X.C465240I6d.LIZIZ(r5, r0)     // Catch: java.lang.Throwable -> L47
            goto L4b
        L47:
            r0 = move-exception
            X.C0I6R.LJ = r6
            throw r0
        L4b:
            X.C0I6R.LJ = r6
        L4d:
            java.security.Provider[] r4 = java.security.Security.getProviders()
            if (r4 != 0) goto L5a
            java.lang.String r0 = "soter: no provider supported"
            X.C465240I6d.LIZ(r5, r0)
            return r7
        L5a:
            int r3 = r4.length
            r1 = 0
        L5c:
            if (r1 >= r3) goto L88
            r0 = r4[r1]
            java.lang.String r2 = r0.getName()
            if (r2 == 0) goto L85
            java.lang.String r0 = "SoterKeyStore"
            boolean r0 = r2.startsWith(r0)
            if (r0 == 0) goto L85
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "soter: found soter provider:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C465240I6d.LIZIZ(r5, r0)
            X.C0I6R.LJFF = r2
            return r6
        L85:
            int r1 = r1 + 1
            goto L5c
        L88:
            java.lang.String r0 = "soter: soter provider not found"
            X.C465240I6d.LIZIZ(r5, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0I6R.LIZIZ():boolean");
    }
}
