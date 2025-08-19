package X;

import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.bytedance.bdp.app.miniapp.se.feedback.FeedbackRecordService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ServiceUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* renamed from: X.0wgQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1794270wgQ {
    public InterfaceC1794250wgO LIZ;
    public InterfaceC1794240wgN LIZIZ;
    public final ServiceConnectionC1794280wgR LIZJ = new ServiceConnection() { // from class: X.0wgR
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            this.a.LIZ = null;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            InterfaceC1794250wgO interfaceC1794250wgO;
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                C1794270wgQ c1794270wgQ = this.a;
                if (iBinder == null) {
                    interfaceC1794250wgO = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.tt.miniapphost.feedback.IFeedbackRecordAIDL");
                    if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC1794250wgO)) {
                        interfaceC1794250wgO = (InterfaceC1794250wgO) iInterfaceQueryLocalInterface;
                    } else {
                        interfaceC1794250wgO = new InterfaceC1794250wgO(iBinder) { // from class: X.0wgL
                            public final IBinder a;

                            @Override // android.os.IInterface
                            public final IBinder asBinder() {
                                return this.a;
                            }

                            {
                                this.a = iBinder;
                            }

                            @Override // X.InterfaceC1794250wgO
                            public final void LJIJJ(InterfaceC1794240wgN interfaceC1794240wgN) {
                                IBinder iBinderAsBinder;
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("com.tt.miniapphost.feedback.IFeedbackRecordAIDL");
                                    if (interfaceC1794240wgN == null) {
                                        iBinderAsBinder = null;
                                    } else {
                                        iBinderAsBinder = interfaceC1794240wgN.asBinder();
                                    }
                                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                                    this.a.transact(1, parcelObtain, parcelObtain2, 0);
                                    parcelObtain2.readException();
                                } finally {
                                    parcelObtain2.recycle();
                                    parcelObtain.recycle();
                                }
                            }

                            @Override // X.InterfaceC1794250wgO
                            public final void LJLL(InterfaceC1794240wgN interfaceC1794240wgN) {
                                IBinder iBinderAsBinder;
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("com.tt.miniapphost.feedback.IFeedbackRecordAIDL");
                                    if (interfaceC1794240wgN == null) {
                                        iBinderAsBinder = null;
                                    } else {
                                        iBinderAsBinder = interfaceC1794240wgN.asBinder();
                                    }
                                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                                    parcelObtain2.readException();
                                } finally {
                                    parcelObtain2.recycle();
                                    parcelObtain.recycle();
                                }
                            }
                        };
                    }
                }
                c1794270wgQ.LIZ = interfaceC1794250wgO;
                C1794270wgQ c1794270wgQ2 = this.a;
                if (c1794270wgQ2.LIZIZ != null) {
                    try {
                        c1794270wgQ2.LIZ.LJIJJ(new BinderC1794260wgP(c1794270wgQ2));
                    } catch (RemoteException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.scr3.scr22", "strec", "android/os/RemoteException", ProfileManager.VERSION);
                        BdpLogger.printStacktrace(e);
                    }
                } else {
                    c1794270wgQ2.LIZIZ();
                }
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }
    };

    public final void LIZIZ() {
        try {
            this.LIZ.LJLL(new AbstractBinderC1794210wgK() { // from class: X.0wgS
                @Override // X.InterfaceC1794240wgN
                public final void onFail(String str) {
                }

                @Override // X.InterfaceC1794240wgN
                public final void onSuccess(String str) {
                }
            });
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.scr3.scr22", "storec", "android/os/RemoteException", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
        }
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        ServiceUtil.safeStopService(hostApplication, new Intent(hostApplication, (Class<?>) FeedbackRecordService.class), this.LIZJ);
    }

    public final void LIZ(C0JIM c0jim) {
        InterfaceC1794250wgO interfaceC1794250wgO = this.LIZ;
        if (interfaceC1794250wgO == null) {
            Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
            ServiceUtil.safeStartService(hostApplication, new Intent(hostApplication, (Class<?>) FeedbackRecordService.class), this.LIZJ);
            this.LIZIZ = c0jim;
        } else {
            try {
                interfaceC1794250wgO.LJIJJ(new BinderC1794260wgP(this));
            } catch (RemoteException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.scr3.scr22", "strec", "android/os/RemoteException", ProfileManager.VERSION);
                BdpLogger.printStacktrace(e);
            }
        }
    }
}
