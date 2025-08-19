package X;

import com.bytedance.android.shopping.api.mall.categorytab.ability.EnterPageType;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0N7g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC592930N7g implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0N6A a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ EnterPageType d;

    public RunnableC592930N7g(C0N6A c0n6a, int i, int i2, EnterPageType enterPageType) {
        this.a = c0n6a;
        this.b = i;
        this.c = i2;
        this.d = enterPageType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        MallCategoryTab mallCategoryTab;
        String tabId;
        long jCurrentTimeMillis;
        int i;
        int i2;
        boolean z;
        boolean z2;
        String tabId2;
        Long l;
        C0N6A c0n6a = this.a;
        int i3 = this.b;
        int i4 = this.c;
        EnterPageType enterPageType = this.d;
        try {
            List<MallCategoryTab> list = c0n6a.LIZIZ.LJII.LIZ;
            MallCategoryTab mallCategoryTab2 = null;
            if (list != null) {
                mallCategoryTab = (MallCategoryTab) CollectionsKt___CollectionsKt.getOrNull(list, i3);
            } else {
                mallCategoryTab = null;
            }
            String str = "";
            if (mallCategoryTab == null || (tabId = mallCategoryTab.getTabId()) == null) {
                tabId = "";
            }
            if (list != null) {
                mallCategoryTab2 = (MallCategoryTab) CollectionsKt___CollectionsKt.getOrNull(list, i4);
            }
            C593050N7s c593050N7s = (C593050N7s) ((C592960N7j) c0n6a.LJ.getValue()).h.get((Object) tabId);
            boolean z3 = true;
            if (tabId.length() > 0 && (l = (Long) ((LinkedHashMap) c0n6a.LIZLLL).get(tabId)) != null) {
                jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
            } else {
                jCurrentTimeMillis = 0;
            }
            Pair[] pairArr = new Pair[11];
            pairArr[0] = TuplesKt.to("source", enterPageType.getType());
            pairArr[1] = TuplesKt.to("tab_id", tabId);
            pairArr[2] = TuplesKt.to("index", Integer.valueOf(i3));
            if (mallCategoryTab2 != null && (tabId2 = mallCategoryTab2.getTabId()) != null) {
                str = tabId2;
            }
            pairArr[3] = TuplesKt.to("to_tab_id", str);
            pairArr[4] = TuplesKt.to("to_tab_index", Integer.valueOf(i4));
            if (c593050N7s != null) {
                i = c593050N7s.LIZ;
            } else {
                i = 0;
            }
            pairArr[5] = TuplesKt.to("is_heterization", Integer.valueOf(i));
            if (c593050N7s != null) {
                i2 = c593050N7s.LIZIZ;
            } else {
                i2 = 0;
            }
            pairArr[6] = TuplesKt.to("is_animation", Integer.valueOf(i2));
            if (c593050N7s != null && c593050N7s.LIZJ) {
                z = true;
            } else {
                z = false;
            }
            pairArr[7] = TuplesKt.to("is_avatar", Boolean.valueOf(z));
            if (c593050N7s != null && c593050N7s.LIZLLL) {
                z2 = true;
            } else {
                z2 = false;
            }
            pairArr[8] = TuplesKt.to("is_bubble", Boolean.valueOf(z2));
            if (c593050N7s == null || !c593050N7s.LJ) {
                z3 = false;
            }
            pairArr[9] = TuplesKt.to("is_reddot", Boolean.valueOf(z3));
            pairArr[10] = TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis));
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            Map mapLIZ = c0n6a.LIZ(i3);
            if (mapLIZ != null) {
                for (Map.Entry entry : mapLIZ.entrySet()) {
                    Object value = entry.getValue();
                    if (value != null) {
                        mapMutableMapOf.put(entry.getKey(), value);
                    }
                }
            }
            c0n6a.LIZ.LIZ("leave_mall_biz_tab_channel", mapMutableMapOf, false);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.ev.ECategoryTabTracker$leaveMallBizTabChannel$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            Result.m1866constructorimpl(ResultKt.createFailure(e));
        }
    }
}
