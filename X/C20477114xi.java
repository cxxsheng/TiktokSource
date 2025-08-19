package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterTimerStatus;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.14xi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20477114xi implements InterfaceC1153600g15, InterfaceC1153570g12 {
    public final ConcurrentLinkedQueue<String> a = new ConcurrentLinkedQueue<>();
    public final ConcurrentLinkedQueue<String> b = new ConcurrentLinkedQueue<>();
    public final List<String> c;
    public final List<String> d;
    public boolean e;
    public final C20473914xC f;
    public final C20476814xf g;

    public final void LIZLLL() {
        List<String> list;
        Map<String, List<String>> mapLIZLLL;
        if (this.a.isEmpty()) {
            LuckyDogLogger.i("LuckyCounterTimerHelper", "updateAndCheck: mRunningActions is empty and stop LuckyCountDownTimer");
            this.g.LIZJ(LuckyCounterTimerStatus.TIMER_STOP);
            return;
        }
        Iterator<String> it = this.a.iterator();
        if (it.hasNext()) {
            String next = it.next();
            C1234470i7W c1234470i7WLIZJ = this.f.LIZJ();
            if (c1234470i7WLIZJ != null && (mapLIZLLL = c1234470i7WLIZJ.LIZLLL()) != null) {
                list = mapLIZLLL.get(next);
            } else {
                list = null;
            }
            if (list == null) {
                if (!this.e) {
                    this.e = true;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateAndCheck: rule is null, and action = ");
                sb.append(next);
                sb.append(", start LuckyCountDownTimer");
                LuckyDogLogger.i("LuckyCounterTimerHelper", StringBuilderCache.release(sb));
                this.g.LIZJ(LuckyCounterTimerStatus.TIMER_START);
                return;
            }
            Iterator<String> it2 = list.iterator();
            while (it2.hasNext()) {
                if (!this.b.contains(it2.next())) {
                    this.g.LIZJ(LuckyCounterTimerStatus.TIMER_STOP);
                    return;
                }
            }
            if (!this.e) {
                this.e = true;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateAndCheck: rule is all match, and action = ");
            sb2.append(next);
            sb2.append(", start LuckyCountDownTimer");
            LuckyDogLogger.i("LuckyCounterTimerHelper", StringBuilderCache.release(sb2));
            this.g.LIZJ(LuckyCounterTimerStatus.TIMER_START);
            return;
        }
        this.g.LIZJ(LuckyCounterTimerStatus.TIMER_STOP);
    }

    @Override // X.InterfaceC1153570g12
    public final void LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopTiming: action: ");
        sb.append(str);
        sb.append(", mRunningActions: ");
        sb.append(this.a);
        sb.append(", actions: ");
        sb.append(this.c);
        LuckyDogLogger.i("LuckyCounterTimerHelper", StringBuilderCache.release(sb));
        this.a.remove(str);
        LIZLLL();
    }

    @Override // X.InterfaceC1153600g15
    public final void LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disMatchRule: rule: ");
        sb.append(str);
        sb.append(", mMatchRules: ");
        sb.append(this.b);
        sb.append(", rules: ");
        sb.append(this.d);
        LuckyDogLogger.i("LuckyCounterTimerHelper", StringBuilderCache.release(sb));
        this.b.remove(str);
        LIZLLL();
    }

    @Override // X.InterfaceC1153600g15
    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("matchRule: rule: ");
        sb.append(str);
        sb.append(", mMatchRules: ");
        sb.append(this.b);
        sb.append(", rules: ");
        sb.append(this.d);
        LuckyDogLogger.i("LuckyCounterTimerHelper", StringBuilderCache.release(sb));
        List<String> list = this.d;
        if (list != null && list.contains(str) && !this.b.contains(str)) {
            this.b.add(str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateAndCheck, matchRule: rule: ");
            sb2.append(str);
            sb2.append(", mMatchRules: ");
            sb2.append(this.b);
            sb2.append(", rules: ");
            sb2.append(this.d);
            LuckyDogLogger.i("LuckyCounterTimerHelper", StringBuilderCache.release(sb2));
            LIZLLL();
        }
    }

    @Override // X.InterfaceC1153570g12
    public final void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTiming: action: ");
        sb.append(str);
        sb.append(", mRunningActions: ");
        sb.append(this.a);
        sb.append(", actions: ");
        sb.append(this.c);
        LuckyDogLogger.i("LuckyCounterTimerHelper", StringBuilderCache.release(sb));
        List<String> list = this.c;
        if (list != null && list.contains(str) && !this.a.contains(str)) {
            this.a.add(str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateAndCheck, startTiming: action: ");
            sb2.append(str);
            sb2.append(", mRunningActions: ");
            sb2.append(this.a);
            sb2.append(", actions: ");
            sb2.append(this.c);
            LuckyDogLogger.i("LuckyCounterTimerHelper", StringBuilderCache.release(sb2));
            LIZLLL();
        }
    }

    public C20477114xi(C20473914xC c20473914xC, C20476814xf c20476814xf) {
        List<String> listLIZ;
        this.f = c20473914xC;
        this.g = c20476814xf;
        C1234470i7W c1234470i7WLIZJ = c20473914xC.LIZJ();
        if (c1234470i7WLIZJ != null) {
            listLIZ = c1234470i7WLIZJ.LIZ();
        } else {
            listLIZ = null;
        }
        this.c = listLIZ;
        if (listLIZ != null) {
            for (String str : ((InterfaceC1153560g11) C1127650fLE.LIZ(InterfaceC1153560g11.class)).LIZLLL(this, listLIZ)) {
                if (!this.a.contains(str)) {
                    this.a.add(str);
                }
            }
        }
        C1234470i7W c1234470i7WLIZJ2 = this.f.LIZJ();
        Map<String, List<String>> mapLIZLLL = c1234470i7WLIZJ2 != null ? c1234470i7WLIZJ2.LIZLLL() : null;
        HashSet hashSet = new HashSet();
        if (mapLIZLLL != null) {
            Iterator<Map.Entry<String, List<String>>> it = mapLIZLLL.entrySet().iterator();
            while (it.hasNext()) {
                List<String> value = it.next().getValue();
                if (value != null) {
                    hashSet.addAll(value);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Collection<kotlin.String>");
                }
            }
        }
        List<String> list = CollectionsKt___CollectionsKt.toList(hashSet);
        this.d = list;
        if (list != null && list.size() > 0) {
            this.b.addAll(((InterfaceC20477614xn) C1127650fLE.LIZ(InterfaceC20477614xn.class)).LIZJ(this, list));
        }
        LuckyDogLogger.i("LuckyCounterTimerHelper", "init and updateAndCheck");
        LIZLLL();
    }
}
