package X;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.DividerCard;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Ykp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887400Ykp {
    public final List<InterfaceC887440Ykt> LIZ;

    public C887400Ykp(SearchCommonCard<T> searchCommonCard) {
        ArrayList arrayList = new ArrayList();
        if (searchCommonCard.LJJLIIIJLLLLLLLZ().getEnableBottomDivider()) {
            arrayList.add(new DividerCard(searchCommonCard.LJJLJ()));
        }
        if (searchCommonCard.LJJLIIIJLLLLLLLZ().getEnablePopularCard()) {
            InterfaceC871420Y0j interfaceC871420Y0jLJJZ = searchCommonCard.LJJZ();
            if (interfaceC871420Y0jLJJZ != null) {
                arrayList.add(interfaceC871420Y0jLJJZ);
            }
            Object value = searchCommonCard.h.getValue();
            if (value != null) {
                arrayList.add(value);
            }
        }
        this.LIZ = arrayList;
    }
}
