package X;

import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.bytedance.bdp.bdpbase.util.ServiceUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapphost.feedback.FeedbackRecordService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0wgd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1794400wgd {
    public InterfaceC1794380wgb LIZ;
    public InterfaceC1794370wga LIZIZ;
    public final ServiceConnectionC1794410wge LIZJ = new ServiceConnection() { // from class: X.0wge
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            this.a.LIZ = null;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            InterfaceC1794380wgb interfaceC1794380wgb;
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                C1794400wgd c1794400wgd = this.a;
                if (iBinder == null) {
                    interfaceC1794380wgb = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.minigame.merge.miniapphost.feedback.IFeedbackRecordAIDL");
                    if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC1794380wgb)) {
                        interfaceC1794380wgb = (InterfaceC1794380wgb) iInterfaceQueryLocalInterface;
                    } else {
                        interfaceC1794380wgb = new InterfaceC1794380wgb(iBinder) { // from class: X.0wgY
                            public final IBinder a;

                            @Override // android.os.IInterface
                            public final IBinder asBinder() {
                                return this.a;
                            }

                            {
                                this.a = iBinder;
                            }

                            @Override // X.InterfaceC1794380wgb
                            public final void LJJJJI(InterfaceC1794370wga interfaceC1794370wga) {
                                IBinder iBinderAsBinder;
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("com.minigame.merge.miniapphost.feedback.IFeedbackRecordAIDL");
                                    if (interfaceC1794370wga == null) {
                                        iBinderAsBinder = null;
                                    } else {
                                        iBinderAsBinder = interfaceC1794370wga.asBinder();
                                    }
                                    parcelObtain.writeStrongBinder(iBinderAsBinder);
                                    this.a.transact(2, parcelObtain, parcelObtain2, 0);
                                    parcelObtain2.readException();
                                } finally {
                                    parcelObtain2.recycle();
                                    parcelObtain.recycle();
                                }
                            }

                            @Override // X.InterfaceC1794380wgb
                            public final void LJLILLLLZI(InterfaceC1794370wga interfaceC1794370wga) {
                                IBinder iBinderAsBinder;
                                Parcel parcelObtain = Parcel.obtain();
                                Parcel parcelObtain2 = Parcel.obtain();
                                try {
                                    parcelObtain.writeInterfaceToken("com.minigame.merge.miniapphost.feedback.IFeedbackRecordAIDL");
                                    if (interfaceC1794370wga == null) {
                                        iBinderAsBinder = null;
                                    } else {
                                        iBinderAsBinder = interfaceC1794370wga.asBinder();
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
                c1794400wgd.LIZ = interfaceC1794380wgb;
                C1794400wgd c1794400wgd2 = this.a;
                if (c1794400wgd2.LIZIZ != null) {
                    c1794400wgd2.LIZ();
                } else {
                    c1794400wgd2.LIZIZ();
                }
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }
    };

    public final void LIZ() {
        try {
            this.LIZ.LJLILLLLZI(new AbstractBinderC1794340wgX() { // from class: X.0wgc
                @Override // X.InterfaceC1794370wga
                public final void onFail(String str) {
                    InterfaceC1794370wga interfaceC1794370wga = this.a.LIZIZ;
                    if (interfaceC1794370wga != null) {
                        interfaceC1794370wga.onFail(str);
                    }
                }

                @Override // X.InterfaceC1794370wga
                public final void onSuccess(String str) {
                    InterfaceC1794370wga interfaceC1794370wga = this.a.LIZIZ;
                    if (interfaceC1794370wga != null) {
                        interfaceC1794370wga.onSuccess(str);
                    }
                }
            });
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.scr3.scr22", "strec", "android/os/RemoteException", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "ScreenRecordServiceBindManager", e.getStackTrace());
        }
    }

    public final void LIZIZ() {
        try {
            this.LIZ.LJJJJI(new AbstractBinderC1794340wgX() { // from class: X.0wgj
                @Override // X.InterfaceC1794370wga
                public final void onFail(String str) {
                }

                @Override // X.InterfaceC1794370wga
                public final void onSuccess(String str) {
                }
            });
        } catch (RemoteException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.scr3.scr22", "storec", "android/os/RemoteException", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "ScreenRecordServiceBindManager", e.getStackTrace());
        }
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        ServiceUtil.safeStopService(hostApplication, new Intent(hostApplication, (Class<?>) FeedbackRecordService.class), this.LIZJ);
    }
}
