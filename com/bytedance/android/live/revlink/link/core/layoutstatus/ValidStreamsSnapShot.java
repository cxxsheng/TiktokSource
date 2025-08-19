package com.bytedance.android.live.revlink.link.core.layoutstatus;

import X.C0ZSE;
import X.C14P6;
import X.C20978116wK;
import X.C21223317um;
import X.InterfaceC20873116fO;
import X.InterfaceC20978916wS;
import X.InterfaceC20979516wY;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ValidStreamsSnapShot implements InterfaceC20978916wS<Map<String, ? extends C14P6>> {
    public final InterfaceC20873116fO a;
    public final InterfaceC20979516wY b;
    public final CompositeDisposable c;
    public Map<String, C14P6> d;

    @Override // X.InterfaceC20978916wS
    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attach with validStream: ");
        sb.append(this.d);
        C21223317um.LIZJ(4, "ValidStreamsSnapShot", StringBuilderCache.release(sb), null);
        DisposableKt.bind(C0ZSE.LIZ(this.a.Ic1(), new ValidStreamsSnapShot$attach$1(this)), this.c);
    }

    @Override // X.InterfaceC20978916wS
    public final void detach() {
        this.c.clear();
        this.d = MapsKt__MapsKt.emptyMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attach with validStream: ");
        sb.append(this.d);
        C21223317um.LIZJ(4, "ValidStreamsSnapShot", StringBuilderCache.release(sb), null);
    }

    public ValidStreamsSnapShot(InterfaceC20873116fO rtcDataContext, C20978116wK context) {
        Intrinsics.checkNotNullParameter(rtcDataContext, "rtcDataContext");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = rtcDataContext;
        this.b = context;
        this.c = new CompositeDisposable();
        this.d = MapsKt__MapsKt.emptyMap();
    }

    public final boolean LIZ(Map<String, C14P6> map, Map<String, C14P6> map2) {
        if (map == null && map2 == null) {
            return true;
        }
        if (map == null || map2 == null || map.size() != map2.size()) {
            return false;
        }
        Iterator<T> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!map2.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }
}
