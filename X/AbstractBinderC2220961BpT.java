package X;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.IStorageManagerService;
import com.ss.android.ugc.aweme.storage.service.ExtendSystemCleanService;

/* renamed from: X.1BpT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractBinderC2220961BpT extends Binder implements IInterface {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public AbstractBinderC2220961BpT() {
        attachInterface(this, "com.ss.android.ugc.aweme.storage.IDouyinClean");
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        InterfaceC2220981BpV interfaceC2220981BpV;
        String str;
        if (i != 1598968902) {
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.ss.android.ugc.aweme.storage.IDouyinClean");
                    final IBinder strongBinder = parcel.readStrongBinder();
                    if (strongBinder == null) {
                        interfaceC2220981BpV = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.ss.android.ugc.aweme.storage.IDouyinCleanCallback");
                        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC2220981BpV)) {
                            interfaceC2220981BpV = (InterfaceC2220981BpV) iInterfaceQueryLocalInterface;
                        } else {
                            interfaceC2220981BpV = new InterfaceC2220981BpV(strongBinder) { // from class: X.1BpW
                                public final IBinder a;

                                @Override // android.os.IInterface
                                public final IBinder asBinder() {
                                    return this.a;
                                }

                                @Override // X.InterfaceC2220981BpV
                                public final void LIZIZ() {
                                    Parcel parcelObtain = Parcel.obtain();
                                    Parcel parcelObtain2 = Parcel.obtain();
                                    try {
                                        parcelObtain.writeInterfaceToken("com.ss.android.ugc.aweme.storage.IDouyinCleanCallback");
                                        this.a.transact(5, parcelObtain, parcelObtain2, 0);
                                        parcelObtain2.readException();
                                    } finally {
                                        parcelObtain2.recycle();
                                        parcelObtain.recycle();
                                    }
                                }

                                @Override // X.InterfaceC2220981BpV
                                public final void LIZLLL() {
                                    Parcel parcelObtain = Parcel.obtain();
                                    Parcel parcelObtain2 = Parcel.obtain();
                                    try {
                                        parcelObtain.writeInterfaceToken("com.ss.android.ugc.aweme.storage.IDouyinCleanCallback");
                                        parcelObtain.writeInt(1);
                                        this.a.transact(4, parcelObtain, parcelObtain2, 0);
                                        parcelObtain2.readException();
                                    } finally {
                                        parcelObtain2.recycle();
                                        parcelObtain.recycle();
                                    }
                                }

                                @Override // X.InterfaceC2220981BpV
                                public final void LJ() {
                                    Parcel parcelObtain = Parcel.obtain();
                                    Parcel parcelObtain2 = Parcel.obtain();
                                    try {
                                        parcelObtain.writeInterfaceToken("com.ss.android.ugc.aweme.storage.IDouyinCleanCallback");
                                        this.a.transact(1, parcelObtain, parcelObtain2, 0);
                                        parcelObtain2.readException();
                                    } finally {
                                        parcelObtain2.recycle();
                                        parcelObtain.recycle();
                                    }
                                }

                                {
                                    this.a = strongBinder;
                                }

                                @Override // X.InterfaceC2220981BpV
                                public final void LJFF(long j) {
                                    Parcel parcelObtain = Parcel.obtain();
                                    Parcel parcelObtain2 = Parcel.obtain();
                                    try {
                                        parcelObtain.writeInterfaceToken("com.ss.android.ugc.aweme.storage.IDouyinCleanCallback");
                                        parcelObtain.writeLong(j);
                                        this.a.transact(3, parcelObtain, parcelObtain2, 0);
                                        parcelObtain2.readException();
                                    } finally {
                                        parcelObtain2.recycle();
                                        parcelObtain.recycle();
                                    }
                                }

                                @Override // X.InterfaceC2220981BpV
                                public final void LJIIL(long j) {
                                    Parcel parcelObtain = Parcel.obtain();
                                    Parcel parcelObtain2 = Parcel.obtain();
                                    try {
                                        parcelObtain.writeInterfaceToken("com.ss.android.ugc.aweme.storage.IDouyinCleanCallback");
                                        parcelObtain.writeLong(j);
                                        this.a.transact(7, parcelObtain, parcelObtain2, 0);
                                        parcelObtain2.readException();
                                    } finally {
                                        parcelObtain2.recycle();
                                        parcelObtain.recycle();
                                    }
                                }

                                @Override // X.InterfaceC2220981BpV
                                public final void LJIIJJI(int i3, long j) {
                                    Parcel parcelObtain = Parcel.obtain();
                                    Parcel parcelObtain2 = Parcel.obtain();
                                    try {
                                        parcelObtain.writeInterfaceToken("com.ss.android.ugc.aweme.storage.IDouyinCleanCallback");
                                        parcelObtain.writeLong(j);
                                        parcelObtain.writeInt(i3);
                                        this.a.transact(6, parcelObtain, parcelObtain2, 0);
                                        parcelObtain2.readException();
                                    } finally {
                                        parcelObtain2.recycle();
                                        parcelObtain.recycle();
                                    }
                                }

                                @Override // X.InterfaceC2220981BpV
                                public final void LJIJJLI(int i3, long j) {
                                    Parcel parcelObtain = Parcel.obtain();
                                    Parcel parcelObtain2 = Parcel.obtain();
                                    try {
                                        parcelObtain.writeInterfaceToken("com.ss.android.ugc.aweme.storage.IDouyinCleanCallback");
                                        parcelObtain.writeLong(j);
                                        parcelObtain.writeInt(i3);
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
                    BinderC2220931BpQ binderC2220931BpQ = (BinderC2220931BpQ) this;
                    try {
                        if (binderC2220931BpQ.a.LIZ()) {
                            final ExtendSystemCleanService extendSystemCleanService = binderC2220931BpQ.a;
                            extendSystemCleanService.b = interfaceC2220981BpV;
                            C2221021BpZ.LIZJ(1, new InterfaceC2221051Bpc() { // from class: X.1BpX
                                @Override // X.InterfaceC2221051Bpc
                                public final void LIZLLL() {
                                    InterfaceC2220981BpV interfaceC2220981BpV2 = extendSystemCleanService.b;
                                    if (interfaceC2220981BpV2 != null) {
                                        interfaceC2220981BpV2.LIZLLL();
                                    }
                                }

                                @Override // X.InterfaceC2221051Bpc
                                public final void LJ() {
                                    InterfaceC2220981BpV interfaceC2220981BpV2 = extendSystemCleanService.b;
                                    if (interfaceC2220981BpV2 != null) {
                                        interfaceC2220981BpV2.LJ();
                                    }
                                }

                                @Override // X.InterfaceC2221051Bpc
                                public final void LJFF(long j) {
                                    InterfaceC2220981BpV interfaceC2220981BpV2 = extendSystemCleanService.b;
                                    if (interfaceC2220981BpV2 != null) {
                                        interfaceC2220981BpV2.LJFF(j);
                                    }
                                }

                                @Override // X.InterfaceC2221051Bpc
                                public final void LJI(int i3, long j, String str2) {
                                    InterfaceC2220981BpV interfaceC2220981BpV2 = extendSystemCleanService.b;
                                    if (interfaceC2220981BpV2 != null) {
                                        interfaceC2220981BpV2.LJIJJLI(i3, j);
                                    }
                                }
                            });
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto1.se.ExtendSystemCleanService$cleanBinder$1", "startScan", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("com.ss.android.ugc.aweme.storage.IDouyinClean");
                    if (((BinderC2220931BpQ) this).a.LIZ()) {
                        C2221021BpZ.LJIIJ();
                    }
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface("com.ss.android.ugc.aweme.storage.IDouyinClean");
                    BinderC2220931BpQ binderC2220931BpQ2 = (BinderC2220931BpQ) this;
                    try {
                        if (binderC2220931BpQ2.a.LIZ()) {
                            IStorageManagerService iStorageManagerService = C2221021BpZ.LIZ;
                            final ExtendSystemCleanService extendSystemCleanService2 = binderC2220931BpQ2.a;
                            C2221021BpZ.LIZIZ("ExtendSystemCleanService", new InterfaceC2221061Bpd() { // from class: X.1BpU
                                @Override // X.InterfaceC2221061Bpd
                                public final void LIZIZ() {
                                    InterfaceC2220981BpV interfaceC2220981BpV2 = extendSystemCleanService2.b;
                                    if (interfaceC2220981BpV2 != null) {
                                        interfaceC2220981BpV2.LIZIZ();
                                    }
                                }

                                @Override // X.InterfaceC2221061Bpd
                                public final void LJIIL(long j) {
                                    InterfaceC2220981BpV interfaceC2220981BpV2 = extendSystemCleanService2.b;
                                    if (interfaceC2220981BpV2 != null) {
                                        interfaceC2220981BpV2.LJIIL(j);
                                    }
                                }

                                @Override // X.InterfaceC2221061Bpd
                                public final void LJIIJJI(int i3, long j) {
                                    InterfaceC2220981BpV interfaceC2220981BpV2 = extendSystemCleanService2.b;
                                    if (interfaceC2220981BpV2 != null) {
                                        interfaceC2220981BpV2.LJIIJJI(i3, j);
                                    }
                                }
                            });
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sto1.se.ExtendSystemCleanService$cleanBinder$1", "startClean", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("com.ss.android.ugc.aweme.storage.IDouyinClean");
                    if (((BinderC2220931BpQ) this).a.LIZ()) {
                        C2221021BpZ.LJIIIZ();
                    }
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("com.ss.android.ugc.aweme.storage.IDouyinClean");
                    BinderC2220931BpQ binderC2220931BpQ3 = (BinderC2220931BpQ) this;
                    if (!binderC2220931BpQ3.a.LIZ()) {
                        str = "";
                    } else {
                        binderC2220931BpQ3.a.getClass();
                        str = "snssdk1128://setting/diskManager";
                    }
                    parcel2.writeNoException();
                    parcel2.writeString(str);
                    return true;
                case 6:
                    parcel.enforceInterface("com.ss.android.ugc.aweme.storage.IDouyinClean");
                    boolean zLIZ = ((BinderC2220931BpQ) this).a.LIZ();
                    parcel2.writeNoException();
                    parcel2.writeInt(zLIZ ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface("com.ss.android.ugc.aweme.storage.IDouyinClean");
                    if (((BinderC2220931BpQ) this).a.LIZ()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
                    }
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
        parcel2.writeString("com.ss.android.ugc.aweme.storage.IDouyinClean");
        return true;
    }
}
