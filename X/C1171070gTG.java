package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.commodity.marketing.MarketingRitServiceImpl;
import com.ss.android.ugc.aweme.discover.commodity.marketing.service.MarketingRitService;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0gTG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1171070gTG {
    public static final Map<Integer, MarketingRitService> LIZ = new LinkedHashMap();
    public static final LinkedList<Integer> LIZIZ = new LinkedList<>();

    @JvmStatic
    public static final MarketingRitService LIZJ() {
        int iIntValue;
        Integer numPeekLast = LIZIZ.peekLast();
        if (numPeekLast != null) {
            iIntValue = numPeekLast.intValue();
        } else {
            iIntValue = 0;
        }
        return (MarketingRitService) ((LinkedHashMap) LIZ).get(Integer.valueOf(iIntValue));
    }

    @JvmStatic
    public static final MarketingRitService LIZIZ(Fragment fragment) {
        if (fragment == null) {
            return null;
        }
        return (MarketingRitService) ((LinkedHashMap) LIZ).get(Integer.valueOf(fragment.hashCode()));
    }

    @JvmStatic
    public static final void LIZ(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        LIZ.put(Integer.valueOf(fragment.hashCode()), new MarketingRitServiceImpl());
        LIZIZ.addLast(Integer.valueOf(fragment.hashCode()));
    }

    @JvmStatic
    public static final void LIZLLL(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        MarketingRitService marketingRitServiceRemove = LIZ.remove(Integer.valueOf(fragment.hashCode()));
        if (marketingRitServiceRemove != null) {
            marketingRitServiceRemove.release();
        }
        LinkedList<Integer> linkedList = LIZIZ;
        Integer numPeekLast = linkedList.peekLast();
        int iHashCode = fragment.hashCode();
        if (numPeekLast != null && numPeekLast.intValue() == iHashCode) {
            linkedList.pollLast();
        } else {
            if (!linkedList.contains(Integer.valueOf(fragment.hashCode()))) {
                return;
            }
            linkedList.remove(Integer.valueOf(fragment.hashCode()));
        }
    }
}
