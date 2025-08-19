package Y;

import X.C0XNL;
import X.C2259131DNs;
import X.InterfaceC2157108Qk;
import X.InterfaceC21579719Qq;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.VideoComponentView;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.VideoViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumTagLayout;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.widget.flowlayout.FlowLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class ACListenerS8S0110000_4 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public boolean z1;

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

    public static final void onClick$0(ACListenerS8S0110000_4 aCListenerS8S0110000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS8S0110000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0110000_4.class.getName());
            LIZ$0(aCListenerS8S0110000_4, view);
        }
    }

    public static final void onClick$1(ACListenerS8S0110000_4 aCListenerS8S0110000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS8S0110000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0110000_4.class.getName());
            LIZ$1(aCListenerS8S0110000_4, view);
        }
    }

    public static final void onClick$2(ACListenerS8S0110000_4 aCListenerS8S0110000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS8S0110000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0110000_4.class.getName());
            LIZ$2(aCListenerS8S0110000_4, view);
        }
    }

    public static final void onClick$3(ACListenerS8S0110000_4 aCListenerS8S0110000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS8S0110000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0110000_4.class.getName());
            LIZ$3(aCListenerS8S0110000_4, view);
        }
    }

    public static final void onClick$4(ACListenerS8S0110000_4 aCListenerS8S0110000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS8S0110000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S0110000_4.class.getName());
            LIZ$4(aCListenerS8S0110000_4, view);
        }
    }

    public static void LIZ$0(ACListenerS8S0110000_4 aCListenerS8S0110000_4, View view) {
        String simpleName;
        VideoViewModel tempModel = ((VideoComponentView) aCListenerS8S0110000_4.l0).getTempModel();
        VideoComponentView videoComponentView = (VideoComponentView) aCListenerS8S0110000_4.l0;
        Context context = videoComponentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        tempModel.LJJJJI(context, videoComponentView, "cover", aCListenerS8S0110000_4.z1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0110000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.com3.VideoComponentView$initView$1", "com_bytedance_locallife_aweme_groupon_guesslike_view_component_VideoComponentView$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS8S0110000_4 aCListenerS8S0110000_4, View view) {
        String simpleName;
        VideoViewModel tempModel = ((VideoComponentView) aCListenerS8S0110000_4.l0).getTempModel();
        VideoComponentView videoComponentView = (VideoComponentView) aCListenerS8S0110000_4.l0;
        Context context = videoComponentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        tempModel.LJJJJI(context, videoComponentView, MiPushMessage.KEY_TITLE, aCListenerS8S0110000_4.z1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0110000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.com3.VideoComponentView$initView$2", "com_bytedance_locallife_aweme_groupon_guesslike_view_component_VideoComponentView$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS8S0110000_4 aCListenerS8S0110000_4, View view) {
        String simpleName;
        C2259131DNs c2259131DNs;
        MusicBuzModel musicBuzModel;
        InterfaceC2157108Qk interfaceC2157108Qk;
        if (aCListenerS8S0110000_4.z1 && (musicBuzModel = (c2259131DNs = (C2259131DNs) aCListenerS8S0110000_4.l0).LJIIJ) != null && (interfaceC2157108Qk = c2259131DNs.LJIIIZ) != null) {
            interfaceC2157108Qk.LIZJ(musicBuzModel);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0110000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cho.v.ChooseMusicSelectViewD$show$2", "com_ss_android_ugc_aweme_choosemusic_view_ChooseMusicSelectViewD$show$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS8S0110000_4 aCListenerS8S0110000_4, View view) {
        String strLJIIZILJ;
        String string;
        String string2;
        String simpleName = null;
        if (!aCListenerS8S0110000_4.z1) {
            FeedSearchBaseBarPresenter feedSearchBaseBarPresenter = (FeedSearchBaseBarPresenter) aCListenerS8S0110000_4.l0;
            InterfaceC21579719Qq interfaceC21579719Qq = feedSearchBaseBarPresenter.s;
            if (interfaceC21579719Qq != null) {
                feedSearchBaseBarPresenter.LJLJJLL(interfaceC21579719Qq, null, null, null, null, null);
            }
        } else {
            FeedSearchBaseBarPresenter feedSearchBaseBarPresenter2 = (FeedSearchBaseBarPresenter) aCListenerS8S0110000_4.l0;
            InterfaceC21579719Qq interfaceC21579719Qq2 = feedSearchBaseBarPresenter2.s;
            SearchBarModel searchBarModel = feedSearchBaseBarPresenter2.C;
            if (searchBarModel != null) {
                strLJIIZILJ = searchBarModel.LJIIZILJ(0);
            } else {
                strLJIIZILJ = null;
            }
            List<String> list = ((FeedSearchBaseBarPresenter) aCListenerS8S0110000_4.l0).u;
            if (list != null) {
                string = list.toString();
            } else {
                string = null;
            }
            List<String> list2 = ((FeedSearchBaseBarPresenter) aCListenerS8S0110000_4.l0).v;
            if (list2 != null) {
                string2 = list2.toString();
            } else {
                string2 = null;
            }
            feedSearchBaseBarPresenter2.LJLJJLL(interfaceC21579719Qq2, strLJIIZILJ, string, string2, -1, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0110000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.FeedSearchBaseBarPresenter$bindEndIcon$1$1", "com_ss_android_ugc_aweme_feed_quick_presenter_FeedSearchBaseBarPresenter$bindEndIcon$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS8S0110000_4 aCListenerS8S0110000_4, View view) {
        String simpleName;
        FlowLayout flowTagContainer = ((PoiAlbumTagLayout) aCListenerS8S0110000_4.l0).getFlowTagContainer();
        Intrinsics.checkNotNull(flowTagContainer);
        flowTagContainer.setMaxLine(UserPublishActiveness.INVALID_VALUE);
        LinearLayout linearLayout = ((PoiAlbumTagLayout) aCListenerS8S0110000_4.l0).d;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        FlowLayout flowTagContainer2 = ((PoiAlbumTagLayout) aCListenerS8S0110000_4.l0).getFlowTagContainer();
        Intrinsics.checkNotNull(flowTagContainer2);
        flowTagContainer2.requestLayout();
        FlowLayout flowTagContainer3 = ((PoiAlbumTagLayout) aCListenerS8S0110000_4.l0).getFlowTagContainer();
        Intrinsics.checkNotNull(flowTagContainer3);
        final PoiAlbumTagLayout poiAlbumTagLayout = (PoiAlbumTagLayout) aCListenerS8S0110000_4.l0;
        final boolean z = aCListenerS8S0110000_4.z1;
        TimonTransmit.android_view_View_post(flowTagContainer3, new Runnable() { // from class: X.08W6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MutableLiveData<Integer> mutableLiveData;
                C16H1 c16h1 = (C16H1) C0XUD.LIZ(poiAlbumTagLayout.getContext(), C16H1.class);
                if (c16h1 != null && (mutableLiveData = c16h1.g) != null) {
                    mutableLiveData.setValue(Integer.valueOf(poiAlbumTagLayout.getHeight() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }
                poiAlbumTagLayout.LIZIZ(z);
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S0110000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho28.v.PoiAlbumTagLayout$setData$2$1", "com_ss_android_ugc_aweme_poi_photopage_view_PoiAlbumTagLayout$setData$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS8S0110000_4(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
