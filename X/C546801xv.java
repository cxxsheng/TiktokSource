package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01xv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C546801xv {

    @SerializedName("hybrids")
    public List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("natives")
    public List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("hybrid_enable")
    public boolean LIZJ = true;

    @SerializedName("native_enable")
    public boolean LIZLLL = true;

    public final String toString() {
        String str = "config{hybrid_enable=" + this.LIZJ + ",native_enable=" + this.LIZLLL + "}";
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    public final boolean LIZIZ(String page) {
        List<String> list;
        Intrinsics.checkNotNullParameter(page, "page");
        if (!this.LIZLLL || (list = this.LIZIZ) == null || !list.contains(page)) {
            return false;
        }
        return true;
    }

    public final boolean LIZ(String page) {
        List<String> list;
        Intrinsics.checkNotNullParameter(page, "page");
        if (!this.LIZJ || (list = this.LIZ) == null) {
            return false;
        }
        for (Object obj : list) {
            if (StringsKt__StringsKt.contains$default((CharSequence) page, (CharSequence) obj, false, 2, (Object) null)) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }
}
