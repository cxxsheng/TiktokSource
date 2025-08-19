package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fup, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409480Fup {

    @SerializedName("textName")
    public final String LIZ;

    @SerializedName("mappingtag")
    public final String LIZIZ;

    @SerializedName("mapping")
    public final List<C407340FrN> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409480Fup)) {
            return false;
        }
        C409480Fup c409480Fup = (C409480Fup) obj;
        return Intrinsics.areEqual(this.LIZ, c409480Fup.LIZ) && Intrinsics.areEqual(this.LIZIZ, c409480Fup.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c409480Fup.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerMap(textName=");
        sb.append(this.LIZ);
        sb.append(", mappingTag=");
        sb.append(this.LIZIZ);
        sb.append(", mapping=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C407340FrN> LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C409480Fup() {
        this(null, null, CollectionsKt__CollectionsKt.emptyList());
    }

    public C409480Fup(String str, String str2, List<C407340FrN> mapping) {
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = mapping;
    }
}
