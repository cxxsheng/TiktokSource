package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateCardExpGroupStruct;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.08cD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2195808cD {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(List list) {
        Object next;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (TextUtils.equals("exp_life_rate_item_entry_style", ((PoiTagRateCardExpGroupStruct) next).getExpName())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            PoiTagRateCardExpGroupStruct poiTagRateCardExpGroupStruct = (PoiTagRateCardExpGroupStruct) next;
            if (poiTagRateCardExpGroupStruct != null && poiTagRateCardExpGroupStruct.getExpGroup() != 0) {
                return true;
            }
            return false;
        }
        return false;
    }
}
