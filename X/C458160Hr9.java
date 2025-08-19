package X;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageParser;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Hr9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458160Hr9 {
    public static final boolean LIZ = C458170HrA.LIZ();

    public static void LIZJ(List<?> list) {
        if (list == null) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size) == null) {
                list.remove(size);
            }
        }
    }

    public static byte[] LIZLLL(PackageParser.Package r5) {
        if (!LIZ) {
            return new byte[0];
        }
        if (r5 == null) {
            return new byte[0];
        }
        LIZJ(r5.activities);
        LIZJ(r5.services);
        LIZJ(r5.receivers);
        LIZJ(r5.providers);
        LIZJ(r5.permissions);
        Parcel parcelObtain = Parcel.obtain();
        C458190HrC c458190HrCLIZIZ = C458190HrC.LIZIZ(parcelObtain, false);
        c458190HrCLIZIZ.LIZLLL();
        String str = r5.packageName;
        Parcel parcel = c458190HrCLIZIZ.LIZIZ;
        if (parcel != null) {
            parcel.writeString(str);
        }
        int i = r5.mVersionCode;
        Parcel parcel2 = c458190HrCLIZIZ.LIZIZ;
        if (parcel2 != null) {
            parcel2.writeInt(i);
        }
        String str2 = r5.mVersionName;
        Parcel parcel3 = c458190HrCLIZIZ.LIZIZ;
        if (parcel3 != null) {
            parcel3.writeString(str2);
        }
        c458190HrCLIZIZ.LIZ();
        C458190HrC c458190HrCLIZIZ2 = C458190HrC.LIZIZ(parcelObtain, false);
        c458190HrCLIZIZ2.LIZLLL();
        ApplicationInfo applicationInfo = r5.applicationInfo;
        Parcel parcel4 = c458190HrCLIZIZ2.LIZIZ;
        if (parcel4 != null) {
            parcel4.writeParcelable(applicationInfo, 0);
        }
        c458190HrCLIZIZ2.LIZ();
        C458190HrC c458190HrCLIZIZ3 = C458190HrC.LIZIZ(parcelObtain, false);
        c458190HrCLIZIZ3.LIZLLL();
        c458190HrCLIZIZ3.LJ(r5.activities);
        c458190HrCLIZIZ3.LIZ();
        C458190HrC c458190HrCLIZIZ4 = C458190HrC.LIZIZ(parcelObtain, false);
        c458190HrCLIZIZ4.LIZLLL();
        c458190HrCLIZIZ4.LJ(r5.services);
        c458190HrCLIZIZ4.LIZ();
        C458190HrC c458190HrCLIZIZ5 = C458190HrC.LIZIZ(parcelObtain, false);
        c458190HrCLIZIZ5.LIZLLL();
        c458190HrCLIZIZ5.LJ(r5.receivers);
        c458190HrCLIZIZ5.LIZ();
        C458190HrC c458190HrCLIZIZ6 = C458190HrC.LIZIZ(parcelObtain, false);
        c458190HrCLIZIZ6.LIZLLL();
        c458190HrCLIZIZ6.LJ(r5.providers);
        c458190HrCLIZIZ6.LIZ();
        C458190HrC c458190HrCLIZIZ7 = C458190HrC.LIZIZ(parcelObtain, false);
        c458190HrCLIZIZ7.LIZLLL();
        c458190HrCLIZIZ7.LJ(r5.permissions);
        c458190HrCLIZIZ7.LIZ();
        C458190HrC c458190HrCLIZIZ8 = C458190HrC.LIZIZ(parcelObtain, false);
        c458190HrCLIZIZ8.LIZLLL();
        ArrayList arrayList = r5.requestedPermissions;
        Parcel parcel5 = c458190HrCLIZIZ8.LIZIZ;
        if (parcel5 != null) {
            parcel5.writeStringList(arrayList);
        }
        c458190HrCLIZIZ8.LIZ();
        C458190HrC c458190HrCLIZIZ9 = C458190HrC.LIZIZ(parcelObtain, false);
        c458190HrCLIZIZ9.LIZLLL();
        Bundle bundle = r5.mAppMetaData;
        Parcel parcel6 = c458190HrCLIZIZ9.LIZIZ;
        if (parcel6 != null) {
            parcel6.writeBundle(bundle);
        }
        c458190HrCLIZIZ9.LIZ();
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }

    public static PackageParser.Package LIZIZ(byte[] bArr) {
        String string;
        int i;
        String string2;
        Parcelable parcelable;
        Bundle bundle = null;
        if (!LIZ) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, 0, bArr.length);
        parcelObtain.setDataPosition(0);
        ClassLoader classLoader = Object.class.getClassLoader();
        PackageParser.Package r4 = new PackageParser.Package("");
        C458190HrC c458190HrCLIZIZ = C458190HrC.LIZIZ(parcelObtain, true);
        c458190HrCLIZIZ.LIZLLL();
        Parcel parcel = c458190HrCLIZIZ.LIZIZ;
        if (parcel == null) {
            string = null;
        } else {
            string = parcel.readString();
        }
        r4.packageName = string;
        Parcel parcel2 = c458190HrCLIZIZ.LIZIZ;
        if (parcel2 == null) {
            i = 0;
        } else {
            i = parcel2.readInt();
        }
        r4.mVersionCode = i;
        Parcel parcel3 = c458190HrCLIZIZ.LIZIZ;
        if (parcel3 == null) {
            string2 = null;
        } else {
            string2 = parcel3.readString();
        }
        r4.mVersionName = string2;
        c458190HrCLIZIZ.LIZ();
        C458190HrC c458190HrCLIZIZ2 = C458190HrC.LIZIZ(parcelObtain, true);
        c458190HrCLIZIZ2.LIZLLL();
        Parcel parcel4 = c458190HrCLIZIZ2.LIZIZ;
        if (parcel4 == null) {
            parcelable = null;
        } else {
            parcelable = parcel4.readParcelable(classLoader);
        }
        C458170HrA.LJFF(r4, C458170HrA.LIZLLL, parcelable);
        c458190HrCLIZIZ2.LIZ();
        C458190HrC c458190HrCLIZIZ3 = C458190HrC.LIZIZ(parcelObtain, true);
        c458190HrCLIZIZ3.LIZLLL();
        ArrayList arrayList = new ArrayList();
        c458190HrCLIZIZ3.LIZJ(classLoader, arrayList);
        C458170HrA.LJFF(r4, C458170HrA.LJFF, arrayList);
        LIZ(r4, r4.activities);
        c458190HrCLIZIZ3.LIZ();
        C458190HrC c458190HrCLIZIZ4 = C458190HrC.LIZIZ(parcelObtain, true);
        c458190HrCLIZIZ4.LIZLLL();
        ArrayList arrayList2 = new ArrayList();
        c458190HrCLIZIZ4.LIZJ(classLoader, arrayList2);
        C458170HrA.LJFF(r4, C458170HrA.LJIIIIZZ, arrayList2);
        LIZ(r4, r4.services);
        c458190HrCLIZIZ4.LIZ();
        C458190HrC c458190HrCLIZIZ5 = C458190HrC.LIZIZ(parcelObtain, true);
        c458190HrCLIZIZ5.LIZLLL();
        ArrayList arrayList3 = new ArrayList();
        c458190HrCLIZIZ5.LIZJ(classLoader, arrayList3);
        C458170HrA.LJFF(r4, C458170HrA.LJI, arrayList3);
        LIZ(r4, r4.receivers);
        c458190HrCLIZIZ5.LIZ();
        C458190HrC c458190HrCLIZIZ6 = C458190HrC.LIZIZ(parcelObtain, true);
        c458190HrCLIZIZ6.LIZLLL();
        ArrayList arrayList4 = new ArrayList();
        c458190HrCLIZIZ6.LIZJ(classLoader, arrayList4);
        C458170HrA.LJFF(r4, C458170HrA.LJII, arrayList4);
        LIZ(r4, r4.providers);
        c458190HrCLIZIZ6.LIZ();
        C458190HrC c458190HrCLIZIZ7 = C458190HrC.LIZIZ(parcelObtain, true);
        c458190HrCLIZIZ7.LIZLLL();
        ArrayList arrayList5 = new ArrayList();
        c458190HrCLIZIZ7.LIZJ(classLoader, arrayList5);
        C458170HrA.LJFF(r4, C458170HrA.LJ, arrayList5);
        LIZ(r4, r4.permissions);
        c458190HrCLIZIZ7.LIZ();
        C458190HrC c458190HrCLIZIZ8 = C458190HrC.LIZIZ(parcelObtain, true);
        c458190HrCLIZIZ8.LIZLLL();
        ArrayList arrayList6 = new ArrayList();
        Parcel parcel5 = c458190HrCLIZIZ8.LIZIZ;
        if (parcel5 != null) {
            parcel5.readStringList(arrayList6);
        }
        int size = arrayList6.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList6.set(i2, ((String) arrayList6.get(i2)).intern());
        }
        C458170HrA.LJFF(r4, C458170HrA.LJIIIZ, arrayList6);
        c458190HrCLIZIZ8.LIZ();
        C458190HrC c458190HrCLIZIZ9 = C458190HrC.LIZIZ(parcelObtain, true);
        c458190HrCLIZIZ9.LIZLLL();
        Parcel parcel6 = c458190HrCLIZIZ9.LIZIZ;
        if (parcel6 != null) {
            bundle = parcel6.readBundle(classLoader);
        }
        r4.mAppMetaData = bundle;
        c458190HrCLIZIZ9.LIZ();
        parcelObtain.recycle();
        return r4;
    }

    public static void LIZ(PackageParser.Package r3, List list) {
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
}
