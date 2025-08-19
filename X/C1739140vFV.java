package X;

import com.im.platform.PlatformAbility;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.0vFV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1739140vFV {
    public final CopyOnWriteArraySet<C1739080vFP> LIZ = new CopyOnWriteArraySet<>();

    public final void LIZ() {
        Iterator<C1739080vFP> it = this.LIZ.iterator();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (it.hasNext()) {
            int i4 = it.next().LIZIZ;
            if (i4 == 0) {
                i++;
            } else if (i4 == 1) {
                i2++;
            } else {
                i3++;
            }
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJIL(i, "common_query_cnt");
        c1849320y7DLJI.LJIL(i2, "operation_query_cnt");
        c1849320y7DLJI.LJIL(i3, "hot_query_cnt");
        platformAbility.getMobEvent().onEventV3("search_tab_tag_show", c1849320y7DLJI.builder());
    }
}
