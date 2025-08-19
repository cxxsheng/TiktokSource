package Y;

import X.C0XNL;
import X.C1326520kVz;
import X.C1373505Ja;
import X.C1428205bh;
import X.C20800316Kw;
import X.C2217411Bjk;
import X.C2241861Ci5;
import X.C2241911CiA;
import X.C550800LcB;
import X.C552050LeC;
import X.C552400Lel;
import X.C562810LvY;
import X.InterfaceC549900Laj;
import X.InterfaceC550140Lb7;
import X.InterfaceC562820LvZ;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.bullet.reader.NovelMenuLayout;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class ACListenerS11S0101000_13 implements View.OnClickListener {
    public final int $t;
    public int i1;
    public Object l0;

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
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS11S0101000_13 aCListenerS11S0101000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS11S0101000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S0101000_13.class.getName());
            LIZ$0(aCListenerS11S0101000_13, view);
        }
    }

    public static final void onClick$1(ACListenerS11S0101000_13 aCListenerS11S0101000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS11S0101000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S0101000_13.class.getName());
            LIZ$1(aCListenerS11S0101000_13, view);
        }
    }

    public static final void onClick$2(ACListenerS11S0101000_13 aCListenerS11S0101000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS11S0101000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S0101000_13.class.getName());
            LIZ$2(aCListenerS11S0101000_13, view);
        }
    }

    public static final void onClick$3(ACListenerS11S0101000_13 aCListenerS11S0101000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS11S0101000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S0101000_13.class.getName());
            LIZ$3(aCListenerS11S0101000_13, view);
        }
    }

    public static final void onClick$4(ACListenerS11S0101000_13 aCListenerS11S0101000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS11S0101000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS11S0101000_13.class.getName());
            LIZ$4(aCListenerS11S0101000_13, view);
        }
    }

    public static void LIZ$4(ACListenerS11S0101000_13 aCListenerS11S0101000_13, View view) {
        String simpleName;
        aCListenerS11S0101000_13.getClass();
        if (!C1428205bh.LIZ(view, 1200L)) {
            C552050LeC c552050LeC = (C552050LeC) aCListenerS11S0101000_13.l0;
            c552050LeC.a.LIZ(c552050LeC.b.get(aCListenerS11S0101000_13.i1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS11S0101000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha10.ui.bar6.ShareActionAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_sharer_ui_bar_ShareActionAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS11S0101000_13 aCListenerS11S0101000_13, View view) {
        String simpleName;
        NextLiveData<Integer> nextLiveData;
        if (aCListenerS11S0101000_13.i1 != ((NovelMenuLayout) aCListenerS11S0101000_13.l0).getPageTurnMode()) {
            ((NovelMenuLayout) aCListenerS11S0101000_13.l0).setPageTurnMode(aCListenerS11S0101000_13.i1);
            NovelMenuLayout novelMenuLayout = (NovelMenuLayout) aCListenerS11S0101000_13.l0;
            C2217411Bjk c2217411Bjk = novelMenuLayout.f8780J;
            if (c2217411Bjk != null && (nextLiveData = c2217411Bjk.c) != null) {
                nextLiveData.setValue(Integer.valueOf(novelMenuLayout.getPageTurnMode()));
            }
            ((NovelMenuLayout) aCListenerS11S0101000_13.l0).LJIJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS11S0101000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.rea1.NovelMenuLayout$createPageTurnModeClickListener$1", "com_ss_android_ugc_aweme_bullet_reader_NovelMenuLayout$createPageTurnModeClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS11S0101000_13 aCListenerS11S0101000_13, View view) {
        String simpleName;
        String str;
        aCListenerS11S0101000_13.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            InterfaceC562820LvZ interfaceC562820LvZ = ((C20800316Kw) aCListenerS11S0101000_13.l0).x;
            int i = aCListenerS11S0101000_13.i1;
            C1326520kVz c1326520kVz = ((C562810LvY) interfaceC562820LvZ).LIZ;
            if (c1326520kVz.getActivity() != null) {
                if (i == 2) {
                    str = c1326520kVz.x;
                } else {
                    str = "personal_homepage";
                }
                Bundle bundle = new Bundle();
                bundle.putInt("user_favorites_type_key", i);
                bundle.putString("enter_from", str);
                bundle.putString("enter_from", "card");
                bundle.putBoolean("enter_from_card_page", true);
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c1326520kVz.getActivity(), "//user/my_collection_activity");
                smartRouteBuildRoute.withParam(bundle);
                smartRouteBuildRoute.open();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS11S0101000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col1.CollectionCategoryCardAdapter$1", "com_ss_android_ugc_aweme_collection_CollectionCategoryCardAdapter$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS11S0101000_13 aCListenerS11S0101000_13, View view) {
        InterfaceC549900Laj interfaceC549900Laj;
        aCListenerS11S0101000_13.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            C550800LcB c550800LcB = (C550800LcB) aCListenerS11S0101000_13.l0;
            int i = aCListenerS11S0101000_13.i1;
            int i2 = c550800LcB.n;
            if (i != i2) {
                String str = (String) CollectionsKt___CollectionsKt.getOrNull(c550800LcB.f1654m, i2);
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                String str3 = (String) CollectionsKt___CollectionsKt.getOrNull(c550800LcB.f1654m, i);
                if (str3 != null) {
                    str2 = str3;
                }
                C552400Lel.LIZIZ(c550800LcB.h, str2, str, "click_or_scroll_tab");
                Iterator it = ((ArrayList) c550800LcB.l).iterator();
                while (it.hasNext()) {
                    ActivityResultCaller activityResultCaller = (Fragment) it.next();
                    if ((activityResultCaller instanceof InterfaceC549900Laj) && (interfaceC549900Laj = (InterfaceC549900Laj) activityResultCaller) != null) {
                        interfaceC549900Laj.setEnterFrom(str);
                        interfaceC549900Laj.setEnterMethod("click_or_scroll_tab");
                    }
                }
            }
            ((C550800LcB) aCListenerS11S0101000_13.l0).IV(aCListenerS11S0101000_13.i1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS11S0101000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.col.v.GroupCollectFragment$initTab$lambda$1$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_group_impl_business_collect_view_GroupCollectFragment$initTab$lambda$1$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS11S0101000_13 aCListenerS11S0101000_13, View view) {
        String simpleName;
        C2241911CiA c2241911CiA = (C2241911CiA) aCListenerS11S0101000_13.l0;
        Object obj = c2241911CiA.mItems.get(aCListenerS11S0101000_13.i1);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        C2241861Ci5 selectedStruct = (C2241861Ci5) obj;
        Intrinsics.checkNotNullParameter(selectedStruct, "selectedStruct");
        int i = c2241911CiA.y;
        c2241911CiA.y = selectedStruct.LIZ;
        selectedStruct.LIZLLL = false;
        c2241911CiA.notifyDataSetChanged();
        InterfaceC550140Lb7 interfaceC550140Lb7 = c2241911CiA.x;
        if (interfaceC550140Lb7 != null) {
            interfaceC550140Lb7.LIZ(i, c2241911CiA.y);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS11S0101000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.ada.GroupFilterAdapter$onBindBasicViewHolder$1", "com_ss_android_ugc_aweme_socialnotice_view_adapter_GroupFilterAdapter$onBindBasicViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS11S0101000_13(int i, Object obj, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.l0 = obj;
    }
}
