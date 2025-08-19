package X;

import com.bytedance.android.ec.hybrid.card.util.UriUtilKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAX, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NAX {
    public static final C0NAZ<String, List<Pair<String, Object>>> LIZ = new C0NAZ<>();

    public static List LIZ(String cardSchema) {
        Intrinsics.checkNotNullParameter(cardSchema, "cardSchema");
        C0NAZ<String, List<Pair<String, Object>>> c0naz = LIZ;
        List<Pair<String, Object>> listLIZJ = c0naz.LIZJ("common_components");
        String strLIZ = UriUtilKt.LIZ(cardSchema);
        if (strLIZ == null) {
            return listLIZJ;
        }
        ArrayList arrayList = new ArrayList();
        if (listLIZJ != null) {
            arrayList.addAll(listLIZJ);
        }
        List<Pair<String, Object>> listLIZJ2 = c0naz.LIZJ(strLIZ);
        if (listLIZJ2 != null) {
            arrayList.addAll(listLIZJ2);
        }
        return arrayList;
    }
}
