package Y;

import X.C1318380kIr;
import X.C1318770kJU;
import X.C1323540kRB;
import X.C1327170kX2;
import X.C1350120l83;
import X.C1350130l84;
import X.C856560XcB;
import X.C954403hT;
import X.CallableC1319100kK1;
import android.app.Activity;
import android.content.DialogInterface;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.Gson;
import com.ixigua.videomanage.search.VideoManageSearchHistoryBlock;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.experiments.PortraitSupportTimingCloseExp;
import com.ss.android.ugc.aweme.compliance.api.model.TimingCloseType;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.TimingCloseActivity;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.TimingCloseManager;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.music.ui.EditOriginMusicTitleActivity;
import com.ss.android.ugc.aweme.plugin.xground.ground.ui.CloudGameOutProxyActivity;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import com.ss.android.ugc.aweme.story.api.model.AwemeWithComment;
import com.ss.android.ugc.aweme.story.profile.view.VideoWrapperFragment;
import com.ss.android.ugc.aweme.teen.search.util.SearchFragmentAudioViewHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FactoryPermissionUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class ACListenerS552S0100000_28 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
                break;
            case 11:
                onClick$11(this, dialogInterface, i);
                break;
            case 12:
                onClick$12(this, dialogInterface, i);
                break;
            case 13:
                onClick$13(this, dialogInterface, i);
                break;
            case 14:
                onClick$14(this, dialogInterface, i);
                break;
            case 15:
                onClick$15(this, dialogInterface, i);
                break;
            case 16:
                onClick$16(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, dialogInterface, i);
                break;
            case 18:
                onClick$18(this, dialogInterface, i);
                break;
            case 19:
                onClick$19(this, dialogInterface, i);
                break;
            case 20:
                onClick$20(this, dialogInterface, i);
                break;
            case 21:
                onClick$21(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, dialogInterface, i);
                break;
            case 24:
                onClick$24(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, dialogInterface, i);
                break;
            case 26:
                onClick$26(this, dialogInterface, i);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onClick$27(this, dialogInterface, i);
                break;
            case 28:
                onClick$28(this, dialogInterface, i);
                break;
            case 29:
                onClick$29(this, dialogInterface, i);
                break;
            case 30:
                onClick$30(this, dialogInterface, i);
                break;
            case 31:
                onClick$31(this, dialogInterface, i);
                break;
            case 32:
                onClick$32(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onClick$33(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS552S0100000_28(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Runnable) aCListenerS552S0100000_28.l0).run();
    }

    public static final void onClick$10(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS552S0100000_28.l0).invoke();
    }

    public static final void onClick$12(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((CloudGameOutProxyActivity) aCListenerS552S0100000_28.l0).finish();
    }

    public static final void onClick$13(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((CloudGameOutProxyActivity) aCListenerS552S0100000_28.l0).finish();
    }

    public static final void onClick$14(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS552S0100000_28.l0).invoke();
    }

    public static final void onClick$15(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS552S0100000_28.l0).invoke();
    }

    public static final void onClick$16(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS552S0100000_28.l0).invoke();
    }

    public static final void onClick$17(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS552S0100000_28.l0).invoke();
    }

    public static final void onClick$18(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS552S0100000_28.l0).invoke();
    }

    public static final void onClick$2(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS552S0100000_28.l0).invoke();
    }

    public static final void onClick$20(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS552S0100000_28.l0).invoke();
    }

    public static final void onClick$21(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS552S0100000_28.l0).invoke();
    }

    public static final void onClick$22(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS552S0100000_28.l0).invoke();
    }

    public static final void onClick$23(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS552S0100000_28.l0).invoke();
    }

    public static final void onClick$24(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS552S0100000_28.l0).invoke();
    }

    public static final void onClick$25(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS552S0100000_28.l0).invoke();
    }

    public static final void onClick$26(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS552S0100000_28.l0).invoke();
    }

    public static final void onClick$27(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS552S0100000_28.l0).invoke();
    }

    public static final void onClick$28(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS552S0100000_28.l0).invoke();
    }

    public static final void onClick$29(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS552S0100000_28.l0).invoke();
    }

    public static final void onClick$33(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Activity) aCListenerS552S0100000_28.l0).finish();
    }

    public static final void onClick$5(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity((Activity) aCListenerS552S0100000_28.l0);
    }

    public static final void onClick$6(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS552S0100000_28.l0).invoke();
    }

    public static final void onClick$7(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Activity) aCListenerS552S0100000_28.l0).finish();
    }

    public static final void onClick$8(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS552S0100000_28.l0).invoke();
    }

    public static final void onClick$9(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS552S0100000_28.l0).invoke();
    }

    public static final void onClick$1(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        Function0 function0 = (Function0) aCListenerS552S0100000_28.l0;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onClick$11(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        Function0 function0 = (Function0) aCListenerS552S0100000_28.l0;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onClick$19(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity(((SearchFragmentAudioViewHelper) aCListenerS552S0100000_28.l0).LIZ.getContext());
    }

    public static final void onClick$30(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        VideoWrapperFragment videoWrapperFragment = (VideoWrapperFragment) aCListenerS552S0100000_28.l0;
        videoWrapperFragment.mIsDeleting = false;
        AwemeWithComment awemeWithComment = videoWrapperFragment.mAwemeWithComment;
        if (awemeWithComment != null) {
            C1323540kRB.LIZ(awemeWithComment);
        }
    }

    public static final void onClick$4(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        ((TimingCloseActivity) aCListenerS552S0100000_28.l0).Y3();
        TimingCloseActivity timingCloseActivity = (TimingCloseActivity) aCListenerS552S0100000_28.l0;
        long j = timingCloseActivity.d;
        String str = timingCloseActivity.a.LJII;
        boolean z = timingCloseActivity.e;
        TimingCloseType type = timingCloseActivity.g;
        Intrinsics.checkNotNullParameter(type, "type");
        Task.callInBackground(new CallableC1319100kK1(j, type, "close", str, z));
        C856560XcB.LIZIZ.LIZIZ("dialog_timing_close", PopViewClickType.ACCEPT);
        ((TimingCloseActivity) aCListenerS552S0100000_28.l0).finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$31(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        VideoManageSearchHistoryBlock videoManageSearchHistoryBlock = (VideoManageSearchHistoryBlock) ((ACListenerS41S0100000_3) aCListenerS552S0100000_28.l0).l0;
        videoManageSearchHistoryBlock.getClass();
        Iterator it = CollectionsKt___CollectionsKt.toList(C1350120l83.LIZ.snapshot().keySet()).iterator();
        while (it.hasNext()) {
            C1350120l83.LIZ.remove(it.next());
        }
        final C1350130l84 c1350130l84 = new C1350130l84();
        c1350130l84.LIZIZ(C1350120l83.LIZ());
        TransmitHandler transmitHandler = C1350120l83.LIZIZ;
        QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        transmitHandler.postDelayed(new Runnable() { // from class: X.0l87
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1345760l11.LIZ().LIZIZ(GsonProtectorUtils.toJson(new Gson(), c1350130l84));
            }
        }, 1000L);
        videoManageSearchHistoryBlock.getHistoryWord();
        UIUtils.setViewVisibility(videoManageSearchHistoryBlock.a, 4);
        UIUtils.setViewVisibility(videoManageSearchHistoryBlock.b, 4);
    }

    public static final void onClick$32(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        EditOriginMusicTitleActivity editOriginMusicTitleActivity = (EditOriginMusicTitleActivity) aCListenerS552S0100000_28.l0;
        editOriginMusicTitleActivity.f.LIZ(editOriginMusicTitleActivity.e, editOriginMusicTitleActivity.d);
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("original_title_change_alert");
        mobClickObtain.setLabelName("confirm");
        MobClickHelper.onEvent(mobClickObtain);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("music_id", editOriginMusicTitleActivity.e);
        eventMapBuilderNewBuilder.appendParam("enter_from", "single_song");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("confirm_sound_name", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.ui.EditOriginMusicTitleActivity", "com.ss.android.ugc.aweme.music.ui.EditOriginMusicTitleActivity", "lambda$onViewClicked$0", "(Landroid/content/DialogInterface;I)V", "0");
        editOriginMusicTitleActivity.showProgressDialog();
    }

    public static final void onClick$3(ACListenerS552S0100000_28 aCListenerS552S0100000_28, DialogInterface dialogInterface, int i) {
        TimingCloseManager timingCloseManager = TimingCloseManager.LIZ;
        TimingCloseActivity timingCloseActivity = (TimingCloseActivity) aCListenerS552S0100000_28.l0;
        timingCloseManager.LIZJ(timingCloseActivity.c, timingCloseActivity.g, timingCloseActivity.h);
        ((TimingCloseActivity) aCListenerS552S0100000_28.l0).Y3();
        TimingCloseActivity timingCloseActivity2 = (TimingCloseActivity) aCListenerS552S0100000_28.l0;
        long j = timingCloseActivity2.c;
        C1318380kIr c1318380kIr = new C1318380kIr(j, j, true, timingCloseActivity2.g);
        C1318770kJU.LIZ(c1318380kIr);
        if (PortraitSupportTimingCloseExp.LIZ()) {
            Activity previousActivity = ActivityStack.getPreviousActivity();
            String strLIZIZ = C1327170kX2.LIZIZ(c1318380kIr);
            if (previousActivity != null && !((TimingCloseActivity) aCListenerS552S0100000_28.l0).e && StringExtKt.isNotNullOrEmpty(strLIZIZ)) {
                DuxToastV2.INSTANCE.LJFF(previousActivity, new DuxToastContent.DuxToastTextContent(strLIZIZ), new C954403hT(DuxUnitExtensionKt.dp2px(56)), new DuxToastTopLocation(0, DuxUnitExtensionKt.dp2px(86)), 3000, true, false, false);
            }
        }
        TimingCloseActivity timingCloseActivity3 = (TimingCloseActivity) aCListenerS552S0100000_28.l0;
        long j2 = timingCloseActivity3.d;
        String str = timingCloseActivity3.a.LJI;
        boolean z = timingCloseActivity3.e;
        TimingCloseType type = timingCloseActivity3.g;
        Intrinsics.checkNotNullParameter(type, "type");
        Task.callInBackground(new CallableC1319100kK1(j2, type, "again", str, z));
        TimingCloseActivity timingCloseActivity4 = (TimingCloseActivity) aCListenerS552S0100000_28.l0;
        final long j3 = timingCloseActivity4.d;
        final boolean z2 = timingCloseActivity4.e;
        final TimingCloseType type2 = timingCloseActivity4.g;
        final String str2 = timingCloseActivity4.h;
        Intrinsics.checkNotNullParameter(type2, "type");
        Task.callInBackground(new Callable() { // from class: X.0kK0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String strValueOf;
                String str3;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", C937990aPK.LIZ());
                eventMapBuilderNewBuilder.appendParam("enter_method", "toast");
                if (type2 == TimingCloseType.PLAY_OVER) {
                    strValueOf = "after_play";
                } else {
                    strValueOf = String.valueOf(j3);
                }
                eventMapBuilderNewBuilder.appendParam("time_status", strValueOf);
                eventMapBuilderNewBuilder.appendParam("click_status", "open");
                if (z2) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                eventMapBuilderNewBuilder.appendParam("is_landscape_status", str3);
                eventMapBuilderNewBuilder.appendParam("pre_page", str2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("timing_close_setting_click_confirm", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.timingclose.util.TimingCloseMobHelper", "com.ss.android.ugc.aweme.compliance.protection.timingclose.util.TimingCloseMobHelper$mobTimingAgainClick$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        });
        C856560XcB.LIZIZ.LIZIZ("dialog_timing_close", PopViewClickType.HOLD);
        ((TimingCloseActivity) aCListenerS552S0100000_28.l0).finish();
    }
}
