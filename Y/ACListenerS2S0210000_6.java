package Y;

import X.C0XNL;
import X.C0Z41;
import X.C1181120gjT;
import X.InterfaceC1204180hKf;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import defpackage.v2;

/* loaded from: classes52.dex */
public class ACListenerS2S0210000_6 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static final void onClick$0(ACListenerS2S0210000_6 aCListenerS2S0210000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS2S0210000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0210000_6.class.getName());
            LIZ$0(aCListenerS2S0210000_6, view);
        }
    }

    public static final void onClick$1(ACListenerS2S0210000_6 aCListenerS2S0210000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS2S0210000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0210000_6.class.getName());
            LIZ$1(aCListenerS2S0210000_6, view);
        }
    }

    public static final void onClick$2(ACListenerS2S0210000_6 aCListenerS2S0210000_6, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS2S0210000_6, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S0210000_6.class.getName());
            LIZ$2(aCListenerS2S0210000_6, view);
        }
    }

    public static void LIZ$0(ACListenerS2S0210000_6 aCListenerS2S0210000_6, View view) {
        String enterSearchFrom;
        aCListenerS2S0210000_6.getClass();
        C1181120gjT.LIZ("ResultPagePrefetchTAG", "handleViewClick: mBtnClear click");
        SearchResultFragment searchResultFragment = (SearchResultFragment) aCListenerS2S0210000_6.l0;
        boolean z = aCListenerS2S0210000_6.z2;
        SearchEnterParam searchEnterParam = (SearchEnterParam) aCListenerS2S0210000_6.l1;
        String simpleName = null;
        if (searchEnterParam != null) {
            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        searchResultFragment.iX(z, enterSearchFrom, (SearchEnterParam) aCListenerS2S0210000_6.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0210000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.SearchResultFragment$handleViewClick$2", "com_ss_android_ugc_aweme_discover_ui_SearchResultFragment$handleViewClick$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS2S0210000_6 aCListenerS2S0210000_6, View view) {
        String enterSearchFrom;
        aCListenerS2S0210000_6.getClass();
        C1181120gjT.LIZ("ResultPagePrefetchTAG", "handleViewClick: mBtnClear click");
        SearchResultFragment searchResultFragment = (SearchResultFragment) aCListenerS2S0210000_6.l0;
        boolean z = aCListenerS2S0210000_6.z2;
        SearchEnterParam searchEnterParam = (SearchEnterParam) aCListenerS2S0210000_6.l1;
        String simpleName = null;
        if (searchEnterParam != null) {
            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        searchResultFragment.iX(z, enterSearchFrom, (SearchEnterParam) aCListenerS2S0210000_6.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0210000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.SearchResultFragment$handleViewClick$3", "com_ss_android_ugc_aweme_discover_ui_SearchResultFragment$handleViewClick$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS2S0210000_6 aCListenerS2S0210000_6, View view) {
        String simpleName;
        InterfaceC1204180hKf interfaceC1204180hKf;
        if (aCListenerS2S0210000_6.z2 && (interfaceC1204180hKf = (InterfaceC1204180hKf) aCListenerS2S0210000_6.l0) != null) {
            interfaceC1204180hKf.LLLJL(C0Z41.LIZIZ((FeedStructModel) aCListenerS2S0210000_6.l1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S0210000_6.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.sha.SearchAiSelectCardUtil$setViewClickListener$clickListener$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_share_SearchAiSelectCardUtil$setViewClickListener$clickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS2S0210000_6(SearchResultFragment searchResultFragment, SearchEnterParam searchEnterParam, int i) {
        this.$t = i;
        this.l0 = searchResultFragment;
        this.z2 = false;
        this.l1 = searchEnterParam;
    }

    public ACListenerS2S0210000_6(boolean z, InterfaceC1204180hKf interfaceC1204180hKf, FeedStructModel feedStructModel, int i) {
        this.$t = i;
        this.z2 = z;
        this.l0 = interfaceC1204180hKf;
        this.l1 = feedStructModel;
    }
}
