package com.bytedance.android.livesdk.dslservice.util;

import X.C06MW;
import X.C1614110rzq;
import X.C1G0L;
import X.C1G0M;
import X.C1G0N;
import X.C1G0O;
import X.C1G0P;
import X.C2323751Fqs;
import X.C955860as9;
import X.C956230ask;
import X.InterfaceC1603630riw;
import X.InterfaceC1702406ep;
import X.InterfaceC956410at2;
import Y.AConsumerS137S0100000_50;
import android.view.ViewGroup;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.dsl.util.DSLLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.room.dsl.BackendDsls;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS1032S0100000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class DSLTemplateCenter implements C06MW {
    public static final ConcurrentHashMap<String, C1G0M> LJ = new ConcurrentHashMap<>();
    public final DataCenter LIZ;
    public final CompositeDisposable LIZIZ;
    public final HashMap<String, C1G0L> LIZJ;
    public final Vector<C1G0N> LIZLLL;

    @Override // X.C06MW
    public final void onClear() {
        this.LIZIZ.clear();
    }

    @Override // X.C06MW
    public final void LIZIZ() {
        InterfaceC1603630riw interfaceC1603630riwLIZ = C1614110rzq.LIZ(this.LIZ);
        if (interfaceC1603630riwLIZ != null) {
            interfaceC1603630riwLIZ.LIZ(DataCenterMiddlewareExKt.middlewareRoom(this.LIZ).getId(), this.LIZ, BackendDsls.class, AFLambdaS348S0000000_50.get$arr$(230), new ALambdaS1032S0100000_50(this, 0), this.LIZIZ);
        }
    }

    public DSLTemplateCenter(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LIZIZ = compositeDisposable;
        this.LIZJ = new HashMap<>();
        this.LIZLLL = new Vector<>();
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C1G0P.class).subscribe(new AConsumerS137S0100000_50((Function1) AFLambdaS410S0000000_50.get$arr$(21), 10), new AConsumerS137S0100000_50((Function1) AFLambdaS383S0000000_25.get$arr$(116), 10)), compositeDisposable);
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C1G0O.class).subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(this, 48), 10), new AConsumerS137S0100000_50((Function1) AFLambdaS383S0000000_25.get$arr$(117), 10)), compositeDisposable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.1Fqs] */
    public final void LIZLLL(C1G0M data) {
        C2323751Fqs c2323751Fqs;
        String str;
        ?? r0;
        Intrinsics.checkNotNullParameter(data, "data");
        C1G0L c1g0l = this.LIZJ.get(data.LIZJ);
        String str2 = "";
        if (c1g0l != null) {
            Lazy lazy = DSLLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LoadTemplate2 ");
            sb.append(data.LIZJ);
            sb.append(' ');
            C956230ask c956230ask = data.LIZ;
            if (c956230ask != null && (r0 = c956230ask.LIZ) != 0) {
                str2 = r0;
            }
            sb.append((Object) str2);
            DSLLog.LIZ(StringBuilderCache.release(sb));
            LIZJ(data, c1g0l);
            return;
        }
        Lazy lazy2 = DSLLog.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("LoadTemplate delay ");
        sb2.append(data.LIZJ);
        sb2.append(' ');
        C956230ask c956230ask2 = data.LIZ;
        if (c956230ask2 != null && (c2323751Fqs = c956230ask2.LIZ) != null && (str = c2323751Fqs.LIZ) != null) {
            str2 = str;
        }
        sb2.append(str2);
        DSLLog.LIZ(StringBuilderCache.release(sb2));
        this.LIZLLL.add(new C1G0N(data));
    }

    @Override // X.C06MW
    public final void LIZ(String containerName, C1G0L viewContainer) {
        C1G0N next;
        Object obj;
        Intrinsics.checkNotNullParameter(containerName, "containerName");
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        this.LIZJ.put(containerName, viewContainer);
        Lazy lazy = DSLLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DSLContainerAdded: ");
        sb.append(containerName);
        DSLLog.LIZ(StringBuilderCache.release(sb));
        Iterator<C1G0N> it = this.LIZLLL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZ.LIZJ, containerName)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1G0N c1g0n = next;
        if (c1g0n != null) {
            this.LIZLLL.remove(c1g0n);
            Lazy lazy2 = DSLLog.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LoadTemplate1 ");
            sb2.append(containerName);
            sb2.append(' ');
            C956230ask c956230ask = c1g0n.LIZ.LIZ;
            if (c956230ask == null || (obj = c956230ask.LIZ) == null) {
                obj = "";
            }
            sb2.append(obj);
            DSLLog.LIZ(StringBuilderCache.release(sb2));
            LIZJ(c1g0n.LIZ, viewContainer);
        }
    }

    public final void LIZJ(C1G0M c1g0m, C1G0L c1g0l) {
        InterfaceC1702406ep<InterfaceC956410at2> interfaceC1702406epIa;
        InterfaceC956410at2 value;
        if (c1g0l.LIZLLL() == 1) {
            c1g0l.LJ();
            C956230ask c956230ask = c1g0m.LIZ;
            ViewGroup viewGroupLIZIZ = c1g0l.LIZIZ();
            if (c956230ask != null && viewGroupLIZIZ != null) {
                Lazy lazy = DSLLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load dsl ");
                sb.append(c956230ask.LIZ.LIZ);
                DSLLog.LIZ(StringBuilderCache.release(sb));
                InterfaceC1603630riw interfaceC1603630riwLIZ = C1614110rzq.LIZ(this.LIZ);
                if (interfaceC1603630riwLIZ != null && (interfaceC1702406epIa = interfaceC1603630riwLIZ.Ia()) != null && (value = interfaceC1702406epIa.getValue()) != null) {
                    value.LJ(c956230ask, c1g0m.LIZIZ, viewGroupLIZIZ, new C955860as9() { // from class: X.0sHo
                        {
                            this.LIZIZ = true;
                        }
                    }, null);
                }
                c1g0l.LIZ();
                return;
            }
            return;
        }
        C956230ask c956230ask2 = c1g0m.LIZ;
        if (c956230ask2 == null) {
            return;
        }
        DSLLog.LIZ("load dsl by container self");
        c1g0l.LIZJ(c956230ask2, c1g0m.LIZIZ);
    }
}
