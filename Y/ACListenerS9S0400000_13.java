package Y;

import X.AbstractC549510La6;
import X.C0M4N;
import X.C0XNL;
import X.C1740800vIB;
import X.C1746140vQn;
import X.C1838570xps;
import X.C1842120xvb;
import X.C2200971AyK;
import X.C550080Lb1;
import X.C568640MBv;
import X.C575300Mab;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.im.infra.utils.NoDoubleClickUtils;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.ug.IShareAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailParams;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiSimilarHeadVh;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture.StoryPictureCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public class ACListenerS9S0400000_13 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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
        }
    }

    public static final void onClick$0(ACListenerS9S0400000_13 aCListenerS9S0400000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS9S0400000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0400000_13.class.getName());
            LIZ$0(aCListenerS9S0400000_13, view);
        }
    }

    public static final void onClick$1(ACListenerS9S0400000_13 aCListenerS9S0400000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS9S0400000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0400000_13.class.getName());
            LIZ$1(aCListenerS9S0400000_13, view);
        }
    }

    public static final void onClick$2(ACListenerS9S0400000_13 aCListenerS9S0400000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS9S0400000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0400000_13.class.getName());
            LIZ$2(aCListenerS9S0400000_13, view);
        }
    }

    public static final void onClick$3(ACListenerS9S0400000_13 aCListenerS9S0400000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS9S0400000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0400000_13.class.getName());
            LIZ$3(aCListenerS9S0400000_13, view);
        }
    }

    public static final void onClick$4(ACListenerS9S0400000_13 aCListenerS9S0400000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS9S0400000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0400000_13.class.getName());
            LIZ$4(aCListenerS9S0400000_13, view);
        }
    }

    public static final void onClick$5(ACListenerS9S0400000_13 aCListenerS9S0400000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS9S0400000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0400000_13.class.getName());
            LIZ$5(aCListenerS9S0400000_13, view);
        }
    }

    public static final void onClick$6(ACListenerS9S0400000_13 aCListenerS9S0400000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS9S0400000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0400000_13.class.getName());
            LIZ$6(aCListenerS9S0400000_13, view);
        }
    }

    public static void LIZ$0(ACListenerS9S0400000_13 aCListenerS9S0400000_13, View view) {
        String simpleName;
        String str;
        EmojiDetailParams emojiDetailParams = (EmojiDetailParams) aCListenerS9S0400000_13.l0;
        if (emojiDetailParams.LIZJ == 19) {
            if (emojiDetailParams.LJJI) {
                DuxToast.showText(((TextView) aCListenerS9S0400000_13.l1).getContext(), R.string.__res_0x7f112b24);
            } else {
                String authorId = emojiDetailParams.LIZIZ.getAuthorId();
                String str2 = "";
                if (authorId == null) {
                    authorId = "";
                }
                EmojiDetailParams emojiDetailParams2 = (EmojiDetailParams) aCListenerS9S0400000_13.l0;
                if (emojiDetailParams2 != null && (str = emojiDetailParams2.LJIIJ) != null) {
                    str2 = str;
                }
                C1740800vIB.LIZIZ(authorId, str2, "share");
                ((EmojiSimilarHeadVh) aCListenerS9S0400000_13.l2).l2((EmojiDetailParams) aCListenerS9S0400000_13.l0);
            }
        } else {
            ((EmojiSimilarHeadVh) aCListenerS9S0400000_13.l2).l2(emojiDetailParams);
        }
        ((Function0) aCListenerS9S0400000_13.l3).invoke();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0400000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.similaremoji.EmojiSimilarHeadVh$bindOperationLayout$1$1", "com_ss_android_ugc_aweme_emoji_similaremoji_EmojiSimilarHeadVh$bindOperationLayout$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS9S0400000_13 aCListenerS9S0400000_13, View view) {
        String simpleName;
        String schema;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS9S0400000_13.l0) && (schema = ((StoryPictureContent.MicroGameData) aCListenerS9S0400000_13.l1).getSchema()) != null && schema.length() != 0 && ((Context) aCListenerS9S0400000_13.l2) != null) {
            if (Intrinsics.areEqual(((StoryPictureContent.MicroGameData) aCListenerS9S0400000_13.l1).getAnchorType(), "2")) {
                String anchorSceneName = ((StoryPictureContent.MicroGameData) aCListenerS9S0400000_13.l1).getAnchorSceneName();
                if (anchorSceneName == null) {
                    anchorSceneName = "";
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((Context) aCListenerS9S0400000_13.l2, schema);
                smartRouteBuildRoute.withParam("track_detail", anchorSceneName);
                smartRouteBuildRoute.open();
                new C1746140vQn((StoryPictureContent.MicroGameData) aCListenerS9S0400000_13.l1).report();
            } else if (Intrinsics.areEqual(((StoryPictureContent.MicroGameData) aCListenerS9S0400000_13.l1).getAnchorType(), ProfileManager.VERSION)) {
                IShareAbility share = PlatformAbility.LIZIZ.getShare();
                Context context = ((StoryPictureCellUI) aCListenerS9S0400000_13.l3).getItemView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                share.openMicroGame(context, schema, "screenshot_card_anchor");
                ((StoryPictureCellUI) aCListenerS9S0400000_13.l3).mobMicroGame("mp_click");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0400000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.storypicture.StoryPictureCellUI$bindMicroGameBottomIcon$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_storypicture_StoryPictureCellUI$bindMicroGameBottomIcon$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS9S0400000_13 aCListenerS9S0400000_13, View view) {
        String simpleName;
        String schema;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS9S0400000_13.l0) && (schema = ((StoryPictureContent.MicroGameData) aCListenerS9S0400000_13.l1).getSchema()) != null && schema.length() != 0 && ((Context) aCListenerS9S0400000_13.l2) != null) {
            if (Intrinsics.areEqual(((StoryPictureContent.MicroGameData) aCListenerS9S0400000_13.l1).getAnchorType(), "2")) {
                String anchorSceneName = ((StoryPictureContent.MicroGameData) aCListenerS9S0400000_13.l1).getAnchorSceneName();
                if (anchorSceneName == null) {
                    anchorSceneName = "";
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((Context) aCListenerS9S0400000_13.l2, schema);
                smartRouteBuildRoute.withParam("track_detail", anchorSceneName);
                smartRouteBuildRoute.open();
                new C1746140vQn((StoryPictureContent.MicroGameData) aCListenerS9S0400000_13.l1).report();
            } else if (Intrinsics.areEqual(((StoryPictureContent.MicroGameData) aCListenerS9S0400000_13.l1).getAnchorType(), ProfileManager.VERSION)) {
                IShareAbility share = PlatformAbility.LIZIZ.getShare();
                Context context = ((C575300Mab) aCListenerS9S0400000_13.l3).itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                share.openMicroGame(context, schema, "screenshot_card_anchor");
                ((C575300Mab) aCListenerS9S0400000_13.l3).B4("mp_click");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0400000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.sto2.StoryPictureViewHolder$bindMicroGameBottomIcon$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_story_StoryPictureViewHolder$bindMicroGameBottomIcon$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS9S0400000_13 aCListenerS9S0400000_13, View view) {
        String simpleName;
        C1838570xps c1838570xps;
        C1842120xvb c1842120xvb;
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.LIZ((View) aCListenerS9S0400000_13.l0, 500L) && (c1842120xvb = (c1838570xps = (C1838570xps) aCListenerS9S0400000_13.l1).e) != null) {
            c1838570xps.h2(c1842120xvb, "checkbox");
            AbstractC549510La6 abstractC549510La6 = (AbstractC549510La6) aCListenerS9S0400000_13.l2;
            Context context = ((View) aCListenerS9S0400000_13.l3).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            abstractC549510La6.LJIIL(context, c1842120xvb);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0400000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.pic.ri.lis.con4.vie.CheckBoxViewHolder$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_picker_rips_list_content_viewholder_CheckBoxViewHolder$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS9S0400000_13 aCListenerS9S0400000_13, View view) {
        String simpleName;
        aCListenerS9S0400000_13.getClass();
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(view)) {
            Rect rect = new Rect();
            View view2 = ((Fragment) aCListenerS9S0400000_13.l0).getView();
            if (view2 != null) {
                view2.getGlobalVisibleRect(rect);
            }
            Rect rect2 = new Rect();
            ((DuxImageView) aCListenerS9S0400000_13.l1).getGlobalVisibleRect(rect2);
            Point point = new Point();
            point.x = rect2.left - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            point.y = rect2.centerY();
            C568640MBv c568640MBv = (C568640MBv) aCListenerS9S0400000_13.l2;
            C0M4N c0m4n = c568640MBv.c;
            if (c0m4n != null) {
                c0m4n.Ej0(new C2200971AyK((Aweme) aCListenerS9S0400000_13.l3, c568640MBv.a, c568640MBv.d, point, rect, (Fragment) aCListenerS9S0400000_13.l0, null, 0, 192), false);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0400000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.car.pla5.des2.MoreBtnPresenter$bind$1", "com_ss_android_ugc_aweme_ml_video_channel_card_playable_desc_MoreBtnPresenter$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$5(ACListenerS9S0400000_13 aCListenerS9S0400000_13, View view) {
        String simpleName;
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS9S0400000_13.l0)) {
            C550080Lb1 c550080Lb1 = (C550080Lb1) aCListenerS9S0400000_13.l1;
            c550080Lb1.LIZJ.storeString("left_btn_dot_click", C550080Lb1.LIZLLL(c550080Lb1.LIZLLL));
            View view2 = ((C550080Lb1) aCListenerS9S0400000_13.l1).LIZ;
            Intrinsics.checkNotNull(view2);
            SmartRouter.buildRoute(view2.getContext(), (String) ((Ref.ObjectRef) aCListenerS9S0400000_13.l2).element).open();
            final DuxBadgeView duxBadgeView = (DuxBadgeView) aCListenerS9S0400000_13.l3;
            if (duxBadgeView != null) {
                TimonTransmit.android_view_View_post(duxBadgeView, new Runnable() { // from class: X.0LZc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        duxBadgeView.setVisibility(8);
                    }
                });
            }
            C550080Lb1.LIZJ("tab_top_button_click", ((C550080Lb1) aCListenerS9S0400000_13.l1).LIZLLL, "");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0400000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.ut.MLTopEntranceUtils$bindData$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_ml_video_channel_utils_MLTopEntranceUtils$bindData$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$6(ACListenerS9S0400000_13 aCListenerS9S0400000_13, View view) {
        String simpleName;
        if (!com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS9S0400000_13.l0)) {
            C550080Lb1 c550080Lb1 = (C550080Lb1) aCListenerS9S0400000_13.l1;
            c550080Lb1.LIZJ.storeString("right_btn_dot_click", C550080Lb1.LIZLLL(c550080Lb1.LJ));
            View view2 = ((C550080Lb1) aCListenerS9S0400000_13.l1).LIZ;
            Intrinsics.checkNotNull(view2);
            SmartRouter.buildRoute(view2.getContext(), (String) ((Ref.ObjectRef) aCListenerS9S0400000_13.l2).element).open();
            final DuxBadgeView duxBadgeView = (DuxBadgeView) aCListenerS9S0400000_13.l3;
            if (duxBadgeView != null) {
                TimonTransmit.android_view_View_post(duxBadgeView, new Runnable() { // from class: X.0LZb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        duxBadgeView.setVisibility(8);
                    }
                });
            }
            C550080Lb1.LIZJ("tab_top_button_click", ((C550080Lb1) aCListenerS9S0400000_13.l1).LJ, "");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0400000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.ut.MLTopEntranceUtils$bindData$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_ml_video_channel_utils_MLTopEntranceUtils$bindData$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS9S0400000_13(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
