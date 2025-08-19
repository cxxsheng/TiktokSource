package androidx.navigation;

import X.C01M6;
import X.C01M7;
import X.C01UH;
import X.C19279510Ny;
import X.C20343614cB;
import X.C2211251BZo;
import android.os.Bundle;
import androidx.collection.RenamedSparseArrayCompat;
import androidx.collection.SparseArrayKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes43.dex */
public class NavDestination {
    public static final /* synthetic */ int i = 0;
    public NavGraph a;
    public String b;
    public CharSequence c;
    public final List<NavDeepLink> d;
    public final RenamedSparseArrayCompat<C01M6> e;
    public final Map<String, C01M7> f;
    public int g;
    public String h;

    public final int getId() {
        return this.g;
    }

    public final CharSequence getLabel() {
        return this.c;
    }

    public final NavGraph getParent() {
        return this.a;
    }

    static {
        new LinkedHashMap();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        String str = this.b;
        if (str == null) {
            sb.append("0x");
            sb.append(Integer.toHexString(this.g));
        } else {
            sb.append(str);
        }
        sb.append(")");
        String str2 = this.h;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            sb.append(" route=");
            sb.append(this.h);
        }
        if (this.c != null) {
            sb.append(" label=");
            sb.append(this.c);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i2 = this.g * 31;
        String str = this.h;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i3 = i2 + iHashCode;
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            NavDeepLink navDeepLink = (NavDeepLink) it.next();
            int i4 = i3 * 31;
            String str2 = navDeepLink.LIZ;
            if (str2 != null) {
                iHashCode3 = str2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i5 = (i4 + iHashCode3) * 31;
            String str3 = navDeepLink.LIZIZ;
            if (str3 != null) {
                iHashCode4 = str3.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i6 = (i5 + iHashCode4) * 31;
            String str4 = navDeepLink.LIZJ;
            if (str4 != null) {
                iHashCode5 = str4.hashCode();
            } else {
                iHashCode5 = 0;
            }
            i3 = i6 + iHashCode5;
        }
        Iterator itValueIterator = SparseArrayKt.valueIterator(this.e);
        while (itValueIterator.hasNext()) {
            itValueIterator.next().getClass();
            i3 = i3 * 31 * 31;
        }
        for (String str5 : ((LinkedHashMap) this.f).keySet()) {
            int iHashCode6 = ((i3 * 31) + str5.hashCode()) * 31;
            Object obj = ((LinkedHashMap) this.f).get(str5);
            if (obj != null) {
                iHashCode2 = obj.hashCode();
            } else {
                iHashCode2 = 0;
            }
            i3 = iHashCode6 + iHashCode2;
        }
        return i3;
    }

    public NavDestination(Navigator<? extends NavDestination> navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        String navigatorName = C20343614cB.LIZ(navigator.getClass());
        Intrinsics.checkNotNullParameter(navigatorName, "navigatorName");
        this.d = new ArrayList();
        this.e = new RenamedSparseArrayCompat<>();
        this.f = new LinkedHashMap();
    }

    public final void LIZ(NavDeepLink navDeepLink) {
        Intrinsics.checkNotNullParameter(navDeepLink, "navDeepLink");
        List<String> listLIZ = C01UH.LIZ(this.f, new ALambdaS922S0100000_38(navDeepLink, 0));
        if (((ArrayList) listLIZ).isEmpty()) {
            ((ArrayList) this.d).add(navDeepLink);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Deep link ");
        sb.append(navDeepLink.LIZ);
        sb.append(" can't be used to open destination ");
        sb.append(this);
        sb.append(".\nFollowing required arguments are missing: ");
        sb.append(listLIZ);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public final void LJI(String str) {
        Object obj = null;
        if (str == null) {
            this.g = 0;
            this.b = null;
        } else if (!StringsKt__StringsKt.isBlank(str)) {
            String strLIZ = C2211251BZo.LIZ(str);
            this.g = strLIZ.hashCode();
            this.b = null;
            C19279510Ny c19279510Ny = new C19279510Ny();
            c19279510Ny.LIZ = strLIZ;
            LIZ(new NavDeepLink(c19279510Ny.LIZ, null, null));
        } else {
            "Cannot have an empty route".toString();
            throw new IllegalArgumentException("Cannot have an empty route");
        }
        ArrayList arrayList = (ArrayList) this.d;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((NavDeepLink) next).LIZ, C2211251BZo.LIZ(this.h))) {
                obj = next;
                break;
            }
        }
        TypeIntrinsics.asMutableCollection(arrayList).remove(obj);
        this.h = str;
    }

    public final Bundle LIZLLL(Bundle bundle) {
        boolean z = false;
        if (bundle == null) {
            Map<String, C01M7> map = this.f;
            if (map == null || map.isEmpty()) {
                z = true;
            }
            if (z) {
                return null;
            }
        }
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : ((LinkedHashMap) this.f).entrySet()) {
            Object name = entry.getKey();
            Object value = entry.getValue();
            value.getClass();
            Intrinsics.checkNotNullParameter(name, "name");
            value.getClass();
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
            Iterator it = ((LinkedHashMap) this.f).entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it.next();
                String name2 = (String) entry2.getKey();
                Object value2 = entry2.getValue();
                value2.getClass();
                Intrinsics.checkNotNullParameter(name2, "name");
                value2.getClass();
                if (!bundle2.containsKey(name2) || bundle2.get(name2) != null) {
                    try {
                        value2.getClass();
                        throw null;
                    } catch (ClassCastException unused) {
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Wrong argument type for '");
                sb.append(name2);
                sb.append("' in argument bundle. ");
                value2.getClass();
                throw null;
            }
        }
        return bundle2;
    }

    public boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof NavDestination)) {
            return false;
        }
        NavDestination navDestination = (NavDestination) obj;
        boolean zAreEqual = Intrinsics.areEqual(this.d, navDestination.d);
        if (this.e.size() == navDestination.e.size()) {
            Iterator it = SequencesKt__SequencesKt.asSequence(SparseArrayKt.keyIterator(this.e)).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (!Intrinsics.areEqual(this.e.get(iIntValue), navDestination.e.get(iIntValue))) {
                    z = false;
                    break;
                }
            }
            z = true;
        } else {
            z = false;
            break;
        }
        if (this.f.size() == navDestination.f.size()) {
            for (Map.Entry entry : MapsKt___MapsKt.asSequence(this.f)) {
                if (navDestination.f.containsKey(entry.getKey())) {
                    if (Intrinsics.areEqual(((LinkedHashMap) navDestination.f).get(entry.getKey()), entry.getValue())) {
                    }
                }
                z2 = false;
            }
            z2 = true;
        } else {
            z2 = false;
            break;
        }
        if (this.g == navDestination.g && Intrinsics.areEqual(this.h, navDestination.h) && zAreEqual && z && z2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C1CVR LJ(X.C1CVT r25) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.NavDestination.LJ(X.1CVT):X.1CVR");
    }
}
