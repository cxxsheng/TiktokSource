package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.016g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3211016g {

    @SerializedName("tag_consistent_rit_config")
    public final List<String> LIZ;

    @SerializedName("enable_tag_consistent")
    public final boolean LIZIZ;

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final List<Integer> LIZ() {
        List<String> list = this.LIZ;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) it.next());
                if (intOrNull != null) {
                    arrayList.add(intOrNull);
                }
            }
            return arrayList;
        }
        return null;
    }
}
