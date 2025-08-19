package X;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.plugin.Plugin;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Hqy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractBinderC458050Hqy extends Binder implements InterfaceC457890Hqi {
    public static final /* synthetic */ int a = 0;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public AbstractBinderC458050Hqy() {
        attachInterface(this, "com.bytedance.mira.pm.IPluginPackageManager");
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        if (i != 1598968902) {
            Plugin pluginCreateFromParcel = null;
            Intent intent = null;
            Intent intent2 = null;
            Intent intent3 = null;
            Intent intent4 = null;
            ComponentName componentName = null;
            ComponentName componentName2 = null;
            ComponentName componentName3 = null;
            ComponentName componentName4 = null;
            switch (i) {
                case 1:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    List<Plugin> listLJJJJJ = ((BinderC458060Hqz) this).LJJJJJ();
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listLJJJJJ);
                    return true;
                case 2:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    Plugin pluginLLIIL = ((BinderC458060Hqz) this).LLIIL(parcel.readString());
                    parcel2.writeNoException();
                    if (pluginLLIIL != null) {
                        parcel2.writeInt(1);
                        pluginLLIIL.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 3:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    int pluginStatus = ((BinderC458060Hqz) this).getPluginStatus(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(pluginStatus);
                    return true;
                case 4:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    int iLJJLIIIJLLLLLLLZ = ((BinderC458060Hqz) this).LJJLIIIJLLLLLLLZ(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iLJJLIIIJLLLLLLLZ);
                    return true;
                case 5:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    boolean zLJJJLZIJ = ((BinderC458060Hqz) this).LJJJLZIJ(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zLJJJLZIJ ? 1 : 0);
                    return true;
                case 6:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    boolean zLLILLJJLI = ((BinderC458060Hqz) this).LLILLJJLI(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zLLILLJJLI ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    boolean zCheckPluginInstalled = ((BinderC458060Hqz) this).checkPluginInstalled(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zCheckPluginInstalled ? 1 : 0);
                    return true;
                case 8:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    ArrayList arrayList = new ArrayList();
                    Iterator it = ((ArrayList) C458010Hqu.LIZIZ().LJII()).iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Plugin) it.next()).a);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PluginPMBinder getExistedPluginPackageNames, ");
                    sb.append(arrayList);
                    MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
                    parcel2.writeNoException();
                    parcel2.writeStringList(arrayList);
                    return true;
                case 9:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    List<String> installedPackageNames = ((BinderC458060Hqz) this).getInstalledPackageNames();
                    parcel2.writeNoException();
                    parcel2.writeStringList(installedPackageNames);
                    return true;
                case 10:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    String strLJJJJJL = ((BinderC458060Hqz) this).LJJJJJL(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strLJJJJJL);
                    return true;
                case 11:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    String string = parcel.readString();
                    if (parcel.readInt() != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ((BinderC458060Hqz) this).LJLJI(parcel.readInt(), string, z);
                    parcel2.writeNoException();
                    parcel2.writeInt(0);
                    return true;
                case 12:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    String string2 = parcel.readString();
                    parcel.readInt();
                    parcel.readInt();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("PluginPMBinder syncInstallPackage, ");
                    sb2.append(string2);
                    MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb2));
                    C458010Hqu c458010HquLIZIZ = C458010Hqu.LIZIZ();
                    File file = new File(string2);
                    c458010HquLIZIZ.getClass();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("PluginManager syncInstall file=");
                    sb3.append(file);
                    MiraLogger.LIZJ("mira/install", StringBuilderCache.release(sb3));
                    boolean zLIZ = RunnableC458040Hqx.LIZ(file, false);
                    parcel2.writeNoException();
                    parcel2.writeInt(zLIZ ? 1 : 0);
                    return true;
                case 13:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    BinderC458060Hqz binderC458060Hqz = (BinderC458060Hqz) this;
                    binderC458060Hqz.LLILZIL(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(0);
                    return true;
                case 14:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    if (parcel.readInt() != 0) {
                        pluginCreateFromParcel = Plugin.CREATOR.createFromParcel(parcel);
                    }
                    boolean zLLIIJLIL = ((BinderC458060Hqz) this).LLIIJLIL(pluginCreateFromParcel);
                    parcel2.writeNoException();
                    parcel2.writeInt(zLLIIJLIL ? 1 : 0);
                    return true;
                case 15:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    PackageInfo packageInfoLJLLJ = ((BinderC458060Hqz) this).LJLLJ(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    if (packageInfoLJLLJ != null) {
                        parcel2.writeInt(1);
                        packageInfoLJLLJ.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 16:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    ApplicationInfo applicationInfo = ((BinderC458060Hqz) this).getApplicationInfo(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    if (applicationInfo != null) {
                        parcel2.writeInt(1);
                        applicationInfo.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    if (parcel.readInt() != 0) {
                        componentName4 = (ComponentName) ComponentName.CREATOR.createFromParcel(parcel);
                    }
                    ActivityInfo activityInfoLLILIL = ((BinderC458060Hqz) this).LLILIL(componentName4, parcel.readInt());
                    parcel2.writeNoException();
                    if (activityInfoLLILIL != null) {
                        parcel2.writeInt(1);
                        activityInfoLLILIL.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 18:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    if (parcel.readInt() != 0) {
                        componentName3 = (ComponentName) ComponentName.CREATOR.createFromParcel(parcel);
                    }
                    ServiceInfo serviceInfoLJLJL = ((BinderC458060Hqz) this).LJLJL(componentName3, parcel.readInt());
                    parcel2.writeNoException();
                    if (serviceInfoLJLJL != null) {
                        parcel2.writeInt(1);
                        serviceInfoLJLJL.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 19:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    if (parcel.readInt() != 0) {
                        componentName2 = (ComponentName) ComponentName.CREATOR.createFromParcel(parcel);
                    }
                    ActivityInfo activityInfoLJZ = ((BinderC458060Hqz) this).LJZ(componentName2, parcel.readInt());
                    parcel2.writeNoException();
                    if (activityInfoLJZ != null) {
                        parcel2.writeInt(1);
                        activityInfoLJZ.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 20:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    if (parcel.readInt() != 0) {
                        componentName = (ComponentName) ComponentName.CREATOR.createFromParcel(parcel);
                    }
                    ProviderInfo providerInfoLJJLJLI = ((BinderC458060Hqz) this).LJJLJLI(componentName, parcel.readInt());
                    parcel2.writeNoException();
                    if (providerInfoLJJLJLI != null) {
                        parcel2.writeInt(1);
                        providerInfoLJJLJLI.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 21:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    if (parcel.readInt() != 0) {
                        intent4 = (Intent) Intent.CREATOR.createFromParcel(parcel);
                    }
                    BinderC458060Hqz binderC458060Hqz2 = (BinderC458060Hqz) this;
                    ResolveInfo resolveInfoLJJJI = binderC458060Hqz2.LJJJI(parcel.readInt(), parcel.readString(), intent4);
                    parcel2.writeNoException();
                    if (resolveInfoLJJJI != null) {
                        parcel2.writeInt(1);
                        resolveInfoLJJJI.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case MotionEventCompat.AXIS_GAS /* 22 */:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    if (parcel.readInt() != 0) {
                        intent3 = (Intent) Intent.CREATOR.createFromParcel(parcel);
                    }
                    BinderC458060Hqz binderC458060Hqz3 = (BinderC458060Hqz) this;
                    ResolveInfo resolveInfoLJLJLLL = binderC458060Hqz3.LJLJLLL(parcel.readInt(), parcel.readString(), intent3);
                    parcel2.writeNoException();
                    if (resolveInfoLJLJLLL != null) {
                        parcel2.writeInt(1);
                        resolveInfoLJLJLLL.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case MotionEventCompat.AXIS_BRAKE /* 23 */:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    BinderC458060Hqz binderC458060Hqz4 = (BinderC458060Hqz) this;
                    ProviderInfo providerInfoLJZL = binderC458060Hqz4.LJZL(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    if (providerInfoLJZL != null) {
                        parcel2.writeInt(1);
                        providerInfoLJZL.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 24:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    if (parcel.readInt() != 0) {
                        intent2 = (Intent) Intent.CREATOR.createFromParcel(parcel);
                    }
                    BinderC458060Hqz binderC458060Hqz5 = (BinderC458060Hqz) this;
                    List listLJLLILLLL = binderC458060Hqz5.LJLLILLLL(parcel.readInt(), parcel.readString(), intent2);
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listLJLLILLLL);
                    return true;
                case MotionEventCompat.AXIS_TILT /* 25 */:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    if (parcel.readInt() != 0) {
                        intent = (Intent) Intent.CREATOR.createFromParcel(parcel);
                    }
                    BinderC458060Hqz binderC458060Hqz6 = (BinderC458060Hqz) this;
                    List listLJJLIIIIJ = binderC458060Hqz6.LJJLIIIIJ(parcel.readInt(), parcel.readString(), intent);
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listLJJLIIIIJ);
                    return true;
                case 26:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    BinderC458060Hqz binderC458060Hqz7 = (BinderC458060Hqz) this;
                    List listLJJJIL = binderC458060Hqz7.LJJJIL(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listLJJJIL);
                    return true;
                case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                    parcel.enforceInterface("com.bytedance.mira.pm.IPluginPackageManager");
                    BinderC458060Hqz binderC458060Hqz8 = (BinderC458060Hqz) this;
                    List listLJIILLIIL = binderC458060Hqz8.LJIILLIIL(parcel.readInt(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeTypedList(listLJIILLIIL);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
        parcel2.writeString("com.bytedance.mira.pm.IPluginPackageManager");
        return true;
    }
}
