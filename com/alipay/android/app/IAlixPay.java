package com.alipay.android.app;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.alipay.android.app.IRemoteServiceCallback;
import java.util.Map;

/* loaded from: classes21.dex */
public interface IAlixPay extends IInterface {

    public static abstract class Stub extends Binder implements IAlixPay {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static class a implements IAlixPay {
            public IBinder a;

            public String d() {
                return "com.alipay.android.app.IAlixPay";
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // com.alipay.android.app.IAlixPay
            public void deployFastConnect() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alipay.android.app.IAlixPay");
                    this.a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alipay.android.app.IAlixPay
            public int getVersion() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alipay.android.app.IAlixPay");
                    this.a.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alipay.android.app.IAlixPay
            public String test() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alipay.android.app.IAlixPay");
                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public a(IBinder iBinder) {
                this.a = iBinder;
            }

            @Override // com.alipay.android.app.IAlixPay
            public String Pay(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alipay.android.app.IAlixPay");
                    parcelObtain.writeString(str);
                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alipay.android.app.IAlixPay
            public boolean manager(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alipay.android.app.IAlixPay");
                    parcelObtain.writeString(str);
                    boolean z = false;
                    this.a.transact(7, parcelObtain, parcelObtain2, 0);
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

            @Override // com.alipay.android.app.IAlixPay
            public String prePay(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alipay.android.app.IAlixPay");
                    parcelObtain.writeString(str);
                    this.a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alipay.android.app.IAlixPay
            public void registerCallback(IRemoteServiceCallback iRemoteServiceCallback) {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alipay.android.app.IAlixPay");
                    if (iRemoteServiceCallback == null) {
                        iBinderAsBinder = null;
                    } else {
                        iBinderAsBinder = iRemoteServiceCallback.asBinder();
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    this.a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alipay.android.app.IAlixPay
            public void unregisterCallback(IRemoteServiceCallback iRemoteServiceCallback) {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alipay.android.app.IAlixPay");
                    if (iRemoteServiceCallback == null) {
                        iBinderAsBinder = null;
                    } else {
                        iBinderAsBinder = iRemoteServiceCallback.asBinder();
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    this.a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alipay.android.app.IAlixPay
            public String pay02(String str, Map map) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alipay.android.app.IAlixPay");
                    parcelObtain.writeString(str);
                    parcelObtain.writeMap(map);
                    this.a.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.alipay.android.app.IAlixPay
            public void r03(String str, String str2, Map map) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alipay.android.app.IAlixPay");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeMap(map);
                    this.a.transact(10, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // com.alipay.android.app.IAlixPay
            public void registerCallback03(IRemoteServiceCallback iRemoteServiceCallback, String str, Map map) {
                IBinder iBinderAsBinder;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.alipay.android.app.IAlixPay");
                    if (iRemoteServiceCallback == null) {
                        iBinderAsBinder = null;
                    } else {
                        iBinderAsBinder = iRemoteServiceCallback.asBinder();
                    }
                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                    parcelObtain.writeString(str);
                    parcelObtain.writeMap(map);
                    this.a.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, "com.alipay.android.app.IAlixPay");
        }

        public static IAlixPay asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.alipay.android.app.IAlixPay");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IAlixPay)) {
                return (IAlixPay) iInterfaceQueryLocalInterface;
            }
            return new a(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1598968902) {
                switch (i) {
                    case 1:
                        parcel.enforceInterface("com.alipay.android.app.IAlixPay");
                        String strPay = Pay(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeString(strPay);
                        return true;
                    case 2:
                        parcel.enforceInterface("com.alipay.android.app.IAlixPay");
                        String strTest = test();
                        parcel2.writeNoException();
                        parcel2.writeString(strTest);
                        return true;
                    case 3:
                        parcel.enforceInterface("com.alipay.android.app.IAlixPay");
                        registerCallback(IRemoteServiceCallback.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        parcel.enforceInterface("com.alipay.android.app.IAlixPay");
                        unregisterCallback(IRemoteServiceCallback.Stub.asInterface(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        parcel.enforceInterface("com.alipay.android.app.IAlixPay");
                        String strPrePay = prePay(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeString(strPrePay);
                        return true;
                    case 6:
                        parcel.enforceInterface("com.alipay.android.app.IAlixPay");
                        deployFastConnect();
                        parcel2.writeNoException();
                        return true;
                    case 7:
                        parcel.enforceInterface("com.alipay.android.app.IAlixPay");
                        boolean zManager = manager(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(zManager ? 1 : 0);
                        return true;
                    case 8:
                        parcel.enforceInterface("com.alipay.android.app.IAlixPay");
                        int version = getVersion();
                        parcel2.writeNoException();
                        parcel2.writeInt(version);
                        return true;
                    case 9:
                        parcel.enforceInterface("com.alipay.android.app.IAlixPay");
                        String strPay02 = pay02(parcel.readString(), parcel.readHashMap(Stub.class.getClassLoader()));
                        parcel2.writeNoException();
                        parcel2.writeString(strPay02);
                        return true;
                    case 10:
                        parcel.enforceInterface("com.alipay.android.app.IAlixPay");
                        r03(parcel.readString(), parcel.readString(), parcel.readHashMap(Stub.class.getClassLoader()));
                        return true;
                    case 11:
                        parcel.enforceInterface("com.alipay.android.app.IAlixPay");
                        registerCallback03(IRemoteServiceCallback.Stub.asInterface(parcel.readStrongBinder()), parcel.readString(), parcel.readHashMap(Stub.class.getClassLoader()));
                        parcel2.writeNoException();
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
            }
            parcel2.writeString("com.alipay.android.app.IAlixPay");
            return true;
        }
    }

    String Pay(String str);

    void deployFastConnect();

    int getVersion();

    boolean manager(String str);

    String pay02(String str, Map map);

    String prePay(String str);

    void r03(String str, String str2, Map map);

    void registerCallback(IRemoteServiceCallback iRemoteServiceCallback);

    void registerCallback03(IRemoteServiceCallback iRemoteServiceCallback, String str, Map map);

    String test();

    void unregisterCallback(IRemoteServiceCallback iRemoteServiceCallback);
}
