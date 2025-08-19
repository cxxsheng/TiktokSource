package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lazydata.LazyDataBase;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F1r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304361F1r extends LazyDataBase {

    @SerializedName("click")
    public final String LIZ = "click_product";

    @SerializedName("exposure")
    public final String LIZIZ = "click_product";

    public final String LIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(String.class, "click", this, this.LIZ);
        if (!(objLIZIZ instanceof String)) {
            objLIZIZ = null;
        }
        String str = (String) objLIZIZ;
        if (str == null) {
            str = this.LIZ;
        }
        this.LIZ = str;
        return str;
    }

    public final String LIZIZ() {
        Object objLIZIZ = C2304121F0t.LIZIZ(String.class, "exposure", this, this.LIZIZ);
        if (!(objLIZIZ instanceof String)) {
            objLIZIZ = null;
        }
        String str = (String) objLIZIZ;
        if (str == null) {
            str = this.LIZIZ;
        }
        this.LIZIZ = str;
        return str;
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C2304361F1r.class, cls)) {
            return false;
        }
        if (obj != null) {
            C2304361F1r c2304361F1r = (C2304361F1r) obj;
            if (!(!Intrinsics.areEqual(this.LIZ, c2304361F1r.LIZ)) && !(!Intrinsics.areEqual(this.LIZIZ, c2304361F1r.LIZIZ))) {
                return true;
            }
            return false;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.bst.api.config.EventV2");
    }
}
