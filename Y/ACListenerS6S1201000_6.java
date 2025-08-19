package Y;

import X.C08TT;
import X.C0B4F;
import X.C0B6M;
import X.C0XNL;
import X.C2359291HGy;
import X.C288140BAz;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class ACListenerS6S1201000_6 implements View.OnClickListener {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS6S1201000_6 aCListenerS6S1201000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS6S1201000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S1201000_6.class.getName());
            LIZ$0(aCListenerS6S1201000_6, view);
        }
    }

    public static final void onClick$1(ACListenerS6S1201000_6 aCListenerS6S1201000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS6S1201000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS6S1201000_6.class.getName());
            LIZ$1(aCListenerS6S1201000_6, view);
        }
    }

    public static void LIZ$0(ACListenerS6S1201000_6 aCListenerS6S1201000_6, View view) {
        String simpleName;
        aCListenerS6S1201000_6.getClass();
        String keyword = ((C288140BAz) aCListenerS6S1201000_6.l1).LIZ();
        int i = aCListenerS6S1201000_6.i3;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        HashMap map = new HashMap();
        map.put("action_type", "click");
        map.put("search_keyword", keyword);
        map.put("order", String.valueOf(i));
        C2359291HGy.LIZLLL().sendLogWithPrefixCheck("search_history", false, map, new Object[0]);
        C08TT c08tt = ((C0B4F) aCListenerS6S1201000_6.l2).a;
        if (c08tt != null) {
            c08tt.om((C288140BAz) aCListenerS6S1201000_6.l1, aCListenerS6S1201000_6.s0, aCListenerS6S1201000_6.i3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S1201000_6.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ada.LiveSearchSugHistoryViewHolder$bind$1", "com_ss_android_ugc_aweme_discover_adapter_LiveSearchSugHistoryViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS6S1201000_6 aCListenerS6S1201000_6, View view) {
        Map<String, String> mapLIZIZ;
        C08TT c08tt = ((C0B6M) aCListenerS6S1201000_6.l1).a;
        if (c08tt != null) {
            c08tt.om((C288140BAz) aCListenerS6S1201000_6.l2, aCListenerS6S1201000_6.s0, aCListenerS6S1201000_6.i3);
        }
        C0B6M c0b6m = (C0B6M) aCListenerS6S1201000_6.l1;
        String keyword = c0b6m.f;
        String rid = aCListenerS6S1201000_6.s0;
        C288140BAz c288140BAz = c0b6m.c;
        String simpleName = null;
        if (c288140BAz != null) {
            mapLIZIZ = c288140BAz.LIZIZ();
        } else {
            mapLIZIZ = null;
        }
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(rid, "rid");
        HashMap map = new HashMap();
        map.put("raw_query", keyword);
        map.put("query_id", rid);
        map.put("search_position", "live_square");
        map.put("rank", GeckoXAdapter.INVALID_BUCKET_ID);
        if (mapLIZIZ != null) {
            map.putAll(mapLIZIZ);
        }
        C2359291HGy.LIZLLL().sendLogWithPrefixCheck("trending_words_click", false, map, new Object[0]);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS6S1201000_6.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.sea.im.sea.vie.LiveSearchSugViewHolder$bind$1", "com_bytedance_android_live_search_impl_search_viewholder_LiveSearchSugViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS6S1201000_6(Object obj, int i, Object obj2, String str, int i2) {
        this.$t = i2;
        this.l1 = obj;
        this.i3 = i;
        this.l2 = obj2;
        this.s0 = str;
    }
}
