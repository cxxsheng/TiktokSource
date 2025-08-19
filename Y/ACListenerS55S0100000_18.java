package Y;

import X.C0HHR;
import X.C0T9G;
import X.C0T9H;
import X.C0T9I;
import X.C0T9L;
import X.C0T9N;
import X.C0T9P;
import X.C0T9Q;
import X.C0T9W;
import X.C0TAH;
import X.C0TH7;
import X.C0TIX;
import X.C0TMB;
import X.C0U1Z;
import X.C0VMG;
import X.C0XNL;
import X.C1044620dBJ;
import X.C1382910lyw;
import X.C1DRD;
import X.C1FTD;
import X.C2260271DSc;
import X.C2268221DjV;
import X.C535410KsS;
import X.C718210Rzc;
import X.C748060TFx;
import X.C754840TcV;
import X.C757580Tgv;
import X.C759010TjE;
import X.C759230Tja;
import X.C759290Tjg;
import X.C769730U1g;
import X.C769960U2d;
import X.InterfaceC1897500zMv;
import X.InterfaceC2260331DSi;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.radio.DuxRadio;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ixigua.utility.XGUIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.applet.publish.AppletPublishToast;
import com.ss.android.ugc.aweme.applet.publish.ExtraParam;
import com.ss.android.ugc.aweme.applet.publish.VideoExclusive;
import com.ss.android.ugc.aweme.applet.publish.XiguaPublishFragment;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.guide.ProfileGuideTtAvatarSyncDialogFragment;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.services.publish.VideoSyncModel;
import com.ss.android.ugc.aweme.settings.XiguaSyncVideoDialogMsgSettings;
import com.ss.android.ugc.aweme.shortvideo.AppletXiguaPublishSaveInfo;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.TitleModule;
import com.ss.android.ugc.aweme.shortvideo.VideoSyncStruct;
import com.ss.android.ugc.aweme.shortvideo.VideoSyncSwitchType;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.ChapterInjectVideoControlView;
import com.ss.android.ugc.aweme.shortvideo.expand.ExpandModule;
import com.ss.android.ugc.aweme.shortvideo.experiment.PublishVideoSyncXiguaTextExperiment;
import com.ss.android.ugc.aweme.shortvideo.mob.VideoSyncMob;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishFlashStickerHelper;
import com.ss.android.ugc.aweme.shortvideo.publish.XiguaVideoSyncHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPublishActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoSyncPanel;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.VideoSyncSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.VideoSyncSettingItem$clickSyncSetting$1;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.VideoSyncSettingItemV2;
import com.ss.android.ugc.aweme.shortvideo.ui.common.widgets.ExtendedCommonItemView;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import com.ss.android.ugc.aweme.shortvideo.widget.ExpandableLinearLayout;
import com.ss.android.ugc.aweme.social.camera.permission.SocialLastPermissionPublishSetting;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.creative.ChapterDetail;
import defpackage.v2;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS39S2100000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS86S0110000_16;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class ACListenerS55S0100000_18 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    public static final void onClick$29(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ((DmtSettingSwitch) aCListenerS55S0100000_18.l0).setChecked(!r0.isChecked);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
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
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, view);
                break;
            case 18:
                onClick$18(this, view);
                break;
            case 19:
                onClick$19(this, view);
                break;
            case 20:
                onClick$20(this, view);
                break;
            case 21:
                onClick$21(this, view);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, view);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, view);
                break;
            case 24:
                onClick$24(this, view);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, view);
                break;
            case 26:
                onClick$26(this, view);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onClick$27(this, view);
                break;
            case 28:
                onClick$28(this, view);
                break;
            case 29:
                onClick$29(this, view);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$20(Y.ACListenerS55S0100000_18 r15, android.view.View r16) {
        /*
            Method dump skipped, instructions count: 2049
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS55S0100000_18.LIZ$20(Y.ACListenerS55S0100000_18, android.view.View):void");
    }

    public static final void onClick$11(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ((TitleModule) aCListenerS55S0100000_18.l0).LJIIIZ();
    }

    public ACListenerS55S0100000_18(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$22(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        C0TH7 c0th7 = (C0TH7) aCListenerS55S0100000_18.l0;
        c0th7.getClass();
        PublishMobHelper.LIZJ(c0th7.F, "video_post_page");
    }

    public static final void onClick$25(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        VideoPublishActivity videoPublishActivity = (VideoPublishActivity) aCListenerS55S0100000_18.l0;
        videoPublishActivity.X3(videoPublishActivity.n);
    }

    public static final void onClick$0(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$0(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$1(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$1(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$10(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        C769960U2d c769960U2d = (C769960U2d) aCListenerS55S0100000_18.l0;
        int iLastIndexOf = c769960U2d.h.lastIndexOf(35);
        String str = c769960U2d.h;
        c769960U2d.LJFF(str.substring(iLastIndexOf + 1, str.length()));
    }

    public static final void onClick$12(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$10(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$13(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$11(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$14(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$12(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$15(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$13(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$16(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$14(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$17(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$15(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$18(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$16(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$19(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$17(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$2(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$2(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$20(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$18(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$21(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$19(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$26(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$20(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$27(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$21(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$28(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$22(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$3(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$3(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$4(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$4(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$5(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$5(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$6(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$6(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$7(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$7(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$8(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$8(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$9(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS55S0100000_18, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS55S0100000_18.class.getName());
            LIZ$9(aCListenerS55S0100000_18, view);
        }
    }

    public static final void onClick$23(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        C0TH7 c0th7 = (C0TH7) aCListenerS55S0100000_18.l0;
        boolean z = !c0th7.j.LJIIIZ();
        c0th7.j.setChecked(z);
        PublishFlashStickerHelper.LIZ.getClass();
        PublishFlashStickerHelper.LIZJ = z;
        c0th7.q.LIZIZ.LJIIZILJ(true);
        PublishFlashStickerHelper.LJII(c0th7.F);
    }

    public static void LIZ$13(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        String simpleName;
        C0TMB c0tmbS0 = ((C0U1Z) aCListenerS55S0100000_18.l0).s0();
        if (c0tmbS0 != null) {
            c0tmbS0.GX0(C759010TjE.LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS55S0100000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.com7.pub22.ImagePublishContainerComponent$onCreate$2", "com_ss_android_ugc_aweme_shortvideo_ui_common_components_publishcontainer_ImagePublishContainerComponent$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        String simpleName;
        ((C769730U1g) aCListenerS55S0100000_18.l0).s0().GX0(C759010TjE.LIZ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS55S0100000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.com7.pub22.VideoPublishContainerComponent$onCreate$1", "com_ss_android_ugc_aweme_shortvideo_ui_common_components_publishcontainer_VideoPublishContainerComponent$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        String simpleName;
        aCListenerS55S0100000_18.getClass();
        Context context = ((XiguaPublishFragment) aCListenerS55S0100000_18.l0).getContext();
        Intrinsics.checkNotNull(context);
        C757580Tgv c757580Tgv = new C757580Tgv(context);
        c757580Tgv.LIZJ(AppletPublishToast.STYLE.NORMAL_TOAST);
        Context context2 = ((XiguaPublishFragment) aCListenerS55S0100000_18.l0).getContext();
        Intrinsics.checkNotNull(context2);
        String string = context2.getString(R.string.__res_0x7f11b90b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c757580Tgv.LIZIZ(string);
        c757580Tgv.LIZ();
        c757580Tgv.LIZ.LIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS55S0100000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app23.pu.XiguaPublishFragment$modifyView$1", "com_ss_android_ugc_aweme_applet_publish_XiguaPublishFragment$modifyView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        String simpleName;
        VideoExclusive videoExclusive;
        ExtraParam extra_param = ((XiguaPublishFragment) aCListenerS55S0100000_18.l0).vV().getExtra_param();
        if (extra_param != null && (videoExclusive = extra_param.getVideoExclusive()) != null && videoExclusive.getCanCancelVideoExclusiveReason() != null) {
            XiguaPublishFragment xiguaPublishFragment = (XiguaPublishFragment) aCListenerS55S0100000_18.l0;
            Context context = xiguaPublishFragment.getContext();
            Intrinsics.checkNotNull(context);
            C757580Tgv c757580Tgv = new C757580Tgv(context);
            c757580Tgv.LIZJ(AppletPublishToast.STYLE.NORMAL_TOAST);
            Context context2 = xiguaPublishFragment.getContext();
            Intrinsics.checkNotNull(context2);
            String string = context2.getString(R.string.__res_0x7f11b91b);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c757580Tgv.LIZIZ(string);
            c757580Tgv.LIZ();
            c757580Tgv.LIZ.LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS55S0100000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app23.pu.XiguaPublishFragment$modifyView$3", "com_ss_android_ugc_aweme_applet_publish_XiguaPublishFragment$modifyView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        String simpleName;
        BaseShortVideoContext shortVideoContext = ((VideoSyncPanel) aCListenerS55S0100000_18.l0).getShortVideoContext();
        if (shortVideoContext != null) {
            XiguaVideoSyncHelper.LIZ.getClass();
            VideoSyncStruct videoSyncStructLIZLLL = XiguaVideoSyncHelper.LIZLLL(shortVideoContext);
            if (videoSyncStructLIZLLL != null) {
                VideoSyncPanel videoSyncPanel = (VideoSyncPanel) aCListenerS55S0100000_18.l0;
                VideoSyncMob.LIZJ(VideoSyncSwitchType.SYNC.getValue(), videoSyncStructLIZLLL);
                Context context = videoSyncPanel.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                String string = videoSyncPanel.getContext().getString(R.string.__res_0x7f11b8ea);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = videoSyncPanel.getContext().getString(R.string.__res_0x7f11b985);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                XiguaVideoSyncHelper.LJIILJJIL(context, string, string2, videoSyncStructLIZLLL);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS55S0100000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.VideoSyncPanel$onCreate$2", "com_ss_android_ugc_aweme_shortvideo_ui_VideoSyncPanel$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        aCListenerS55S0100000_18.getClass();
        final C0T9L c0t9l = (C0T9L) aCListenerS55S0100000_18.l0;
        C0HHR.LJ(view, new C0T9N() { // from class: X.0T9J
            @Override // X.C0T9N
            public final void LIZ(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                accessibilityNodeInfoCompat.setContentDescription(c0t9l.itemView.getContext().getString(R.string.__res_0x7f11b959));
            }
        });
        XiguaVideoSyncHelper xiguaVideoSyncHelper = XiguaVideoSyncHelper.LIZ;
        Context context = ((C0T9L) aCListenerS55S0100000_18.l0).c.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String string = ((C0T9L) aCListenerS55S0100000_18.l0).c.getContext().getString(R.string.__res_0x7f11b959);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        xiguaVideoSyncHelper.getClass();
        String simpleName = null;
        XiguaVideoSyncHelper.LJIILJJIL(context, string, "作品将同时发布到轻颜，抖音内的操作（如删除、修改权限、开启私密账号等）将不会在轻颜生效。目前仅支持图文作品发步至轻颜。", null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS55S0100000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.SyncBeautyMeViewHolder$bindView$2", "com_ss_android_ugc_aweme_shortvideo_ui_SyncBeautyMeViewHolder$bindView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        String simpleName;
        VideoSyncSettingItem videoSyncSettingItem = (VideoSyncSettingItem) aCListenerS55S0100000_18.l0;
        videoSyncSettingItem.getClass();
        XiguaVideoSyncHelper xiguaVideoSyncHelper = XiguaVideoSyncHelper.LIZ;
        FragmentActivity activity = videoSyncSettingItem.LIZIZ.getActivity();
        BaseShortVideoContext baseShortVideoContextLIZ = C718210Rzc.LIZ(videoSyncSettingItem.LIZ);
        ExtendedCommonItemView extendedCommonItemViewLJJIIJ = videoSyncSettingItem.LJJIIJ();
        VideoSyncSettingItem$clickSyncSetting$1 videoSyncSettingItem$clickSyncSetting$1 = new VideoSyncSettingItem$clickSyncSetting$1(videoSyncSettingItem);
        ALambdaS849S0100000_18 aLambdaS849S0100000_18 = new ALambdaS849S0100000_18(videoSyncSettingItem, 276);
        xiguaVideoSyncHelper.getClass();
        XiguaVideoSyncHelper.LIZIZ(activity, baseShortVideoContextLIZ, extendedCommonItemViewLJJIIJ, new C0T9Q[0], videoSyncSettingItem$clickSyncSetting$1, aLambdaS849S0100000_18);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS55S0100000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.set6.ite.VideoSyncSettingItem$refreshItemView$1$4", "com_ss_android_ugc_aweme_shortvideo_ui_common_settingsmanager_items_VideoSyncSettingItem$refreshItemView$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        String simpleName;
        VideoSyncSettingItemV2 videoSyncSettingItemV2 = (VideoSyncSettingItemV2) aCListenerS55S0100000_18.l0;
        if (videoSyncSettingItemV2.LJIIL.LIZ().LIZIZ) {
            CreativeStyleToastFactory.LJ(videoSyncSettingItemV2.LIZIZ.getActivity(), R.string.__res_0x7f118cc2, CreativeStyleToastFactory.ToastScene.PUBLISH);
        } else if (videoSyncSettingItemV2.LJIIL.LIZ().LIZ) {
            CreativeStyleToastFactory.LJ(videoSyncSettingItemV2.LIZIZ.getActivity(), R.string.__res_0x7f118cb8, CreativeStyleToastFactory.ToastScene.PUBLISH);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS55S0100000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.set6.ite.VideoSyncSettingItemV2$onCreateView$2$1$1", "com_ss_android_ugc_aweme_shortvideo_ui_common_settingsmanager_items_VideoSyncSettingItemV2$onCreateView$2$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        String simpleName;
        aCListenerS55S0100000_18.getClass();
        final C0T9I c0t9i = (C0T9I) aCListenerS55S0100000_18.l0;
        C0HHR.LJ(view, new C0T9N() { // from class: X.0T9K
            @Override // X.C0T9N
            public final void LIZ(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                accessibilityNodeInfoCompat.setContentDescription(c0t9i.itemView.getContext().getString(R.string.__res_0x7f11b959));
            }
        });
        XiguaVideoSyncHelper xiguaVideoSyncHelper = XiguaVideoSyncHelper.LIZ;
        BaseShortVideoContext baseShortVideoContext = ((C0T9I) aCListenerS55S0100000_18.l0).a;
        xiguaVideoSyncHelper.getClass();
        VideoSyncStruct videoSyncStructLIZLLL = XiguaVideoSyncHelper.LIZLLL(baseShortVideoContext);
        if (videoSyncStructLIZLLL != null) {
            C0T9I c0t9i2 = (C0T9I) aCListenerS55S0100000_18.l0;
            VideoSyncMob.LIZJ(VideoSyncSwitchType.SYNC.getValue(), videoSyncStructLIZLLL);
            if (C0T9W.LIZIZ()) {
                String strLIZIZ = ((C0T9G) PublishVideoSyncXiguaTextExperiment.LIZIZ.getValue()).LIZIZ();
                if (strLIZIZ != null) {
                    Context context = c0t9i2.c.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    String string = c0t9i2.c.getContext().getString(R.string.__res_0x7f11b959);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    XiguaVideoSyncHelper.LJIILJJIL(context, string, strLIZIZ, videoSyncStructLIZLLL);
                }
            } else {
                Context context2 = c0t9i2.c.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                String string2 = c0t9i2.c.getContext().getString(R.string.__res_0x7f11b959);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str = XiguaSyncVideoDialogMsgSettings.LIZ;
                SettingsManager settingsManager = SettingsManager.getInstance();
                XiguaSyncVideoDialogMsgSettings.XiguaVideoSyncTipsConfig xiguaVideoSyncTipsConfig = XiguaSyncVideoDialogMsgSettings.LJ;
                XiguaSyncVideoDialogMsgSettings.XiguaVideoSyncTipsConfig xiguaVideoSyncTipsConfig2 = (XiguaSyncVideoDialogMsgSettings.XiguaVideoSyncTipsConfig) settingsManager.getValueSafely("publish_main_video_sync_tips_config", XiguaSyncVideoDialogMsgSettings.XiguaVideoSyncTipsConfig.class, xiguaVideoSyncTipsConfig);
                if (xiguaVideoSyncTipsConfig2 == null) {
                    xiguaVideoSyncTipsConfig2 = xiguaVideoSyncTipsConfig;
                }
                String videoSync = xiguaVideoSyncTipsConfig2.getVideoSync();
                if (videoSync == null && (videoSync = xiguaVideoSyncTipsConfig.getVideoSync()) == null) {
                    videoSync = "";
                }
                XiguaVideoSyncHelper.LJIILJJIL(context2, string2, videoSync, videoSyncStructLIZLLL);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS55S0100000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.SyncVideoViewHolder$bindView$2", "com_ss_android_ugc_aweme_shortvideo_ui_SyncVideoViewHolder$bindView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        String simpleName;
        aCListenerS55S0100000_18.getClass();
        Context context = ((XiguaPublishFragment) aCListenerS55S0100000_18.l0).getContext();
        Intrinsics.checkNotNull(context);
        C757580Tgv c757580Tgv = new C757580Tgv(context);
        c757580Tgv.LIZJ(AppletPublishToast.STYLE.NORMAL_TOAST);
        Context context2 = ((XiguaPublishFragment) aCListenerS55S0100000_18.l0).getContext();
        Intrinsics.checkNotNull(context2);
        String string = context2.getString(R.string.__res_0x7f11b90d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c757580Tgv.LIZIZ(string);
        c757580Tgv.LIZ();
        c757580Tgv.LIZ.LIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS55S0100000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app23.pu.XiguaPublishFragment$modifyView$4", "com_ss_android_ugc_aweme_applet_publish_XiguaPublishFragment$modifyView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        String simpleName;
        C0TAH c0tah;
        SocialLastPermissionPublishSetting socialLastPermissionPublishSetting = (SocialLastPermissionPublishSetting) aCListenerS55S0100000_18.l0;
        PermissionWrapper permissionWrapper = socialLastPermissionPublishSetting.LJIILJJIL;
        if (permissionWrapper != null && (c0tah = (C0TAH) socialLastPermissionPublishSetting.LJIIL.getValue()) != null) {
            c0tah.LJIILIIL(new Pair<>(permissionWrapper, new C1FTD(AwemePermissionModifierTag.LAST_PUBLISH_PERMISSION_SETTING, socialLastPermissionPublishSetting.LJIIJJI.LIZ.getCreationId(), C535410KsS.LIZIZ())));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS55S0100000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.cam1.per.SocialLastPermissionPublishSetting$onCreateView$1$1", "com_ss_android_ugc_aweme_social_camera_permission_SocialLastPermissionPublishSetting$onCreateView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        CheckBox checkBox = ((ProfileGuideTtAvatarSyncDialogFragment) aCListenerS55S0100000_18.l0).avatarCheckBox;
        String simpleName = null;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarCheckBox");
            checkBox = null;
        }
        if (checkBox.isChecked()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("toutiao_profile_update_dialog_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfileGuideTtAvatarSyncDialogFragment", "com.ss.android.ugc.aweme.profile.guide.ProfileGuideTtAvatarSyncDialogFragment$onViewCreated$2", "com_ss_android_ugc_aweme_profile_guide_ProfileGuideTtAvatarSyncDialogFragment$onViewCreated$2__onClick$___twin___", "(Landroid/view/View;)V", "0");
            ((C0VMG) AccountProxyService.bindService()).LIZ(((ProfileGuideTtAvatarSyncDialogFragment) aCListenerS55S0100000_18.l0).getActivity(), new C748060TFx("toutiao_avatar", true), (ProfileGuideTtAvatarSyncDialogFragment) aCListenerS55S0100000_18.l0);
        } else {
            ((ProfileGuideTtAvatarSyncDialogFragment) aCListenerS55S0100000_18.l0).dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS55S0100000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.gu.ProfileGuideTtAvatarSyncDialogFragment$onViewCreated$2", "com_ss_android_ugc_aweme_profile_guide_ProfileGuideTtAvatarSyncDialogFragment$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        Boolean boolValueOf;
        List<ChapterDetail> listLJIIIZ;
        ChapterInjectVideoControlView chapterInjectVideoControlView = (ChapterInjectVideoControlView) aCListenerS55S0100000_18.l0;
        boolean z = !chapterInjectVideoControlView.i;
        chapterInjectVideoControlView.i = z;
        DuxRadio duxRadio = chapterInjectVideoControlView.d;
        if (duxRadio != null) {
            duxRadio.setChecked(z);
        }
        InterfaceC1897500zMv interfaceC1897500zMv = chapterInjectVideoControlView.g;
        if (interfaceC1897500zMv != null) {
            interfaceC1897500zMv.LJJJLL(chapterInjectVideoControlView.i);
        }
        ChapterMob chapterMob = chapterInjectVideoControlView.h;
        String simpleName = null;
        if (chapterMob != null) {
            boolean z2 = chapterInjectVideoControlView.i;
            InterfaceC1897500zMv interfaceC1897500zMv2 = chapterInjectVideoControlView.g;
            if (interfaceC1897500zMv2 != null && (listLJIIIZ = interfaceC1897500zMv2.LJIIIZ()) != null) {
                boolValueOf = Boolean.valueOf(!listLJIIIZ.isEmpty());
            } else {
                boolValueOf = null;
            }
            chapterMob.LJIILLIIL(boolValueOf, z2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS55S0100000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.edi.ChapterInjectVideoControlView$initInjectAware$1", "com_ss_android_ugc_aweme_shortvideo_edit_chapter_edit_ChapterInjectVideoControlView$initInjectAware$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        String simpleName;
        ExpandModule expandModule = (ExpandModule) aCListenerS55S0100000_18.l0;
        if (expandModule.r.k) {
            expandModule.LJFF();
            C759230Tja c759230Tja = expandModule.f12472J;
            if (c759230Tja != null) {
                c759230Tja.LIZIZ(false);
            }
            C759290Tjg c759290Tjg = expandModule.K;
            if (c759290Tjg != null) {
                c759290Tjg.LIZLLL(false);
            }
            VideoPublishEditModel model = expandModule.f;
            Intrinsics.checkNotNullParameter(model, "model");
            CreativeMonitorExperiment.LJII("click_open_long_title", new ALambdaS86S0110000_16(model, false, 16));
        } else {
            if (expandModule.u.LIZLLL) {
                expandModule.LIZJ();
            } else {
                expandModule.C = true;
                expandModule.f12475t.requestFocus();
                InputMethodManager inputMethodManager = expandModule.w;
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(expandModule.f12475t, 2);
                }
            }
            C759230Tja c759230Tja2 = expandModule.f12472J;
            if (c759230Tja2 != null) {
                c759230Tja2.LIZIZ(true);
            }
            C759290Tjg c759290Tjg2 = expandModule.K;
            if (c759290Tjg2 != null) {
                c759290Tjg2.LIZLLL(true);
            }
            ExpandableLinearLayout expandableLinearLayout = expandModule.r;
            if (expandableLinearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(expandableLinearLayout, new View.OnClickListener() { // from class: X.04jy
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, ViewOnClickListenerC1224704jy.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1224704jy viewOnClickListenerC1224704jy, View view2) {
                        String simpleName2;
                        viewOnClickListenerC1224704jy.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1224704jy.toString());
                                sb.append(',');
                                if (view2 == null) {
                                    simpleName2 = null;
                                } else {
                                    simpleName2 = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName2);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.exp6.ExpandModule$onExpandButtonClick$1", "com_ss_android_ugc_aweme_shortvideo_expand_ExpandModule$onExpandButtonClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            VideoPublishEditModel model2 = expandModule.f;
            Intrinsics.checkNotNullParameter(model2, "model");
            CreativeMonitorExperiment.LJII("click_open_long_title", new ALambdaS86S0110000_16(model2, true, 16));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS55S0100000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.exp6.ExpandModule$2", "com_ss_android_ugc_aweme_shortvideo_expand_ExpandModule$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        int length;
        String simpleName;
        ValueAnimator valueAnimator = ((ExpandModule) aCListenerS55S0100000_18.l0).r.g;
        int length2 = 0;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            ((ExpandModule) aCListenerS55S0100000_18.l0).LJFF();
            ((ExpandModule) aCListenerS55S0100000_18.l0).LJIIL(false, false);
            ExpandModule expandModule = (ExpandModule) aCListenerS55S0100000_18.l0;
            VideoPublishEditModel videoPublishEditModel = expandModule.f;
            Editable text = expandModule.s.getText();
            if (text != null) {
                length = text.length();
            } else {
                length = 0;
            }
            Editable text2 = ((ExpandModule) aCListenerS55S0100000_18.l0).f12475t.getText();
            if (text2 != null) {
                length2 = text2.length();
            }
            PublishMobHelper.LJIILJJIL(length + length2, videoPublishEditModel);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS55S0100000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.exp6.ExpandModule$doneViewClickListener$1", "com_ss_android_ugc_aweme_shortvideo_expand_ExpandModule$doneViewClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        String simpleName;
        ValueAnimator valueAnimator = ((ExpandModule) aCListenerS55S0100000_18.l0).r.g;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            ExpandModule expandModule = (ExpandModule) aCListenerS55S0100000_18.l0;
            if ((expandModule.a instanceof ImagesPublishActivity) && expandModule.f.isImageEditMode() && expandModule.f.getImageAlbumData() != null && expandModule.f.getImageAlbumData().getImageAlbumItems() != null && expandModule.f.getImageAlbumData().getImageAlbumItems().isEmpty()) {
                CreativeStyleToastFactory.LIZLLL(C2268221DjV.LIZIZ(), ((ExpandModule) aCListenerS55S0100000_18.l0).a.getString(R.string.__res_0x7f11672b, "发布"), CreativeStyleToastFactory.ToastScene.PUBLISH);
            } else {
                ComponentCallbacks2 componentCallbacks2 = ((ExpandModule) aCListenerS55S0100000_18.l0).a;
                if (componentCallbacks2 instanceof C0TIX) {
                    ((C0TIX) componentCallbacks2).q1();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS55S0100000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.exp6.ExpandModule$publishViewClickListener$1", "com_ss_android_ugc_aweme_shortvideo_expand_ExpandModule$publishViewClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$24(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        C0TH7 c0th7 = (C0TH7) aCListenerS55S0100000_18.l0;
        if (c0th7.D.isChecked()) {
            c0th7.D.setChecked(true);
            final View viewInflate = View.inflate(c0th7.getContext(), R.layout.__res_0x7f0d2013, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rqm), new ACListenerS258S0000000_2(10));
            if (c0th7.getContext() != null) {
                Context context = c0th7.getContext();
                C1DRD c1drd = new C1DRD();
                c1drd.LIZIZ(c0th7.getContext().getString(R.string.__res_0x7f116b88), new ACListenerS545S0100000_18(c0th7, 12));
                c1drd.LIZ(c0th7.getContext().getString(R.string.__res_0x7f116b86), new ACListenerS545S0100000_18(c0th7, 13));
                InterfaceC2260331DSi interfaceC2260331DSi = new InterfaceC2260331DSi() { // from class: X.0TIy
                    @Override // X.InterfaceC2260331DSi
                    public final void LIZ(Dialog dialog) {
                    }

                    @Override // X.InterfaceC2260331DSi
                    public final void LIZIZ(Context context2, FrameLayout frameLayout) {
                        frameLayout.addView(viewInflate);
                    }
                };
                C2260271DSc c2260271DSc = c1drd.LIZ;
                c2260271DSc.LJIILIIL = interfaceC2260331DSi;
                c2260271DSc.LJIILL = false;
                CreativeStyleDialogFactory.LIZ(context, 1808, c1drd).show();
                return;
            }
            return;
        }
        c0th7.D.setChecked(true);
    }

    public static void LIZ$12(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        aCListenerS55S0100000_18.getClass();
        final C0T9P c0t9p = (C0T9P) aCListenerS55S0100000_18.l0;
        C0HHR.LJ(view, new C0T9N() { // from class: X.0T9V
            @Override // X.C0T9N
            public final void LIZ(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                accessibilityNodeInfoCompat.setContentDescription(c0t9p.itemView.getContext().getString(R.string.__res_0x7f11b917));
            }
        });
        XiguaVideoSyncHelper xiguaVideoSyncHelper = XiguaVideoSyncHelper.LIZ;
        Context context = ((C0T9P) aCListenerS55S0100000_18.l0).c.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String string = ((C0T9P) aCListenerS55S0100000_18.l0).c.getContext().getString(R.string.__res_0x7f11b917);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = ((C0T9P) aCListenerS55S0100000_18.l0).c.getContext().getString(R.string.__res_0x7f11b972);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        xiguaVideoSyncHelper.getClass();
        String simpleName = null;
        final View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2767, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title)).setText(string);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nhr)).setText(string2);
        C1044620dBJ.LJJJLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.sr_), (int) UIUtils.dip2Px(context, 250.0f));
        C1DRD c1drd = new C1DRD();
        c1drd.LIZJ(new InterfaceC2260331DSi() { // from class: X.0T9b
            @Override // X.InterfaceC2260331DSi
            public final void LIZ(Dialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            @Override // X.InterfaceC2260331DSi
            public final void LIZIZ(Context context2, FrameLayout parentView) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                parentView.addView(viewInflate);
            }
        });
        c1drd.LIZIZ(context.getString(R.string.__res_0x7f114e01), new DialogInterface.OnClickListener() { // from class: X.05W4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                try {
                    dialogInterface.dismiss();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pu.XiguaVideoSyncHelper$exclusiveTipsDialog$1$2", "ocl", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
        CreativeStyleDialogFactory.LIZ(context, 1805, c1drd).show();
        VideoSyncStruct videoSyncStructLIZLLL = XiguaVideoSyncHelper.LIZLLL(((C0T9P) aCListenerS55S0100000_18.l0).a);
        if (videoSyncStructLIZLLL != null) {
            VideoSyncMob.LIZJ(VideoSyncSwitchType.EXCLUSIVE.getValue(), videoSyncStructLIZLLL);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS55S0100000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.VideoExclusiveViewHolder$bindView$2", "com_ss_android_ugc_aweme_shortvideo_ui_VideoExclusiveViewHolder$bindView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$22(Y.ACListenerS55S0100000_18 r11, android.view.View r12) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS55S0100000_18.LIZ$22(Y.ACListenerS55S0100000_18, android.view.View):void");
    }

    public static void LIZ$3(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        boolean z;
        XiguaPublishFragment xiguaPublishFragment = (XiguaPublishFragment) aCListenerS55S0100000_18.l0;
        xiguaPublishFragment.getClass();
        String simpleName = null;
        CreativeMonitorExperiment.LJII("micro_app_click_publish_video", new ALambdaS39S2100000_18(xiguaPublishFragment, "micro_app_click_publish_video", (String) null, 0));
        if (!((XiguaPublishFragment) aCListenerS55S0100000_18.l0).KV()) {
            Context context = ((XiguaPublishFragment) aCListenerS55S0100000_18.l0).getContext();
            Intrinsics.checkNotNull(context);
            C757580Tgv c757580Tgv = new C757580Tgv(context);
            c757580Tgv.LIZJ(AppletPublishToast.STYLE.NORMAL_TOAST);
            Context context2 = ((XiguaPublishFragment) aCListenerS55S0100000_18.l0).getContext();
            Intrinsics.checkNotNull(context2);
            String string = context2.getString(R.string.__res_0x7f11b92a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c757580Tgv.LIZIZ(string);
            c757580Tgv.LIZ();
            c757580Tgv.LIZ.LIZ();
        } else {
            XiguaPublishFragment xiguaPublishFragment2 = (XiguaPublishFragment) aCListenerS55S0100000_18.l0;
            xiguaPublishFragment2.getClass();
            new AppletXiguaPublishSaveInfo(0, false, 0, "", "", "", "", false, false, "", "", "", "", 0L, 0);
            if (xiguaPublishFragment2.xV().getMEditText().length() >= 5) {
                String string2 = xiguaPublishFragment2.xV().getMEditText().getText().toString();
                String str = xiguaPublishFragment2.f8610t;
                if (str == null) {
                    str = "";
                }
                AppletXiguaPublishSaveInfo appletXiguaPublishSaveInfo = new AppletXiguaPublishSaveInfo(0, false, 0, "", "", "", "", false, false, string2, str, "", "", 0L, 0);
                if (xiguaPublishFragment2.f8610t == null) {
                    z = false;
                } else {
                    z = true;
                }
                CreativeMonitorExperiment.LJII("micro_app_my_video_actually_publish", new ALambdaS39S2100000_18(xiguaPublishFragment2, "micro_app_my_video_actually_publish", (String) null, 0));
                C754840TcV c754840TcVWV = xiguaPublishFragment2.wV();
                ALambdaS849S0100000_18 aLambdaS849S0100000_18 = new ALambdaS849S0100000_18(xiguaPublishFragment2, 4);
                ALambdaS849S0100000_18 aLambdaS849S0100000_182 = new ALambdaS849S0100000_18(xiguaPublishFragment2, 5);
                c754840TcVWV.getClass();
                if (z) {
                    C1382910lyw.LJI(new ALambdaS241S0300000_18(c754840TcVWV, (C754840TcV) appletXiguaPublishSaveInfo, (AppletXiguaPublishSaveInfo) aLambdaS849S0100000_18, (Function0<Unit>) 3), new ALambdaS886S0100000_2(aLambdaS849S0100000_182, (Function0<Unit>) 172), false);
                } else {
                    c754840TcVWV.LIZ(appletXiguaPublishSaveInfo, false);
                    aLambdaS849S0100000_18.invoke();
                }
            } else {
                Context context3 = xiguaPublishFragment2.getContext();
                Intrinsics.checkNotNull(context3);
                C757580Tgv c757580Tgv2 = new C757580Tgv(context3);
                c757580Tgv2.LIZJ(AppletPublishToast.STYLE.NORMAL_TOAST);
                Context context4 = xiguaPublishFragment2.getContext();
                Intrinsics.checkNotNull(context4);
                String string3 = context4.getString(R.string.__res_0x7f11b95d);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                c757580Tgv2.LIZIZ(string3);
                c757580Tgv2.LIZ();
                c757580Tgv2.LIZ.LIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS55S0100000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app23.pu.XiguaPublishFragment$modifyView$5", "com_ss_android_ugc_aweme_applet_publish_XiguaPublishFragment$modifyView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) {
        String simpleName;
        if (((XiguaPublishFragment) aCListenerS55S0100000_18.l0).CV().getPreviewInfo().getPreviewVideoLength() < 60000 && !((XiguaPublishFragment) aCListenerS55S0100000_18.l0).AV().getMSwitch().isChecked()) {
            Context context = ((XiguaPublishFragment) aCListenerS55S0100000_18.l0).getContext();
            Intrinsics.checkNotNull(context);
            C757580Tgv c757580Tgv = new C757580Tgv(context);
            c757580Tgv.LIZJ(AppletPublishToast.STYLE.NORMAL_TOAST);
            Context context2 = ((XiguaPublishFragment) aCListenerS55S0100000_18.l0).getContext();
            Intrinsics.checkNotNull(context2);
            String string = context2.getString(R.string.__res_0x7f11b90c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c757580Tgv.LIZIZ(string);
            c757580Tgv.LIZ();
            c757580Tgv.LIZ.LIZ();
        } else if (!((XiguaPublishFragment) aCListenerS55S0100000_18.l0).FV().getMSwitch().isChecked() && !((XiguaPublishFragment) aCListenerS55S0100000_18.l0).AV().getMSwitch().isChecked()) {
            Context context3 = ((XiguaPublishFragment) aCListenerS55S0100000_18.l0).getContext();
            Intrinsics.checkNotNull(context3);
            C757580Tgv c757580Tgv2 = new C757580Tgv(context3);
            c757580Tgv2.LIZJ(AppletPublishToast.STYLE.NORMAL_TOAST);
            Context context4 = ((XiguaPublishFragment) aCListenerS55S0100000_18.l0).getContext();
            Intrinsics.checkNotNull(context4);
            String string2 = context4.getString(R.string.__res_0x7f11b925);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c757580Tgv2.LIZIZ(string2);
            c757580Tgv2.LIZ();
            c757580Tgv2.LIZ.LIZ();
        } else if (((XiguaPublishFragment) aCListenerS55S0100000_18.l0).AV().getMSwitch().isChecked()) {
            ((XiguaPublishFragment) aCListenerS55S0100000_18.l0).AV().getMSwitch().setChecked(false);
            ((XiguaPublishFragment) aCListenerS55S0100000_18.l0).AV().getMSwitch().setEnableTouch(false);
        } else {
            ((XiguaPublishFragment) aCListenerS55S0100000_18.l0).AV().getMSwitch().setChecked(true);
            ((XiguaPublishFragment) aCListenerS55S0100000_18.l0).AV().getMSwitch().setEnableTouch(true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS55S0100000_18.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app23.pu.XiguaPublishFragment$publishView$2", "com_ss_android_ugc_aweme_applet_publish_XiguaPublishFragment$publishView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x01c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$17(Y.ACListenerS55S0100000_18 r42, android.view.View r43) {
        /*
            Method dump skipped, instructions count: 814
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS55S0100000_18.LIZ$17(Y.ACListenerS55S0100000_18, android.view.View):void");
    }

    public static void LIZ$19(ACListenerS55S0100000_18 aCListenerS55S0100000_18, View view) throws JSONException {
        Float fValueOf;
        Integer numValueOf;
        String str;
        aCListenerS55S0100000_18.getClass();
        final C0T9H c0t9h = (C0T9H) aCListenerS55S0100000_18.l0;
        C0HHR.LJ(view, new C0T9N() { // from class: X.0T9M
            @Override // X.C0T9N
            public final void LIZ(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                accessibilityNodeInfoCompat.setContentDescription(c0t9h.itemView.getContext().getString(R.string.__res_0x7f11b931));
            }
        });
        XiguaVideoSyncHelper xiguaVideoSyncHelper = XiguaVideoSyncHelper.LIZ;
        BaseShortVideoContext baseShortVideoContext = ((C0T9H) aCListenerS55S0100000_18.l0).a;
        xiguaVideoSyncHelper.getClass();
        VideoSyncStruct videoSyncStructLIZLLL = XiguaVideoSyncHelper.LIZLLL(baseShortVideoContext);
        if (videoSyncStructLIZLLL != null) {
            VideoSyncMob.LIZJ(VideoSyncSwitchType.ORIGINAL.getValue(), videoSyncStructLIZLLL);
        }
        Context context = ((C0T9H) aCListenerS55S0100000_18.l0).c.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String string = ((C0T9H) aCListenerS55S0100000_18.l0).c.getContext().getString(R.string.__res_0x7f11b931);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        final C0T9H c0t9h2 = (C0T9H) aCListenerS55S0100000_18.l0;
        c0t9h2.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0t9h2.e.getText());
        sb.append(c0t9h2.e.getLinkText());
        String strRelease = StringBuilderCache.release(sb);
        SpannableString spannableString = new SpannableString(strRelease);
        Integer numValueOf2 = null;
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strRelease, c0t9h2.e.getLinkText(), 0, false, 6, (Object) null);
        int length = c0t9h2.e.getLinkText().length() + iIndexOf$default;
        Intrinsics.checkNotNullExpressionValue(c0t9h2.c.getContext(), "getContext(...)");
        JSONObject jSONObject = new JSONObject();
        VideoSyncStruct videoSyncStructLIZLLL2 = XiguaVideoSyncHelper.LIZLLL(c0t9h2.a);
        String simpleName = null;
        if (videoSyncStructLIZLLL2 != null) {
            numValueOf2 = Integer.valueOf(videoSyncStructLIZLLL2.getRewardAuthorType());
        }
        JSONObject jSONObjectPut = jSONObject.put("author_plan_status", numValueOf2);
        Object[] objArr = new Object[1];
        VideoSyncStruct videoSyncStructLIZLLL3 = XiguaVideoSyncHelper.LIZLLL(c0t9h2.a);
        if (videoSyncStructLIZLLL3 != null) {
            fValueOf = Float.valueOf(videoSyncStructLIZLLL3.getVideoLength());
        } else {
            fValueOf = null;
        }
        objArr[0] = fValueOf;
        String str2 = String.format("%.2f", Arrays.copyOf(objArr, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        JSONObject jSONObjectPut2 = jSONObjectPut.put("video_duration", Float.valueOf(Float.parseFloat(str2)));
        VideoSyncStruct videoSyncStructLIZLLL4 = XiguaVideoSyncHelper.LIZLLL(c0t9h2.a);
        if (videoSyncStructLIZLLL4 != null) {
            numValueOf = Integer.valueOf(videoSyncStructLIZLLL4.getLandScapeStatus());
        } else {
            numValueOf = null;
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("video_landscape_status", numValueOf);
        if (VideoSyncModel.INSTANCE.isOpenOriginal()) {
            str = "on";
        } else {
            str = "off";
        }
        JSONObject jSONObjectPut4 = jSONObjectPut3.put("original_content_status", str).put("exclusive_status", XiguaVideoSyncHelper.LJIIIIZZ(XiguaVideoSyncHelper.LIZLLL(c0t9h2.a)));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sslocal://webview?url=");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(c0t9h2.e.getLink());
        sb3.append("&event_leave_params=");
        sb3.append(jSONObjectPut4);
        sb2.append(URLEncoder.encode(StringBuilderCache.release(sb3), "UTF-8"));
        final String url = StringBuilderCache.release(sb2);
        Intrinsics.checkNotNullParameter(url, "url");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new URLSpan(url, c0t9h2) { // from class: com.ss.android.ugc.aweme.shortvideo.ui.VideoOriginalViewHolder$getUrlSpan$1
            public final /* synthetic */ String a;
            public final /* synthetic */ C0T9H b;

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498d"));
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Activity activitySafeCastActivity;
                Intrinsics.checkNotNullParameter(widget, "widget");
                if (!NoDoubleClickUtils.isDoubleClick(widget) && (activitySafeCastActivity = XGUIUtils.safeCastActivity(this.b.c.getContext())) != null && (activitySafeCastActivity instanceof AppCompatActivity)) {
                    C2268221DjV.LIZ().LJI().LIZIZ(activitySafeCastActivity, new Bundle(), this.a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(url);
                this.a = url;
                this.b = c0t9h2;
            }
        }, iIndexOf$default, length, 17);
        final View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2767, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title)).setText(string);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nhr);
        textView.setText(spannableString);
        textView.setMovementMethod(new LinkMovementMethod());
        C1DRD c1drd = new C1DRD();
        c1drd.LIZJ(new InterfaceC2260331DSi() { // from class: X.0T9c
            @Override // X.InterfaceC2260331DSi
            public final void LIZ(Dialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            @Override // X.InterfaceC2260331DSi
            public final void LIZIZ(Context context2, FrameLayout parentView) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                parentView.addView(viewInflate);
            }
        });
        c1drd.LIZIZ(context.getString(R.string.__res_0x7f114e01), new DialogInterface.OnClickListener() { // from class: X.05W5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                try {
                    dialogInterface.dismiss();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pu.XiguaVideoSyncHelper$originalTipsDialog$1$2", "ocl", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
        CreativeStyleDialogFactory.LIZ(context, 1805, c1drd).show();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(System.currentTimeMillis());
                sb4.append(",2,");
                sb4.append(aCListenerS55S0100000_18.toString());
                sb4.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb4.append(simpleName);
                sb4.append(',');
                sb4.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb4.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.VideoOriginalViewHolder$bindView$2", "com_ss_android_ugc_aweme_shortvideo_ui_VideoOriginalViewHolder$bindView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS55S0100000_18(VideoSyncSettingItemV2 videoSyncSettingItemV2, DisplayPosition displayPosition, int i, int i2) {
        this.$t = i2;
        this.l0 = videoSyncSettingItemV2;
    }
}
