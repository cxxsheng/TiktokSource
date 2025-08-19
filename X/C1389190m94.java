package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.ug.Log;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.shortvideo.payment.NLEPreviewData;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingViewModelKt;
import com.ss.android.ugc.aweme.shortvideo.payment.TrialTimeType;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* renamed from: X.0m94, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389190m94 extends ViewModel {
    public Pair<Long, Long> D;
    public HashMap<String, String> j;
    public boolean l;
    public NLEPreviewData s;
    public String u;
    public long x;
    public final MutableLiveData<String> a = new MutableLiveData<>();
    public final MutableLiveData<Integer> b = new MutableLiveData<>();
    public final MutableLiveData<String> c = new MutableLiveData<>();
    public final MutableLiveData<String> d = new MutableLiveData<>();
    public final MutableLiveData<String> e = new MutableLiveData<>();
    public long f = -1;
    public final MutableLiveData<String> g = new MutableLiveData<>();
    public final MutableLiveData<C05SO> h = new MutableLiveData<>();
    public final MutableLiveData<List<Long>> i = new MutableLiveData<>();
    public String k = "";

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f3301m = new MutableLiveData<>();
    public final MutableLiveData<List<Integer>> n = new MutableLiveData<>();
    public int o = -1;
    public final MutableLiveData<Integer> p = new MutableLiveData<>();
    public final MutableLiveData<Integer> q = new MutableLiveData<>();
    public TrialTimeType r = TrialTimeType.RECOMMEND;

    /* renamed from: t, reason: collision with root package name */
    public long f3302t = -1;
    public C1389270m9C v = (C1389270m9C) PaymentInfoSettingViewModelKt.LIZ.getValue();
    public C1389270m9C w = (C1389270m9C) PaymentInfoSettingViewModelKt.LIZIZ.getValue();
    public long y = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    public long z = -1;
    public long A = -1;
    public final MutableLiveData<Set<String>> B = new MutableLiveData<>();
    public String C = "";

    public final LongRange Zk1() {
        Pair<Long, Long> pairYk1 = Yk1();
        return new LongRange(pairYk1.getFirst().longValue(), pairYk1.getSecond().longValue());
    }

    public final Pair<Long, Long> Yk1() {
        long jLIZ;
        long jLongValue;
        Pair<Long, Long> pair = this.D;
        if (pair != null) {
            return pair;
        }
        C1389270m9C c1389270m9C = this.v;
        long j = 0;
        if (c1389270m9C != null) {
            jLIZ = C1389280m9D.LIZ(c1389270m9C, Long.valueOf(this.f3302t));
        } else {
            jLIZ = 0;
        }
        C1389270m9C c1389270m9C2 = this.w;
        long j2 = Long.MAX_VALUE;
        if (c1389270m9C2 != null) {
            jLongValue = C1389280m9D.LIZ(c1389270m9C2, Long.valueOf(this.f3302t));
        } else {
            Long lValueOf = Long.valueOf(this.f3302t);
            if (lValueOf.longValue() > 0) {
                jLongValue = lValueOf.longValue();
            } else {
                jLongValue = Long.MAX_VALUE;
            }
        }
        if (jLIZ < jLongValue) {
            j = jLIZ;
            j2 = jLongValue;
        }
        Log.i("PaymentPageRouter", "getTrialTimeLimit min=" + j + " max=" + j2 + " videoDuration=" + this.f3302t);
        Pair<Long, Long> pair2 = new Pair<>(Long.valueOf(j), Long.valueOf(j2));
        this.D = pair2;
        return pair2;
    }

    public final void al1(TrialTimeType trialTimeType) {
        Intrinsics.checkNotNullParameter(trialTimeType, "<set-?>");
        this.r = trialTimeType;
    }

    public final boolean bl1(int i) {
        if (i < 0) {
            return false;
        }
        long j = this.f3302t;
        if (j > 0 && i > j) {
            return false;
        }
        Pair<Long, Long> pairYk1 = Yk1();
        long j2 = i;
        if (j2 < pairYk1.getFirst().longValue() || j2 > pairYk1.getSecond().longValue()) {
            return false;
        }
        return true;
    }
}
