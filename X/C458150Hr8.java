package X;

import android.content.pm.ActivityInfo;
import android.content.pm.PackageParser;
import android.content.pm.PermissionInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Hr8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458150Hr8 {
    public static final boolean LIZ = C458170HrA.LIZ();

    public static PackageParser.IntentInfo LIZIZ(String str) {
        if (str.equals(PackageParser.ActivityIntentInfo.class.getName())) {
            return new PackageParser.ActivityIntentInfo((PackageParser.Activity) null);
        }
        if (str.equals(PackageParser.ServiceIntentInfo.class.getName())) {
            return new PackageParser.ServiceIntentInfo((PackageParser.Service) null);
        }
        if (str.equals(PackageParser.ProviderIntentInfo.class.getName())) {
            return new PackageParser.ProviderIntentInfo((PackageParser.Provider) null);
        }
        return new PackageParser.IntentInfo();
    }

    public static Parcelable LIZLLL(PackageParser.Component component) {
        if (component instanceof PackageParser.Activity) {
            return ((PackageParser.Activity) component).info;
        }
        if (component instanceof PackageParser.Service) {
            return ((PackageParser.Service) component).info;
        }
        if (component instanceof PackageParser.Provider) {
            return ((PackageParser.Provider) component).info;
        }
        if (component instanceof PackageParser.Permission) {
            return ((PackageParser.Permission) component).info;
        }
        return null;
    }

    public static PackageParser.Component LIZ(String str) {
        if (str.equals(PackageParser.Activity.class.getName())) {
            return new PackageParser.Activity();
        }
        if (str.equals(PackageParser.Service.class.getName())) {
            return new PackageParser.Service();
        }
        if (str.equals(PackageParser.Provider.class.getName())) {
            return new PackageParser.Provider();
        }
        if (str.equals(PackageParser.Permission.class.getName())) {
            return new PackageParser.Permission();
        }
        return null;
    }

    public static byte[] LJIIJJI(PackageParser.Package r5) {
        if (!LIZ) {
            return new byte[0];
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeString(r5.packageName);
        parcelObtain.writeInt(r5.mVersionCode);
        parcelObtain.writeString(r5.mVersionName);
        C458170HrA.LJFF(r5.applicationInfo, C458170HrA.LJIJJ, null);
        parcelObtain.writeParcelable(r5.applicationInfo, 0);
        LJIIIZ(parcelObtain, r5.activities);
        LJIIIZ(parcelObtain, r5.services);
        LJIIIZ(parcelObtain, r5.receivers);
        LJIIIZ(parcelObtain, r5.providers);
        LJIIIZ(parcelObtain, r5.permissions);
        parcelObtain.writeStringList(r5.requestedPermissions);
        parcelObtain.writeBundle(r5.mAppMetaData);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }

    public static PackageParser.Package LJI(byte[] bArr) {
        if (!LIZ) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        PackageParser.Package r3 = new PackageParser.Package("");
        ClassLoader classLoader = Object.class.getClassLoader();
        r3.packageName = parcelObtain.readString();
        r3.mVersionCode = parcelObtain.readInt();
        r3.mVersionName = parcelObtain.readString();
        C458170HrA.LJFF(r3, C458170HrA.LIZLLL, parcelObtain.readParcelable(classLoader));
        ArrayList arrayList = new ArrayList();
        LJFF(parcelObtain, arrayList, classLoader);
        C458170HrA.LJFF(r3, C458170HrA.LJFF, arrayList);
        LIZJ(r3, r3.activities);
        ArrayList arrayList2 = new ArrayList();
        LJFF(parcelObtain, arrayList2, classLoader);
        C458170HrA.LJFF(r3, C458170HrA.LJIIIIZZ, arrayList2);
        LIZJ(r3, r3.services);
        ArrayList arrayList3 = new ArrayList();
        LJFF(parcelObtain, arrayList3, classLoader);
        C458170HrA.LJFF(r3, C458170HrA.LJI, arrayList3);
        LIZJ(r3, r3.receivers);
        ArrayList arrayList4 = new ArrayList();
        LJFF(parcelObtain, arrayList4, classLoader);
        C458170HrA.LJFF(r3, C458170HrA.LJII, arrayList4);
        LIZJ(r3, r3.providers);
        ArrayList arrayList5 = new ArrayList();
        LJFF(parcelObtain, arrayList5, classLoader);
        C458170HrA.LJFF(r3, C458170HrA.LJ, arrayList5);
        LIZJ(r3, r3.permissions);
        C458170HrA.LJFF(r3, C458170HrA.LJIIIZ, new ArrayList(10));
        parcelObtain.readStringList(r3.requestedPermissions);
        ArrayList arrayList6 = r3.requestedPermissions;
        if (arrayList6 != null) {
            int size = arrayList6.size();
            for (int i = 0; i < size; i++) {
                arrayList6.set(i, ((String) arrayList6.get(i)).intern());
            }
        }
        r3.mAppMetaData = parcelObtain.readBundle(classLoader);
        parcelObtain.recycle();
        return r3;
    }

    public static void LIZJ(PackageParser.Package r3, List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                PackageParser.Provider provider = (PackageParser.Component) it.next();
                C458170HrA.LJFF(provider, C458170HrA.LJIIZILJ, r3);
                if (provider instanceof PackageParser.Activity) {
                    ((PackageParser.Activity) provider).info.applicationInfo = r3.applicationInfo;
                } else if (provider instanceof PackageParser.Service) {
                    ((PackageParser.Service) provider).info.applicationInfo = r3.applicationInfo;
                } else if (provider instanceof PackageParser.Provider) {
                    provider.info.applicationInfo = r3.applicationInfo;
                }
            }
        }
    }

    public static void LJIIIZ(Parcel parcel, List list) {
        if (list == null) {
            parcel.writeInt(-1);
            return;
        }
        int size = list.size();
        parcel.writeInt(size);
        for (int i = 0; i < size; i++) {
            LJIIIIZZ(parcel, (PackageParser.Component) list.get(i), LIZLLL((PackageParser.Component) list.get(i)));
        }
    }

    public static void LJIIJ(Parcel parcel, ArrayList arrayList) {
        if (arrayList == null) {
            parcel.writeInt(-1);
            return;
        }
        int size = arrayList.size();
        parcel.writeInt(size);
        if (size > 0) {
            parcel.writeString(arrayList.get(0).getClass().getName());
            int i = 0;
            do {
                ((Parcelable) arrayList.get(i)).writeToParcel(parcel, 0);
                i++;
            } while (i < size);
        }
    }

    public static PackageParser.Component LJ(Parcel parcel, ClassLoader classLoader) {
        PackageParser.Component componentLIZ;
        String string = parcel.readString();
        ArrayList arrayList = null;
        if (string == null || (componentLIZ = LIZ(string)) == null) {
            return null;
        }
        C458170HrA.LJFF(componentLIZ, C458170HrA.LJIJI, parcel.readString());
        componentLIZ.metaData = parcel.readBundle(classLoader);
        int i = parcel.readInt();
        if (i != -1) {
            if (i == 0) {
                arrayList = new ArrayList(0);
            } else {
                String string2 = parcel.readString();
                try {
                    ArrayList arrayList2 = new ArrayList(i);
                    for (int i2 = 0; i2 < i; i2++) {
                        PackageParser.IntentInfo intentInfoLIZIZ = LIZIZ(string2);
                        Object[] objArr = {parcel};
                        Method method = C458170HrA.LIZIZ;
                        if (method != null) {
                            try {
                                method.invoke(intentInfoLIZIZ, objArr);
                            } catch (Throwable unused) {
                            }
                        }
                        arrayList2.add(intentInfoLIZIZ);
                    }
                    arrayList = arrayList2;
                } catch (Exception unused2) {
                }
            }
        }
        C458170HrA.LJFF(componentLIZ, C458170HrA.LJIJ, arrayList);
        LJII(componentLIZ, parcel.readParcelable(classLoader));
        return componentLIZ;
    }

    public static void LJII(PackageParser.Component component, Parcelable parcelable) {
        if (component instanceof PackageParser.Activity) {
            Iterator it = component.intents.iterator();
            while (it.hasNext()) {
                C458170HrA.LJFF(it.next(), C458170HrA.LJIILL, component);
            }
            ActivityInfo activityInfo = (ActivityInfo) parcelable;
            String str = activityInfo.permission;
            if (str != null) {
                activityInfo.permission = str.intern();
            }
            C458170HrA.LJFF(component, C458170HrA.LJIIL, activityInfo);
            return;
        }
        if (component instanceof PackageParser.Service) {
            Iterator it2 = component.intents.iterator();
            while (it2.hasNext()) {
                C458170HrA.LJFF(it2.next(), C458170HrA.LJIILJJIL, component);
            }
            ServiceInfo serviceInfo = (ServiceInfo) parcelable;
            String str2 = serviceInfo.permission;
            if (str2 != null) {
                serviceInfo.permission = str2.intern();
            }
            C458170HrA.LJFF(component, C458170HrA.LJIIJJI, serviceInfo);
            return;
        }
        if (component instanceof PackageParser.Provider) {
            Iterator it3 = component.intents.iterator();
            while (it3.hasNext()) {
                C458170HrA.LJFF(it3.next(), C458170HrA.LJIILLIIL, component);
            }
            ProviderInfo providerInfo = (ProviderInfo) parcelable;
            String str3 = providerInfo.readPermission;
            if (str3 != null) {
                providerInfo.readPermission = str3.intern();
            }
            String str4 = providerInfo.writePermission;
            if (str4 != null) {
                providerInfo.writePermission = str4.intern();
            }
            String str5 = providerInfo.authority;
            if (str5 != null) {
                providerInfo.authority = str5.intern();
            }
            C458170HrA.LJFF(component, C458170HrA.LJIILIIL, providerInfo);
            return;
        }
        if (component instanceof PackageParser.Permission) {
            PermissionInfo permissionInfo = (PermissionInfo) parcelable;
            String str6 = permissionInfo.group;
            if (str6 != null) {
                permissionInfo.group = str6.intern();
            }
            C458170HrA.LJFF(component, C458170HrA.LJIIJ, permissionInfo);
        }
    }

    public static ArrayList LJFF(Parcel parcel, ArrayList arrayList, ClassLoader classLoader) {
        int i = parcel.readInt();
        if (i == -1) {
            arrayList.clear();
            return arrayList;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size && i2 < i) {
            arrayList.set(i2, LJ(parcel, classLoader));
            i2++;
        }
        while (i2 < i) {
            arrayList.add(LJ(parcel, classLoader));
            i2++;
        }
        while (i2 < size) {
            arrayList.remove(i);
            i2++;
        }
        return arrayList;
    }

    public static void LJIIIIZZ(Parcel parcel, PackageParser.Component component, Parcelable parcelable) {
        if (component == null) {
            parcel.writeString(null);
            return;
        }
        parcel.writeString(component.getClass().getName());
        parcel.writeString(component.className);
        parcel.writeBundle(component.metaData);
        LJIIJ(parcel, component.intents);
        parcel.writeParcelable(parcelable, 2);
    }
}
