package X;

import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02Cx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C593202Cx {

    @SerializedName("id")
    public String LIZ;

    @SerializedName("btm_set")
    public final Set<String> LIZIZ;

    @SerializedName("pre_id_set")
    public final Set<String> LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final Set<String> LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return StringsKt__StringsJVMKt.startsWith$default(this.LIZ, "start", false, 2, null);
    }

    public C593202Cx() {
        this.LIZ = "";
        this.LIZIZ = new LinkedHashSet();
        this.LIZJ = new LinkedHashSet();
    }

    public final boolean LIZJ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        Iterator<String> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) it.next(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public C593202Cx(String str, String[] strArr) {
        this.LIZ = "";
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.LIZIZ = linkedHashSet;
        this.LIZJ = new LinkedHashSet();
        this.LIZ = str;
        CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, strArr);
    }
}
