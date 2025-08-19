package X;

import com.ss.android.ugc.aweme.services.publish.IGroupPublishExtension;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.16YQ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16YQ {
    public List<Integer> LIZ = CollectionsKt__CollectionsKt.emptyList();
    public boolean LIZIZ;

    public static List LIZ(List list) {
        int type;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            int type2 = -1;
            if (!it.hasNext()) {
                break;
            }
            C16YO c16yo = (C16YO) it.next();
            if (c16yo.LJ && c16yo.LIZLLL.isSelected()) {
                Object obj = c16yo.LIZIZ;
                if (obj instanceof IGroupPublishExtension.SubExtension) {
                    type2 = ((IGroupPublishExtension.SubExtension) obj).getType();
                }
                arrayList.add(Integer.valueOf(type2));
            }
        }
        if (arrayList.size() == 0) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C16YO c16yo2 = (C16YO) it2.next();
                if (c16yo2.LIZLLL.isAvailable()) {
                    Object obj2 = c16yo2.LIZIZ;
                    if (obj2 instanceof IGroupPublishExtension.SubExtension) {
                        type = ((IGroupPublishExtension.SubExtension) obj2).getType();
                    } else {
                        type = -1;
                    }
                    arrayList.add(Integer.valueOf(type));
                }
            }
        }
        return arrayList;
    }
}
