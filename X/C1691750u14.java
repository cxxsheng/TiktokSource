package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.payment.trackevent.AdsPaymentCardStatus;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0u14, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691750u14 extends QViewModel {
    public final MutableLiveData<AdsPaymentCardStatus> a;
    public final MutableLiveData<Boolean> b;
    public final MutableLiveData<Pair<Boolean, String>> c;
    public Map<String, String> d;
    public final MutableLiveData<String> e;
    public final MutableLiveData<Pair<String, String>> f;
    public final Map<String, Function0<Unit>> g;
    public final MutableLiveData<Integer> h;
    public final ConcurrentHashMap<String, Boolean> i;
    public String j;
    public final Map<String, Integer> k;
    public boolean l;

    public C1691750u14() {
        new MutableLiveData();
        this.a = new MutableLiveData<>();
        this.b = new MutableLiveData<>();
        this.c = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
        new MutableLiveData();
        this.f = new MutableLiveData<>();
        this.g = new LinkedHashMap();
        new MutableLiveData();
        this.h = new MutableLiveData<>();
        new MutableLiveData(Boolean.FALSE);
        this.i = new ConcurrentHashMap<>();
        this.k = new LinkedHashMap();
    }

    public final void Yk1(String str, String str2) {
        int iIntValue;
        if (str2 == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        if (this.k.containsKey(strRelease)) {
            Integer num = (Integer) ((LinkedHashMap) this.k).get(strRelease);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            this.k.put(strRelease, Integer.valueOf(iIntValue + 1));
            return;
        }
        this.k.put(strRelease, 1);
    }
}
