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

/* renamed from: X.1Dhy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2267271Dhy implements InterfaceC20165313oW {
    public Context LIZ;
    public InterfaceC2267211Dhs LIZIZ;
    public boolean LIZJ;
    public WeakReference<InterfaceC2267321Di3> LIZLLL;
    public final ServiceConnectionC2267191Dhq LJ = new ServiceConnection() { // from class: X.1Dhq
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            this.a.LIZIZ = null;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            InterfaceC2267211Dhs interfaceC2267211Dhs;
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                C2267271Dhy c2267271Dhy = this.a;
                if (iBinder == null) {
                    interfaceC2267211Dhs = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.coloros.gamespace.gamesdk.IHyperBoostService");
                    if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC2267211Dhs)) {
                        interfaceC2267211Dhs = (InterfaceC2267211Dhs) iInterfaceQueryLocalInterface;
                    } else {
                        interfaceC2267211Dhs = new InterfaceC2267211Dhs(iBinder) { // from class: X.1Dhp
                            public final IBinder a;

                            @Override // android.os.IInterface
                            public final IBinder asBinder() {
                                return this.a;
                            }

                            @Override // X.InterfaceC2267211Dhs
                            public final void c() {
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("com.coloros.gamespace.gamesdk.IHyperBoostService");
                                    this.a.transact(5, parcelObtain, parcelObtain2, 0);
                                    parcelObtain2.readException();
                                } finally {
                                    parcelObtain2.recycle();
                                    parcelObtain.recycle();
                                }
                            }

                            @Override // X.InterfaceC2267211Dhs
                            public final boolean a() {
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("com.coloros.gamespace.gamesdk.IHyperBoostService");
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

                            @Override // X.InterfaceC2267211Dhs
                            public final boolean LJJZZI(AbstractBinderC2267291Di0 abstractBinderC2267291Di0) {
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("com.coloros.gamespace.gamesdk.IHyperBoostService");
                                    parcelObtain.writeStrongBinder(abstractBinderC2267291Di0);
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

                            @Override // X.InterfaceC2267211Dhs
                            public final void a(String str) {
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("com.coloros.gamespace.gamesdk.IHyperBoostService");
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
                c2267271Dhy.LIZIZ = interfaceC2267211Dhs;
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }
    };
    public final BinderC2267281Dhz LJFF = new BinderC2267281Dhz(this);

    @Override // X.InterfaceC20165313oW
    public final boolean a() {
        InterfaceC2267211Dhs interfaceC2267211Dhs = this.LIZIZ;
        if (interfaceC2267211Dhs != null && this.LIZJ) {
            try {
                boolean zA = interfaceC2267211Dhs.a();
                InterfaceC2267211Dhs interfaceC2267211Dhs2 = this.LIZIZ;
                BinderC2267281Dhz binderC2267281Dhz = this.LJFF;
                binderC2267281Dhz.getClass();
                boolean zLJJZZI = interfaceC2267211Dhs2.LJJZZI(binderC2267281Dhz);
                if (zA && zLJJZZI) {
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
        InterfaceC2267211Dhs interfaceC2267211Dhs = this.LIZIZ;
        if (interfaceC2267211Dhs != null && this.LIZJ) {
            try {
                interfaceC2267211Dhs.c();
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
        Intent intent = new Intent("com.coloros.gamespace.gamesdk.HyperBoostService");
        intent.setPackage("com.coloros.gamespace");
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
