package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.feature.statistic.StatisticConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.feature.statistic.StatisticConfigData;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import org.json.JSONObject;

/* renamed from: X.03Pf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C880003Pf extends AbstractC880303Pi implements ActivityStack.OnAppBackGroundListener {
    public static final C880003Pf c;
    public static long d;
    public static final long e;
    public static final String f;

    @Override // X.AbstractC8318036r
    public final String LJIIIZ() {
        return f;
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        d = System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = d;
        if (j <= 0) {
            return;
        }
        if (jCurrentTimeMillis - j > e) {
            LJIIJJI(jCurrentTimeMillis, true);
        }
        d = -1L;
    }

    static {
        C880003Pf c880003Pf = new C880003Pf();
        c = c880003Pf;
        d = -1L;
        e = ((StatisticConfigData) StatisticConfig.LIZIZ.getValue()).getBackgroundDiff();
        ActivityStack.addAppBackGroundListener(c880003Pf);
        f = "launch_log";
    }

    @Override // X.AbstractC8318036r
    public final void LJIIJ(long j, JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.optInt("is_cold_launch", 0) == 1) {
            LJIIJJI(j, false);
        }
    }

    public static void LJIIJJI(long j, boolean z) {
        C880103Pg.c.getClass();
        long j2 = j / 1000;
        List<Long> list = C880103Pg.f;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (j2 - ((Number) obj).longValue() <= C880103Pg.d) {
                arrayList.add(obj);
            }
        }
        final List<Long> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        mutableList.add(Long.valueOf(j2));
        CollectionsKt__MutableCollectionsJVMKt.sort(mutableList);
        C880103Pg.f = mutableList;
        SequenceWorkThread.LIZ(new Runnable() { // from class: X.03Ph
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int size = mutableList.size();
                String[] strArr = new String[size];
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    strArr[i2] = "";
                }
                for (Object obj2 : mutableList) {
                    int i3 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    strArr[i] = String.valueOf(((Number) obj2).longValue());
                    i = i3;
                }
                C880103Pg.e.storeStringArray("session_time", strArr);
            }
        });
        if (z) {
            C879603Pb.LIZIZ = C879603Pb.LIZ;
            C879603Pb.LIZ = new JSONObject();
            SequenceWorkThread.LIZ(new Runnable() { // from class: X.03Pe
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C879603Pb.LIZLLL.clear();
                }
            });
        }
    }
}
