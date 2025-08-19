package X;

import android.os.Looper;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.discover.absettings.AwemeBriefCacheFix;
import com.ss.android.ugc.aweme.discover.metrics.SearchLivePatchMonitorEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y9S, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y9S {
    public final Map<String, Set<C0Y9T>> LIZ = new HashMap();
    public final Map<String, Aweme> LIZIZ = new HashMap();

    public static void LIZ() {
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            EnsureManager.ensureNotReachHere("awemeObservers operation is only allow on main thread.");
        }
    }

    public final void LIZIZ(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Object tag = itemView.getTag(R.id.bh6);
        if (tag != null) {
            LIZ();
            for (C0Y9T c0y9t : ((C0Y9U) tag).LIZ) {
                Set set = (Set) ((HashMap) this.LIZ).get(c0y9t.LIZ);
                if (set != null) {
                    set.remove(c0y9t);
                }
            }
        }
    }

    public final void LIZLLL(C898520Z6p patchData) {
        String str;
        Intrinsics.checkNotNullParameter(patchData, "patchData");
        LIZ();
        List<Aweme> list = patchData.LIZ;
        if (list != null) {
            for (Aweme aweme : list) {
                if (((Boolean) AwemeBriefCacheFix.LIZ.getValue()).booleanValue()) {
                    AwemeService.LJIJI().LLIIIZ(aweme);
                }
                Set set = (Set) ((HashMap) this.LIZ).get(aweme.fp);
                if (set != null && !set.isEmpty()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("submit patch data, fp: ");
                    sb.append(aweme.fp);
                    C1181120gjT.LIZLLL("PatchDataCenter", StringBuilderCache.release(sb));
                    Iterator it = new ArrayList(set).iterator();
                    while (it.hasNext()) {
                        C0Y9T c0y9t = (C0Y9T) it.next();
                        c0y9t.getClass();
                        c0y9t.LIZIZ.LJI(aweme);
                        Object tag = c0y9t.LIZJ.getTag(R.id.bh6);
                        if (tag != null) {
                            ((C0Y9U) tag).LIZ.remove(c0y9t);
                        }
                    }
                    set.clear();
                    ((HashMap) this.LIZ).remove(aweme.fp);
                } else {
                    if (!aweme.isBrief && (str = aweme.fp) != null) {
                        ((HashMap) this.LIZIZ).put(str, aweme);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("submit patch data, isBrief: ");
                    sb2.append(aweme.isBrief);
                    C1181120gjT.LIZLLL("SearchLiveForLynx", StringBuilderCache.release(sb2));
                }
            }
        }
    }

    public final void LIZJ(View itemView, InterfaceC872350Y3y observer, String str) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (str == null) {
            return;
        }
        LIZ();
        if (itemView instanceof C0Y9B) {
            SearchLivePatchMonitorEvent searchLivePatchMonitorEvent = new SearchLivePatchMonitorEvent();
            searchLivePatchMonitorEvent.LJLJL("register_observer");
            searchLivePatchMonitorEvent.post();
        }
        Object objRemove = ((HashMap) this.LIZIZ).remove(str);
        if (objRemove != null) {
            observer.LJI(objRemove);
            return;
        }
        C0Y9T c0y9t = new C0Y9T(itemView, observer, str);
        HashMap map = (HashMap) this.LIZ;
        Object linkedHashSet = map.get(str);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet();
            map.put(str, linkedHashSet);
        }
        ((Set) linkedHashSet).add(c0y9t);
        Object tag = c0y9t.LIZJ.getTag(R.id.bh6);
        if (tag != null) {
            ((C0Y9U) tag).LIZ.add(c0y9t);
            return;
        }
        View view = c0y9t.LIZJ;
        C0Y9U c0y9u = new C0Y9U();
        c0y9u.LIZ.add(c0y9t);
        view.setTag(R.id.bh6, c0y9u);
    }
}
