package X;

import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.RouterType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0qif, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565020qif {
    public static final C1565020qif LIZ = new C1565020qif();
    public static final List<InterfaceC1565080qil> LIZIZ = new ArrayList();
    public static C1565010qie LIZJ;

    public static void LIZJ(InterfaceC1565080qil routerListener) {
        Intrinsics.checkNotNullParameter(routerListener, "routerListener");
        ArrayList arrayList = (ArrayList) LIZIZ;
        if (!arrayList.contains(routerListener)) {
            arrayList.add(routerListener);
        }
    }

    public static void LIZ(final C1554520qRj params, final String handler) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(handler, "handler");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0qih
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<InterfaceC1565080qil> list = C1565020qif.LIZIZ;
                C1554520qRj c1554520qRj = params;
                String str = handler;
                Iterator<InterfaceC1565080qil> it = list.iterator();
                while (it.hasNext()) {
                    it.next().LIZLLL(c1554520qRj, str);
                }
            }
        });
        C1565010qie c1565010qie = LIZJ;
        if (c1565010qie != null) {
            ThreadUtils.LIZ(c1565010qie.LIZIZ);
            ThreadUtils.LIZJ(5000L, c1565010qie.LIZIZ);
            c1565010qie.LJ = handler;
        }
    }

    public static void LIZIZ(String str, RouterType routerType, Map map) {
        Intrinsics.checkNotNullParameter(routerType, "routerType");
        C1565010qie c1565010qie = LIZJ;
        if (c1565010qie != null && c1565010qie.LJFF) {
            c1565010qie.LJFF = false;
            C1554520qRj c1554520qRj = c1565010qie.LIZ;
            if (c1554520qRj != null) {
                String strValueOf = String.valueOf(c1554520qRj.LIZ.LIZIZ);
                String str2 = c1554520qRj.LIZ.LJIJJ;
                if (str != null) {
                    if ((Intrinsics.areEqual(str, strValueOf) || Intrinsics.areEqual(str, str2)) && c1565010qie.LIZJ > 0) {
                        ThreadUtils.LIZ(c1565010qie.LIZIZ);
                        C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("draw_ad", "ad_page_open_success", strValueOf, c1554520qRj.LIZ.LIZJ, null, null);
                        c19818112ZcLIZ.LIZJ(Long.valueOf(System.currentTimeMillis() - RangesKt___RangesKt.coerceAtMost(c1565010qie.LIZLLL, c1565010qie.LIZJ)), "router_duration");
                        c19818112ZcLIZ.LIZJ(routerType.getType(), "router_type");
                        c19818112ZcLIZ.LIZJ(c1565010qie.LJ, "handler_name");
                        c19818112ZcLIZ.LIZJ(Long.valueOf(c1565010qie.LIZLLL), "click_time");
                        c19818112ZcLIZ.LIZ(map);
                        c19818112ZcLIZ.LJIIIZ();
                    }
                }
            }
        }
    }
}
