package X;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.bytedance.mira.Mira;
import com.bytedance.mira.core.BinderProvider;
import com.bytedance.mira.log.MiraLogger;

/* renamed from: X.0Hq0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457450Hq0 {
    public static volatile boolean LIZ;
    public static InterfaceC457520Hq7 LIZIZ;
    public static String LIZJ;
    public static final Object LIZLLL = new Object();

    public static InterfaceC457520Hq7 LIZ() throws RemoteException {
        if (TextUtils.isEmpty(LIZJ)) {
            LIZJ = String.format("content://%s.am.PAMP/call", Mira.LIZ.getPackageName());
        }
        final IBinder iBinderQueryBinder = BinderProvider.queryBinder(Mira.LIZ, Uri.parse(LIZJ));
        if (iBinderQueryBinder != null && iBinderQueryBinder.isBinderAlive()) {
            try {
                iBinderQueryBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: X.0Hq2
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        C457450Hq0.LIZ = false;
                        MiraLogger.LJ("mira/pam", "PluginActivityManager generatePluginActivityManager binderDied.");
                    }
                }, 0);
                LIZ = true;
                MiraLogger.LIZJ("mira/pam", "PluginActivityManager generatePluginActivityManager success.");
                IInterface iInterfaceQueryLocalInterface = iBinderQueryBinder.queryLocalInterface("com.bytedance.mira.am.IPluginActivityManager");
                if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC457520Hq7)) {
                    return (InterfaceC457520Hq7) iInterfaceQueryLocalInterface;
                }
                return new InterfaceC457520Hq7(iBinderQueryBinder) { // from class: X.0Hpz
                    public final IBinder a;

                    @Override // android.os.IInterface
                    public final IBinder asBinder() {
                        return this.a;
                    }

                    {
                        this.a = iBinderQueryBinder;
                    }

                    @Override // X.InterfaceC457520Hq7
                    public final boolean LJJJLIIL(ServiceInfo serviceInfo) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.am.IPluginActivityManager");
                            boolean z = true;
                            if (serviceInfo != null) {
                                parcelObtain.writeInt(1);
                                serviceInfo.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                            this.a.transact(13, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            if (parcelObtain2.readInt() == 0) {
                                z = false;
                            }
                            return z;
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457520Hq7
                    public final ServiceInfo LJJIIJZLJL(ServiceInfo serviceInfo) {
                        ServiceInfo serviceInfo2;
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.am.IPluginActivityManager");
                            if (serviceInfo != null) {
                                parcelObtain.writeInt(1);
                                serviceInfo.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                            this.a.transact(18, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            if (parcelObtain2.readInt() != 0) {
                                serviceInfo2 = (ServiceInfo) ServiceInfo.CREATOR.createFromParcel(parcelObtain2);
                            } else {
                                serviceInfo2 = null;
                            }
                            return serviceInfo2;
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457520Hq7
                    public final ServiceInfo LJJLIIIJLJLI(ServiceInfo serviceInfo) {
                        ServiceInfo serviceInfo2;
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.am.IPluginActivityManager");
                            if (serviceInfo != null) {
                                parcelObtain.writeInt(1);
                                serviceInfo.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                            this.a.transact(3, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            if (parcelObtain2.readInt() != 0) {
                                serviceInfo2 = (ServiceInfo) ServiceInfo.CREATOR.createFromParcel(parcelObtain2);
                            } else {
                                serviceInfo2 = null;
                            }
                            return serviceInfo2;
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457520Hq7
                    public final ActivityInfo LJJLIIJ(ActivityInfo activityInfo) {
                        ActivityInfo activityInfo2;
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.am.IPluginActivityManager");
                            if (activityInfo != null) {
                                parcelObtain.writeInt(1);
                                activityInfo.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                            this.a.transact(1, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            if (parcelObtain2.readInt() != 0) {
                                activityInfo2 = (ActivityInfo) ActivityInfo.CREATOR.createFromParcel(parcelObtain2);
                            } else {
                                activityInfo2 = null;
                            }
                            return activityInfo2;
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457520Hq7
                    public final ProviderInfo LLJILJIL(ProviderInfo providerInfo) {
                        ProviderInfo providerInfo2;
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.am.IPluginActivityManager");
                            if (providerInfo != null) {
                                parcelObtain.writeInt(1);
                                providerInfo.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                            this.a.transact(4, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            if (parcelObtain2.readInt() != 0) {
                                providerInfo2 = (ProviderInfo) ProviderInfo.CREATOR.createFromParcel(parcelObtain2);
                            } else {
                                providerInfo2 = null;
                            }
                            return providerInfo2;
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457520Hq7
                    public final void LJIJ(ServiceInfo serviceInfo, ServiceInfo serviceInfo2) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.am.IPluginActivityManager");
                            if (serviceInfo != null) {
                                parcelObtain.writeInt(1);
                                serviceInfo.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                            if (serviceInfo2 == null) {
                                parcelObtain.writeInt(0);
                            } else {
                                parcelObtain.writeInt(1);
                                serviceInfo2.writeToParcel(parcelObtain, 0);
                            }
                            this.a.transact(9, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457520Hq7
                    public final void LJJII(ActivityInfo activityInfo, ActivityInfo activityInfo2) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.am.IPluginActivityManager");
                            if (activityInfo != null) {
                                parcelObtain.writeInt(1);
                                activityInfo.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                            if (activityInfo2 == null) {
                                parcelObtain.writeInt(0);
                            } else {
                                parcelObtain.writeInt(1);
                                activityInfo2.writeToParcel(parcelObtain, 0);
                            }
                            this.a.transact(6, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457520Hq7
                    public final void LJJJJZ(ServiceInfo serviceInfo, ServiceInfo serviceInfo2) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.am.IPluginActivityManager");
                            if (serviceInfo != null) {
                                parcelObtain.writeInt(1);
                                serviceInfo.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                            if (serviceInfo2 == null) {
                                parcelObtain.writeInt(0);
                            } else {
                                parcelObtain.writeInt(1);
                                serviceInfo2.writeToParcel(parcelObtain, 0);
                            }
                            this.a.transact(10, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457520Hq7
                    public final void LJJL(ActivityInfo activityInfo, ActivityInfo activityInfo2) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.am.IPluginActivityManager");
                            if (activityInfo != null) {
                                parcelObtain.writeInt(1);
                                activityInfo.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                            if (activityInfo2 == null) {
                                parcelObtain.writeInt(0);
                            } else {
                                parcelObtain.writeInt(1);
                                activityInfo2.writeToParcel(parcelObtain, 0);
                            }
                            this.a.transact(8, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457520Hq7
                    public final void LJLJJI(ActivityInfo activityInfo, ActivityInfo activityInfo2, Intent intent) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.am.IPluginActivityManager");
                            if (activityInfo != null) {
                                parcelObtain.writeInt(1);
                                activityInfo.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                            if (activityInfo2 != null) {
                                parcelObtain.writeInt(1);
                                activityInfo2.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                            if (intent == null) {
                                parcelObtain.writeInt(0);
                            } else {
                                parcelObtain.writeInt(1);
                                intent.writeToParcel(parcelObtain, 0);
                            }
                            this.a.transact(7, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457520Hq7
                    public final void LJJJLL(ApplicationInfo applicationInfo, String str, int i, InterfaceC457490Hq4 interfaceC457490Hq4) {
                        IBinder iBinderAsBinder;
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.am.IPluginActivityManager");
                            if (applicationInfo == null) {
                                parcelObtain.writeInt(0);
                            } else {
                                parcelObtain.writeInt(1);
                                applicationInfo.writeToParcel(parcelObtain, 0);
                            }
                            parcelObtain.writeString(str);
                            parcelObtain.writeInt(i);
                            if (interfaceC457490Hq4 == null) {
                                iBinderAsBinder = null;
                            } else {
                                iBinderAsBinder = interfaceC457490Hq4.asBinder();
                            }
                            parcelObtain.writeStrongBinder(iBinderAsBinder);
                            this.a.transact(5, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }
                };
            } catch (RemoteException e) {
                MiraLogger.LIZIZ("mira/pam", "PluginActivityManager generatePluginPackageManager failed.", e);
                return null;
            }
        }
        return null;
    }

    public static InterfaceC457520Hq7 LIZIZ() {
        if (!LIZ) {
            LIZIZ = null;
        }
        if (LIZIZ == null) {
            synchronized (LIZLLL) {
                int i = 0;
                while (true) {
                    if (LIZIZ != null) {
                        break;
                    }
                    if (i > 0) {
                        if (i <= 3) {
                            try {
                                Thread.sleep(200L);
                            } catch (InterruptedException e) {
                                MiraLogger.LIZIZ("mira/pam", "PluginActivityManager connect host InterruptedException.", e);
                            }
                            MiraLogger.LIZJ("mira/pam", "PluginActivityManager retry connect host process: " + i);
                        } else {
                            MiraLogger.LJ("mira/pam", "PluginActivityManager connect host process failed.");
                            break;
                        }
                    }
                    LIZIZ = LIZ();
                    i++;
                }
            }
        }
        return LIZIZ;
    }
}
