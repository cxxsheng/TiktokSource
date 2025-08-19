package X;

import android.content.res.Resources;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.LivePagerTabsStrip;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.07Kw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class ViewOnClickListenerC1887907Kw implements View.OnClickListener {
    public int a;
    public final TransmitHandler b;
    public final /* synthetic */ long c;
    public final /* synthetic */ LivePagerTabsStrip d;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1887907Kw.class.getName());
            LIZ(this, view);
        }
    }

    public ViewOnClickListenerC1887907Kw(LivePagerTabsStrip livePagerTabsStrip, long j) {
        this.d = livePagerTabsStrip;
        this.c = j;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "LivePagerTabsStrip$3_<init>_handler");
        this.b = transmitHandler;
    }

    public static void LIZ(final ViewOnClickListenerC1887907Kw viewOnClickListenerC1887907Kw, final View view) throws Resources.NotFoundException {
        String simpleName;
        List<? extends C1886207Kf> list = ((C1886407Kh) viewOnClickListenerC1887907Kw.d.i.getAdapter()).e;
        int i = 0;
        while (true) {
            if (i < list.size()) {
                if (list.get(i).LIZIZ == viewOnClickListenerC1887907Kw.c) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        if (viewOnClickListenerC1887907Kw.d.l == i && viewOnClickListenerC1887907Kw.c != MultiTabType.CHANNEL_CHAT_TAB.getTabId()) {
            viewOnClickListenerC1887907Kw.a++;
            viewOnClickListenerC1887907Kw.b.postDelayed(new Runnable() { // from class: X.07Kx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnClickListenerC1887907Kw viewOnClickListenerC1887907Kw2 = this.b;
                    int i2 = viewOnClickListenerC1887907Kw2.a;
                    if (i2 == 2) {
                        LivePagerTabsStrip livePagerTabsStrip = viewOnClickListenerC1887907Kw2.d;
                        InterfaceC1888107Ky interfaceC1888107Ky = livePagerTabsStrip.K;
                        if (interfaceC1888107Ky != null) {
                            interfaceC1888107Ky.LJ(livePagerTabsStrip.l);
                        }
                    } else if (i2 == 1 && viewOnClickListenerC1887907Kw2.d.K != null) {
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                        iArr[0] = iArr[0] + (view.getWidth() / 2);
                        new HashMap().put("clickCenterX", Integer.valueOf(iArr[0]));
                        this.b.d.K.LIZJ();
                        LivePagerTabsStrip livePagerTabsStrip2 = this.b.d;
                        livePagerTabsStrip2.K.LIZLLL(livePagerTabsStrip2.l);
                    }
                    QmiHandler.removeCallbacksAndMessages2(this.b.b, null);
                    this.b.a = 0;
                }
            }, CameraPositionSearchWaitTime.DEFAULT);
        } else {
            LivePagerTabsStrip livePagerTabsStrip = viewOnClickListenerC1887907Kw.d;
            if (livePagerTabsStrip.l == i) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                iArr[0] = iArr[0] + (view.getWidth() / 2);
                new HashMap().put("clickCenterX", Integer.valueOf(iArr[0]));
                viewOnClickListenerC1887907Kw.d.K.LIZLLL(i);
                viewOnClickListenerC1887907Kw.d.K.LIZJ();
            } else {
                livePagerTabsStrip.K.LIZLLL(i);
                viewOnClickListenerC1887907Kw.d.i.setCurrentItem(i, false);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1887907Kw.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.tab3.LivePagerTabsStrip$3", "com_bytedance_android_livesdk_vscore_impl_component_tabs_LivePagerTabsStrip$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
