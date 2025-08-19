package X;

import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.01Ji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C355101Ji {

    @SerializedName("cache_first_btm_list")
    public final List<String> LIZ;
    public Set<String> LIZIZ;

    public C355101Ji() {
        this(null);
    }

    public final Set<String> LIZ() {
        if (this.LIZIZ == null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            List<String> list = this.LIZ;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(it.next());
                }
            }
            this.LIZIZ = linkedHashSet;
        }
        return this.LIZIZ;
    }

    public C355101Ji(List<String> list) {
        this.LIZ = list;
    }
}
