package X;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.log.MiraLogger;
import java.util.Iterator;

/* renamed from: X.0Hpx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractBinderC457420Hpx extends Binder implements InterfaceC457520Hq7 {
    public static final /* synthetic */ int a = 0;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public AbstractBinderC457420Hpx() {
        attachInterface(this, "com.bytedance.mira.am.IPluginActivityManager");
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        ApplicationInfo applicationInfo;
        ActivityInfo activityInfo;
        ActivityInfo activityInfo2;
        ActivityInfo activityInfo3;
        ActivityInfo activityInfo4;
        ServiceInfo serviceInfo;
        ServiceInfo serviceInfo2;
        ActivityInfo activityInfo5;
        if (i != 1598968902) {
            int i3 = 0;
            ActivityInfo activityInfo6 = null;
            ServiceInfo serviceInfo3 = null;
            ProviderInfo providerInfo = null;
            ActivityInfo activityInfo7 = null;
            ServiceInfo serviceInfo4 = null;
            ActivityInfo activityInfo8 = null;
            ActivityInfo activityInfo9 = null;
            ServiceInfo serviceInfo5 = null;
            ServiceInfo serviceInfo6 = null;
            ActivityInfo activityInfo10 = null;
            Intent intent = null;
            ActivityInfo activityInfo11 = null;
            InterfaceC457490Hq4 interfaceC457490Hq4 = null;
            ProviderInfo providerInfo2 = null;
            ServiceInfo serviceInfo7 = null;
            ActivityInfo activityInfo12 = null;
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.bytedance.mira.am.IPluginActivityManager");
                    if (parcel.readInt() != 0) {
                        activityInfo6 = (ActivityInfo) ActivityInfo.CREATOR.createFromParcel(parcel);
                    }
                    ActivityInfo activityInfoLJJLIIJ = ((BinderC457410Hpw) this).LJJLIIJ(activityInfo6);
                    parcel2.writeNoException();
                    if (activityInfoLJJLIIJ != null) {
                        parcel2.writeInt(1);
                        activityInfoLJJLIIJ.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 2:
                    parcel.enforceInterface("com.bytedance.mira.am.IPluginActivityManager");
                    if (parcel.readInt() != 0) {
                        activityInfo12 = (ActivityInfo) ActivityInfo.CREATOR.createFromParcel(parcel);
                    }
                    ActivityInfo activityInfoLLJJIJIL = ((BinderC457410Hpw) this).LLJJIJIL(activityInfo12);
                    parcel2.writeNoException();
                    if (activityInfoLLJJIJIL != null) {
                        parcel2.writeInt(1);
                        activityInfoLLJJIJIL.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 3:
                    parcel.enforceInterface("com.bytedance.mira.am.IPluginActivityManager");
                    if (parcel.readInt() != 0) {
                        serviceInfo7 = (ServiceInfo) ServiceInfo.CREATOR.createFromParcel(parcel);
                    }
                    ServiceInfo serviceInfoLJJLIIIJLJLI = ((BinderC457410Hpw) this).LJJLIIIJLJLI(serviceInfo7);
                    parcel2.writeNoException();
                    if (serviceInfoLJJLIIIJLJLI != null) {
                        parcel2.writeInt(1);
                        serviceInfoLJJLIIIJLJLI.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 4:
                    parcel.enforceInterface("com.bytedance.mira.am.IPluginActivityManager");
                    if (parcel.readInt() != 0) {
                        providerInfo2 = (ProviderInfo) ProviderInfo.CREATOR.createFromParcel(parcel);
                    }
                    ProviderInfo providerInfoLLJILJIL = ((BinderC457410Hpw) this).LLJILJIL(providerInfo2);
                    parcel2.writeNoException();
                    if (providerInfoLLJILJIL != null) {
                        parcel2.writeInt(1);
                        providerInfoLLJILJIL.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 5:
                    parcel.enforceInterface("com.bytedance.mira.am.IPluginActivityManager");
                    if (parcel.readInt() != 0) {
                        applicationInfo = (ApplicationInfo) ApplicationInfo.CREATOR.createFromParcel(parcel);
                    } else {
                        applicationInfo = null;
                    }
                    String string = parcel.readString();
                    int i4 = parcel.readInt();
                    final IBinder strongBinder = parcel.readStrongBinder();
                    if (strongBinder != null) {
                        IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.bytedance.mira.am.IApplicationThread");
                        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC457490Hq4)) {
                            interfaceC457490Hq4 = (InterfaceC457490Hq4) iInterfaceQueryLocalInterface;
                        } else {
                            interfaceC457490Hq4 = new InterfaceC457490Hq4(strongBinder) { // from class: X.0Hq3
                                public final IBinder a;

                                @Override // android.os.IInterface
                                public final IBinder asBinder() {
                                    return this.a;
                                }

                                {
                                    this.a = strongBinder;
                                }
                            };
                        }
                    }
                    ((BinderC457410Hpw) this).LJJJLL(applicationInfo, string, i4, interfaceC457490Hq4);
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface("com.bytedance.mira.am.IPluginActivityManager");
                    if (parcel.readInt() != 0) {
                        activityInfo = (ActivityInfo) ActivityInfo.CREATOR.createFromParcel(parcel);
                    } else {
                        activityInfo = null;
                    }
                    if (parcel.readInt() != 0) {
                        activityInfo11 = (ActivityInfo) ActivityInfo.CREATOR.createFromParcel(parcel);
                    }
                    ((BinderC457410Hpw) this).LJJII(activityInfo, activityInfo11);
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface("com.bytedance.mira.am.IPluginActivityManager");
                    if (parcel.readInt() != 0) {
                        activityInfo2 = (ActivityInfo) ActivityInfo.CREATOR.createFromParcel(parcel);
                    } else {
                        activityInfo2 = null;
                    }
                    if (parcel.readInt() != 0) {
                        activityInfo3 = (ActivityInfo) ActivityInfo.CREATOR.createFromParcel(parcel);
                    } else {
                        activityInfo3 = null;
                    }
                    if (parcel.readInt() != 0) {
                        intent = (Intent) Intent.CREATOR.createFromParcel(parcel);
                    }
                    ((BinderC457410Hpw) this).LJLJJI(activityInfo2, activityInfo3, intent);
                    parcel2.writeNoException();
                    return true;
                case 8:
                    parcel.enforceInterface("com.bytedance.mira.am.IPluginActivityManager");
                    if (parcel.readInt() != 0) {
                        activityInfo4 = (ActivityInfo) ActivityInfo.CREATOR.createFromParcel(parcel);
                    } else {
                        activityInfo4 = null;
                    }
                    if (parcel.readInt() != 0) {
                        activityInfo10 = (ActivityInfo) ActivityInfo.CREATOR.createFromParcel(parcel);
                    }
                    ((BinderC457410Hpw) this).LJJL(activityInfo4, activityInfo10);
                    parcel2.writeNoException();
                    return true;
                case 9:
                    parcel.enforceInterface("com.bytedance.mira.am.IPluginActivityManager");
                    if (parcel.readInt() != 0) {
                        serviceInfo = (ServiceInfo) ServiceInfo.CREATOR.createFromParcel(parcel);
                    } else {
                        serviceInfo = null;
                    }
                    if (parcel.readInt() != 0) {
                        serviceInfo6 = (ServiceInfo) ServiceInfo.CREATOR.createFromParcel(parcel);
                    }
                    ((BinderC457410Hpw) this).LJIJ(serviceInfo, serviceInfo6);
                    parcel2.writeNoException();
                    return true;
                case 10:
                    parcel.enforceInterface("com.bytedance.mira.am.IPluginActivityManager");
                    if (parcel.readInt() != 0) {
                        serviceInfo2 = (ServiceInfo) ServiceInfo.CREATOR.createFromParcel(parcel);
                    } else {
                        serviceInfo2 = null;
                    }
                    if (parcel.readInt() != 0) {
                        serviceInfo5 = (ServiceInfo) ServiceInfo.CREATOR.createFromParcel(parcel);
                    }
                    ((BinderC457410Hpw) this).LJJJJZ(serviceInfo2, serviceInfo5);
                    parcel2.writeNoException();
                    return true;
                case 11:
                    parcel.enforceInterface("com.bytedance.mira.am.IPluginActivityManager");
                    if (parcel.readInt() != 0) {
                        activityInfo5 = (ActivityInfo) ActivityInfo.CREATOR.createFromParcel(parcel);
                    } else {
                        activityInfo5 = null;
                    }
                    if (parcel.readInt() != 0) {
                        activityInfo9 = (ActivityInfo) ActivityInfo.CREATOR.createFromParcel(parcel);
                    }
                    ((BinderC457410Hpw) this).LLJJIJI(activityInfo5, activityInfo9);
                    parcel2.writeNoException();
                    return true;
                case 12:
                    parcel.enforceInterface("com.bytedance.mira.am.IPluginActivityManager");
                    if (parcel.readInt() != 0) {
                        activityInfo8 = (ActivityInfo) ActivityInfo.CREATOR.createFromParcel(parcel);
                    }
                    boolean zLLJJIII = ((BinderC457410Hpw) this).LLJJIII(activityInfo8);
                    parcel2.writeNoException();
                    parcel2.writeInt(zLLJJIII ? 1 : 0);
                    return true;
                case 13:
                    parcel.enforceInterface("com.bytedance.mira.am.IPluginActivityManager");
                    if (parcel.readInt() != 0) {
                        serviceInfo4 = (ServiceInfo) ServiceInfo.CREATOR.createFromParcel(parcel);
                    }
                    boolean zLJJJLIIL = ((BinderC457410Hpw) this).LJJJLIIL(serviceInfo4);
                    parcel2.writeNoException();
                    parcel2.writeInt(zLJJJLIIL ? 1 : 0);
                    return true;
                case 14:
                    parcel.enforceInterface("com.bytedance.mira.am.IPluginActivityManager");
                    if (parcel.readInt() != 0) {
                        activityInfo7 = (ActivityInfo) ActivityInfo.CREATOR.createFromParcel(parcel);
                    }
                    BinderC457410Hpw binderC457410Hpw = (BinderC457410Hpw) this;
                    Iterator<C457400Hpv> it = binderC457410Hpw.b.mBusyProcesses.values().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (it.next().LJIIIZ.get(activityInfo7.name) != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("PluginAMBinder isStubReceiver, ");
                                sb.append(activityInfo7.name);
                                sb.append("=true");
                                MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb));
                            }
                        } else {
                            Iterator<C457400Hpv> it2 = binderC457410Hpw.b.mSpareProcesses.values().iterator();
                            while (it2.hasNext()) {
                                if (it2.next().LJIIIZ.get(activityInfo7.name) != null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("PluginAMBinder isStubReceiver, ");
                                    sb2.append(activityInfo7.name);
                                    sb2.append("=true");
                                    MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb2));
                                }
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("PluginAMBinder isStubReceiver, ");
                            sb3.append(activityInfo7.name);
                            sb3.append("=false");
                            MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb3));
                        }
                    }
                    i3 = 1;
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                case 15:
                    parcel.enforceInterface("com.bytedance.mira.am.IPluginActivityManager");
                    if (parcel.readInt() != 0) {
                        providerInfo = (ProviderInfo) ProviderInfo.CREATOR.createFromParcel(parcel);
                    }
                    BinderC457410Hpw binderC457410Hpw2 = (BinderC457410Hpw) this;
                    Iterator<C457400Hpv> it3 = binderC457410Hpw2.b.mBusyProcesses.values().iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (it3.next().LJIIJ.get(providerInfo.name) != null) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("PluginAMBinder isStubProvider, ");
                                sb4.append(providerInfo.name);
                                sb4.append("=true");
                                MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb4));
                            }
                        } else {
                            Iterator<C457400Hpv> it4 = binderC457410Hpw2.b.mSpareProcesses.values().iterator();
                            while (it4.hasNext()) {
                                if (it4.next().LJIIJ.get(providerInfo.name) != null) {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("PluginAMBinder isStubProvider, ");
                                    sb5.append(providerInfo.name);
                                    sb5.append("=true");
                                    MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb5));
                                }
                            }
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("PluginAMBinder isStubProvider, ");
                            sb6.append(providerInfo.name);
                            sb6.append("=false");
                            MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb6));
                        }
                    }
                    i3 = 1;
                    parcel2.writeNoException();
                    parcel2.writeInt(i3);
                    return true;
                case 16:
                    parcel.enforceInterface("com.bytedance.mira.am.IPluginActivityManager");
                    String string2 = parcel.readString();
                    String string3 = parcel.readString();
                    C457390Hpu c457390Hpu = ((BinderC457410Hpw) this).b.mProcessMap;
                    synchronized (c457390Hpu) {
                        if (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3)) {
                            c457390Hpu.LIZ.put(string2, string3);
                        }
                    }
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("PluginAMBinder runInStubProcess, targetProcess = ");
                    sb7.append(string2);
                    sb7.append(", stubProcess = ");
                    sb7.append(string3);
                    MiraLogger.LIZ("mira/pam", StringBuilderCache.release(sb7));
                    parcel2.writeNoException();
                    return true;
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    parcel.enforceInterface("com.bytedance.mira.am.IPluginActivityManager");
                    ((BinderC457410Hpw) this).LLJJJ(parcel.createStringArrayList());
                    parcel2.writeNoException();
                    return true;
                case 18:
                    parcel.enforceInterface("com.bytedance.mira.am.IPluginActivityManager");
                    if (parcel.readInt() != 0) {
                        serviceInfo3 = (ServiceInfo) ServiceInfo.CREATOR.createFromParcel(parcel);
                    }
                    ServiceInfo serviceInfoLJJIIJZLJL = ((BinderC457410Hpw) this).LJJIIJZLJL(serviceInfo3);
                    parcel2.writeNoException();
                    if (serviceInfoLJJIIJZLJL != null) {
                        parcel2.writeInt(1);
                        serviceInfoLJJIIJZLJL.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
        parcel2.writeString("com.bytedance.mira.am.IPluginActivityManager");
        return true;
    }
}
