package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMMsgTabUIOptExp;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yL7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857940yL7 extends AbstractC1864240yVH {
    public static final C1857940yL7 LJ = new C1857940yL7();
    public static int LJFF;

    public C1857940yL7() {
        super(0);
    }

    public final String LJII(int i) {
        if (i == R.layout.__res_0x7f0d1a45) {
            return "IMRipsSessionItemNitaTag";
        }
        if (i != R.layout.__res_0x7f0d1a42) {
            if (i != R.layout.__res_0x7f0d1a47 && i != R.layout.__res_0x7f0d1a48 && i != R.layout.__res_0x7f0d1a46) {
                if (i == C1857950yL8.LIZ()) {
                    return "IMRipsSessionNoticeNitaTag";
                }
                if (i != R.layout.__res_0x7f0d1a42) {
                    if (i == R.layout.__res_0x7f0d1c14) {
                        return "RIPS_SESSION_ACTION_VIEW_STUB_TAG";
                    }
                    if (i == R.layout.__res_0x7f0d192b) {
                        return "RIPS_ITEM_LAYOUT_ACTION_TAG";
                    }
                    if (i == R.layout.__res_0x7f0d1a0d) {
                        return "IM_ITEM_RECO_SESSION_AVA_IMG_TAG";
                    }
                    if (i == R.layout.__res_0x7f0d1a3a) {
                        return "IMRipsSessionNoticeNitaTag";
                    }
                    return null;
                }
                return "IMRipsSessionSimpleNitaTag";
            }
            return "IMRipsNewSessionNitaTag";
        }
        return "IMRipsSessionSimpleNitaTag";
    }

    @Override // X.AbstractC1864240yVH
    public final void LIZLLL(Context activity) {
        int i;
        int iIntValue;
        C1865870yXu preloader = C1865870yXu.LIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(preloader, "preloader");
        if (IMMessageTabBigFontOpt.LIZ()) {
            i = R.layout.__res_0x7f0d1a46;
        } else if (IMMsgTabUIOptExp.LIZ()) {
            i = R.layout.__res_0x7f0d1a48;
        } else {
            i = R.layout.__res_0x7f0d1a47;
        }
        Map<Integer, Integer> mapLJJJJJL = C1754050vdY.LJ().LJJJJJL();
        if (mapLJJJJJL == null) {
            C1865870yXu.LIZIZ(i, activity, 11, "IMRipsNewSessionNitaTag");
            C1865870yXu.LIZIZ(C1857950yL8.LIZ(), activity, 2, "IMRipsSessionNoticeNitaTag");
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = mapLJJJJJL.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Integer num = (Integer) entry.getKey();
            Integer num2 = (Integer) entry.getValue();
            Intrinsics.checkNotNull(num);
            int iLIZIZ = C1857970yLA.LIZIZ(num.intValue());
            if (linkedHashMap.containsKey(Integer.valueOf(iLIZIZ))) {
                Integer numValueOf = Integer.valueOf(iLIZIZ);
                Integer num3 = (Integer) linkedHashMap.get(Integer.valueOf(iLIZIZ));
                if (num3 != null) {
                    int iIntValue2 = num3.intValue();
                    Intrinsics.checkNotNull(num2);
                    iIntValue = iIntValue2 + num2.intValue();
                } else {
                    iIntValue = 0;
                }
                linkedHashMap.put(numValueOf, Integer.valueOf(iIntValue));
            } else {
                linkedHashMap.put(Integer.valueOf(iLIZIZ), num2);
            }
        }
        mapLJJJJJL.entrySet();
        C1857940yL7 c1857940yL7 = LJ;
        Set setEntrySet = linkedHashMap.entrySet();
        c1857940yL7.getClass();
        LJI(activity, "touch", setEntrySet);
    }

    public static void LJI(Context activity, String from, Set entries) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(from, "from");
        Iterator it = entries.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            int iIntValue = ((Number) entry.getKey()).intValue();
            int iIntValue2 = ((Number) entry.getValue()).intValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("yyyyyyyyyyyyyyyyyyyy_preload layoutid = ");
            sb.append(iIntValue);
            sb.append(" preloadc = ");
            sb.append(iIntValue2);
            sb.append(" from = ");
            sb.append(from);
            IMLog.LIZ(StringBuilderCache.release(sb));
            String strLJII = LJ.LJII(iIntValue);
            if (strLJII != null) {
                C1865870yXu.LIZIZ(iIntValue, activity, iIntValue2, strLJII);
            }
        }
    }
}
