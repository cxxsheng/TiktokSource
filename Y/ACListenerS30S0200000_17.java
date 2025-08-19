package Y;

import X.AbstractC1051800dMt;
import X.AbstractC737950SqM;
import X.C0GPA;
import X.C0S0S;
import X.C0S0V;
import X.C0S0W;
import X.C0S0Y;
import X.C0SO6;
import X.C0T2M;
import X.C0T36;
import X.C0T61;
import X.C0XNL;
import X.C106E;
import X.C106G;
import X.C106W;
import X.C1132970fTo;
import X.C1132980fTp;
import X.C1132990fTq;
import X.C1133010fTs;
import X.C1133120fU3;
import X.C1136560fZb;
import X.C1136990faI;
import X.C1374850llw;
import X.C19295410Ub;
import X.C19296310Uk;
import X.C19461410yH;
import X.C1AAV;
import X.C1AAY;
import X.C1FIL;
import X.C696830REw;
import X.C715830Rvm;
import X.C716270RwU;
import X.C724500SNh;
import X.C724540SNl;
import X.C758380TiD;
import X.InterfaceC1360550lOs;
import X.InterfaceC709600Rlj;
import X.InterfaceC716140RwH;
import X.InterfaceC716150RwI;
import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.PostCommentManager;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.following.ui.adapter.FollowerSearchAdapter;
import com.ss.android.ugc.aweme.framework.storage.entity.LocalBasicUser;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaVideoCover;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$4;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.FeatureTabScene;
import com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.NCChooseEditActivityParams;
import com.ss.android.ugc.aweme.shortvideo.newcover.VideoPublishCoverEditData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.text.CategoryTabLayout;
import com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.sticker.text2.edit.adveditor.SimplePager;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.InfiniSubtitleScene;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance.InfiniSubtitleSceneV2;
import com.ss.android.ugc.aweme.view.DuxMultiStylePrompt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitManagerUIScene;
import com.ss.android.ugc.pendant_base.normalize.component.NormalizedPendantAdapter;
import com.ss.android.ugc.pendant_base.playlet_video.PlayletVideoPendantComponent;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.android.editor.core.settings.SettingsKey;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS32S0001000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes10.dex */
public class ACListenerS30S0200000_17 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public static final void onClick$0(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$0(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$1(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$1(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$10(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$10(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$11(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$11(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$12(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$12(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$13(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$13(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$14(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$14(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$15(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$15(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$16(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$16(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$17(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$17(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$18(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$18(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$19(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$19(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$2(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$2(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$20(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$20(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$21(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$21(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$22(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$22(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$23(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$23(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$24(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$24(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$25(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$25(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$26(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$26(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$27(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$27(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$28(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$28(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$29(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$29(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$3(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$3(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$4(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$4(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$5(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$5(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$6(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$6(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$7(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$7(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$8(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$8(aCListenerS30S0200000_17, view);
        }
    }

    public static final void onClick$9(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS30S0200000_17, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS30S0200000_17.class.getName());
            LIZ$9(aCListenerS30S0200000_17, view);
        }
    }

    public static void LIZ$15(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        String simpleName;
        ((C1FIL) aCListenerS30S0200000_17.l0).endTransition(new C696830REw());
        ((InfiniSubtitleScene) aCListenerS30S0200000_17.l1).cancel();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.InfiniSubtitleScene$showRetryUI$1", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_InfiniSubtitleScene$showRetryUI$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        String simpleName;
        ((C1FIL) aCListenerS30S0200000_17.l0).endTransition(new C696830REw());
        ((InfiniSubtitleSceneV2) aCListenerS30S0200000_17.l1).cancel();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.advance.InfiniSubtitleSceneV2$showRetryUI$1", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_advance_InfiniSubtitleSceneV2$showRetryUI$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        String simpleName;
        ((C1FIL) aCListenerS30S0200000_17.l0).endTransition(new C696830REw());
        ((InfiniSubtitleSceneV2) aCListenerS30S0200000_17.l1).cancel();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.advance.InfiniSubtitleSceneV2$showExitUI$1", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_advance_InfiniSubtitleSceneV2$showExitUI$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        String simpleName;
        ((C1FIL) aCListenerS30S0200000_17.l0).endTransition(new C696830REw());
        ((InfiniSubtitleScene) aCListenerS30S0200000_17.l1).cancel();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.InfiniSubtitleScene$showExitUI$1", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_InfiniSubtitleScene$showExitUI$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        String strLIZIZ;
        C1132980fTp c1132980fTpLIZJ;
        NormalizedPendantAdapter normalizedPendantAdapter = (NormalizedPendantAdapter) aCListenerS30S0200000_17.l0;
        C1132990fTq c1132990fTq = (C1132990fTq) aCListenerS30S0200000_17.l1;
        String simpleName = null;
        if (c1132990fTq != null && (c1132980fTpLIZJ = c1132990fTq.LIZJ()) != null) {
            strLIZIZ = c1132980fTpLIZJ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        normalizedPendantAdapter.LJIJI(strLIZIZ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.nor3.com3.NormalizedPendantAdapter$onProcessBar$1", "com_ss_android_ugc_pendant_base_normalize_component_NormalizedPendantAdapter$onProcessBar$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        String strLIZIZ;
        C1132980fTp c1132980fTpLIZJ;
        NormalizedPendantAdapter normalizedPendantAdapter = (NormalizedPendantAdapter) aCListenerS30S0200000_17.l0;
        C1132990fTq c1132990fTq = (C1132990fTq) aCListenerS30S0200000_17.l1;
        String simpleName = null;
        if (c1132990fTq != null && (c1132980fTpLIZJ = c1132990fTq.LIZJ()) != null) {
            strLIZIZ = c1132980fTpLIZJ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        normalizedPendantAdapter.LJIJI(strLIZIZ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.nor3.com3.NormalizedPendantAdapter$onTaskDone$2", "com_ss_android_ugc_pendant_base_normalize_component_NormalizedPendantAdapter$onTaskDone$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        String simpleName;
        aCListenerS30S0200000_17.getClass();
        C1136990faI.LIZ((C1133120fU3) aCListenerS30S0200000_17.l0);
        ((PlayletVideoPendantComponent) aCListenerS30S0200000_17.l1).LJZI();
        C1136560fZb.LIZ(((PlayletVideoPendantComponent) aCListenerS30S0200000_17.l1).LJLJJLL());
        ALog.i("PlayletVideoPendantComponent", "centerAreaClickListener is clicked.");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pla13.PlayletVideoPendantComponent$showSimpleGuideExtend$guideExtendData$1", "com_ss_android_ugc_pendant_base_playlet_video_PlayletVideoPendantComponent$showSimpleGuideExtend$guideExtendData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        String simpleName;
        aCListenerS30S0200000_17.getClass();
        C1136990faI.LIZ((C1133120fU3) aCListenerS30S0200000_17.l0);
        ((PlayletVideoPendantComponent) aCListenerS30S0200000_17.l1).LJZI();
        ALog.i("PlayletVideoPendantComponent", "titleAreaClickListener is clicked.");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pla13.PlayletVideoPendantComponent$showSimpleGuideExtend$guideExtendData$2", "com_ss_android_ugc_pendant_base_playlet_video_PlayletVideoPendantComponent$showSimpleGuideExtend$guideExtendData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        String simpleName;
        C106W c106w = ((C106E) aCListenerS30S0200000_17.l0).b;
        if (c106w != null) {
            c106w.i1(((C106G) aCListenerS30S0200000_17.l1).LIZ());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.an.bin.ba.mod.RecentlyItemViewBinder$RecentlyHolder$bind$2$1", "com_ss_android_ugc_aweme_anchor_binder_base_module_RecentlyItemViewBinder$RecentlyHolder$bind$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        String simpleName;
        String uid;
        FollowerSearchAdapter followerSearchAdapter = (FollowerSearchAdapter) aCListenerS30S0200000_17.l0;
        LocalBasicUser localBasicUser = ((FollowerSearchAdapter.ViewHolder) aCListenerS30S0200000_17.l1).f10244m;
        if (localBasicUser != null && (uid = localBasicUser.getUid()) != null) {
            followerSearchAdapter.LLLLZLL(uid, "click_fans_search_more");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.ada.FollowerSearchAdapter$ViewHolder$updateRemoveButton$1$1", "com_ss_android_ugc_aweme_following_ui_adapter_FollowerSearchAdapter$ViewHolder$updateRemoveButton$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        String simpleName;
        PandaVideoCover pandaVideoCover;
        C19296310Uk c19296310Uk;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS30S0200000_17.l0) && (pandaVideoCover = (PandaVideoCover) ((C19295410Ub) aCListenerS30S0200000_17.l1).LJJIJ(PandaVideoCover.class)) != null && (c19296310Uk = pandaVideoCover.g) != null) {
            c19296310Uk.LJIIIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.PandaHeader$initView$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_profile_panda_PandaHeader$initView$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        String simpleName;
        ((C1FIL) aCListenerS30S0200000_17.l0).endTransition(new C696830REw());
        ((EditSubtitleScene) aCListenerS30S0200000_17.l1).cancel();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sub9.EditSubtitleScene$showRetryUI$1", "com_ss_android_ugc_aweme_shortvideo_subtitle_EditSubtitleScene$showRetryUI$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        String simpleName;
        ((C1FIL) aCListenerS30S0200000_17.l0).endTransition(new C696830REw());
        ((EditSubtitleScene) aCListenerS30S0200000_17.l1).cancel();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sub9.EditSubtitleScene$showExitUI$1", "com_ss_android_ugc_aweme_shortvideo_subtitle_EditSubtitleScene$showExitUI$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        Long lValueOf;
        String strLIZIZ;
        PostCommentManager postCommentManager = (PostCommentManager) aCListenerS30S0200000_17.l0;
        String simpleName = null;
        if (postCommentManager != null) {
            AbstractC1051800dMt abstractC1051800dMt = (AbstractC1051800dMt) aCListenerS30S0200000_17.l1;
            if (abstractC1051800dMt != null && (strLIZIZ = abstractC1051800dMt.LIZIZ()) != null) {
                lValueOf = Long.valueOf(Long.parseLong(strLIZIZ));
            } else {
                lValueOf = null;
            }
            postCommentManager.d = lValueOf;
        }
        PostCommentManager postCommentManager2 = (PostCommentManager) aCListenerS30S0200000_17.l0;
        if (postCommentManager2 != null) {
            postCommentManager2.LJI(null, null, "click_review_reply_bar");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.com33.vie.ProductCommentGuideViewHolder$bind$2", "com_ss_android_ugc_aweme_commerce_sdk_commentlist_viewholder_ProductCommentGuideViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        String simpleName;
        if (!Intrinsics.areEqual(((SimplePager) aCListenerS30S0200000_17.l0).LIZJ, (C0T2M) aCListenerS30S0200000_17.l1)) {
            SimplePager simplePager = (SimplePager) aCListenerS30S0200000_17.l0;
            List<C0T2M> list = simplePager.LIZ;
            C0T2M c0t2m = (C0T2M) aCListenerS30S0200000_17.l1;
            for (C0T2M c0t2m2 : list) {
                if (Intrinsics.areEqual(c0t2m2, c0t2m)) {
                    SimplePager.SelectPageFrom selectPageFrom = SimplePager.SelectPageFrom.TAB_CLICK;
                    simplePager.LIZJ = c0t2m2;
                    simplePager.LIZIZ.LIZIZ(selectPageFrom, c0t2m2);
                } else {
                    simplePager.LIZIZ.LIZ(c0t2m2);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex8.edi.adv3.SimplePager$1$1", "com_ss_android_ugc_aweme_sticker_text2_edit_adveditor_SimplePager$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        ((InfiniSubtitleSceneV2) aCListenerS30S0200000_17.l0).LLLIZZ((C1FIL) aCListenerS30S0200000_17.l1);
        String simpleName = null;
        if (((InfiniSubtitleSceneV2) aCListenerS30S0200000_17.l0).getUiActions().LJJJLL.invoke().booleanValue()) {
            C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
            InfoStickerModel infoStickerModel = ((InfiniSubtitleSceneV2) aCListenerS30S0200000_17.l0).p;
            if (infoStickerModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("infoStickerModel");
                infoStickerModel = null;
            }
            String strLIZLLL = infoStickerModel.mFontType;
            if (strLIZLLL == null) {
                strLIZLLL = C0T36.LJIIIIZZ().LIZLLL(1);
            }
            c0t36LJIIIIZZ.LJIILL(strLIZLLL);
            ((InfiniSubtitleSceneV2) aCListenerS30S0200000_17.l0).LLLLIL();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.advance.InfiniSubtitleSceneV2$showTypeLayout$7", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_advance_InfiniSubtitleSceneV2$showTypeLayout$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        Object objLIZ;
        InterfaceC716140RwH interfaceC716140RwH;
        InterfaceC716150RwI interfaceC716150RwI = ((C19461410yH) aCListenerS30S0200000_17.l0).LJIIIIZZ;
        String simpleName = null;
        if (interfaceC716150RwI != null) {
            objLIZ = interfaceC716150RwI.LIZ();
        } else {
            objLIZ = null;
        }
        if ((objLIZ instanceof InterfaceC716140RwH) && (interfaceC716140RwH = (InterfaceC716140RwH) objLIZ) != null) {
            interfaceC716140RwH.LIZ((User) aCListenerS30S0200000_17.l1);
        }
        C19461410yH c19461410yH = (C19461410yH) aCListenerS30S0200000_17.l0;
        c19461410yH.LJIIJJI(c19461410yH.LJIILJJIL);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.re.blocks.SelfFollowingUserTextLabelBlock$setUnClickableLabel$1", "com_ss_android_ugc_aweme_following_refactor_blocks_SelfFollowingUserTextLabelBlock$setUnClickableLabel$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS30S0200000_17.l0)) {
            LoraPortraitManagerUIScene loraPortraitManagerUIScene = (LoraPortraitManagerUIScene) aCListenerS30S0200000_17.l1;
            if (loraPortraitManagerUIScene.getActivity() != null) {
                String str = (String) loraPortraitManagerUIScene.getUiStates().get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitManagerUIScene$showMoreBottomDialog$enterFrom$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C0GPA) obj).LIZLLL;
                    }
                }).getValue();
                if (str == null) {
                    str = "";
                }
                C715830Rvm c715830Rvm = new C715830Rvm();
                c715830Rvm.LIZ("重新制作", null, new ALambdaS135S1100000_9(str, loraPortraitManagerUIScene, 91));
                ALambdaS135S1100000_9 aLambdaS135S1100000_9 = new ALambdaS135S1100000_9(str, loraPortraitManagerUIScene, 92);
                ((ArrayList) c715830Rvm.LIZIZ).add(new C0S0Y("删除形象", null, true, null, aLambdaS135S1100000_9));
                C0S0W c0s0w = new C0S0W(c715830Rvm.LIZIZ, c715830Rvm.LIZ);
                Activity activity = loraPortraitManagerUIScene.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                DuxMultiStylePrompt duxMultiStylePromptLIZJ = C716270RwU.LIZJ((FragmentActivity) activity, DuxMultiStylePrompt.Style.ACTION_SHEET, c0s0w, null, null);
                duxMultiStylePromptLIZJ.LJ(AFLambdaS373S0000000_17.get$arr$(361));
                duxMultiStylePromptLIZJ.LJFF(0, 0);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.por.LoraPortraitManagerUIScene$onActivityCreated$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_gamora_recorder_aicreation_portrait_LoraPortraitManagerUIScene$onActivityCreated$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        String simpleName;
        aCListenerS30S0200000_17.getClass();
        C1136990faI.LIZ((C1133120fU3) aCListenerS30S0200000_17.l0);
        C1136560fZb.LIZ(((PlayletVideoPendantComponent) aCListenerS30S0200000_17.l1).LJLJJLL());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("capsuleClickData is clicked, clickEvent = ");
        sb.append((C1133120fU3) aCListenerS30S0200000_17.l0);
        ALog.i("PlayletVideoPendantComponent", StringBuilderCache.release(sb));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS30S0200000_17.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pla13.PlayletVideoPendantComponent$showCapsule$clickListener$1", "com_ss_android_ugc_pendant_base_playlet_video_PlayletVideoPendantComponent$showCapsule$clickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        C1133120fU3 c1133120fU3LIZ;
        C1133010fTs c1133010fTsLJI;
        aCListenerS30S0200000_17.getClass();
        C1132970fTo c1132970fToLJFF = ((C1132990fTq) aCListenerS30S0200000_17.l0).LJFF();
        String simpleName = null;
        if (c1132970fToLJFF != null && (c1133010fTsLJI = c1132970fToLJFF.LJI()) != null) {
            c1133120fU3LIZ = c1133010fTsLJI.LIZ();
        } else {
            c1133120fU3LIZ = null;
        }
        C1136990faI.LIZ(c1133120fU3LIZ);
        ((PlayletVideoPendantComponent) aCListenerS30S0200000_17.l1).LJZL();
        ALog.i("PlayletVideoPendantComponent", "extend is clicked.");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pla13.PlayletVideoPendantComponent$showExtend$normalizedExtendData$1", "com_ss_android_ugc_pendant_base_playlet_video_PlayletVideoPendantComponent$showExtend$normalizedExtendData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        C1133120fU3 c1133120fU3LIZ;
        C1133010fTs c1133010fTsLJI;
        aCListenerS30S0200000_17.getClass();
        C1132970fTo c1132970fToLJFF = ((C1132990fTq) aCListenerS30S0200000_17.l0).LJFF();
        String simpleName = null;
        if (c1132970fToLJFF != null && (c1133010fTsLJI = c1132970fToLJFF.LJI()) != null) {
            c1133120fU3LIZ = c1133010fTsLJI.LIZ();
        } else {
            c1133120fU3LIZ = null;
        }
        C1136990faI.LIZ(c1133120fU3LIZ);
        ((PlayletVideoPendantComponent) aCListenerS30S0200000_17.l1).LJZL();
        ALog.i("PlayletVideoPendantComponent", "extend is clicked.");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.pla13.PlayletVideoPendantComponent$showGuideExtend$normalizedExtendData$1", "com_ss_android_ugc_pendant_base_playlet_video_PlayletVideoPendantComponent$showGuideExtend$normalizedExtendData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        String simpleName;
        aCListenerS30S0200000_17.getClass();
        HashMap<String, Object> map = C0SO6.LIZ;
        boolean zBooleanValue = ((Boolean) C0SO6.LIZ(SettingsKey.ENABLE_CLICK_WHEN_DISABLE_FUNCTION_ITEM, Boolean.FALSE)).booleanValue();
        C724500SNh c724500SNh = (C724500SNh) aCListenerS30S0200000_17.l0;
        if (c724500SNh.LJFF || zBooleanValue) {
            ((C724540SNl) aCListenerS30S0200000_17.l1).b.LIZ(c724500SNh);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.u.a.ed.bot.fun1.FunctionListAdapter$onBindViewHolder$1$1", "com_ss_ugc_android_editor_bottom_function_FunctionListAdapter$onBindViewHolder$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS30S0200000_17.l0)) {
            MemoriesPlayerMob.LJIIJ(MemoriesDataCenter.LJII);
            int iMax = Math.max(0, MemoriesDataCenter.LJ - 6);
            Context context = ((View) aCListenerS30S0200000_17.l1).getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            C0S0S.LIZ((Activity) context, C0S0V.LIZ(new ALambdaS32S0001000_17(iMax, 0)));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.com3.bot.MemoriesBottomUIScene$onViewCreated$lambda$1$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_memories_component_bottom_MemoriesBottomUIScene$onViewCreated$lambda$1$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        String simpleName;
        String videoCoverSource;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS30S0200000_17.l0)) {
            View view2 = (View) aCListenerS30S0200000_17.l0;
            ((FeatureTabScene) aCListenerS30S0200000_17.l1).LLJJIJIL().LJIIIZ();
            C758380TiD c758380TiD = C758380TiD.LIZ;
            Context context = view2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ICoverEditData creationData = ((FeatureTabScene) aCListenerS30S0200000_17.l1).LLJJIJIIJIL();
            FeatureTabScene featureTabScene = (FeatureTabScene) aCListenerS30S0200000_17.l1;
            NCChooseEditActivityParams nCChooseEditActivityParams = (NCChooseEditActivityParams) featureTabScene.q.getValue(featureTabScene, FeatureTabScene.s[5]);
            if (nCChooseEditActivityParams == null || (videoCoverSource = nCChooseEditActivityParams.getVideoCoverSource()) == null) {
                videoCoverSource = "default";
            }
            Intrinsics.checkNotNullParameter(creationData, "creationData");
            if (creationData instanceof VideoPublishCoverEditData) {
                C758380TiD.LIZLLL(c758380TiD, context, ((VideoPublishCoverEditData) creationData).getModel(), null, 1, "edit_page", true, videoCoverSource, 0, false, false, false, 1920);
            } else if (creationData instanceof InfiniCoverEditData) {
                C758380TiD.LIZLLL(c758380TiD, context, null, ((InfiniCoverEditData) creationData).getCreationData(), 1, "edit_page", true, videoCoverSource, 0, false, false, false, 1920);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.fea.FeatureTabScene$onViewCreated$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_FeatureTabScene$onViewCreated$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$9(Y.ACListenerS30S0200000_17 r5, android.view.View r6) {
        /*
            r5.getClass()
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r0 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            X.0TCo r1 = r0.getPublishAdvanceSettingManagerProxy()
            if (r1 == 0) goto L2a
            java.lang.Object r0 = r5.l0
            X.0TAv r0 = (X.C746740TAv) r0
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r0 = r0.LJII
            boolean r1 = r1.LJ(r0)
            r0 = 1
            if (r1 != r0) goto L2a
        L18:
            r4 = 0
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r5.l0
            X.0TAv r0 = (X.C746740TAv) r0
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r0.LJI
            if (r0 == 0) goto L93
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.invoke()
            goto L93
        L2a:
            r0 = 0
            goto L18
        L2c:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0JWy r0 = r0.getAccountService()
            boolean r0 = r0.isSecret()
            if (r0 == 0) goto L5b
            r1 = 2131848365(0x7f116cad, float:1.9330234E38)
        L3d:
            java.lang.Object r0 = r5.l1
            X.0TCm r0 = (X.C747170TCm) r0
            android.view.View r0 = r0.itemView
            android.content.Context r2 = r0.getContext()
            java.lang.Object r0 = r5.l1
            X.0TCm r0 = (X.C747170TCm) r0
            android.view.View r0 = r0.itemView
            android.content.Context r0 = r0.getContext()
            java.lang.String r1 = r0.getString(r1)
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory$ToastScene r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.ToastScene.PUBLISH
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZLLL(r2, r1, r0)
            goto L93
        L5b:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0JWy r0 = r0.getAccountService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            boolean r0 = r0.isGovMediaVip()
            if (r0 == 0) goto L71
            r1 = 2131834801(0x7f1137b1, float:1.9302723E38)
            goto L3d
        L71:
            java.lang.Object r0 = r5.l0
            X.0TAv r0 = (X.C746740TAv) r0
            com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext r0 = r0.LJII
            if (r0 == 0) goto L8d
            com.ss.ugc.aweme.creative.PublishModel r0 = r0.getPublishModel()
            if (r0 == 0) goto L8d
            com.ss.ugc.aweme.creative.ChargeContentModel r0 = r0.getChargeInfo()
        L83:
            boolean r0 = com.ss.ugc.aweme.extention.ChargeContentModelExtKt.isPaidToWatchEnabled(r0)
            if (r0 == 0) goto L8f
            r1 = 2131846681(0x7f116619, float:1.9326818E38)
            goto L3d
        L8d:
            r0 = r4
            goto L83
        L8f:
            r1 = 2131848203(0x7f116c0b, float:1.9329905E38)
            goto L3d
        L93:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Ldf
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Ldf
            if (r0 == 0) goto Leb
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Ldf
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Ldf
            if (r0 == 0) goto Leb
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Ldf
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ldf
            r2.<init>()     // Catch: java.lang.Exception -> Ldf
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Ldf
            r2.append(r0)     // Catch: java.lang.Exception -> Ldf
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Ldf
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> Ldf
            r2.append(r0)     // Catch: java.lang.Exception -> Ldf
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Ldf
            if (r6 == 0) goto Lcc
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> Ldf
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Ldf
        Lcc:
            r2.append(r4)     // Catch: java.lang.Exception -> Ldf
            r2.append(r1)     // Catch: java.lang.Exception -> Ldf
            r2.append(r3)     // Catch: java.lang.Exception -> Ldf
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Ldf
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Ldf
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Ldf
            return
        Ldf:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sho.ui.DuetPermissionViewHolder$bind$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_shortvideo_ui_DuetPermissionViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Leb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS30S0200000_17.LIZ$9(Y.ACListenerS30S0200000_17, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS30S0200000_17 r8, android.view.View r9) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS30S0200000_17.LIZ$1(Y.ACListenerS30S0200000_17, android.view.View):void");
    }

    public static void LIZ$10(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        InterfaceC709600Rlj mTextStickerInputMobListener;
        Object obj;
        EffectCategoryModel effectCategoryModel;
        TrackExtKt$asTrackingContext$4 trackExtKt$asTrackingContext$4LJ;
        C1374850llw curSelectedTab;
        Editable text;
        TextStickerEditText mEditText;
        Editable text2;
        String simpleName = null;
        if (!TextUtils.isEmpty(((TextStickerInputLayoutV3.Template) aCListenerS30S0200000_17.l0).LJIILIIL)) {
            TextStickerEditText textStickerEditText = ((TextStickerInputLayoutV3.Template) aCListenerS30S0200000_17.l0).LJII;
            if (textStickerEditText != null) {
                text = textStickerEditText.getText();
            } else {
                text = null;
            }
            if (Intrinsics.areEqual(String.valueOf(text), ((TextStickerInputLayoutV3.Template) aCListenerS30S0200000_17.l0).LJIILIIL) && (mEditText = ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l1).getMEditText()) != null && (text2 = mEditText.getText()) != null) {
                text2.clear();
            }
        }
        if (((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l1).getCurEffect() != null && (mTextStickerInputMobListener = ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l1).getMTextStickerInputMobListener()) != null) {
            Effect curEffect = ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l1).getCurEffect();
            CategoryTabLayout categoryTabLayout = ((TextStickerInputLayoutV3.Template) aCListenerS30S0200000_17.l0).LJIILL;
            if (categoryTabLayout != null && (curSelectedTab = categoryTabLayout.getCurSelectedTab()) != null) {
                obj = curSelectedTab.LIZ;
            } else {
                obj = null;
            }
            if (obj instanceof EffectCategoryModel) {
                effectCategoryModel = (EffectCategoryModel) obj;
            } else {
                effectCategoryModel = null;
            }
            Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("cancel_method", "click_button"), TuplesKt.to("is_text_template_used", String.valueOf(((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l1).getTemplateUsed())));
            IEditDataDelegate editData = ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l1).getEditData();
            if (editData != null) {
                trackExtKt$asTrackingContext$4LJ = C0T61.LJ(editData);
            } else {
                trackExtKt$asTrackingContext$4LJ = null;
            }
            mTextStickerInputMobListener.onTextTemplateEvent("text_template_cancel", curEffect, effectCategoryModel, mapMapOf, trackExtKt$asTrackingContext$4LJ);
        }
        InterfaceC1360550lOs interfaceC1360550lOs = ((TextStickerInputLayoutV3.Template) aCListenerS30S0200000_17.l0).LIZJ;
        if (interfaceC1360550lOs != null) {
            interfaceC1360550lOs.LJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3$Template$checkViewInit$3", "com_ss_android_ugc_aweme_sticker_text_TextStickerInputLayoutV3$Template$checkViewInit$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        Editable text;
        TextStickerEditText textStickerEditText;
        Editable text2;
        TextStickerEditText textStickerEditText2;
        Editable text3;
        Editable text4;
        aCListenerS30S0200000_17.getClass();
        if (view.getAlpha() == 1.0f) {
            int i = C1AAV.LIZ[((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).getTabState().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    TextStickerEditText mEditText = ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).getMEditText();
                    if (mEditText != null && (text4 = mEditText.getText()) != null) {
                        text4.insert(mEditText.getSelectionStart(), "@");
                    }
                    TextStickerInputLayoutV3.Template template = ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).getTemplate();
                    if (template != null && (textStickerEditText2 = template.LJII) != null && (text3 = textStickerEditText2.getText()) != null) {
                        text3.insert(textStickerEditText2.getSelectionStart(), "@");
                    }
                } else {
                    TextStickerInputLayoutV3.Template template2 = ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).getTemplate();
                    if (template2 != null && (textStickerEditText = template2.LJII) != null && (text2 = textStickerEditText.getText()) != null) {
                        text2.insert(textStickerEditText.getSelectionStart(), "@");
                    }
                }
            } else {
                TextStickerEditText mEditText2 = ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).getMEditText();
                if (mEditText2 != null && (text = mEditText2.getText()) != null) {
                    text.insert(mEditText2.getSelectionStart(), "@");
                }
            }
            ((TextStickerInputLayoutV3.MentionHash) aCListenerS30S0200000_17.l1).LJIIIIZZ = true;
            InterfaceC709600Rlj mTextStickerInputMobListener = ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).getMTextStickerInputMobListener();
            if (mTextStickerInputMobListener != null) {
                mTextStickerInputMobListener.LJIIJ("mention");
            }
            ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).H0 = true;
        } else if (((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).getKeva().LIZ.getBoolean("first_use_template_mention_hash_toast", true)) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f118aff, ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).getContext());
            ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).getKeva().LIZ.storeBoolean("first_use_template_mention_hash_toast", false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS30S0200000_17.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3$MentionHash$initView$3", "com_ss_android_ugc_aweme_sticker_text_TextStickerInputLayoutV3$MentionHash$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        Editable text;
        TextStickerEditText textStickerEditText;
        Editable text2;
        TextStickerEditText textStickerEditText2;
        Editable text3;
        Editable text4;
        aCListenerS30S0200000_17.getClass();
        if (view.getAlpha() == 1.0f) {
            int i = C1AAY.LIZ[((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).getTabState().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    TextStickerEditText mEditText = ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).getMEditText();
                    if (mEditText != null && (text4 = mEditText.getText()) != null) {
                        text4.insert(mEditText.getSelectionStart(), "#");
                    }
                    TextStickerInputLayoutV3.Template template = ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).getTemplate();
                    if (template != null && (textStickerEditText2 = template.LJII) != null && (text3 = textStickerEditText2.getText()) != null) {
                        text3.insert(textStickerEditText2.getSelectionStart(), "#");
                    }
                } else {
                    TextStickerInputLayoutV3.Template template2 = ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).getTemplate();
                    if (template2 != null && (textStickerEditText = template2.LJII) != null && (text2 = textStickerEditText.getText()) != null) {
                        text2.insert(textStickerEditText.getSelectionStart(), "#");
                    }
                }
            } else {
                TextStickerEditText mEditText2 = ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).getMEditText();
                if (mEditText2 != null && (text = mEditText2.getText()) != null) {
                    text.insert(mEditText2.getSelectionStart(), "#");
                }
            }
            ((TextStickerInputLayoutV3.MentionHash) aCListenerS30S0200000_17.l1).LJIIIIZZ = true;
            InterfaceC709600Rlj mTextStickerInputMobListener = ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).getMTextStickerInputMobListener();
            if (mTextStickerInputMobListener != null) {
                mTextStickerInputMobListener.LJIIJ("hashtag");
            }
        } else if (((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).getKeva().LIZ.getBoolean("first_use_template_mention_hash_toast", true)) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f118aff, ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).getContext());
            ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).getKeva().LIZ.storeBoolean("first_use_template_mention_hash_toast", false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS30S0200000_17.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3$MentionHash$initView$5", "com_ss_android_ugc_aweme_sticker_text_TextStickerInputLayoutV3$MentionHash$initView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS30S0200000_17 aCListenerS30S0200000_17, View view) {
        Object obj;
        EffectCategoryModel effectCategoryModel;
        String string;
        Object obj2;
        TrackExtKt$asTrackingContext$4 trackExtKt$asTrackingContext$4LJ;
        Editable text;
        CategoryTabLayout categoryTabLayout;
        C1374850llw curSelectedTab;
        String simpleName = null;
        if (((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).LJJI()) {
            ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).LJJIII("click_complete");
            ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).LIZJ();
        } else {
            ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).LJJIZ(BaseTextStickerInputLayoutV3.TabState.TEMPLATE, false, false);
            InterfaceC709600Rlj mTextStickerInputMobListener = ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).getMTextStickerInputMobListener();
            if (mTextStickerInputMobListener != null) {
                Effect curEffect = ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).getCurEffect();
                TextStickerInputLayoutV3.Template template = ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).getTemplate();
                if (template != null && (categoryTabLayout = template.LJIILL) != null && (curSelectedTab = categoryTabLayout.getCurSelectedTab()) != null) {
                    obj = curSelectedTab.LIZ;
                } else {
                    obj = null;
                }
                if (obj instanceof EffectCategoryModel) {
                    effectCategoryModel = (EffectCategoryModel) obj;
                } else {
                    effectCategoryModel = null;
                }
                Pair[] pairArr = new Pair[2];
                TextStickerInputLayoutV3.Template template2 = (TextStickerInputLayoutV3.Template) aCListenerS30S0200000_17.l1;
                String str = template2.LJIIIIZZ;
                TextStickerEditText textStickerEditText = template2.LJII;
                if (textStickerEditText != null && (text = textStickerEditText.getText()) != null) {
                    string = text.toString();
                } else {
                    string = null;
                }
                String str2 = "0";
                if (Intrinsics.areEqual(str, string)) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                pairArr[0] = TuplesKt.to("is_template_edit", obj2);
                AbstractC737950SqM abstractC737950SqM = ((TextStickerInputLayoutV3.Template) aCListenerS30S0200000_17.l1).LIZ;
                if (abstractC737950SqM != null && Intrinsics.areEqual(abstractC737950SqM.LJFF(), Boolean.TRUE)) {
                    str2 = ProfileManager.VERSION;
                }
                pairArr[1] = TuplesKt.to("is_multi_lines_template", str2);
                Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                IEditDataDelegate editData = ((TextStickerInputLayoutV3) aCListenerS30S0200000_17.l0).getEditData();
                if (editData != null) {
                    trackExtKt$asTrackingContext$4LJ = C0T61.LJ(editData);
                } else {
                    trackExtKt$asTrackingContext$4LJ = null;
                }
                mTextStickerInputMobListener.onTextTemplateEvent("text_template_edit_finish", curEffect, effectCategoryModel, mapMapOf, trackExtKt$asTrackingContext$4LJ);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS30S0200000_17.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3$Template$initView$2", "com_ss_android_ugc_aweme_sticker_text_TextStickerInputLayoutV3$Template$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS30S0200000_17(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS30S0200000_17(com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3 r2, com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3.Template r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 10 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS30S0200000_17.<init>(com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3, com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3$Template, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS30S0200000_17(X.C1FIL r2, com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance.InfiniSubtitleSceneV2 r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            switch(r4) {
                case 16: goto Le;
                case 17: goto L5;
                case 18: goto Le;
                default: goto L5;
            }
        L5:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
        La:
            r0.<init>()
            return
        Le:
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS30S0200000_17.<init>(X.1FIL, com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance.InfiniSubtitleSceneV2, int):void");
    }

    public ACListenerS30S0200000_17(C724500SNh c724500SNh, C724540SNl c724540SNl, int i, int i2) {
        this.$t = i2;
        this.l0 = c724500SNh;
        this.l1 = c724540SNl;
    }
}
