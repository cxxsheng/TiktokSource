package com.alipay.sdk.m.a;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes3.dex */
public interface a extends IInterface {

    /* renamed from: com.alipay.sdk.m.a.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0017a extends Binder implements a {

        /* renamed from: com.alipay.sdk.m.a.a$a$a, reason: collision with other inner class name */
        public static class C0018a implements a {
            public IBinder a;

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            public C0018a(IBinder iBinder) {
                this.a = iBinder;
            }

            public String a(String str, String str2, String str3) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static a a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof a)) {
                return (a) iInterfaceQueryLocalInterface;
            }
            return new C0018a(iBinder);
        }
    }

    public class b {
        public static boolean a;
        public static boolean b;
    }

    public class c {
        public a a = null;
        public String b = null;
        public String c = null;
        public final Object d = new Object();
        public ServiceConnection e = new ServiceConnectionC0019a();

        public static class b {
            public static final c a = new c(null);
        }

        /* renamed from: com.alipay.sdk.m.a.a$c$a, reason: collision with other inner class name */
        public class ServiceConnectionC0019a implements ServiceConnection {
            public AsyncContext _async_context;

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_alipay_sdk_m_a_a$c$a_fork_by_transmit_onServiceConnected(componentName, iBinder);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public ServiceConnectionC0019a() {
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                c.this.a = null;
            }

            public void com_alipay_sdk_m_a_a$c$a_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
                c.this.a = AbstractBinderC0017a.a(iBinder);
                synchronized (c.this.d) {
                    c.this.d.notify();
                }
            }
        }

        public /* synthetic */ c(ServiceConnectionC0019a serviceConnectionC0019a) {
        }

        public boolean a(Context context) {
            try {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.heytap.openid", 0);
                if (Build.VERSION.SDK_INT >= 28) {
                    if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null || packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.getLongVersionCode() < 1) {
                        return false;
                    }
                    return true;
                }
                if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null || packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode < 1) {
                    return false;
                }
                return true;
            } catch (PackageManager.NameNotFoundException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public synchronized java.lang.String a(android.content.Context r5, java.lang.String r6) {
            /*
                r4 = this;
                monitor-enter(r4)
                android.os.Looper r1 = android.os.Looper.myLooper()     // Catch: java.lang.Throwable -> L6e
                android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()     // Catch: java.lang.Throwable -> L6e
                if (r1 == r0) goto L66
                com.alipay.sdk.m.a.a r0 = r4.a     // Catch: java.lang.Throwable -> L6e
                if (r0 != 0) goto L58
                android.content.Intent r3 = new android.content.Intent     // Catch: java.lang.Throwable -> L6e
                r3.<init>()     // Catch: java.lang.Throwable -> L6e
                android.content.ComponentName r2 = new android.content.ComponentName     // Catch: java.lang.Throwable -> L6e
                java.lang.String r1 = "com.heytap.openid"
                java.lang.String r0 = "com.heytap.openid.IdentifyService"
                r2.<init>(r1, r0)     // Catch: java.lang.Throwable -> L6e
                r3.setComponent(r2)     // Catch: java.lang.Throwable -> L6e
                java.lang.String r0 = "action.com.heytap.openid.OPEN_ID_SERVICE"
                r3.setAction(r0)     // Catch: java.lang.Throwable -> L6e
                android.content.ServiceConnection r1 = r4.e     // Catch: java.lang.Throwable -> L6e
                r0 = 1
                boolean r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(r5, r3, r1, r0)     // Catch: java.lang.Throwable -> L6e
                if (r0 == 0) goto L42
                java.lang.Object r3 = r4.d     // Catch: java.lang.Throwable -> L6e
                monitor-enter(r3)     // Catch: java.lang.Throwable -> L6e
                java.lang.Object r2 = r4.d     // Catch: java.lang.InterruptedException -> L39 java.lang.Throwable -> L3f
                r0 = 3000(0xbb8, double:1.482E-320)
                r2.wait(r0)     // Catch: java.lang.InterruptedException -> L39 java.lang.Throwable -> L3f
                goto L3d
            L39:
                r0 = move-exception
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L3f
            L3d:
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L3f
                goto L42
            L3f:
                r0 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L3f
                throw r0     // Catch: java.lang.Throwable -> L6e
            L42:
                com.alipay.sdk.m.a.a r0 = r4.a     // Catch: java.lang.Throwable -> L6e
                if (r0 != 0) goto L4a
                java.lang.String r0 = ""
                monitor-exit(r4)
                return r0
            L4a:
                java.lang.String r0 = r4.b(r5, r6)     // Catch: android.os.RemoteException -> L50 java.lang.Throwable -> L6e
                monitor-exit(r4)
                return r0
            L50:
                r0 = move-exception
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L6e
                java.lang.String r0 = ""
                monitor-exit(r4)
                return r0
            L58:
                java.lang.String r0 = r4.b(r5, r6)     // Catch: android.os.RemoteException -> L5e java.lang.Throwable -> L6e
                monitor-exit(r4)
                return r0
            L5e:
                r0 = move-exception
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L6e
                java.lang.String r0 = ""
                monitor-exit(r4)
                return r0
            L66:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L6e
                java.lang.String r0 = "Cannot run on MainThread"
                r1.<init>(r0)     // Catch: java.lang.Throwable -> L6e
                throw r1     // Catch: java.lang.Throwable -> L6e
            L6e:
                r0 = move-exception
                monitor-exit(r4)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.m.a.a.c.a(android.content.Context, java.lang.String):java.lang.String");
        }

        public final String b(Context context, String str) throws NoSuchAlgorithmException {
            Signature[] signatureArr;
            if (TextUtils.isEmpty(this.b)) {
                this.b = context.getPackageName();
            }
            if (TextUtils.isEmpty(this.c)) {
                String string = null;
                try {
                    signatureArr = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), this.b, 64).signatures;
                } catch (PackageManager.NameNotFoundException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    signatureArr = null;
                }
                if (signatureArr != null && signatureArr.length > 0) {
                    byte[] byteArray = signatureArr[0].toByteArray();
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                        if (messageDigest != null) {
                            byte[] bArrDigest = messageDigest.digest(byteArray);
                            StringBuilder sb = new StringBuilder();
                            for (byte b2 : bArrDigest) {
                                sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
                            }
                            string = sb.toString();
                        }
                    } catch (NoSuchAlgorithmException e2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
                this.c = string;
            }
            String strA = ((AbstractBinderC0017a.C0018a) this.a).a(this.b, this.c, str);
            if (TextUtils.isEmpty(strA)) {
                return "";
            }
            return strA;
        }
    }
}
