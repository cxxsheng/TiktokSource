package X;

import com.bytedance.android.ec.yata.common.protocol.data.Facade;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0E2h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C362320E2h {
    public static void LIZ(Facade facade, String str, String str2, Function2 function2) {
        List<String> listEmptyList;
        if (str2 != null && ((Boolean) function2.invoke(str, str2)).booleanValue()) {
            Map<String, List<String>> mapLJIIJ = facade.LJIIJ();
            if (mapLJIIJ == null || (listEmptyList = mapLJIIJ.get(str2)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Iterator<String> it = listEmptyList.iterator();
            while (it.hasNext()) {
                LIZ(facade, str2, it.next(), function2);
            }
        }
    }
}
