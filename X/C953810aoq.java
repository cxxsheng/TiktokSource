package X;

import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aoq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953810aoq {
    public final Map<InterfaceC955240ar9, InterfaceC955170ar2> LIZ;
    public final Map<InterfaceC955240ar9, InterfaceC955170ar2> LIZIZ;
    public final List<InterfaceC955240ar9> LIZJ;
    public final Map<InterfaceC955240ar9, InterfaceC955170ar2> LIZLLL;

    public C953810aoq() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C953810aoq)) {
            return false;
        }
        C953810aoq c953810aoq = (C953810aoq) obj;
        return Intrinsics.areEqual(this.LIZ, c953810aoq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c953810aoq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c953810aoq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c953810aoq.LIZLLL);
    }

    public final int hashCode() {
        return (((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CompareResult(\nresult=");
        sb.append(LIZ(this.LIZ));
        sb.append(", \nadd=");
        sb.append(LIZ(this.LIZIZ));
        sb.append(", \nremove=");
        List<InterfaceC955240ar9> list = this.LIZJ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (InterfaceC955240ar9 interfaceC955240ar9 : list) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(interfaceC955240ar9.getComponentType().getClass().getSimpleName());
            sb2.append('@');
            sb2.append(interfaceC955240ar9.hashCode());
            arrayList.add(StringBuilderCache.release(sb2));
        }
        sb.append(arrayList);
        sb.append(", \nupdate=");
        sb.append(LIZ(this.LIZLLL));
        return sb.toString();
    }

    public C953810aoq(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        this.LIZ = linkedHashMap;
        this.LIZIZ = linkedHashMap2;
        this.LIZJ = arrayList;
        this.LIZLLL = linkedHashMap3;
    }

    public static String LIZ(Map map) {
        String strRelease;
        String simpleName;
        ComponentType componentType;
        String strRelease2 = "{";
        for (Map.Entry entry : map.entrySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease2);
            sb.append(((InterfaceC955240ar9) entry.getKey()).getComponentType().getClass().getSimpleName());
            sb.append('@');
            sb.append(entry.getKey().hashCode());
            sb.append('=');
            String strRelease3 = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease3);
            if (entry.getValue() != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                InterfaceC955170ar2 interfaceC955170ar2 = (InterfaceC955170ar2) entry.getValue();
                Integer numValueOf = null;
                if (interfaceC955170ar2 != null && (componentType = interfaceC955170ar2.getComponentType()) != null) {
                    simpleName = componentType.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb3.append(simpleName);
                sb3.append('@');
                Object value = entry.getValue();
                if (value != null) {
                    numValueOf = Integer.valueOf(value.hashCode());
                }
                sb3.append(numValueOf);
                strRelease = StringBuilderCache.release(sb3);
            } else {
                strRelease = "null";
            }
            sb2.append(strRelease);
            String strRelease4 = StringBuilderCache.release(sb2);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease4);
            sb4.append(',');
            strRelease2 = StringBuilderCache.release(sb4);
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(strRelease2);
        sb5.append('}');
        return StringBuilderCache.release(sb5);
    }
}
