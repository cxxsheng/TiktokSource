package Y;

import X.C0V3D;
import X.C0VB8;
import X.C0XNL;
import X.C792840Uwh;
import X.C792850Uwi;
import X.C796200V5b;
import X.C796440V5z;
import X.C798540VEb;
import X.C801500VPl;
import X.C809700Vin;
import X.C809710Vio;
import X.C809720Vip;
import X.C815390Vry;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.BasePhoneSmsBindFragment;
import com.ss.android.ugc.aweme.account.ui.dialog.NonMainlandDialog;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechAbstractTextViewHolder;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.VisualSpeechFullTextViewHolder;
import com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.openplatform.entity.SwitchUserInfo;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.flow.api.IFlowBizService;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS293S0300000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class ACListenerS20S0300000_19 implements View.OnClickListener {
    public final int $t;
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
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS20S0300000_19 aCListenerS20S0300000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS20S0300000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0300000_19.class.getName());
            LIZ$0(aCListenerS20S0300000_19, view);
        }
    }

    public static final void onClick$1(ACListenerS20S0300000_19 aCListenerS20S0300000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS20S0300000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0300000_19.class.getName());
            LIZ$1(aCListenerS20S0300000_19, view);
        }
    }

    public static final void onClick$2(ACListenerS20S0300000_19 aCListenerS20S0300000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS20S0300000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0300000_19.class.getName());
            LIZ$2(aCListenerS20S0300000_19, view);
        }
    }

    public static final void onClick$3(ACListenerS20S0300000_19 aCListenerS20S0300000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS20S0300000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0300000_19.class.getName());
            LIZ$3(aCListenerS20S0300000_19, view);
        }
    }

    public static final void onClick$4(ACListenerS20S0300000_19 aCListenerS20S0300000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS20S0300000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0300000_19.class.getName());
            LIZ$4(aCListenerS20S0300000_19, view);
        }
    }

    public static final void onClick$5(ACListenerS20S0300000_19 aCListenerS20S0300000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS20S0300000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS20S0300000_19.class.getName());
            LIZ$5(aCListenerS20S0300000_19, view);
        }
    }

    public static void LIZ$0(ACListenerS20S0300000_19 aCListenerS20S0300000_19, View view) {
        String simpleName;
        MediatorLiveData<PhoneNumberUtil.PhoneNumber> mediatorLiveData;
        ((NonMainlandDialog) aCListenerS20S0300000_19.l0).dismiss();
        ((FragmentActivity) aCListenerS20S0300000_19.l1).getSupportFragmentManager().popBackStack(String.valueOf(Step.PHONE_SMS_BIND_PHONE.getValue()), 1);
        C796200V5b.LIZ().LIZIZ(0);
        C0VB8 c0vb8 = ((BasePhoneSmsBindFragment) aCListenerS20S0300000_19.l2).M;
        if (c0vb8 != null && (mediatorLiveData = c0vb8.a) != null) {
            mediatorLiveData.setValue(C796440V5z.LJIILJJIL);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0300000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.pho11.sms.BasePhoneSmsBindFragment$showNonMainlandKeepDialog$1$onSkipListener$1", "com_ss_android_ugc_aweme_account_business_phone_smslogin_BasePhoneSmsBindFragment$showNonMainlandKeepDialog$1$onSkipListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS20S0300000_19 aCListenerS20S0300000_19, View view) {
        String aid;
        String simpleName;
        aCListenerS20S0300000_19.getClass();
        C0V3D c0v3d = new C0V3D();
        c0v3d.LIZIZ = 2;
        Aweme aweme = ((C792850Uwi) aCListenerS20S0300000_19.l0).c;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        c0v3d.LIZ = aid;
        c0v3d.LIZJ = ((VisualSpeechAbstractTextViewHolder) aCListenerS20S0300000_19.l1).i + 50;
        ((C792850Uwi) aCListenerS20S0300000_19.l0).d = true;
        NextLiveData<C0V3D> nextLiveData = C798540VEb.LIZ;
        C798540VEb.LIZ.setValue(c0v3d);
        VisualSpeechTracker.LJ(((ViewGroup) aCListenerS20S0300000_19.l2).getContext(), ((C792850Uwi) aCListenerS20S0300000_19.l0).c, "video_abstract", "time_jump");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0300000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.vis3.ui.CommonFeedVideoAbstractSectionAdapter$onCreateViewHolder$1$1", "com_ss_android_ugc_aweme_feed_visual_speech_ui_CommonFeedVideoAbstractSectionAdapter$onCreateViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS20S0300000_19 aCListenerS20S0300000_19, View view) {
        String aid;
        String simpleName;
        aCListenerS20S0300000_19.getClass();
        C0V3D c0v3d = new C0V3D();
        c0v3d.LIZIZ = 2;
        Aweme aweme = ((C792840Uwh) aCListenerS20S0300000_19.l0).e;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        c0v3d.LIZ = aid;
        c0v3d.LIZJ = ((VisualSpeechFullTextViewHolder) aCListenerS20S0300000_19.l1).e + 50;
        ((C792840Uwh) aCListenerS20S0300000_19.l0).b = true;
        NextLiveData<C0V3D> nextLiveData = C798540VEb.LIZ;
        C798540VEb.LIZ.setValue(c0v3d);
        VisualSpeechTracker.LJ(((ViewGroup) aCListenerS20S0300000_19.l2).getContext(), ((C792840Uwh) aCListenerS20S0300000_19.l0).e, "video_total_text", "click_text");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0300000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.vis3.ui.CommonFeedVideoFullTextSectionAdapter$onCreateViewHolder$2$1", "com_ss_android_ugc_aweme_feed_visual_speech_ui_CommonFeedVideoFullTextSectionAdapter$onCreateViewHolder$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS20S0300000_19 aCListenerS20S0300000_19, View view) {
        String simpleName;
        aCListenerS20S0300000_19.getClass();
        if (!NoDoubleClickUtils.LIZ(view, 2400L)) {
            C815390Vry c815390Vry = (C815390Vry) aCListenerS20S0300000_19.l0;
            VideoItemParams videoItemParams = (VideoItemParams) aCListenerS20S0300000_19.l1;
            Context context = ((View) aCListenerS20S0300000_19.l2).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c815390Vry.getClass();
            IFlowBizService.Companion companion = IFlowBizService.Companion;
            boolean zIsFlowPluginReady = companion.get().isFlowPluginReady();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_plugin_ready_when_click", zIsFlowPluginReady);
            bundle.putLong("click_douyin_entrance_timestamp", jElapsedRealtime);
            companion.get().LJIILL(context, new ALambdaS293S0300000_19(c815390Vry, videoItemParams, bundle, 18));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS20S0300000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.flo.im.f.FeedFlowPresenter$onAsyncBind$1$2", "com_ss_android_ugc_flow_impl_feed_FeedFlowPresenter$onAsyncBind$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS20S0300000_19 aCListenerS20S0300000_19, View view) {
        long appId;
        aCListenerS20S0300000_19.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            if (!((C809710Vio) aCListenerS20S0300000_19.l0).a.isChecked()) {
                Function2<C801500VPl, Integer, Unit> function2 = ((C809700Vin) aCListenerS20S0300000_19.l1).b;
                C809720Vip c809720Vip = SwitchUserInfo.Companion;
                SwitchUserInfo user = (SwitchUserInfo) aCListenerS20S0300000_19.l2;
                c809720Vip.getClass();
                Intrinsics.checkNotNullParameter(user, "user");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(user.getUserId());
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("");
                sb2.append(user.getName());
                String strRelease2 = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("");
                sb3.append(user.getAvatar());
                String strRelease3 = StringBuilderCache.release(sb3);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("");
                sb4.append(user.getSecUserId());
                String strRelease4 = StringBuilderCache.release(sb4);
                if (Intrinsics.areEqual(user.isHotsoonAcc(), Boolean.TRUE)) {
                    appId = 1112;
                } else {
                    appId = AppContextManager.INSTANCE.getAppId();
                }
                function2.invoke(new C801500VPl(strRelease, "", "", strRelease2, strRelease3, strRelease4, appId, null, true, "", 0, "", null, null), 0);
            } else {
                ((C809700Vin) aCListenerS20S0300000_19.l1).b.invoke(null, -1);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb5 = new StringBuilder();
                sb5.append(System.currentTimeMillis());
                sb5.append(",2,");
                sb5.append(aCListenerS20S0300000_19.toString());
                sb5.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb5.append(simpleName);
                sb5.append(',');
                sb5.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb5.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ui.ada.AuthSwitchAccountAdapter$onBindBasicViewHolder$1$1", "com_ss_android_ugc_aweme_openplatform_ui_adapter_AuthSwitchAccountAdapter$onBindBasicViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$4(Y.ACListenerS20S0300000_19 r10, android.view.View r11) {
        /*
            Method dump skipped, instructions count: 533
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS20S0300000_19.LIZ$4(Y.ACListenerS20S0300000_19, android.view.View):void");
    }

    public ACListenerS20S0300000_19(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l2 = obj;
        this.l0 = obj2;
        this.l1 = obj3;
    }
}
