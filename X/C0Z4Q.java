package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.cachalot.CachalotEventServiceImpl;
import com.ss.ugc.android.cachalot.core.monitor.CachalotEvent;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderCombinedType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z4Q, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z4Q {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(CachalotEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.LIZIZ.LJIILJJIL(2, 2, "npe");
        C893910YvK c893910YvK = event.LIZLLL;
        if (c893910YvK == null) {
            c893910YvK = new C893910YvK();
            event.LIZLLL = c893910YvK;
        }
        c893910YvK.LIZ = new Exception();
        CachalotEventServiceImpl.LJ().LIZLLL(event);
    }

    public static void LJFF(CachalotEvent event) {
        Long l;
        Intrinsics.checkNotNullParameter(event, "event");
        event.LIZIZ.LJIILJJIL(1, 0, null);
        C0Z4T c0z4t = event.LIZJ;
        if (c0z4t != null && (l = c0z4t.LIZIZ.get("total_duration")) != null) {
            c0z4t.LIZ.put("total_duration", Long.valueOf(System.currentTimeMillis() - l.longValue()));
        }
        CachalotEventServiceImpl.LJ().LIZLLL(event);
    }

    public static void LIZ(CachalotEvent event, CachalotCard card) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(card, "card");
        FeedCardHost host = card.getHost();
        if (host != null) {
            event.LIZIZ.LJIIIIZZ(host.getContext().LIZLLL);
            event.LIZIZ.LJIILIIL(host.getContext().LIZIZ);
            event.LIZIZ.LJIIJJI(host.getAdapterPosition());
            event.LIZIZ.LJIIJ(host.isRefresh() ? 1 : 0);
        }
        LIZIZ(event, card.getRenderCombinedType());
    }

    public static void LIZIZ(CachalotEvent event, RenderCombinedType renderCombinedType) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (renderCombinedType != null) {
            event.LIZIZ.LJIIL(renderCombinedType.getRenderType());
            event.LIZIZ.LJIIIZ(renderCombinedType.getCardType());
            event.LIZIZ.LJIILL(renderCombinedType.getViewType());
        }
    }

    public static void LJ(CachalotEvent event, Throwable th) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(th, "th");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(th);
        sb.append("](");
        sb.append(th.getMessage());
        sb.append(')');
        event.LIZIZ.LJIILJJIL(2, 5, StringBuilderCache.release(sb));
        C893910YvK c893910YvK = event.LIZLLL;
        if (c893910YvK == null) {
            c893910YvK = new C893910YvK();
            event.LIZLLL = c893910YvK;
        }
        c893910YvK.LIZ = th;
        CachalotEventServiceImpl.LJ().LIZLLL(event);
    }

    public static void LJI(CachalotEvent event, Throwable th) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(th, "th");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(th);
        sb.append("](");
        sb.append(th.getMessage());
        sb.append(')');
        event.LIZIZ.LJIILJJIL(2, 3, StringBuilderCache.release(sb));
        C893910YvK c893910YvK = event.LIZLLL;
        if (c893910YvK == null) {
            c893910YvK = new C893910YvK();
            event.LIZLLL = c893910YvK;
        }
        c893910YvK.LIZ = th;
        CachalotEventServiceImpl.LJ().LIZLLL(event);
    }

    public static CachalotEvent LIZJ(String str, String str2, int i) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        C0Z4R c0z4r = new C0Z4R();
        c0z4r.LJIIIIZZ(str2);
        c0z4r.LJIIL(null);
        C0Z4T c0z4t = new C0Z4T();
        c0z4t.LIZIZ.put("total_duration", Long.valueOf(System.currentTimeMillis()));
        return new CachalotEvent(str, c0z4r, c0z4t);
    }
}
