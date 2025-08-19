package X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import ho.d;
import java.util.Arrays;
import java.util.IllegalFormatException;
import java.util.concurrent.CountDownLatch;
import java.util.function.Consumer;

/* renamed from: X.1Djy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class ServiceConnectionC2268511Djy implements ServiceConnection {
    public AsyncContext _async_context;
    public final /* synthetic */ C2268501Djx a;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(iBinder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public ServiceConnectionC2268511Djy(C2268501Djx c2268501Djx) {
        this.a = c2268501Djx;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.a.LJIIIZ = null;
        this.a.LIZLLL(null, null);
    }

    public final void LIZ(final IBinder iBinder) {
        InterfaceC2268431Djq interfaceC2268431Djq;
        C2215191BgA.LIZJ("HH", "onServiceConnected", null);
        try {
            CountDownLatch countDownLatch = this.a.LJIIJJI;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        } catch (Throwable unused) {
        }
        C2268501Djx c2268501Djx = this.a;
        if (iBinder == null) {
            interfaceC2268431Djq = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.xiaomi.dist.handoff.IAppHandoffService");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC2268431Djq)) {
                interfaceC2268431Djq = (InterfaceC2268431Djq) iInterfaceQueryLocalInterface;
            } else {
                interfaceC2268431Djq = new InterfaceC2268431Djq(iBinder) { // from class: X.1Djo
                    public final IBinder a;

                    {
                        this.a = iBinder;
                    }

                    @Override // X.InterfaceC2268431Djq
                    public final int LJJIL(d dVar, C1C7Y c1c7y, BinderC2221091Bpg binderC2221091Bpg, int i) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.xiaomi.dist.handoff.IAppHandoffService");
                            parcelObtain.writeInt(1);
                            dVar.writeToParcel(parcelObtain, 0);
                            if (c1c7y == null) {
                                c1c7y = null;
                            }
                            parcelObtain.writeStrongBinder(c1c7y);
                            if (binderC2221091Bpg == null) {
                                binderC2221091Bpg = null;
                            }
                            parcelObtain.writeStrongBinder(binderC2221091Bpg);
                            parcelObtain.writeInt(i);
                            this.a.transact(1, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            return parcelObtain2.readInt();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC2268431Djq
                    public final void a(int i) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.xiaomi.dist.handoff.IAppHandoffService");
                            parcelObtain.writeInt(i);
                            this.a.transact(3, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC2268431Djq
                    public final void a(int i, int i2, int i3) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.xiaomi.dist.handoff.IAppHandoffService");
                            parcelObtain.writeInt(i);
                            parcelObtain.writeInt(i2);
                            parcelObtain.writeInt(i3);
                            this.a.transact(2, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC2268431Djq
                    public final void a(boolean z) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.xiaomi.dist.handoff.IAppHandoffService");
                            parcelObtain.writeInt(z ? 1 : 0);
                            this.a.transact(4, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // android.os.IInterface
                    public final IBinder asBinder() {
                        return this.a;
                    }
                };
            }
        }
        c2268501Djx.LJIIIZ = interfaceC2268431Djq;
        C2268501Djx c2268501Djx2 = this.a;
        final int i = c2268501Djx2.LJII;
        c2268501Djx2.LIZLLL(new Consumer() { // from class: X.1Dk2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                boolean z;
                ServiceConnectionC2268511Djy serviceConnectionC2268511Djy = this.LIZ;
                InterfaceC2268431Djq interfaceC2268431Djq2 = (InterfaceC2268431Djq) obj;
                if (i == serviceConnectionC2268511Djy.a.LJII) {
                    z = true;
                } else {
                    z = false;
                }
                Object[] objArr = {Boolean.valueOf(z)};
                try {
                    String.format("UpdateSessionState %s when service connected.", objArr);
                } catch (IllegalFormatException unused2) {
                    Arrays.toString(objArr);
                }
                if (z) {
                    serviceConnectionC2268511Djy.a.LIZIZ(interfaceC2268431Djq2);
                    C2268501Djx c2268501Djx3 = serviceConnectionC2268511Djy.a;
                    C2268501Djx.LIZ(c2268501Djx3, interfaceC2268431Djq2, c2268501Djx3.LJIIIIZZ);
                }
            }
        }, null);
    }
}
