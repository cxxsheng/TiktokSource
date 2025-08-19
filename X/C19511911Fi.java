package X;

import X.C19512011Fj;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.11Fi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public class C19511911Fi<T extends C19512011Fj> {

    @SerializedName("list")
    public List<? extends T> LIZ;

    public final List<T> LIZ() {
        String strLIZJ;
        List<? extends T> list = this.LIZ;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                C19512011Fj c19512011Fj = (C19512011Fj) obj;
                String strLIZIZ = c19512011Fj.LIZIZ();
                if (strLIZIZ != null && strLIZIZ.length() != 0 && (strLIZJ = c19512011Fj.LIZJ()) != null && strLIZJ.length() > 0) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
