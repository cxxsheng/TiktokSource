package Y;

import X.C0XNL;
import X.C1428190n9y;
import android.content.res.Resources;
import android.view.View;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.LiveEffectPagerSlidingTabStrip;
import com.bytedance.android.live.effect.beauty.smallitem.LiveBeautySecLevelSlidingTab;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.cocreate.CoCreateActionPresenter;
import com.ss.android.ugc.aweme.feed.cocreate.panel.CoCreatorProfileWorkItem;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.widget.pagerindicator.CustomPageIndicator;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.CoCreatorStruct;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class ACListenerS13S0101000_20 implements View.OnClickListener {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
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
        }
    }

    public static final void onClick$3(ACListenerS13S0101000_20 aCListenerS13S0101000_20, View view) {
        ((CustomPageIndicator) aCListenerS13S0101000_20.l0).setCurrentItem(aCListenerS13S0101000_20.i1);
    }

    public static final void onClick$0(ACListenerS13S0101000_20 aCListenerS13S0101000_20, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS13S0101000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S0101000_20.class.getName());
            LIZ$0(aCListenerS13S0101000_20, view);
        }
    }

    public static final void onClick$1(ACListenerS13S0101000_20 aCListenerS13S0101000_20, View view) {
        LiveBeautySecLevelSlidingTab liveBeautySecLevelSlidingTab = (LiveBeautySecLevelSlidingTab) aCListenerS13S0101000_20.l0;
        int i = aCListenerS13S0101000_20.i1;
        if (liveBeautySecLevelSlidingTab.B != null) {
            liveBeautySecLevelSlidingTab.LIZLLL(liveBeautySecLevelSlidingTab.f, false);
            liveBeautySecLevelSlidingTab.f = i;
            liveBeautySecLevelSlidingTab.B.LIZ(i);
            liveBeautySecLevelSlidingTab.LIZLLL(liveBeautySecLevelSlidingTab.f, true);
        }
    }

    public static final void onClick$2(ACListenerS13S0101000_20 aCListenerS13S0101000_20, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS13S0101000_20, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS13S0101000_20.class.getName());
            LIZ$1(aCListenerS13S0101000_20, view);
        }
    }

    public static void LIZ$0(ACListenerS13S0101000_20 aCListenerS13S0101000_20, View view) throws Resources.NotFoundException {
        String simpleName;
        aCListenerS13S0101000_20.getClass();
        C1428190n9y.LJ(((LiveEffectPagerSlidingTabStrip) aCListenerS13S0101000_20.l0).P).LIZJ(LiveEffectContextFactoryDelegate$Type.DEFAULT, Boolean.TRUE);
        ((LiveEffectPagerSlidingTabStrip) aCListenerS13S0101000_20.l0).f.setCurrentItem(aCListenerS13S0101000_20.i1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS13S0101000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.ba.LiveEffectPagerSlidingTabStrip$2", "com_bytedance_android_live_effect_base_LiveEffectPagerSlidingTabStrip$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS13S0101000_20 aCListenerS13S0101000_20, View view) {
        String simpleName;
        CoCreatorStruct coCreatorStruct;
        aCListenerS13S0101000_20.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            Aweme aweme = ((CoCreatorProfileWorkItem) aCListenerS13S0101000_20.l0).k.get(aCListenerS13S0101000_20.i1).LIZJ;
            if (aCListenerS13S0101000_20.i1 < 3) {
                CoCreatorProfileWorkItem coCreatorProfileWorkItem = (CoCreatorProfileWorkItem) aCListenerS13S0101000_20.l0;
                Intrinsics.checkNotNull(view);
                coCreatorProfileWorkItem.j2(view, aweme);
            } else {
                CoCreatorProfileWorkItem coCreatorProfileWorkItem2 = (CoCreatorProfileWorkItem) aCListenerS13S0101000_20.l0;
                if (coCreatorProfileWorkItem2.i > 4 && (coCreatorStruct = coCreatorProfileWorkItem2.c) != null) {
                    CoCreateActionPresenter coCreateActionPresenter = coCreatorProfileWorkItem2.a;
                    Intrinsics.checkNotNull(coCreatorStruct);
                    coCreateActionPresenter.LJII(coCreatorStruct, "co_publish_panel_video");
                } else {
                    Intrinsics.checkNotNull(view);
                    coCreatorProfileWorkItem2.j2(view, aweme);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS13S0101000_20.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.coc.pa.CoCreatorProfileWorkItem$updateItemView$3", "com_ss_android_ugc_aweme_feed_cocreate_panel_CoCreatorProfileWorkItem$updateItemView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS13S0101000_20(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
