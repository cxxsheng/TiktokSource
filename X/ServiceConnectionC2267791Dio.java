package X;

import Y.ACallableS435S0100000_49;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.1Dio, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class ServiceConnectionC2267791Dio implements ServiceConnection {
    public AsyncContext _async_context;
    public String a;
    public int b;
    public String c;
    public final /* synthetic */ C2267801Dip d;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(iBinder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public ServiceConnectionC2267791Dio(C2267801Dip c2267801Dip) {
        this.d = c2267801Dip;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.d.LIZ = null;
        C1784050wPw.LIZ("ByteBenchServiceManager");
        InterfaceC2267821Dir interfaceC2267821Dir = this.d.LJ;
        if (interfaceC2267821Dir != null) {
            ((C2267881Dix) interfaceC2267821Dir).LIZ(104, -1, "onServiceDisconnected");
        }
    }

    public final void LIZ(final IBinder iBinder) {
        InterfaceC2267141Dhl interfaceC2267141Dhl;
        C2267801Dip c2267801Dip = this.d;
        if (iBinder == null) {
            interfaceC2267141Dhl = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.benchmark.IBXManager");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC2267141Dhl)) {
                interfaceC2267141Dhl = (InterfaceC2267141Dhl) iInterfaceQueryLocalInterface;
            } else {
                interfaceC2267141Dhl = new InterfaceC2267141Dhl(iBinder) { // from class: X.1Dhk
                    public final IBinder a;

                    @Override // android.os.IInterface
                    public final IBinder asBinder() {
                        return this.a;
                    }

                    @Override // X.InterfaceC2267141Dhl
                    public final void LJJLIIIJJI() {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.benchmark.IBXManager");
                            this.a.transact(2, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    {
                        this.a = iBinder;
                    }

                    @Override // X.InterfaceC2267141Dhl
                    public final void LJJJJ(int i, String str, String str2, InterfaceC2267171Dho interfaceC2267171Dho) {
                        IBinder iBinderAsBinder;
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.benchmark.IBXManager");
                            parcelObtain.writeInt(i);
                            parcelObtain.writeString(str);
                            parcelObtain.writeString(str2);
                            if (interfaceC2267171Dho == null) {
                                iBinderAsBinder = null;
                            } else {
                                iBinderAsBinder = interfaceC2267171Dho.asBinder();
                            }
                            parcelObtain.writeStrongBinder(iBinderAsBinder);
                            this.a.transact(1, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }
                };
            }
        }
        c2267801Dip.LIZ = interfaceC2267141Dhl;
        C1784050wPw.LIZ("ByteBenchServiceManager");
        C2267801Dip c2267801Dip2 = this.d;
        if (c2267801Dip2.LIZ == null) {
            InterfaceC2267821Dir interfaceC2267821Dir = c2267801Dip2.LJ;
            if (interfaceC2267821Dir != null) {
                ((C2267881Dix) interfaceC2267821Dir).LIZ(101, -1, "init start failed");
                return;
            }
            return;
        }
        C2268111DjK.LIZ(new ACallableS435S0100000_49(this, 7), C2268111DjK.LJ);
    }
}
