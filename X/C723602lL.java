package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ruler.model.RuleModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02lL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C723602lL {

    @SerializedName("key")
    public String LIZ;

    @SerializedName("exec_all_rules")
    public boolean LIZIZ;

    @SerializedName("rules")
    public List<RuleModel> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C723602lL)) {
            return false;
        }
        C723602lL c723602lL = (C723602lL) obj;
        return Intrinsics.areEqual(this.LIZ, c723602lL.LIZ) && this.LIZIZ == c723602lL.LIZIZ && Intrinsics.areEqual(this.LIZJ, c723602lL.LIZJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        boolean z = this.LIZIZ;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        List<RuleModel> list = this.LIZJ;
        return i2 + (list != null ? list.hashCode() : 0);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final List<RuleModel> LIZIZ() {
        return this.LIZJ;
    }

    public C723602lL() {
        this("", false, CollectionsKt__CollectionsKt.emptyList());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("{ key = ");
        sb2.append(this.LIZ);
        sb2.append(" , exec_all_rules = ");
        sb2.append(this.LIZIZ);
        sb2.append(", rules = ");
        sb2.append(this.LIZJ);
        sb.append(StringBuilderCache.release(sb2));
        sb.append("}\n");
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public C723602lL(String str, boolean z, List<RuleModel> list) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = list;
    }
}
