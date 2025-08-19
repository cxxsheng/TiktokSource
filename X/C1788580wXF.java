package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.room.InvalidationTracker;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0wXF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1788580wXF {
    public final Context LIZ;
    public final String LIZIZ;
    public int LIZJ;
    public final InvalidationTracker LIZLLL;
    public final C1788630wXK LJ;
    public InterfaceC1788660wXN LJFF;
    public final Executor LJI;
    public final BinderC1788680wXP LJII = new BinderC1788680wXP(this);
    public final AtomicBoolean LJIIIIZZ = new AtomicBoolean(false);
    public final ServiceConnectionC1788590wXG LJIIIZ;
    public final RunnableC1788610wXI LJIIJ;
    public final RunnableC1788650wXM LJIIJJI;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wXI] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0wXM] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0wXK] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0wXG, android.content.ServiceConnection] */
    public C1788580wXF(Context context, String str, Intent intent, InvalidationTracker invalidationTracker, Executor executor) {
        ?? r4 = new ServiceConnection() { // from class: X.0wXG
            public AsyncContext _async_context;

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
                C1788580wXF c1788580wXF = this.a;
                c1788580wXF.LJI.execute(c1788580wXF.LJIIJJI);
                this.a.LJFF = null;
            }

            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
                InterfaceC1788660wXN interfaceC1788660wXN;
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    C1788580wXF c1788580wXF = this.a;
                    if (iBinder == null) {
                        interfaceC1788660wXN = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.room.IMultiInstanceInvalidationService");
                        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC1788660wXN)) {
                            interfaceC1788660wXN = (InterfaceC1788660wXN) iInterfaceQueryLocalInterface;
                        } else {
                            interfaceC1788660wXN = new InterfaceC1788660wXN(iBinder) { // from class: X.0wXH
                                public final IBinder a;

                                @Override // android.os.IInterface
                                public final IBinder asBinder() {
                                    return this.a;
                                }

                                {
                                    this.a = iBinder;
                                }

                                @Override // X.InterfaceC1788660wXN
                                public final int LJJIJ(InterfaceC1788730wXU interfaceC1788730wXU, String str2) {
                                    IBinder iBinderAsBinder;
                                    Parcel parcelObtain = Parcel.obtain();
                                    Parcel parcelObtain2 = Parcel.obtain();
                                    try {
                                        parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");
                                        if (interfaceC1788730wXU == null) {
                                            iBinderAsBinder = null;
                                        } else {
                                            iBinderAsBinder = interfaceC1788730wXU.asBinder();
                                        }
                                        parcelObtain.writeStrongBinder(iBinderAsBinder);
                                        parcelObtain.writeString(str2);
                                        this.a.transact(1, parcelObtain, parcelObtain2, 0);
                                        parcelObtain2.readException();
                                        return parcelObtain2.readInt();
                                    } finally {
                                        parcelObtain2.recycle();
                                        parcelObtain.recycle();
                                    }
                                }

                                @Override // X.InterfaceC1788660wXN
                                public final void LJJIJIIJIL(InterfaceC1788730wXU interfaceC1788730wXU, int i) {
                                    IBinder iBinderAsBinder;
                                    Parcel parcelObtain = Parcel.obtain();
                                    Parcel parcelObtain2 = Parcel.obtain();
                                    try {
                                        parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");
                                        if (interfaceC1788730wXU == null) {
                                            iBinderAsBinder = null;
                                        } else {
                                            iBinderAsBinder = interfaceC1788730wXU.asBinder();
                                        }
                                        parcelObtain.writeStrongBinder(iBinderAsBinder);
                                        parcelObtain.writeInt(i);
                                        this.a.transact(2, parcelObtain, parcelObtain2, 0);
                                        parcelObtain2.readException();
                                    } finally {
                                        parcelObtain2.recycle();
                                        parcelObtain.recycle();
                                    }
                                }

                                @Override // X.InterfaceC1788660wXN
                                public final void LLI(int i, String[] strArr) {
                                    Parcel parcelObtain = Parcel.obtain();
                                    try {
                                        parcelObtain.writeInterfaceToken("androidx.room.IMultiInstanceInvalidationService");
                                        parcelObtain.writeInt(i);
                                        parcelObtain.writeStringArray(strArr);
                                        this.a.transact(3, parcelObtain, null, 1);
                                    } finally {
                                        parcelObtain.recycle();
                                    }
                                }
                            };
                        }
                    }
                    c1788580wXF.LJFF = interfaceC1788660wXN;
                    C1788580wXF c1788580wXF2 = this.a;
                    c1788580wXF2.LJI.execute(c1788580wXF2.LJIIJ);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        this.LJIIIZ = r4;
        this.LJIIJ = new Runnable() { // from class: X.0wXI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C1788580wXF c1788580wXF = this.a;
                    InterfaceC1788660wXN interfaceC1788660wXN = c1788580wXF.LJFF;
                    if (interfaceC1788660wXN != null) {
                        c1788580wXF.LIZJ = interfaceC1788660wXN.LJJIJ(c1788580wXF.LJII, c1788580wXF.LIZIZ);
                        C1788580wXF c1788580wXF2 = this.a;
                        c1788580wXF2.LIZLLL.addObserver(c1788580wXF2.LJ);
                    }
                } catch (RemoteException unused) {
                }
            }
        };
        this.LJIIJJI = new Runnable() { // from class: X.0wXM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1788580wXF c1788580wXF = this.a;
                c1788580wXF.LIZLLL.removeObserver(c1788580wXF.LJ);
            }
        };
        Context applicationContext = context.getApplicationContext();
        this.LIZ = applicationContext;
        this.LIZIZ = str;
        this.LIZLLL = invalidationTracker;
        this.LJI = executor;
        final String[] strArr = (String[]) invalidationTracker.mTableIdLookup.keySet().toArray(new String[0]);
        this.LJ = new InvalidationTracker.Observer(strArr) { // from class: X.0wXK
            @Override // androidx.room.InvalidationTracker.Observer
            public final boolean isRemote() {
                return true;
            }

            @Override // androidx.room.InvalidationTracker.Observer
            public final void onInvalidated(Set<String> set) {
                if (this.LIZ.LJIIIIZZ.get()) {
                    return;
                }
                try {
                    C1788580wXF c1788580wXF = this.LIZ;
                    InterfaceC1788660wXN interfaceC1788660wXN = c1788580wXF.LJFF;
                    if (interfaceC1788660wXN != null) {
                        interfaceC1788660wXN.LLI(c1788580wXF.LIZJ, (String[]) set.toArray(new String[0]));
                    }
                } catch (RemoteException unused) {
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(applicationContext, intent, r4, 1);
    }
}
