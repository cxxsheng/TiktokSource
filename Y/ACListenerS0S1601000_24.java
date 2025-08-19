package Y;

import X.C0XNL;
import X.C1072650duW;
import X.C1072660duX;
import X.C1656390t62;
import X.InterfaceC1668290tPE;
import android.content.Context;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.IVideoSpeedService;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes18.dex */
public class ACListenerS0S1601000_24 implements View.OnClickListener {
    public final int $t;
    public int i7;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS0S1601000_24 aCListenerS0S1601000_24, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS0S1601000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1601000_24.class.getName());
            LIZ$0(aCListenerS0S1601000_24, view);
        }
    }

    public static final void onClick$1(ACListenerS0S1601000_24 aCListenerS0S1601000_24, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS0S1601000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S1601000_24.class.getName());
            LIZ$1(aCListenerS0S1601000_24, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$0(ACListenerS0S1601000_24 aCListenerS0S1601000_24, View view) throws JSONException {
        String str;
        C1656390t62 c1656390t62LJJJJIZL;
        NextLiveData<Triple<String, String, Float>> nextLiveData;
        String aid;
        String simpleName = null;
        if (aCListenerS0S1601000_24.i7 != ((Ref.IntRef) aCListenerS0S1601000_24.l1).element) {
            InterfaceC1668290tPE interfaceC1668290tPELJII = FeedLiveShareServiceImpl.LJIIL().LJII();
            if (interfaceC1668290tPELJII.LLLIILIL(AppMonitor.INSTANCE.getCurrentActivity()) && !interfaceC1668290tPELJII.LLLIIIL(true)) {
                ActionsManager actionsManager = (ActionsManager) aCListenerS0S1601000_24.l2;
                if (actionsManager != null) {
                    actionsManager.LJJJJI();
                }
            } else {
                Context context = (Context) aCListenerS0S1601000_24.l3;
                Aweme aweme = (Aweme) aCListenerS0S1601000_24.l4;
                Float fValueOf = Float.valueOf(((Ref.FloatRef) aCListenerS0S1601000_24.l5).element);
                IVideoSpeedService iVideoSpeedService = C1072650duW.LIZ;
                ActionsManager actionsManager2 = (ActionsManager) aCListenerS0S1601000_24.l2;
                if (actionsManager2 != null) {
                    str = actionsManager2.e;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, "more_button")) {
                    str = "click_share_button";
                }
                C1072660duX.LIZIZ(context, aweme, fValueOf, str, aCListenerS0S1601000_24.s0, (String) ((Ref.ObjectRef) aCListenerS0S1601000_24.l6).element);
                ActionsManager actionsManager3 = (ActionsManager) aCListenerS0S1601000_24.l2;
                if (actionsManager3 != null) {
                    actionsManager3.LJJJJI();
                }
                ActionsManager actionsManager4 = (ActionsManager) aCListenerS0S1601000_24.l2;
                if (actionsManager4 != null && (c1656390t62LJJJJIZL = actionsManager4.LJJJJIZL()) != null && (nextLiveData = c1656390t62LJJJJIZL.a) != null) {
                    Aweme aweme2 = (Aweme) aCListenerS0S1601000_24.l4;
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    nextLiveData.setValue(new Triple<>(aid, aCListenerS0S1601000_24.s0, Float.valueOf(((Ref.FloatRef) aCListenerS0S1601000_24.l5).element)));
                }
                FeedPinchService.INSTANCE.getSpeedService().LJIILLIIL("long_press");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1601000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.mas1.SpeedPlayManager$getAlwaysShowSpeedPlayView$1$1", "com_ss_android_ugc_aweme_feed_ui_masklayer2_SpeedPlayManager$getAlwaysShowSpeedPlayView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$1(ACListenerS0S1601000_24 aCListenerS0S1601000_24, View view) throws JSONException {
        String str;
        C1656390t62 c1656390t62LJJJJIZL;
        NextLiveData<Triple<String, String, Float>> nextLiveData;
        String aid;
        String simpleName = null;
        if (aCListenerS0S1601000_24.i7 != ((Ref.IntRef) aCListenerS0S1601000_24.l1).element) {
            InterfaceC1668290tPE interfaceC1668290tPELJII = FeedLiveShareServiceImpl.LJIIL().LJII();
            if (interfaceC1668290tPELJII.LLLIILIL(AppMonitor.INSTANCE.getCurrentActivity()) && !interfaceC1668290tPELJII.LLLIIIL(true)) {
                ActionsManager actionsManager = (ActionsManager) aCListenerS0S1601000_24.l2;
                if (actionsManager != null) {
                    actionsManager.LJJJJI();
                }
            } else {
                Context context = (Context) aCListenerS0S1601000_24.l3;
                Aweme aweme = (Aweme) aCListenerS0S1601000_24.l4;
                Float fValueOf = Float.valueOf(((Ref.FloatRef) aCListenerS0S1601000_24.l5).element);
                IVideoSpeedService iVideoSpeedService = C1072650duW.LIZ;
                ActionsManager actionsManager2 = (ActionsManager) aCListenerS0S1601000_24.l2;
                if (actionsManager2 != null) {
                    str = actionsManager2.e;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, "more_button")) {
                    str = "click_share_button";
                } else if (str == null) {
                    str = "";
                }
                C1072660duX.LIZIZ(context, aweme, fValueOf, str, aCListenerS0S1601000_24.s0, (String) ((Ref.ObjectRef) aCListenerS0S1601000_24.l6).element);
                ActionsManager actionsManager3 = (ActionsManager) aCListenerS0S1601000_24.l2;
                if (actionsManager3 != null) {
                    actionsManager3.LJJJJI();
                }
                ActionsManager actionsManager4 = (ActionsManager) aCListenerS0S1601000_24.l2;
                if (actionsManager4 != null && (c1656390t62LJJJJIZL = actionsManager4.LJJJJIZL()) != null && (nextLiveData = c1656390t62LJJJJIZL.a) != null) {
                    Aweme aweme2 = (Aweme) aCListenerS0S1601000_24.l4;
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    nextLiveData.setValue(new Triple<>(aid, aCListenerS0S1601000_24.s0, Float.valueOf(((Ref.FloatRef) aCListenerS0S1601000_24.l5).element)));
                }
                FeedPinchService.INSTANCE.getSpeedService().LJIILLIIL("long_press");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S1601000_24.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.mas1.SpeedPlayManager$getClickShowSpeedPlayView$1$1", "com_ss_android_ugc_aweme_feed_ui_masklayer2_SpeedPlayManager$getClickShowSpeedPlayView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS0S1601000_24(int i, int i2, Ref.IntRef intRef, ActionsManager actionsManager, Context context, Aweme aweme, Ref.FloatRef floatRef, String str, Ref.ObjectRef<String> objectRef) {
        this.$t = objectRef;
        this.i7 = i;
        this.l1 = i2;
        this.l2 = intRef;
        this.l3 = actionsManager;
        this.l4 = context;
        this.l5 = aweme;
        this.s0 = floatRef;
        this.l6 = str;
    }
}
