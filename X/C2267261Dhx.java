package X;

import O.O;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.oplus.ocs.base.common.AuthResult;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;

/* renamed from: X.1Dhx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2267261Dhx implements InterfaceC20165313oW {
    public Context LIZ;
    public InterfaceC2267251Dhw LIZIZ;
    public boolean LIZJ;
    public WeakReference<InterfaceC2267321Di3> LIZLLL;
    public final ServiceConnectionC2267231Dhu LJ = new ServiceConnection() { // from class: X.1Dhu
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            this.a.LIZIZ = null;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            InterfaceC2267251Dhw interfaceC2267251Dhw;
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                C2267261Dhx c2267261Dhx = this.a;
                if (iBinder == null) {
                    interfaceC2267251Dhw = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.oplus.cosa.gamemanagersdk.IOplusHyperBoostService");
                    if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC2267251Dhw)) {
                        interfaceC2267251Dhw = (InterfaceC2267251Dhw) iInterfaceQueryLocalInterface;
                    } else {
                        interfaceC2267251Dhw = new InterfaceC2267251Dhw(iBinder) { // from class: X.1Dht
                            public final IBinder a;

                            @Override // android.os.IInterface
                            public final IBinder asBinder() {
                                return this.a;
                            }

                            @Override // X.InterfaceC2267251Dhw
                            public final void c() {
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("com.oplus.cosa.gamemanagersdk.IOplusHyperBoostService");
                                    this.a.transact(5, parcelObtain, parcelObtain2, 0);
                                    parcelObtain2.readException();
                                } finally {
                                    parcelObtain2.recycle();
                                    parcelObtain.recycle();
                                }
                            }

                            @Override // X.InterfaceC2267251Dhw
                            public final boolean a() {
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("com.oplus.cosa.gamemanagersdk.IOplusHyperBoostService");
                                    boolean z = false;
                                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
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

                            {
                                this.a = iBinder;
                            }

                            @Override // X.InterfaceC2267251Dhw
                            public final boolean LJJIJIIJI(AbstractBinderC2267301Di1 abstractBinderC2267301Di1) {
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("com.oplus.cosa.gamemanagersdk.IOplusHyperBoostService");
                                    parcelObtain.writeStrongBinder(abstractBinderC2267301Di1);
                                    boolean z = false;
                                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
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

                            @Override // X.InterfaceC2267251Dhw
                            public final void a(String str) {
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("com.oplus.cosa.gamemanagersdk.IOplusHyperBoostService");
                                    parcelObtain.writeString(str);
                                    this.a.transact(4, parcelObtain, parcelObtain2, 0);
                                    parcelObtain2.readException();
                                } finally {
                                    parcelObtain2.recycle();
                                    parcelObtain.recycle();
                                }
                            }
                        };
                    }
                }
                c2267261Dhx.LIZIZ = interfaceC2267251Dhw;
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }
    };
    public final BinderC2267311Di2 LJFF = new BinderC2267311Di2(this);

    @Override // X.InterfaceC20165313oW
    public final boolean a() {
        InterfaceC2267251Dhw interfaceC2267251Dhw = this.LIZIZ;
        if (interfaceC2267251Dhw != null && this.LIZJ) {
            try {
                boolean zA = interfaceC2267251Dhw.a();
                InterfaceC2267251Dhw interfaceC2267251Dhw2 = this.LIZIZ;
                BinderC2267311Di2 binderC2267311Di2 = this.LJFF;
                binderC2267311Di2.getClass();
                boolean zLJJIJIIJI = interfaceC2267251Dhw2.LJJIJIIJI(binderC2267311Di2);
                if (zA && zLJJIJIIJI) {
                    return true;
                }
                return false;
            } catch (RemoteException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }
        return false;
    }

    @Override // X.InterfaceC20165313oW
    public final void LIZ(AuthResult authResult) {
        boolean z;
        if (authResult.getErrrorCode() == 1001) {
            z = true;
        } else {
            z = false;
        }
        this.LIZJ = z;
    }

    @Override // X.InterfaceC20165313oW
    public final boolean LJ(C20164613oP c20164613oP) {
        this.LIZLLL = new WeakReference<>(c20164613oP);
        InterfaceC2267251Dhw interfaceC2267251Dhw = this.LIZIZ;
        if (interfaceC2267251Dhw != null && this.LIZJ) {
            try {
                interfaceC2267251Dhw.c();
                return true;
            } catch (RemoteException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC20165313oW
    public final void a(Context context) {
        this.LIZ = context;
        Intent intent = new Intent("com.oplus.cosa.gamemanagersdk.IOplusHyperBoostService");
        intent.setPackage("com.oplus.cosa");
        Context context2 = this.LIZ;
        if (context2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(context2, intent, this.LJ, 1);
        }
    }

    @Override // X.InterfaceC20165313oW
    public final boolean a(String str) {
        if (this.LIZIZ == null) {
            return false;
        }
        try {
            this.LIZIZ.a(O.C("{\"actionType\":9999,\"actionInfo\":\"", str, "\"}"));
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // X.InterfaceC20165313oW
    public final boolean LIZIZ(int i, int i2) {
        if (this.LIZJ) {
            return LJFF(9, i, i2);
        }
        return false;
    }

    @Override // X.InterfaceC20165313oW
    public final boolean LIZJ(int i, int i2) {
        if (this.LIZJ) {
            return LJFF(14, i, i2);
        }
        return false;
    }

    @Override // X.InterfaceC20165313oW
    public final boolean LIZLLL(int i, int i2) {
        if (this.LIZJ) {
            return LJFF(15, i, i2);
        }
        return false;
    }

    public final boolean LJFF(int i, int i2, int i3) {
        if (this.LIZIZ == null) {
            return false;
        }
        try {
            this.LIZIZ.a("{\"actionType\":" + i + ",\"actionTime\":" + i2 + ",\"actionlevel\":" + i3 + ",\"extra\":-1}");
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }
}
