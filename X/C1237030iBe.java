package X;

import Y.AComparatorS72S0000000_19;
import android.content.Context;
import android.content.Intent;
import com.bytedance.ies.security.traffic.NotifyType;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.squirtle.security.jump.safe.CreditIntentFactory;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iBe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1237030iBe implements InterfaceC1237000iBb {
    public final Intent LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public int LIZLLL;
    public Intent[] LJ;
    public final List<InterfaceC1237040iBf> LJFF;

    @Override // X.InterfaceC1237000iBb
    public final Intent LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1237000iBb
    public final Intent[] LIZLLL() {
        return this.LJ;
    }

    @Override // X.InterfaceC1237000iBb
    public final String LJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1237000iBb
    public final String source() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        this.LIZLLL = 0;
        C1237180iBt jumpResult = LIZIZ(C1237180iBt.LIZJ);
        Iterator<T> it = this.LJFF.iterator();
        while (it.hasNext()) {
            ((InterfaceC1237040iBf) it.next()).LIZIZ(jumpResult, this);
        }
        Intrinsics.checkNotNullParameter(jumpResult, "jumpResult");
        return Intrinsics.areEqual(jumpResult, C1237180iBt.LIZJ);
    }

    public final InterfaceC1237040iBf LJII(int i) {
        if (!this.LJFF.isEmpty() && this.LJFF.size() > i && i >= 0) {
            return this.LJFF.get(i);
        }
        return null;
    }

    @Override // X.InterfaceC1237000iBb
    public final C1237180iBt LIZIZ(AbstractC1237170iBs prev) {
        C1237180iBt c1237180iBtLIZJ;
        Intrinsics.checkNotNullParameter(prev, "prev");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("process index = ");
        sb.append(this.LIZLLL);
        sb.append(" ,interceptor = ");
        sb.append(LJII(this.LIZLLL - 1));
        sb.append(" ,result = ");
        sb.append(prev);
        C1235250i8m.LIZIZ("SQSEC-JumpEventHandler", StringBuilderCache.release(sb));
        C1237180iBt c1237180iBt = C1237180iBt.LIZJ;
        if (Intrinsics.areEqual(prev, c1237180iBt)) {
            int i = this.LIZLLL;
            this.LIZLLL = i + 1;
            InterfaceC1237040iBf interfaceC1237040iBfLJII = LJII(i);
            if (interfaceC1237040iBfLJII != null && (c1237180iBtLIZJ = interfaceC1237040iBfLJII.LIZJ(prev, this)) != null) {
                return c1237180iBtLIZJ;
            }
            return c1237180iBt;
        }
        if (Intrinsics.areEqual(prev, C1237310iC6.LIZJ)) {
            Context topActivity = ActivityStack.getTopActivity();
            if (topActivity == null) {
                topActivity = AppContextManager.INSTANCE.getApplicationContext();
            }
            Intent[] intentArr = this.LJ;
            if (intentArr != null) {
                AtomicInteger atomicInteger = ThreadUtils.LIZ;
                ThreadUtils.LIZIZ(new ALambdaS552S0200000_27(topActivity, intentArr, 5));
            } else {
                TransmitHandler transmitHandler = CreditIntentFactory.LIZ;
                new CreditIntentFactory.CreditIntent(this.LIZ).LIZ(topActivity);
            }
            LIZ("app_relaunch", null, NotifyType.LOSS);
        }
        LJI(prev.LIZ(), null, NotifyType.LOSS);
        if (prev instanceof C1237180iBt) {
            return (C1237180iBt) prev;
        }
        return C1237180iBt.LJFF;
    }

    @Override // X.InterfaceC1237000iBb
    public final void LIZ(String eventName, Map<String, ? extends Object> map, NotifyType notifyType) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(notifyType, "notifyType");
        LJI(eventName, map, notifyType);
    }

    public final void LJI(String str, Map<String, ? extends Object> map, NotifyType notifyType) {
        if (Intrinsics.areEqual(str, "empty")) {
            return;
        }
        if (notifyType == NotifyType.ALL) {
            Iterator<T> it = this.LJFF.iterator();
            while (it.hasNext()) {
                ((InterfaceC1237040iBf) it.next()).LIZ(str, map, this);
            }
            return;
        }
        int i = this.LIZLLL;
        int size = this.LJFF.size() - 1;
        if (i > size || i > size) {
            return;
        }
        while (true) {
            InterfaceC1237040iBf interfaceC1237040iBfLJII = LJII(i);
            if (interfaceC1237040iBfLJII != null) {
                interfaceC1237040iBfLJII.LIZ(str, map, this);
            }
            if (i != size) {
                i++;
            } else {
                return;
            }
        }
    }

    public C1237030iBe(Intent intent, String targetPkg, String source, List<? extends InterfaceC1237040iBf> interceptors) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(targetPkg, "targetPkg");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        this.LIZ = intent;
        this.LIZIZ = targetPkg;
        this.LIZJ = source;
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) interceptors);
        mutableList.add(new InterfaceC1237040iBf() { // from class: X.0iBc
            @Override // X.InterfaceC1237040iBf
            public final void LIZ(String eventName, Map<String, ? extends Object> map, InterfaceC1237000iBb caller) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(caller, "caller");
            }

            @Override // X.InterfaceC1237040iBf
            public final void LIZIZ(C1237180iBt result, InterfaceC1237000iBb caller) {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(caller, "caller");
            }

            @Override // X.InterfaceC1237040iBf
            public final int priority() {
                return 0;
            }

            @Override // X.InterfaceC1237040iBf
            public final C1237180iBt LIZJ(AbstractC1237170iBs prevResult, InterfaceC1237000iBb caller) {
                Intrinsics.checkNotNullParameter(prevResult, "prevResult");
                Intrinsics.checkNotNullParameter(caller, "caller");
                caller.LIZ("check_start", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("start_time", Long.valueOf(System.currentTimeMillis()))), NotifyType.ALL);
                return caller.LIZIZ(prevResult);
            }
        });
        mutableList.add(new InterfaceC1237040iBf() { // from class: X.0iBd
            public static long LIZIZ;

            @Override // X.InterfaceC1237040iBf
            public final void LIZIZ(C1237180iBt result, InterfaceC1237000iBb caller) {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(caller, "caller");
            }

            @Override // X.InterfaceC1237040iBf
            public final int priority() {
                return UserPublishActiveness.INVALID_VALUE;
            }

            @Override // X.InterfaceC1237040iBf
            public final C1237180iBt LIZJ(AbstractC1237170iBs prevResult, InterfaceC1237000iBb caller) {
                long jCurrentTimeMillis;
                Intrinsics.checkNotNullParameter(prevResult, "prevResult");
                Intrinsics.checkNotNullParameter(caller, "caller");
                if (LIZIZ > 0) {
                    jCurrentTimeMillis = System.currentTimeMillis() - LIZIZ;
                } else {
                    jCurrentTimeMillis = -1;
                }
                caller.LIZ("app_launch", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("check_cost_time", Long.valueOf(jCurrentTimeMillis))), NotifyType.ALL);
                C1237180iBt c1237180iBt = C1237180iBt.LIZJ;
                return C1237180iBt.LIZJ;
            }

            @Override // X.InterfaceC1237040iBf
            public final void LIZ(String eventName, Map<String, ? extends Object> map, InterfaceC1237000iBb caller) {
                long jLongValue;
                Long l;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(caller, "caller");
                if (Intrinsics.areEqual(eventName, "check_start")) {
                    Object obj = null;
                    if (map != null) {
                        obj = map.get("start_time");
                    }
                    if ((obj instanceof Long) && (l = (Long) obj) != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    LIZIZ = jLongValue;
                }
            }
        });
        this.LJFF = CollectionsKt___CollectionsKt.sortedWith(mutableList, new AComparatorS72S0000000_19(14));
    }
}
