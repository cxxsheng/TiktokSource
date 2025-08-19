package X;

import com.ss.android.ugc.aweme.modules.hotspot.card.RelatedVideoHotspotNormalCardModel;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1BNi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208071BNi {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(List list) {
        if (list == null) {
            return 0;
        }
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                C2Model c2Model = (C2Model) it.next();
                if ((c2Model instanceof RelatedVideoHotspotNormalCardModel) && ((RelatedVideoHotspotNormalCardModel) c2Model).d) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf == null) {
            return 0;
        }
        return numValueOf.intValue();
    }
}
