package X;

import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C718902ka {
    public static final Map<String, List<Long>> LIZ = new ConcurrentHashMap();
    public static final InterfaceC724002lP LIZIZ;

    static {
        InterfaceC724002lP interfaceC724002lPLIZ;
        InterfaceC719002kb interfaceC719002kb = C721202kx.LJIIJ;
        if (interfaceC719002kb != null) {
            interfaceC724002lPLIZ = interfaceC719002kb.LIZ("freq_records_v416");
        } else {
            interfaceC724002lPLIZ = null;
        }
        LIZIZ = interfaceC724002lPLIZ;
    }

    public static List LIZ(String str) {
        InterfaceC724002lP interfaceC724002lP;
        String string;
        List list = (List) ((ConcurrentHashMap) LIZ).get(str);
        if (list == null) {
            C722602lB c722602lB = C721202kx.LIZIZ;
            if ((c722602lB == null || c722602lB.LJIIJJI) && (interfaceC724002lP = LIZIZ) != null && (string = interfaceC724002lP.getString(str)) != null && !string.equals("")) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(Long.parseLong((String) it.next())));
                }
                return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            }
            return list;
        }
        return list;
    }
}
