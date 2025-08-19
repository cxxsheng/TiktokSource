package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Ltc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561610Ltc {

    @SerializedName("version")
    public Long LIZ;

    @SerializedName("cmd")
    public final String LIZIZ;

    @SerializedName("data")
    public final JsonElement LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C561610Ltc)) {
            return false;
        }
        C561610Ltc c561610Ltc = (C561610Ltc) obj;
        return Intrinsics.areEqual(this.LIZ, c561610Ltc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c561610Ltc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c561610Ltc.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        JsonElement jsonElement = this.LIZJ;
        return iHashCode2 + (jsonElement != null ? jsonElement.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Message(version=");
        sb.append(this.LIZ);
        sb.append(", cmd=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final JsonElement LIZJ() {
        return this.LIZJ;
    }

    public C561610Ltc() {
        this(null, null, null);
    }

    public final String LIZIZ() {
        List listSplit$default;
        String str;
        String str2 = this.LIZIZ;
        if (str2 == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new char[]{'/'}, false, 0, 6, (Object) null)) == null || (str = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0)) == null || str.length() <= 0) {
            return null;
        }
        return str;
    }

    public final void LIZLLL(Long l) {
        this.LIZ = l;
    }

    public C561610Ltc(Long l, String str, JsonElement jsonElement) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = jsonElement;
    }
}
