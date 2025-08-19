package X;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPanelPreloadView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0swp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650680swp {
    public final LayoutInflater LIZ;
    public final FrameLayout LIZIZ;
    public final List<Pair<GiftPanelPreloadView, Integer>> LIZJ = new ArrayList();
    public final /* synthetic */ C1650700swr LIZLLL;

    public final void LIZIZ() throws Throwable {
        int size;
        FrameLayout frameLayout;
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            GiftPanelPreloadView viewInfo = (GiftPanelPreloadView) pair.getFirst();
            int iIntValue = ((Number) pair.getSecond()).intValue();
            C1650700swr c1650700swr = this.LIZLLL;
            c1650700swr.getClass();
            Intrinsics.checkNotNullParameter(viewInfo, "viewInfo");
            LinkedList<View> linkedList = c1650700swr.LIZIZ.get(viewInfo);
            if (linkedList != null) {
                size = linkedList.size();
            } else {
                size = 0;
            }
            if (size < viewInfo.getMaxCount()) {
                int iMin = Math.min(iIntValue, viewInfo.getMaxCount() - size);
                int i = 1;
                if (1 <= iMin) {
                    while (true) {
                        if (viewInfo.getHasParent()) {
                            frameLayout = this.LIZIZ;
                        } else {
                            frameLayout = null;
                        }
                        try {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.LIZ, viewInfo.getLayoutId(), frameLayout, false);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            LIZJ(viewInfo, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.pre1.new27.GiftAsyncInflater$InflateTransaction", "com11", "java/lang/Exception", ProfileManager.VERSION);
                            C21223317um.LIZIZ("ttlive_gift_preload_new", "inflate view for " + viewInfo + " failed", e);
                        }
                        if (i != iMin) {
                            i++;
                        }
                    }
                }
            }
        }
    }

    public C1650680swp(C1650700swr c1650700swr) {
        this.LIZLLL = c1650700swr;
        this.LIZ = LayoutInflater.from(c1650700swr.LIZ).cloneInContext(c1650700swr.LIZ);
        this.LIZIZ = new FrameLayout(c1650700swr.LIZ);
    }

    public final void LIZ(GiftPanelPreloadView target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        ((ArrayList) this.LIZJ).add(TuplesKt.to(target, Integer.valueOf(i)));
    }

    public final void LIZJ(GiftPanelPreloadView giftPanelPreloadView, View view) {
        LinkedList<View> linkedList = this.LIZLLL.LIZIZ.get(giftPanelPreloadView);
        if (linkedList != null) {
            if (linkedList.size() >= giftPanelPreloadView.getMaxCount()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(giftPanelPreloadView);
                sb.append(" cache is full, count=");
                sb.append(linkedList.size());
                C21223317um.LIZLLL("ttlive_gift_preload_new", StringBuilderCache.release(sb));
                return;
            }
            linkedList.add(view);
            return;
        }
        ConcurrentHashMap<GiftPanelPreloadView, LinkedList<View>> concurrentHashMap = this.LIZLLL.LIZIZ;
        LinkedList<View> linkedList2 = new LinkedList<>();
        linkedList2.offer(view);
        concurrentHashMap.put(giftPanelPreloadView, linkedList2);
    }
}
