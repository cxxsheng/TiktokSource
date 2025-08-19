package Y;

import X.C0Y4L;
import X.C0YBA;
import X.C1121150fAk;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchLiveDurationMobEvent;
import com.ss.android.ugc.aweme.search.widget.experiment.SearchWidgetObtainWordsTimeoutExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS295S0300000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes15.dex */
public class ACallableS5S0200100_21 implements Callable {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS5S0200100_21 aCallableS5S0200100_21) {
        boolean zPostDelayed;
        List listLIZ = C1121150fAk.LIZ();
        long jLongValue = ((Number) SearchWidgetObtainWordsTimeoutExperiment.LIZ.getValue()).longValue() - (System.currentTimeMillis() - aCallableS5S0200100_21.j2);
        final ALambdaS295S0300000_21 aLambdaS295S0300000_21 = new ALambdaS295S0300000_21((Ref.BooleanRef) aCallableS5S0200100_21.l0, (Ref.BooleanRef) aCallableS5S0200100_21.l1, (Function2<? super List<Word>, ? super SuggestWordResponse, Unit>) listLIZ, (List<Word>) 18);
        if (jLongValue <= 0) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "SearchWidgetNetworkUtils$timeoutTask$2_call");
            zPostDelayed = transmitHandler.post(new Runnable(aLambdaS295S0300000_21) { // from class: X.0Ymx
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS295S0300000_21, "function");
                    this.a = aLambdaS295S0300000_21;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        } else {
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "SearchWidgetNetworkUtils$timeoutTask$2_call");
            zPostDelayed = transmitHandler2.postDelayed(new Runnable(aLambdaS295S0300000_21) { // from class: X.0Ymx
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS295S0300000_21, "function");
                    this.a = aLambdaS295S0300000_21;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            }, jLongValue);
        }
        return Boolean.valueOf(zPostDelayed);
    }

    public static final Object call$0(ACallableS5S0200100_21 aCallableS5S0200100_21) {
        Map<String, Object> mapLIZ;
        String string;
        Map<String, ? extends Object> map;
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        SearchLiveDurationMobEvent searchLiveDurationMobEvent = new SearchLiveDurationMobEvent(((C0YBA) aCallableS5S0200100_21.l0).a.f, (ItemMobParam) aCallableS5S0200100_21.l1);
        searchLiveDurationMobEvent.LJJJLIIL(aCallableS5S0200100_21.j2);
        searchLiveDurationMobEvent.appendExtraParams(((ItemMobParam) aCallableS5S0200100_21.l1).LJJIIJZLJL);
        SearchLiveDurationMobEvent searchLiveDurationMobEvent2 = searchLiveDurationMobEvent;
        searchLiveDurationMobEvent2.LJJLIIJ(Integer.valueOf(((ItemMobParam) aCallableS5S0200100_21.l1).LJIIZILJ));
        C0YBA c0yba = (C0YBA) aCallableS5S0200100_21.l0;
        ItemMobParam itemMobParamLJIIIZ = c0yba.LJIIIZ();
        if (itemMobParamLJIIIZ != null && (map = itemMobParamLJIIIZ.LJJLJ) != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                searchLiveDurationMobEvent2.LIZLLL((String) entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        C0Y4L c0y4l = c0yba.a.s;
        if (c0y4l != null && (mapLIZ = c0y4l.LIZ()) != null) {
            for (Map.Entry<String, Object> entry2 : mapLIZ.entrySet()) {
                String key = entry2.getKey();
                Object value = entry2.getValue();
                if (value != null) {
                    string = value.toString();
                } else {
                    string = null;
                }
                searchLiveDurationMobEvent2.LIZLLL(key, string);
            }
        }
        searchLiveDurationMobEvent2.post();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0003: IPUT (r2 I:long), (r0 I:Y.ACallableS5S0200100_21) (LINE:67239939) Y.ACallableS5S0200100_21.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0005: IPUT (r4 I:java.lang.Object), (r0 I:Y.ACallableS5S0200100_21) (LINE:67239941) Y.ACallableS5S0200100_21.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r1v0, types: [Y.ACallableS5S0200100_21, java.lang.Object] */
    public ACallableS5S0200100_21(long j, long j2, Ref.BooleanRef booleanRef, Function2<? super List<Word>, ? super SuggestWordResponse, Unit> function2) {
        long j3;
        Object obj;
        obj.$t = function2;
        obj.j2 = j3;
        obj.l0 = obj;
        obj.l1 = booleanRef;
        ?? obj2 = new Object();
    }
}
