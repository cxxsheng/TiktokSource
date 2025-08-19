package Y;

import X.C0XNL;
import X.C19250310Cs;
import android.app.Dialog;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailParams;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class ACListenerS3S0210000_13 implements View.OnClickListener {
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
        }
    }

    public static final void onClick$0(ACListenerS3S0210000_13 aCListenerS3S0210000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS3S0210000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0210000_13.class.getName());
            LIZ$0(aCListenerS3S0210000_13, view);
        }
    }

    public static final void onClick$1(ACListenerS3S0210000_13 aCListenerS3S0210000_13, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS3S0210000_13, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0210000_13.class.getName());
            LIZ$1(aCListenerS3S0210000_13, view);
        }
    }

    public static void LIZ$0(ACListenerS3S0210000_13 aCListenerS3S0210000_13, View view) {
        String simpleName;
        Function0<Unit> function0 = ((EmojiDetailParams) aCListenerS3S0210000_13.l0).LJIIZILJ;
        if (function0 != null) {
            function0.invoke();
        }
        Lazy lazy = EmojiBusinessMobHelper.LIZ;
        boolean z = aCListenerS3S0210000_13.z2;
        EmojiDetailParams emojiDetailParams = (EmojiDetailParams) aCListenerS3S0210000_13.l0;
        EmojiBusinessMobHelper.LJIILIIL(z, "similar", null, null, null, emojiDetailParams.LJIIJ, Long.valueOf(emojiDetailParams.LJFF), null, EmojiBusinessMobHelper.LJJIII(Integer.valueOf(((EmojiDetailParams) aCListenerS3S0210000_13.l0).LIZJ)), ((EmojiDetailParams) aCListenerS3S0210000_13.l0).LJIIJJI);
        ((Function0) aCListenerS3S0210000_13.l1).invoke();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0210000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.similaremoji.EmojiSimilarHeadVh$bindOperationLayout$3$3", "com_ss_android_ugc_aweme_emoji_similaremoji_EmojiSimilarHeadVh$bindOperationLayout$3$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS3S0210000_13 aCListenerS3S0210000_13, View view) {
        boolean z;
        String str;
        String str2;
        String simpleName;
        Function2 function2 = (Function2) aCListenerS3S0210000_13.l0;
        Intrinsics.checkNotNull(view);
        function2.invoke(view, (Dialog) aCListenerS3S0210000_13.l1);
        if (C19250310Cs.LJIIJ && aCListenerS3S0210000_13.z2) {
            z = true;
        } else {
            z = false;
        }
        String birthday = C19250310Cs.LJIILLIIL;
        int i = C19250310Cs.LJIIZILJ;
        if (i != 1) {
            if (i != 2) {
                str = "";
            } else {
                str = "女";
            }
        } else {
            str = "男";
        }
        Intrinsics.checkNotNullParameter(birthday, "birthday");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_pad_kids");
        if (z) {
            str2 = "auto";
        } else {
            str2 = "click";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        eventMapBuilderNewBuilder.appendParam("kid_birthday", birthday);
        eventMapBuilderNewBuilder.appendParam("kid_gender", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("kid_age_chosen_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.mob.PadMobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.mob.PadMobHelper", "mobKidAgeChosenPopupClick", "(ZLjava/lang/String;Ljava/lang/String;)V", "0");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0210000_13.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.chi.sky.cus5.PadChildrenAgeGenChooseDialog$show$1$4$5", "com_ss_android_ugc_aweme_pad_impl_channel_child_skylight_custom_view_PadChildrenAgeGenChooseDialog$show$1$4$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS3S0210000_13(Object obj, EmojiDetailParams emojiDetailParams, boolean z, Function0<Unit> function0) {
        this.$t = function0;
        this.l0 = obj;
        this.z2 = emojiDetailParams;
        this.l1 = z;
    }
}
