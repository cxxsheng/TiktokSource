package Y;

import X.C0XNL;
import X.C1ELH;
import X.C1EM5;
import X.C1EP0;
import X.C2277371DyG;
import X.C2277851Dz2;
import X.C2277931DzA;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1162704Zy;
import X.InterfaceC2295071Eli;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.titleattached.FormatLiveTitleAttachedUI;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.widget.crop.CustomThemeCropFragment;
import com.bytedance.android.livesdk.widget.crop.PinchImageView;
import com.bytedance.android.livesdk.widget.crop.PreviewBoxViewV2;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.widget.guide.InquiryGuideDialog;
import com.bytedance.widget.guide.LongPicDesktopGuideDialog;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class ACListenerS85S0100000_49 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    public static final void onClick$13(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        InquiryGuideDialog.m665onViewCreated$lambda3((InquiryGuideDialog) aCListenerS85S0100000_49.l0, view);
    }

    public static final void onClick$14(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        InquiryGuideDialog.m666onViewCreated$lambda4((InquiryGuideDialog) aCListenerS85S0100000_49.l0, view);
    }

    public static final void onClick$15(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        InquiryGuideDialog.m667onViewCreated$lambda5((InquiryGuideDialog) aCListenerS85S0100000_49.l0, view);
    }

    public static final void onClick$16(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        LongPicDesktopGuideDialog.m670onViewCreated$lambda0((LongPicDesktopGuideDialog) aCListenerS85S0100000_49.l0, view);
    }

    public static final void onClick$17(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        LongPicDesktopGuideDialog.m671onViewCreated$lambda3$lambda2((LongPicDesktopGuideDialog) aCListenerS85S0100000_49.l0, view);
    }

    public static final void onClick$18(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        ((Function0) aCListenerS85S0100000_49.l0).invoke();
    }

    public static final void onClick$19(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        ((Function0) aCListenerS85S0100000_49.l0).invoke();
    }

    public static final void onClick$20(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        ((Function0) aCListenerS85S0100000_49.l0).invoke();
    }

    public static final void onClick$21(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        ((Function0) aCListenerS85S0100000_49.l0).invoke();
    }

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
        }
    }

    public static final void onClick$8(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        ((C1EM5) aCListenerS85S0100000_49.l0).GV();
    }

    public static final void onClick$9(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        ((C1EM5) aCListenerS85S0100000_49.l0).GV();
    }

    public ACListenerS85S0100000_49(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS85S0100000_49, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS85S0100000_49.class.getName());
            LIZ$0(aCListenerS85S0100000_49, view);
        }
    }

    public static final void onClick$1(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS85S0100000_49, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS85S0100000_49.class.getName());
            LIZ$1(aCListenerS85S0100000_49, view);
        }
    }

    public static final void onClick$11(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        C1EP0 c1ep0 = (C1EP0) aCListenerS85S0100000_49.l0;
        c1ep0.j2(c1ep0.e.get(c1ep0.f));
    }

    public static final void onClick$12(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        C1EP0 c1ep0 = (C1EP0) aCListenerS85S0100000_49.l0;
        c1ep0.j2(c1ep0.e.get(c1ep0.f));
    }

    public static final void onClick$2(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS85S0100000_49, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS85S0100000_49.class.getName());
            LIZ$2(aCListenerS85S0100000_49, view);
        }
    }

    public static final void onClick$3(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS85S0100000_49, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS85S0100000_49.class.getName());
            LIZ$3(aCListenerS85S0100000_49, view);
        }
    }

    public static final void onClick$4(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS85S0100000_49, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS85S0100000_49.class.getName());
            LIZ$4(aCListenerS85S0100000_49, view);
        }
    }

    public static final void onClick$5(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS85S0100000_49, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS85S0100000_49.class.getName());
            LIZ$5(aCListenerS85S0100000_49, view);
        }
    }

    public static final void onClick$6(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS85S0100000_49, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS85S0100000_49.class.getName());
            LIZ$6(aCListenerS85S0100000_49, view);
        }
    }

    public static final void onClick$7(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        C1ELH c1elh = (C1ELH) aCListenerS85S0100000_49.l0;
        c1elh.d.enterHistory();
        c1elh.d.keva.storeBoolean("yellow_keva", true);
        c1elh.d.mHistoryYellowPoint.setVisibility(8);
    }

    public static final void onClick$10(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        C1EM5 c1em5 = (C1EM5) aCListenerS85S0100000_49.l0;
        c1em5.getClass();
        C1EM5.JV(1L);
        C2359291HGy.LIZLLL().sendLog("livesdk_drawer_page_inspire_live_button_click", null, IRoom.class, C274780Aj3.class);
        c1em5.GV();
    }

    public static void LIZ$1(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        long avatarUid;
        C2277931DzA c2277931DzA;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        FormatLiveRoom value;
        FormatLiveRoom.AvatarInfo avatarInfo;
        FormatLiveServiceLogic formatLiveServiceLogic = ((C2277851Dz2) aCListenerS85S0100000_49.l0).i;
        if (formatLiveServiceLogic != null && (c2277931DzA = formatLiveServiceLogic.c) != null && (interfaceC1162704ZyPl1 = c2277931DzA.pl1()) != null && (value = interfaceC1162704ZyPl1.getValue()) != null && (avatarInfo = value.getAvatarInfo()) != null) {
            avatarUid = avatarInfo.getAvatarUid();
        } else {
            avatarUid = 0;
        }
        String simpleName = null;
        if (avatarUid > 0) {
            TransmitHandler transmitHandler = FormatUtil.LIZ;
            String strValueOf = String.valueOf(avatarUid);
            Context context = ((C2277851Dz2) aCListenerS85S0100000_49.l0).a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FormatUtil.LJIILIIL(strValueOf, context, true, null);
            FormatLiveLogServiceLogic formatLiveLogServiceLogic = ((C2277851Dz2) aCListenerS85S0100000_49.l0).j;
            if (formatLiveLogServiceLogic != null) {
                formatLiveLogServiceLogic.LJIIZILJ("avatar_live_click_user", null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS85S0100000_49.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.cleanscreen.mes.vh.FormatLiveChatMsgViewHolderV2$bind$10", "com_bytedance_android_format_live_rips_interaction_cleanscreen_message_vh_FormatLiveChatMsgViewHolderV2$bind$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        long avatarUid;
        C2277931DzA c2277931DzA;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        FormatLiveRoom value;
        FormatLiveRoom.AvatarInfo avatarInfo;
        FormatLiveServiceLogic formatLiveServiceLogic = ((C2277851Dz2) aCListenerS85S0100000_49.l0).i;
        if (formatLiveServiceLogic != null && (c2277931DzA = formatLiveServiceLogic.c) != null && (interfaceC1162704ZyPl1 = c2277931DzA.pl1()) != null && (value = interfaceC1162704ZyPl1.getValue()) != null && (avatarInfo = value.getAvatarInfo()) != null) {
            avatarUid = avatarInfo.getAvatarUid();
        } else {
            avatarUid = 0;
        }
        String simpleName = null;
        if (avatarUid > 0) {
            TransmitHandler transmitHandler = FormatUtil.LIZ;
            String strValueOf = String.valueOf(avatarUid);
            Context context = ((C2277851Dz2) aCListenerS85S0100000_49.l0).a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FormatUtil.LJIILIIL(strValueOf, context, true, null);
            FormatLiveLogServiceLogic formatLiveLogServiceLogic = ((C2277851Dz2) aCListenerS85S0100000_49.l0).j;
            if (formatLiveLogServiceLogic != null) {
                formatLiveLogServiceLogic.LJIIZILJ("avatar_live_click_user", null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS85S0100000_49.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.cleanscreen.mes.vh.FormatLiveChatMsgViewHolderV2$bind$9", "com_bytedance_android_format_live_rips_interaction_cleanscreen_message_vh_FormatLiveChatMsgViewHolderV2$bind$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        long avatarUid;
        C2277931DzA c2277931DzA;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        FormatLiveRoom value;
        FormatLiveRoom.AvatarInfo avatarInfo;
        FormatLiveServiceLogic formatLiveServiceLogic = ((C2277371DyG) aCListenerS85S0100000_49.l0).g;
        if (formatLiveServiceLogic != null && (c2277931DzA = formatLiveServiceLogic.c) != null && (interfaceC1162704ZyPl1 = c2277931DzA.pl1()) != null && (value = interfaceC1162704ZyPl1.getValue()) != null && (avatarInfo = value.getAvatarInfo()) != null) {
            avatarUid = avatarInfo.getAvatarUid();
        } else {
            avatarUid = 0;
        }
        String simpleName = null;
        if (avatarUid > 0) {
            TransmitHandler transmitHandler = FormatUtil.LIZ;
            String strValueOf = String.valueOf(avatarUid);
            Context context = ((C2277371DyG) aCListenerS85S0100000_49.l0).a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FormatUtil.LJIILIIL(strValueOf, context, true, null);
            FormatLiveLogServiceLogic formatLiveLogServiceLogic = ((C2277371DyG) aCListenerS85S0100000_49.l0).h;
            if (formatLiveLogServiceLogic != null) {
                formatLiveLogServiceLogic.LJIIZILJ("avatar_live_click_user", null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS85S0100000_49.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.cleanscreen.mes.vh.FormatLiveReplyMsgViewHolderV2$bind$3", "com_bytedance_android_format_live_rips_interaction_cleanscreen_message_vh_FormatLiveReplyMsgViewHolderV2$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        long avatarUid;
        C2277931DzA c2277931DzA;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        FormatLiveRoom value;
        FormatLiveRoom.AvatarInfo avatarInfo;
        FormatLiveServiceLogic formatLiveServiceLogic = ((C2277371DyG) aCListenerS85S0100000_49.l0).g;
        if (formatLiveServiceLogic != null && (c2277931DzA = formatLiveServiceLogic.c) != null && (interfaceC1162704ZyPl1 = c2277931DzA.pl1()) != null && (value = interfaceC1162704ZyPl1.getValue()) != null && (avatarInfo = value.getAvatarInfo()) != null) {
            avatarUid = avatarInfo.getAvatarUid();
        } else {
            avatarUid = 0;
        }
        String simpleName = null;
        if (avatarUid > 0) {
            TransmitHandler transmitHandler = FormatUtil.LIZ;
            String strValueOf = String.valueOf(avatarUid);
            Context context = ((C2277371DyG) aCListenerS85S0100000_49.l0).a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FormatUtil.LJIILIIL(strValueOf, context, true, null);
            FormatLiveLogServiceLogic formatLiveLogServiceLogic = ((C2277371DyG) aCListenerS85S0100000_49.l0).h;
            if (formatLiveLogServiceLogic != null) {
                formatLiveLogServiceLogic.LJIIZILJ("avatar_live_click_user", null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS85S0100000_49.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.cleanscreen.mes.vh.FormatLiveReplyMsgViewHolderV2$bind$4", "com_bytedance_android_format_live_rips_interaction_cleanscreen_message_vh_FormatLiveReplyMsgViewHolderV2$bind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        long avatarUid;
        String simpleName;
        C2277931DzA c2277931DzA;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        FormatLiveRoom value;
        FormatLiveRoom.AvatarInfo avatarInfo;
        AnimationImageView animationImageView = ((FormatLiveTitleAttachedUI) aCListenerS85S0100000_49.l0).followBtn;
        if (animationImageView != null) {
            animationImageView.setAnimation("anim_follow_people_style_new.json");
        }
        AnimationImageView animationImageView2 = ((FormatLiveTitleAttachedUI) aCListenerS85S0100000_49.l0).followBtn;
        if (animationImageView2 != null) {
            animationImageView2.playAnimation();
        }
        FormatLiveServiceLogic liveServiceLogic = ((FormatLiveTitleAttachedUI) aCListenerS85S0100000_49.l0).getLiveServiceLogic();
        if (liveServiceLogic != null && (c2277931DzA = liveServiceLogic.c) != null && (interfaceC1162704ZyPl1 = c2277931DzA.pl1()) != null && (value = interfaceC1162704ZyPl1.getValue()) != null && (avatarInfo = value.getAvatarInfo()) != null) {
            avatarUid = avatarInfo.getAvatarUid();
        } else {
            avatarUid = 0;
        }
        ((FormatLiveTitleAttachedUI) aCListenerS85S0100000_49.l0).triggerFollow(String.valueOf(avatarUid));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS85S0100000_49.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.nocleanscreen.titleattached.FormatLiveTitleAttachedUI$onViewCreated$5", "com_bytedance_android_format_live_rips_interaction_nocleanscreen_titleattached_FormatLiveTitleAttachedUI$onViewCreated$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS85S0100000_49 aCListenerS85S0100000_49, View view) {
        Rect visibleRect;
        String simpleName = null;
        if (((CustomThemeCropFragment) aCListenerS85S0100000_49.l0).isSavingFile()) {
            ToastUtil.centerToast("文件保存中，请耐心等待");
        } else {
            if (((CustomThemeCropFragment) aCListenerS85S0100000_49.l0).isVideoFile() || ((CustomThemeCropFragment) aCListenerS85S0100000_49.l0).isGifFile()) {
                TextView mCancel = ((CustomThemeCropFragment) aCListenerS85S0100000_49.l0).getMCancel();
                if (mCancel != null) {
                    mCancel.setClickable(false);
                }
                TextView mConfirm = ((CustomThemeCropFragment) aCListenerS85S0100000_49.l0).getMConfirm();
                if (mConfirm != null) {
                    mConfirm.setClickable(false);
                }
                InterfaceC2295071Eli mCropCallback = ((CustomThemeCropFragment) aCListenerS85S0100000_49.l0).getMCropCallback();
                if (mCropCallback != null) {
                    String originPath = ((CustomThemeCropFragment) aCListenerS85S0100000_49.l0).getOriginPath();
                    CustomThemeCropFragment customThemeCropFragment = (CustomThemeCropFragment) aCListenerS85S0100000_49.l0;
                    PreviewBoxViewV2 previewBoxViewV2 = customThemeCropFragment.mCoverWindow;
                    if (previewBoxViewV2 != null) {
                        visibleRect = previewBoxViewV2.getVisibleRect();
                    } else {
                        visibleRect = null;
                    }
                    mCropCallback.LIZIZ(originPath, customThemeCropFragment.getVideoFileShowArea(visibleRect), ((CustomThemeCropFragment) aCListenerS85S0100000_49.l0).mUpLoadListener);
                }
            }
            PinchImageView mCropImage = ((CustomThemeCropFragment) aCListenerS85S0100000_49.l0).getMCropImage();
            if (mCropImage != null && mCropImage.getPinchMode() == 0) {
                ((CustomThemeCropFragment) aCListenerS85S0100000_49.l0).showSavingLoading();
                Task.callInBackground(new ACallableS435S0100000_49((CustomThemeCropFragment) aCListenerS85S0100000_49.l0, 2)).continueWith(new AContinuationS693S0100000_49((CustomThemeCropFragment) aCListenerS85S0100000_49.l0, 3), Task.UI_THREAD_EXECUTOR);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS85S0100000_49.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.cro2.CustomThemeCropFragment$initView$5", "com_bytedance_android_livesdk_widget_crop_CustomThemeCropFragment$initView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$0(Y.ACListenerS85S0100000_49 r7, android.view.View r8) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS85S0100000_49.LIZ$0(Y.ACListenerS85S0100000_49, android.view.View):void");
    }
}
