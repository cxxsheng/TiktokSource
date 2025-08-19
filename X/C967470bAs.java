package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0bAs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967470bAs {
    public final String LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final Long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967470bAs)) {
            return false;
        }
        C967470bAs c967470bAs = (C967470bAs) obj;
        return Intrinsics.areEqual(this.LIZ, c967470bAs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c967470bAs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c967470bAs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c967470bAs.LIZLLL) && Intrinsics.areEqual(this.LJ, c967470bAs.LJ) && this.LJFF == c967470bAs.LJFF;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppEnv(appId=");
        sb.append(this.LIZ);
        sb.append(", appVersion=");
        sb.append(this.LIZIZ);
        sb.append(", updateVersionCode=");
        sb.append(this.LIZJ);
        sb.append(", did=");
        sb.append(this.LIZLLL);
        sb.append(", channel=");
        sb.append(this.LJ);
        sb.append(", debuggable=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C967470bAs() {
        this(null, null, null, null, null, false);
    }

    public C967470bAs(Long l, String str, String str2, String str3, String str4, boolean z) {
        Long lValueOf;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = l;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = z;
        if (str2 == null) {
            lValueOf = null;
        } else {
            List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"."}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            for (String strRelease : listSplit$default) {
                if (strRelease.length() == 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('0');
                    sb.append(strRelease);
                    strRelease = StringBuilderCache.release(sb);
                }
                arrayList.add(strRelease);
            }
            lValueOf = Long.valueOf(Long.parseLong(CollectionsKt___CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null)));
        }
        this.LJI = lValueOf;
    }
}
