package X;

import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ANX, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ANX {
    public static int LIZ;

    @JvmStatic
    public static final boolean LIZJ(long j) {
        if (j >= LIZ) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final List<EffectPointModel> LJ(long j, long j2) {
        ArrayList arrayList = new ArrayList();
        EffectPointModel effectPointModel = new EffectPointModel();
        effectPointModel.setUiStartPoint((int) j);
        effectPointModel.setUiEndPoint((int) j2);
        arrayList.add(effectPointModel);
        return arrayList;
    }

    @JvmStatic
    public static final C714970RuO LIZLLL(int i, EffectPointModel effectPointModel) {
        if (effectPointModel == null) {
            return null;
        }
        long endPoint = effectPointModel.getEndPoint();
        long startPoint = effectPointModel.getStartPoint();
        String key = effectPointModel.getKey();
        if (Math.abs(startPoint - endPoint) < 1000) {
            long jMax = Math.max(1000L, i / 5);
            long j = i;
            if (startPoint + jMax > j) {
                startPoint = j - jMax;
            }
            endPoint = jMax + startPoint;
        }
        return C714970RuO.LJIIIIZZ(startPoint, endPoint, key);
    }

    @JvmStatic
    public static final boolean LIZIZ(ViewPager pager, PagerAdapter adapter, boolean z) {
        Intrinsics.checkNotNullParameter(pager, "pager");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (pager.getCurrentItem() == adapter.getCount() - 1 && z) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final Pair<Long, Long> LIZ(String key, C1ANW recorder, C0S1H c0s1h) {
        long jLongValue;
        Long l;
        Long l2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        long jMax = 0;
        if (c0s1h == null) {
            return new Pair<>(0L, 0L);
        }
        int iLJJJJLI = c0s1h.LJJJJLI(c0s1h.getCurPosition());
        if (recorder.LJFF && (l2 = (Long) ((LinkedHashMap) recorder.LIZLLL).get(key)) != null && l2.longValue() > 0) {
            Long l3 = (Long) ((LinkedHashMap) recorder.LIZLLL).get(key);
            if (l3 != null) {
                jLongValue = l3.longValue();
            } else {
                jLongValue = 0;
            }
        } else {
            jLongValue = iLJJJJLI;
        }
        int iLJJJJI = c0s1h.LJJJJI();
        if (recorder.LJFF && (l = (Long) ((LinkedHashMap) recorder.LJ).get(key)) != null && l.longValue() > 0) {
            Long l4 = (Long) ((LinkedHashMap) recorder.LJ).get(key);
            if (l4 != null) {
                jMax = l4.longValue();
            }
        } else {
            jMax = Math.max(iLJJJJI / 5, 1000L);
        }
        long j = iLJJJJI;
        if (j - jLongValue < jMax) {
            jLongValue = j - jMax;
        }
        recorder.LIZLLL.put(key, Long.valueOf(jLongValue));
        recorder.LJ.put(key, Long.valueOf(jMax));
        return new Pair<>(Long.valueOf(jLongValue), Long.valueOf(jLongValue + jMax));
    }
}
