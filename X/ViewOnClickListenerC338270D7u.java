package X;

import android.view.View;
import com.bytedance.android.ec.core.hybrid.events.ECOpenShopEvent;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.repository.vo.TabEnum;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* renamed from: X.0D7u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class ViewOnClickListenerC338270D7u implements View.OnClickListener {
    public static final ViewOnClickListenerC338270D7u a = new ViewOnClickListenerC338270D7u();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC338270D7u.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(ViewOnClickListenerC338270D7u viewOnClickListenerC338270D7u, View view) {
        String simpleName;
        viewOnClickListenerC338270D7u.getClass();
        EventBusWrapper.post(new ECOpenShopEvent(TabEnum.PRODUCT_TAB.getType(), null, null, true, null, null));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC338270D7u.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.l.tab.ECStoreLiveTabPresenter$backButtonClickListener$1", "com_bytedance_android_shopping_store_live_tab_ECStoreLiveTabPresenter$backButtonClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
