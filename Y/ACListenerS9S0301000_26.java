package Y;

import X.C0XNL;
import X.C1164810gJA;
import X.C1165070gJa;
import X.C1165130gJg;
import X.C1166270gLW;
import X.C1166280gLX;
import X.C1166300gLZ;
import X.C1168140gOX;
import X.C1180130ghs;
import X.C1180140ght;
import X.C1180150ghu;
import X.C1180160ghv;
import X.InterfaceC1179700ghB;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ACListenerS9S0301000_26 implements View.OnClickListener {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS9S0301000_26 aCListenerS9S0301000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS9S0301000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0301000_26.class.getName());
            LIZ$0(aCListenerS9S0301000_26, view);
        }
    }

    public static final void onClick$1(ACListenerS9S0301000_26 aCListenerS9S0301000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS9S0301000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0301000_26.class.getName());
            LIZ$1(aCListenerS9S0301000_26, view);
        }
    }

    public static final void onClick$2(ACListenerS9S0301000_26 aCListenerS9S0301000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS9S0301000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0301000_26.class.getName());
            LIZ$2(aCListenerS9S0301000_26, view);
        }
    }

    public static void LIZ$1(ACListenerS9S0301000_26 aCListenerS9S0301000_26, View view) {
        String simpleName = null;
        if (((List) aCListenerS9S0301000_26.l0).get(aCListenerS9S0301000_26.i3) instanceof GuideSearchWord) {
            InterfaceC1179700ghB interfaceC1179700ghB = ((C1180140ght) aCListenerS9S0301000_26.l1).n;
            if (interfaceC1179700ghB != null) {
                Object obj = ((List) aCListenerS9S0301000_26.l0).get(aCListenerS9S0301000_26.i3);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.model.GuideSearchWord");
                interfaceC1179700ghB.Cl((GuideSearchWord) obj, null, null);
            }
            C1180140ght c1180140ght = (C1180140ght) aCListenerS9S0301000_26.l1;
            GuideSearchWord word = ((C1180150ghu) ((RecyclerView.ViewHolder) aCListenerS9S0301000_26.l2)).i2();
            int i = ((C1180150ghu) ((RecyclerView.ViewHolder) aCListenerS9S0301000_26.l2)).q;
            c1180140ght.getClass();
            Intrinsics.checkNotNullParameter(word, "word");
            Task.callInBackground(new ACallableS31S0201000_26(i, c1180140ght, word, 5));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0301000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.gui3.ada.CommodityGuideSearchV2RycAdapter$bindNormalView$1$1", "com_ss_android_ugc_aweme_discover_commodity_holder_guidesearch_adapter_CommodityGuideSearchV2RycAdapter$bindNormalView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS9S0301000_26 aCListenerS9S0301000_26, View view) {
        String simpleName = null;
        if (((List) aCListenerS9S0301000_26.l0).get(aCListenerS9S0301000_26.i3) instanceof GuideSearchWord) {
            InterfaceC1179700ghB interfaceC1179700ghB = ((C1180130ghs) aCListenerS9S0301000_26.l1).o;
            if (interfaceC1179700ghB != null) {
                Object obj = ((List) aCListenerS9S0301000_26.l0).get(aCListenerS9S0301000_26.i3);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.model.GuideSearchWord");
                interfaceC1179700ghB.Cl((GuideSearchWord) obj, null, null);
            }
            C1180130ghs c1180130ghs = (C1180130ghs) aCListenerS9S0301000_26.l1;
            GuideSearchWord word = ((C1180160ghv) ((RecyclerView.ViewHolder) aCListenerS9S0301000_26.l2)).i2();
            int i = ((C1180160ghv) ((RecyclerView.ViewHolder) aCListenerS9S0301000_26.l2)).q;
            c1180130ghs.getClass();
            Intrinsics.checkNotNullParameter(word, "word");
            Task.callInBackground(new ACallableS31S0201000_26(i, c1180130ghs, word, 6));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0301000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.gui3.ada.CommodityGuideSearchV3RycAdapter$bindNormalView$1$1", "com_ss_android_ugc_aweme_discover_commodity_holder_guidesearch_adapter_CommodityGuideSearchV3RycAdapter$bindNormalView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS9S0301000_26 aCListenerS9S0301000_26, View view) {
        FragmentActivity fragmentActivity;
        FragmentActivity fragmentActivity2;
        List<C1166300gLZ> listLIZIZ;
        Iterator<C1166300gLZ> it;
        C1165130gJg c1165130gJg;
        C1164810gJA c1164810gJA = (C1164810gJA) aCListenerS9S0301000_26.l0;
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = c1164810gJA.f2966t;
        String simpleName = null;
        if ((adapter instanceof C1165130gJg) && (c1165130gJg = (C1165130gJg) adapter) != null) {
            SearchSugEntity searchSugEntity = (SearchSugEntity) aCListenerS9S0301000_26.l1;
            Iterator it2 = ((ArrayList) c1165130gJg.a).iterator();
            while (it2.hasNext()) {
                if (TextUtils.equals(((SearchSugEntity) it2.next()).LIZ(), searchSugEntity.LIZ())) {
                    it2.remove();
                }
            }
            c1165130gJg.notifyItemRemoved(c1164810gJA.getAdapterPosition());
            c1165130gJg.notifyDataSetChanged();
        }
        SearchSugEntity searchSugEntity2 = (SearchSugEntity) aCListenerS9S0301000_26.l1;
        if (searchSugEntity2 != null) {
            ImageView imageView = (ImageView) aCListenerS9S0301000_26.l2;
            C1164810gJA c1164810gJA2 = (C1164810gJA) aCListenerS9S0301000_26.l0;
            int i = aCListenerS9S0301000_26.i3;
            Context context = imageView.getContext();
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            SearchHistoryManager.LJ(C1168140gOX.LJIJI(fragmentActivity).a).LIZIZ(new SearchHistory(searchSugEntity2.LIZ(), 0));
            C1166280gLX c1166280gLX = C1166270gLW.LIZ;
            if (c1166280gLX != null && (listLIZIZ = c1166280gLX.LIZIZ()) != null && (it = listLIZIZ.iterator()) != null) {
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (Intrinsics.areEqual(it.next().LIZ(), searchSugEntity2.LIZ())) {
                        it.remove();
                        break;
                    }
                }
            }
            C1165070gJa c1165070gJa = c1164810gJA2.i;
            Context context2 = imageView.getContext();
            if (context2 instanceof FragmentActivity) {
                fragmentActivity2 = (FragmentActivity) context2;
            } else {
                fragmentActivity2 = null;
            }
            c1165070gJa.Zk1(fragmentActivity2, Integer.valueOf(i), "delete", searchSugEntity2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0301000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ada.sug1.SearchHistorySugViewHolder$bind$2$1", "com_ss_android_ugc_aweme_discover_adapter_sug_SearchHistorySugViewHolder$bind$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS9S0301000_26(Object obj, Object obj2, Object obj3, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.i3 = i;
    }
}
