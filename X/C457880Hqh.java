package X;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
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
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.mira.pm.ReceiverInfo;
import java.util.List;

/* renamed from: X.0Hqh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457880Hqh {
    public static volatile boolean LIZ;
    public static InterfaceC457890Hqi LIZIZ;
    public static String LIZJ;

    public static InterfaceC457890Hqi LIZJ() throws RemoteException {
        if (TextUtils.isEmpty(LIZJ)) {
            LIZJ = String.format("content://%s.pm.PPMP/call", Mira.LIZ.getPackageName());
        }
        final IBinder iBinderQueryBinder = BinderProvider.queryBinder(Mira.LIZ, Uri.parse(LIZJ));
        if (iBinderQueryBinder != null && iBinderQueryBinder.isBinderAlive()) {
            try {
                iBinderQueryBinder.linkToDeath(new IBinder.DeathRecipient() { // from class: X.0Hqj
                    @Override // android.os.IBinder.DeathRecipient
                    public final void binderDied() {
                        C457880Hqh.LIZ = false;
                        MiraLogger.LJ("mira/ppm", "PluginPackageManager generatePluginPackageManager binderDied.");
                    }
                }, 0);
                LIZ = true;
                MiraLogger.LIZJ("mira/ppm", "PluginPackageManager generatePluginPackageManager success.");
                IInterface iInterfaceQueryLocalInterface = iBinderQueryBinder.queryLocalInterface("com.bytedance.mira.pm.IPluginPackageManager");
                if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC457890Hqi)) {
                    return (InterfaceC457890Hqi) iInterfaceQueryLocalInterface;
                }
                return new InterfaceC457890Hqi(iBinderQueryBinder) { // from class: X.0HqS
                    public final IBinder a;

                    @Override // android.os.IInterface
                    public final IBinder asBinder() {
                        return this.a;
                    }

                    @Override // X.InterfaceC457890Hqi
                    public final List<Plugin> LJJJJJ() {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            this.a.transact(1, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            return parcelObtain2.createTypedArrayList(Plugin.CREATOR);
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457890Hqi
                    public final List<String> getInstalledPackageNames() {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            this.a.transact(9, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            return parcelObtain2.createStringArrayList();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    {
                        this.a = iBinderQueryBinder;
                    }

                    @Override // X.InterfaceC457890Hqi
                    public final String LJJJJJL(String str) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            parcelObtain.writeString(str);
                            this.a.transact(10, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            return parcelObtain2.readString();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457890Hqi
                    public final boolean LJJJLZIJ(String str) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            parcelObtain.writeString(str);
                            boolean z = false;
                            this.a.transact(5, parcelObtain, parcelObtain2, 0);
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

                    @Override // X.InterfaceC457890Hqi
                    public final int LJJLIIIJLLLLLLLZ(String str) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            parcelObtain.writeString(str);
                            this.a.transact(4, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            return parcelObtain2.readInt();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457890Hqi
                    public final boolean LLIIJLIL(Plugin plugin) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            boolean z = true;
                            if (plugin != null) {
                                parcelObtain.writeInt(1);
                                plugin.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                            this.a.transact(14, parcelObtain, parcelObtain2, 0);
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

                    @Override // X.InterfaceC457890Hqi
                    public final Plugin LLIIL(String str) {
                        Plugin pluginCreateFromParcel;
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            parcelObtain.writeString(str);
                            this.a.transact(2, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            if (parcelObtain2.readInt() != 0) {
                                pluginCreateFromParcel = Plugin.CREATOR.createFromParcel(parcelObtain2);
                            } else {
                                pluginCreateFromParcel = null;
                            }
                            return pluginCreateFromParcel;
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457890Hqi
                    public final boolean LLILLJJLI(String str) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            parcelObtain.writeString(str);
                            boolean z = false;
                            this.a.transact(6, parcelObtain, parcelObtain2, 0);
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

                    @Override // X.InterfaceC457890Hqi
                    public final boolean checkPluginInstalled(String str) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            parcelObtain.writeString(str);
                            boolean z = false;
                            this.a.transact(7, parcelObtain, parcelObtain2, 0);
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

                    @Override // X.InterfaceC457890Hqi
                    public final int getPluginStatus(String str) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            parcelObtain.writeString(str);
                            this.a.transact(3, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            return parcelObtain2.readInt();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457890Hqi
                    public final List LJJJIL(int i, String str) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            parcelObtain.writeString(str);
                            parcelObtain.writeInt(i);
                            this.a.transact(26, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            return parcelObtain2.createTypedArrayList(ReceiverInfo.CREATOR);
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457890Hqi
                    public final PackageInfo LJLLJ(String str, int i) {
                        PackageInfo packageInfo;
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            parcelObtain.writeString(str);
                            parcelObtain.writeInt(i);
                            this.a.transact(15, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            if (parcelObtain2.readInt() != 0) {
                                packageInfo = (PackageInfo) PackageInfo.CREATOR.createFromParcel(parcelObtain2);
                            } else {
                                packageInfo = null;
                            }
                            return packageInfo;
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457890Hqi
                    public final ProviderInfo LJZL(int i, String str) {
                        ProviderInfo providerInfo;
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            parcelObtain.writeString(str);
                            parcelObtain.writeInt(i);
                            this.a.transact(23, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            if (parcelObtain2.readInt() != 0) {
                                providerInfo = (ProviderInfo) ProviderInfo.CREATOR.createFromParcel(parcelObtain2);
                            } else {
                                providerInfo = null;
                            }
                            return providerInfo;
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457890Hqi
                    public final int LLILZIL(int i, String str) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            parcelObtain.writeString(str);
                            parcelObtain.writeInt(i);
                            this.a.transact(13, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            return parcelObtain2.readInt();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457890Hqi
                    public final ApplicationInfo getApplicationInfo(String str, int i) {
                        ApplicationInfo applicationInfo;
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            parcelObtain.writeString(str);
                            parcelObtain.writeInt(i);
                            this.a.transact(16, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            if (parcelObtain2.readInt() != 0) {
                                applicationInfo = (ApplicationInfo) ApplicationInfo.CREATOR.createFromParcel(parcelObtain2);
                            } else {
                                applicationInfo = null;
                            }
                            return applicationInfo;
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457890Hqi
                    public final ProviderInfo LJJLJLI(ComponentName componentName, int i) {
                        ProviderInfo providerInfo;
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            if (componentName != null) {
                                parcelObtain.writeInt(1);
                                componentName.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                            parcelObtain.writeInt(i);
                            this.a.transact(20, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            if (parcelObtain2.readInt() != 0) {
                                providerInfo = (ProviderInfo) ProviderInfo.CREATOR.createFromParcel(parcelObtain2);
                            } else {
                                providerInfo = null;
                            }
                            return providerInfo;
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457890Hqi
                    public final ServiceInfo LJLJL(ComponentName componentName, int i) {
                        ServiceInfo serviceInfo;
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            if (componentName != null) {
                                parcelObtain.writeInt(1);
                                componentName.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                            parcelObtain.writeInt(i);
                            this.a.transact(18, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            if (parcelObtain2.readInt() != 0) {
                                serviceInfo = (ServiceInfo) ServiceInfo.CREATOR.createFromParcel(parcelObtain2);
                            } else {
                                serviceInfo = null;
                            }
                            return serviceInfo;
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457890Hqi
                    public final ActivityInfo LJZ(ComponentName componentName, int i) {
                        ActivityInfo activityInfo;
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            if (componentName != null) {
                                parcelObtain.writeInt(1);
                                componentName.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                            parcelObtain.writeInt(i);
                            this.a.transact(19, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            if (parcelObtain2.readInt() != 0) {
                                activityInfo = (ActivityInfo) ActivityInfo.CREATOR.createFromParcel(parcelObtain2);
                            } else {
                                activityInfo = null;
                            }
                            return activityInfo;
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457890Hqi
                    public final ActivityInfo LLILIL(ComponentName componentName, int i) {
                        ActivityInfo activityInfo;
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            if (componentName != null) {
                                parcelObtain.writeInt(1);
                                componentName.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                            parcelObtain.writeInt(i);
                            this.a.transact(17, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            if (parcelObtain2.readInt() != 0) {
                                activityInfo = (ActivityInfo) ActivityInfo.CREATOR.createFromParcel(parcelObtain2);
                            } else {
                                activityInfo = null;
                            }
                            return activityInfo;
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457890Hqi
                    public final List LJIILLIIL(int i, String str, String str2) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            parcelObtain.writeString(str);
                            parcelObtain.writeString(str2);
                            parcelObtain.writeInt(i);
                            this.a.transact(27, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            return parcelObtain2.createTypedArrayList(ProviderInfo.CREATOR);
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457890Hqi
                    public final int LJLJI(int i, String str, boolean z) {
                        int i2;
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            parcelObtain.writeString(str);
                            if (z) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            parcelObtain.writeInt(i2);
                            parcelObtain.writeInt(i);
                            this.a.transact(11, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            return parcelObtain2.readInt();
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457890Hqi
                    public final ResolveInfo LJJJI(int i, String str, Intent intent) {
                        ResolveInfo resolveInfo;
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            if (intent != null) {
                                parcelObtain.writeInt(1);
                                intent.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                            parcelObtain.writeString(str);
                            parcelObtain.writeInt(i);
                            this.a.transact(21, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            if (parcelObtain2.readInt() != 0) {
                                resolveInfo = (ResolveInfo) ResolveInfo.CREATOR.createFromParcel(parcelObtain2);
                            } else {
                                resolveInfo = null;
                            }
                            return resolveInfo;
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457890Hqi
                    public final List LJJLIIIIJ(int i, String str, Intent intent) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            if (intent != null) {
                                parcelObtain.writeInt(1);
                                intent.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                            parcelObtain.writeString(str);
                            parcelObtain.writeInt(i);
                            this.a.transact(25, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            return parcelObtain2.createTypedArrayList(ResolveInfo.CREATOR);
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457890Hqi
                    public final ResolveInfo LJLJLLL(int i, String str, Intent intent) {
                        ResolveInfo resolveInfo;
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            if (intent != null) {
                                parcelObtain.writeInt(1);
                                intent.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                            parcelObtain.writeString(str);
                            parcelObtain.writeInt(i);
                            this.a.transact(22, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            if (parcelObtain2.readInt() != 0) {
                                resolveInfo = (ResolveInfo) ResolveInfo.CREATOR.createFromParcel(parcelObtain2);
                            } else {
                                resolveInfo = null;
                            }
                            return resolveInfo;
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }

                    @Override // X.InterfaceC457890Hqi
                    public final List LJLLILLLL(int i, String str, Intent intent) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        try {
                            parcelObtain.writeInterfaceToken("com.bytedance.mira.pm.IPluginPackageManager");
                            if (intent != null) {
                                parcelObtain.writeInt(1);
                                intent.writeToParcel(parcelObtain, 0);
                            } else {
                                parcelObtain.writeInt(0);
                            }
                            parcelObtain.writeString(str);
                            parcelObtain.writeInt(i);
                            this.a.transact(24, parcelObtain, parcelObtain2, 0);
                            parcelObtain2.readException();
                            return parcelObtain2.createTypedArrayList(ResolveInfo.CREATOR);
                        } finally {
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        }
                    }
                };
            } catch (RemoteException e) {
                MiraLogger.LIZIZ("mira/ppm", "PluginPackageManager generatePluginPackageManager failed.", e);
                return null;
            }
        }
        return null;
    }

    public static InterfaceC457890Hqi LJI() {
        if (!LIZ) {
            LIZIZ = null;
        }
        if (LIZIZ == null) {
            synchronized (C457880Hqh.class) {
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
                                MiraLogger.LIZIZ("mira/ppm", "PluginPackageManager connect host InterruptedException.", e);
                            }
                            MiraLogger.LIZJ("mira/ppm", "PluginPackageManager retry connect host process: " + i);
                        } else {
                            MiraLogger.LJ("mira/ppm", "PluginPackageManager connect host process failed.");
                            break;
                        }
                    }
                    LIZIZ = LIZJ();
                    i++;
                }
            }
        }
        return LIZIZ;
    }

    public static boolean LIZ(String str) {
        try {
            return LJI().checkPluginInstalled(str);
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/ppm", "PluginPackageManager checkPluginInstalled failed.", e);
            return false;
        }
    }

    public static String LIZIZ(String str) {
        try {
            return LJI().LJJJJJL(str);
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/ppm", "PluginPackageManager generateContextPackageName failed.", e);
            return str;
        }
    }

    public static int LJFF(String str) {
        try {
            return LJI().LJJLIIIJLLLLLLLZ(str);
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/ppm", "PluginPackageManager getInstalledPluginVersion failed.", e);
            return -1;
        }
    }

    public static Plugin LJII(String str) {
        try {
            return LJI().LLIIL(str);
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/ppm", "PluginPackageManager getPlugin failed.", e);
            return null;
        }
    }

    public static boolean LJIIIIZZ(String str) {
        try {
            return LJI().LJJJLZIJ(str);
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/ppm", "PluginPackageManager isPluginPackage failed.", e);
            return false;
        }
    }

    public static boolean LJIIJJI(Plugin plugin) {
        try {
            return LJI().LLIIJLIL(plugin);
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/ppm", "PluginPackageManager resolve failed.", e);
            return false;
        }
    }

    public static boolean LJIILIIL(String str) {
        try {
            return LJI().LLILLJJLI(str);
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/ppm", "PluginPackageManager shareResources failed.", e);
            return false;
        }
    }

    public static List<ResolveInfo> LJIIIZ(Intent intent, int i) {
        try {
            return LJI().LJLLILLLL(i, intent.resolveTypeIfNeeded(Mira.LIZ.getContentResolver()), intent);
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/ppm", "PluginPackageManager queryIntentActivities failed.", e);
            return null;
        }
    }

    public static List LJIIJ(int i, Intent intent) {
        try {
            return LJI().LJJLIIIIJ(i, intent.resolveTypeIfNeeded(Mira.LIZ.getContentResolver()), intent);
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/ppm", "PluginPackageManager queryIntentServices failed.", e);
            return null;
        }
    }

    public static ProviderInfo LJIIL(int i, String str) {
        try {
            return LJI().LJZL(i, str);
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/ppm", "PluginPackageManager resolveContentProvider failed.", e);
            return null;
        }
    }

    public static ActivityInfo LIZLLL(ComponentName componentName, int i) {
        ActivityInfo activityInfoLLILIL;
        try {
            activityInfoLLILIL = LJI().LLILIL(componentName, i);
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/ppm", "PluginPackageManager getActivityInfo failed.", e);
            activityInfoLLILIL = null;
        }
        if (activityInfoLLILIL == null && LJIIIIZZ(componentName.getPackageName())) {
            ActivityInfo activityInfo = new ActivityInfo();
            activityInfo.packageName = componentName.getPackageName();
            return activityInfo;
        }
        return activityInfoLLILIL;
    }

    public static ApplicationInfo LJ(String str, int i) {
        ApplicationInfo applicationInfo;
        try {
            applicationInfo = LJI().getApplicationInfo(str, i);
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/ppm", "PluginPackageManager getApplicationInfo failed.", e);
            applicationInfo = null;
        }
        if (applicationInfo == null && LJIIIIZZ(str)) {
            applicationInfo = new ApplicationInfo();
            applicationInfo.packageName = str;
        }
        C457910Hqk.LIZ(applicationInfo);
        return applicationInfo;
    }
}
