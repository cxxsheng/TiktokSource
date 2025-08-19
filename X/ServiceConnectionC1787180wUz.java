package X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wUz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class ServiceConnectionC1787180wUz implements ServiceConnection {
    public AsyncContext _async_context;
    public final MutableLiveData<InterfaceC1787170wUy> a;

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.a.setValue(null);
    }

    public ServiceConnectionC1787180wUz(MutableLiveData<InterfaceC1787170wUy> serviceLiveData) {
        Intrinsics.checkNotNullParameter(serviceLiveData, "serviceLiveData");
        this.a = serviceLiveData;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        InterfaceC1787170wUy interfaceC1787170wUy;
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        if (iBinder != null) {
            try {
                MutableLiveData<InterfaceC1787170wUy> mutableLiveData = this.a;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.ss.android.ugc.cut_downloader.IDownloadService");
                if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC1787170wUy)) {
                    interfaceC1787170wUy = (InterfaceC1787170wUy) iInterfaceQueryLocalInterface;
                } else {
                    interfaceC1787170wUy = new InterfaceC1787170wUy(iBinder) { // from class: X.0wV3
                        public final IBinder a;

                        @Override // android.os.IInterface
                        public final IBinder asBinder() {
                            return this.a;
                        }

                        {
                            this.a = iBinder;
                        }

                        @Override // X.InterfaceC1787170wUy
                        public final void LJLJJL(String str) {
                            Parcel parcelObtain = Parcel.obtain();
                            try {
                                parcelObtain.writeInterfaceToken("com.ss.android.ugc.cut_downloader.IDownloadService");
                                parcelObtain.writeString(str);
                                this.a.transact(2, parcelObtain, null, 1);
                            } finally {
                                parcelObtain.recycle();
                            }
                        }

                        @Override // X.InterfaceC1787170wUy
                        public final void LJJIJIL(InterfaceC1787130wUu interfaceC1787130wUu) {
                            IBinder iBinderAsBinder;
                            Parcel parcelObtain = Parcel.obtain();
                            try {
                                parcelObtain.writeInterfaceToken("com.ss.android.ugc.cut_downloader.IDownloadService");
                                if (interfaceC1787130wUu == null) {
                                    iBinderAsBinder = null;
                                } else {
                                    iBinderAsBinder = interfaceC1787130wUu.asBinder();
                                }
                                parcelObtain.writeStrongBinder(iBinderAsBinder);
                                this.a.transact(1, parcelObtain, null, 1);
                            } finally {
                                parcelObtain.recycle();
                            }
                        }
                    };
                }
                mutableLiveData.setValue(interfaceC1787170wUy);
                iBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: X.0wV0
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        ServiceConnectionC1787180wUz this$0 = this.a;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.a.setValue(null);
                    }
                }, 0);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }
    }
}
