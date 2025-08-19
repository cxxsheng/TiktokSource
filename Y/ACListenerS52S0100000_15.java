package Y;

import X.AbstractC653120Pcp;
import X.AbstractC653280Pd5;
import X.AbstractC660460Pof;
import X.C0PS3;
import X.C0PVZ;
import X.C0PWB;
import X.C0PWP;
import X.C0PWQ;
import X.C0QE9;
import X.C0QEQ;
import X.C0QES;
import X.C0XNL;
import X.C1431860nFt;
import X.C1435400nLb;
import X.C1621630sBy;
import X.C1EWE;
import X.C618920O9f;
import X.C649480PSt;
import X.C651350PZy;
import X.C651990Pb0;
import X.C652290PbU;
import X.C652510Pbq;
import X.C652600Pbz;
import X.C652710PcA;
import X.C653100Pcn;
import X.C653110Pco;
import X.C653190Pcw;
import X.C653200Pcx;
import X.C653210Pcy;
import X.C653220Pcz;
import X.C653240Pd1;
import X.C653250Pd2;
import X.C653490PdQ;
import X.C653560PdX;
import X.C653580PdZ;
import X.C653750Pdq;
import X.C653880Pe3;
import X.C653900Pe5;
import X.C655950PhO;
import X.C656200Phn;
import X.C658270Pl8;
import X.C659100PmT;
import X.C659830Pne;
import X.C659840Pnf;
import X.C659850Png;
import X.C660040Pnz;
import X.C660190PoE;
import X.C660230PoI;
import X.C660240PoJ;
import X.C660290PoO;
import X.C660330PoS;
import X.C660540Pon;
import X.C660560Pop;
import X.C668970Q5s;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import X.InterfaceC21093917Zu;
import X.InterfaceC312150C5i;
import X.InterfaceC649050PRc;
import X.InterfaceC649360PSh;
import X.InterfaceC649820PUb;
import X.InterfaceC650530PWu;
import X.InterfaceC651360PZz;
import X.InterfaceC653610Pdc;
import X.InterfaceC655790Ph8;
import X.InterfaceC659110PmU;
import X.InterfaceC660600Pot;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.TextureView;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyFragment;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonSongListItemViewHolder;
import com.bytedance.android.live.ktv.common.model.api.GuessWord;
import com.bytedance.android.live.ktv.common.model.api.MidiSkinList;
import com.bytedance.android.live.ktv.common.model.api.TagList;
import com.bytedance.android.live.profit.format.voicechat.fragment.FormatVoiceChatFragment;
import com.bytedance.android.live.room.discovery.AnchorPerfMonitorDialogNew;
import com.bytedance.android.live.room.discovery.presenter.SoundCardModeManager;
import com.bytedance.android.live.room.utils.UsbDeviceUtils;
import com.bytedance.android.live.soloktv.activity.SoloKtvPreviewActivity;
import com.bytedance.android.live.soloktv.controller.AdjustActionHandler;
import com.bytedance.android.live.soloktv.controller.FinishActionHandler;
import com.bytedance.android.live.soloktv.controller.SingActionHandler;
import com.bytedance.android.live.soloktv.controller.SkipPreludeActionHandler;
import com.bytedance.android.live.soloktv.controller.ToggleOriginActionHandler;
import com.bytedance.android.live.soloktv.floatwindow.SaveProgressFloatWindowManager;
import com.bytedance.android.live.soloktv.fragment.PracticePreviewFragment;
import com.bytedance.android.live.soloktv.fragment.PracticeSongFragment;
import com.bytedance.android.live.soloktv.fragment.SoloKtvPreviewFragment;
import com.bytedance.android.live.soloktv.fragment.SoloKtvSegmentSelectFragment;
import com.bytedance.android.live.soloktv.karaokestation.view.SoloKtvSongListItemViewHolder;
import com.bytedance.android.live.soloktv.view.AdjustControlTabWrapper;
import com.bytedance.android.live.soloktv.view.FakeViewRoot;
import com.bytedance.android.live.soloktv.view.FragmentSelectView;
import com.bytedance.android.live.soloktv.view.SegmentSelectResult;
import com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel;
import com.bytedance.android.live.soloktv.viewmodel.SoloKtvEditViewModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.WantListenItemViewHolder;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.ktvimpl.mv.opus.OpusMvGuideDialog;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.message.GetDressPageListMode;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class ACListenerS52S0100000_15 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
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
            case 30:
                onClick$30(this, view);
                break;
            case 31:
                onClick$31(this, view);
                break;
            case 32:
                onClick$32(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onClick$33(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onClick$34(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onClick$35(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onClick$36(this, view);
                break;
        }
    }

    public ACListenerS52S0100000_15(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$0(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$1(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$1(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$10(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$10(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$11(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$11(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$12(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$12(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$13(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$13(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$14(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$14(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$15(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$15(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$16(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$16(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$17(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$17(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$18(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$18(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$19(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$19(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$2(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$2(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$20(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$20(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$21(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$21(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$22(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$22(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$23(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$23(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$24(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$24(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$25(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$25(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$26(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$26(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$27(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$27(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$28(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$28(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$29(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$29(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$3(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$3(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$30(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$30(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$31(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$31(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$32(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$32(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$33(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$33(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$34(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$34(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$35(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$35(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$36(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$36(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$4(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$4(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$5(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$5(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$6(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$6(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$7(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$7(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$8(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$8(aCListenerS52S0100000_15, view);
        }
    }

    public static final void onClick$9(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS52S0100000_15, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS52S0100000_15.class.getName());
            LIZ$9(aCListenerS52S0100000_15, view);
        }
    }

    public static void LIZ$0(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        String simpleName;
        C0QEQ c0qeq = ((C0QES) aCListenerS52S0100000_15.l0).c;
        if (c0qeq != null) {
            c0qeq.d = true;
        }
        C1EWE.LIZIZ(4, "AudiencePreloadToolbarView", "onClick");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.liv8.to.AudiencePreloadToolbarView$2", "com_bytedance_android_gamecp_live_impl_toolbar_AudiencePreloadToolbarView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        aCListenerS52S0100000_15.getClass();
        List<String> list = LiveEffectContext.LJII;
        String simpleName = null;
        C1435400nLb.LIZ(((LiveSmallItemBeautyFragment) aCListenerS52S0100000_15.l0).k).LIZIZ().LIZIZ().LIZJ(((LiveSmallItemBeautyFragment) aCListenerS52S0100000_15.l0).s, C1431860nFt.LJIIIIZZ, false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.sma62.LiveSmallItemBeautyFragment$initView$1", "com_bytedance_android_live_effect_beauty_smallitem_LiveSmallItemBeautyFragment$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        String str;
        String simpleName;
        aCListenerS52S0100000_15.getClass();
        if (((ToggleOriginActionHandler) aCListenerS52S0100000_15.l0).isOrigin) {
            str = "original_vocal_close";
        } else {
            str = "original_vocal_open";
        }
        C652710PcA.LJJIJIL(str);
        ((ToggleOriginActionHandler) aCListenerS52S0100000_15.l0).sendAction(new C652290PbU(!r2.isOrigin));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.con2.ToggleOriginActionHandler$initFuntionView$1", "com_bytedance_android_live_soloktv_controller_ToggleOriginActionHandler$initFuntionView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        String simpleName;
        SoloKtvEditViewModel soloKtvEditViewModel = ((PracticePreviewFragment) aCListenerS52S0100000_15.l0).d;
        if (soloKtvEditViewModel != null) {
            soloKtvEditViewModel.Yk1(C659830Pne.LIZ);
        }
        C652710PcA.LJJIJIIJIL();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.fra.PracticePreviewFragment$onViewCreated$7", "com_bytedance_android_live_soloktv_fragment_PracticePreviewFragment$onViewCreated$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        String simpleName;
        SoloKtvEditViewModel soloKtvEditViewModel = ((SoloKtvPreviewFragment) aCListenerS52S0100000_15.l0).g;
        if (soloKtvEditViewModel != null) {
            soloKtvEditViewModel.Yk1(C659830Pne.LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.fra.SoloKtvPreviewFragment$onViewCreated$1", "com_bytedance_android_live_soloktv_fragment_SoloKtvPreviewFragment$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        String simpleName;
        SoloKtvEditViewModel soloKtvEditViewModel = ((C660330PoS) aCListenerS52S0100000_15.l0).n;
        if (soloKtvEditViewModel != null) {
            soloKtvEditViewModel.Yk1(C659840Pnf.LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.fra.SoloKtvEditFragment$initView$3", "com_bytedance_android_live_soloktv_fragment_SoloKtvEditFragment$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        String simpleName;
        SoloKtvEditViewModel soloKtvEditViewModel = ((C660330PoS) aCListenerS52S0100000_15.l0).n;
        if (soloKtvEditViewModel != null) {
            soloKtvEditViewModel.Yk1(C659850Png.LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.fra.SoloKtvEditFragment$initView$4", "com_bytedance_android_live_soloktv_fragment_SoloKtvEditFragment$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        String simpleName;
        SoloKtvEditViewModel soloKtvEditViewModel = ((AdjustControlTabWrapper) aCListenerS52S0100000_15.l0).LJFF;
        if (soloKtvEditViewModel != null) {
            soloKtvEditViewModel.Yk1(C659840Pnf.LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.v.AdjustControlTabWrapper$initView$3", "com_bytedance_android_live_soloktv_view_AdjustControlTabWrapper$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        String simpleName;
        SoloKtvEditViewModel soloKtvEditViewModel = ((AdjustControlTabWrapper) aCListenerS52S0100000_15.l0).LJFF;
        if (soloKtvEditViewModel != null) {
            soloKtvEditViewModel.Yk1(C659850Png.LIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.v.AdjustControlTabWrapper$initView$4", "com_bytedance_android_live_soloktv_view_AdjustControlTabWrapper$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        String simpleName;
        C651990Pb0 c651990Pb0 = (C651990Pb0) aCListenerS52S0100000_15.l0;
        Function1<String, Unit> function1 = c651990Pb0.a;
        if (function1 != null) {
            function1.invoke(String.valueOf(c651990Pb0.b));
        }
        C651990Pb0 c651990Pb02 = (C651990Pb0) aCListenerS52S0100000_15.l0;
        GuessWord guessWord = c651990Pb02.c;
        if (guessWord != null) {
            int adapterPosition = c651990Pb02.getAdapterPosition();
            InterfaceC651360PZz interfaceC651360PZz = C651350PZy.LIZ;
            if (interfaceC651360PZz != null) {
                interfaceC651360PZz.LJ(adapterPosition, guessWord);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.sea.v.CommonSearchGuessWordItemViewHolder$1", "com_bytedance_android_live_ktv_common_search_view_CommonSearchGuessWordItemViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        MusicPanel value;
        String simpleName;
        ((SoloKtvPreviewActivity) aCListenerS52S0100000_15.l0).finish();
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null) {
            value = interfaceC1162704ZyAl1.getValue();
        } else {
            value = null;
        }
        C652710PcA.LJJIL(value, "preview");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.act.SoloKtvPreviewActivity$onCreate$1", "com_bytedance_android_live_soloktv_activity_SoloKtvPreviewActivity$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        String simpleName;
        aCListenerS52S0100000_15.getClass();
        C652710PcA.LJJIJIL("tune");
        ((AdjustActionHandler) aCListenerS52S0100000_15.l0).sendAction(new AbstractC653120Pcp() { // from class: X.0PbP
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.con2.AdjustActionHandler$initFuntionView$1", "com_bytedance_android_live_soloktv_controller_AdjustActionHandler$initFuntionView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        AbstractC653280Pd5 abstractC653280Pd5;
        AbstractC653280Pd5 abstractC653280Pd52;
        AbstractC653280Pd5 abstractC653280Pd53;
        C653190Pcw c653190Pcw;
        C653240Pd1 value = ((SingActionHandler) aCListenerS52S0100000_15.l0).getPageUiState().getValue();
        String simpleName = null;
        if (value != null) {
            abstractC653280Pd5 = value.LIZ;
        } else {
            abstractC653280Pd5 = null;
        }
        if (abstractC653280Pd5 instanceof C653220Pcz) {
            ((SingActionHandler) aCListenerS52S0100000_15.l0).sendAction(new C653200Pcx(false, false));
            C652710PcA.LJJIJIL("pause");
        } else {
            C653240Pd1 value2 = ((SingActionHandler) aCListenerS52S0100000_15.l0).getPageUiState().getValue();
            if (value2 != null) {
                abstractC653280Pd52 = value2.LIZ;
            } else {
                abstractC653280Pd52 = null;
            }
            if (abstractC653280Pd52 instanceof C653210Pcy) {
                ((SingActionHandler) aCListenerS52S0100000_15.l0).sendAction(new C653110Pco());
                C652710PcA.LJJIJIL("resume");
            } else {
                C653240Pd1 value3 = ((SingActionHandler) aCListenerS52S0100000_15.l0).getPageUiState().getValue();
                if (value3 != null) {
                    abstractC653280Pd53 = value3.LIZ;
                } else {
                    abstractC653280Pd53 = null;
                }
                if ((abstractC653280Pd53 instanceof C653190Pcw) && (c653190Pcw = (C653190Pcw) abstractC653280Pd53) != null && c653190Pcw.LIZ) {
                    ((SingActionHandler) aCListenerS52S0100000_15.l0).sendAction(new C653100Pcn((Object) null));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.con2.SingActionHandler$initFuntionView$3", "com_bytedance_android_live_soloktv_controller_SingActionHandler$initFuntionView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        long jLongValue;
        Long lLIZLLL;
        MusicPanel value;
        aCListenerS52S0100000_15.getClass();
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
            HashMap map = new HashMap();
            map.put("from_request_type", value.getFromRequestType());
            C652710PcA.LJJIFFI(value, map);
            C652710PcA.LJJI(false, map);
            MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_skip_prelude", map, IRoom.class);
        }
        InterfaceC653610Pdc interfaceC653610Pdc = ((SkipPreludeActionHandler) aCListenerS52S0100000_15.l0).lyricService;
        if (interfaceC653610Pdc != null && (lLIZLLL = interfaceC653610Pdc.LIZLLL()) != null) {
            jLongValue = lLIZLLL.longValue();
        } else {
            jLongValue = 0;
        }
        String simpleName = null;
        ((SkipPreludeActionHandler) aCListenerS52S0100000_15.l0).sendAction(new C653250Pd2(Long.valueOf(jLongValue), true, null, 4));
        TextView textView = ((SkipPreludeActionHandler) aCListenerS52S0100000_15.l0).skipPreludeButton;
        if (textView != null) {
            textView.setVisibility(8);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.con2.SkipPreludeActionHandler$initFuntionView$1", "com_bytedance_android_live_soloktv_controller_SkipPreludeActionHandler$initFuntionView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        Long l;
        PracticeSongViewModel practiceSongViewModel = ((PracticeSongFragment) aCListenerS52S0100000_15.l0).g;
        String simpleName = null;
        if (practiceSongViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            practiceSongViewModel = null;
        }
        C653750Pdq c653750Pdq = ((PracticeSongFragment) aCListenerS52S0100000_15.l0).H;
        if (c653750Pdq != null) {
            l = c653750Pdq.LIZIZ;
        } else {
            l = null;
        }
        practiceSongViewModel.gl1(new C653250Pd2(l, true, null, 4));
        PracticeSongViewModel practiceSongViewModel2 = ((PracticeSongFragment) aCListenerS52S0100000_15.l0).g;
        if (practiceSongViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            practiceSongViewModel2 = null;
        }
        PracticeSongViewModel.Yk1(practiceSongViewModel2, null, 7);
        C652710PcA.LJJIJIL("locate");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.fra.PracticeSongFragment$onViewCreated$2", "com_bytedance_android_live_soloktv_fragment_PracticeSongFragment$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        MusicPanel value;
        PracticeSongViewModel practiceSongViewModel = ((PracticeSongFragment) aCListenerS52S0100000_15.l0).g;
        String simpleName = null;
        if (practiceSongViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            practiceSongViewModel = null;
        }
        if (practiceSongViewModel.z < 0) {
            practiceSongViewModel.fl1();
        } else {
            C653580PdZ.G.getClass();
            InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
            if (interfaceC1162704ZyAl1 != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
                C652710PcA.LJJIJIIJI(value, false);
            }
            practiceSongViewModel.gl1(new C653250Pd2(null, false, null, 7));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.fra.PracticeSongFragment$startSingBtn$2$1$2", "com_bytedance_android_live_soloktv_fragment_PracticeSongFragment$startSingBtn$2$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        C653900Pe5 c653900Pe5LIZ;
        Bitmap bitmap;
        aCListenerS52S0100000_15.getClass();
        String simpleName = null;
        if (!C668970Q5s.LJIIIZ().enableKtvSaveToDraft) {
            String str = C668970Q5s.LJIIIZ().disableToast;
            if (str == null) {
                str = "";
            }
            ToastUtil.centerToast(str);
        } else {
            C660290PoO c660290PoO = SaveProgressFloatWindowManager.LJIIJ;
            if (C656200Phn.LIZ().LIZJ) {
                ((SoloKtvPreviewFragment) aCListenerS52S0100000_15.l0).getClass();
                AbstractC660460Pof abstractC660460Pof = C660190PoE.LIZLLL;
                if (!(abstractC660460Pof instanceof C660540Pon) && !(abstractC660460Pof instanceof C660560Pop)) {
                    ToastUtil.centerToast(R.string.__res_0x7f11af9a);
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f11af99);
                }
            } else {
                C653580PdZ.G.getClass();
                C653900Pe5 c653900Pe5 = C652510Pbq.LIZ().k;
                if (c653900Pe5 != null) {
                    c653900Pe5LIZ = C653880Pe3.LIZ(c653900Pe5);
                } else {
                    c653900Pe5LIZ = null;
                }
                SoloKtvEditViewModel soloKtvEditViewModel = ((SoloKtvPreviewFragment) aCListenerS52S0100000_15.l0).g;
                if (soloKtvEditViewModel != null) {
                    soloKtvEditViewModel.Yk1(C660040Pnz.LIZ);
                }
                SoloKtvPreviewFragment soloKtvPreviewFragment = (SoloKtvPreviewFragment) aCListenerS52S0100000_15.l0;
                SoloKtvEditViewModel soloKtvEditViewModel2 = soloKtvPreviewFragment.g;
                if (soloKtvEditViewModel2 != null) {
                    TextureView textureView = soloKtvPreviewFragment.d;
                    if (textureView != null) {
                        bitmap = textureView.getBitmap();
                    } else {
                        bitmap = null;
                    }
                    soloKtvEditViewModel2.Yk1(new C660240PoJ(c653900Pe5LIZ, null, bitmap));
                }
                ((SoloKtvPreviewFragment) aCListenerS52S0100000_15.l0).AV();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.fra.SoloKtvPreviewFragment$onViewCreated$4", "com_bytedance_android_live_soloktv_fragment_SoloKtvPreviewFragment$onViewCreated$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        C653900Pe5 c653900Pe5LIZ;
        Bitmap bitmap;
        aCListenerS52S0100000_15.getClass();
        String simpleName = null;
        if (!C668970Q5s.LJIIIZ().enableKtvPublish) {
            String str = C668970Q5s.LJIIIZ().disableToast;
            if (str == null) {
                str = "";
            }
            ToastUtil.centerToast(str);
        } else {
            C660290PoO c660290PoO = SaveProgressFloatWindowManager.LJIIJ;
            if (C656200Phn.LIZ().LIZJ) {
                ((SoloKtvPreviewFragment) aCListenerS52S0100000_15.l0).getClass();
                AbstractC660460Pof abstractC660460Pof = C660190PoE.LIZLLL;
                if (!(abstractC660460Pof instanceof C660540Pon) && !(abstractC660460Pof instanceof C660560Pop)) {
                    ToastUtil.centerToast(R.string.__res_0x7f11af9a);
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f11af99);
                }
            } else {
                C653580PdZ.G.getClass();
                C653900Pe5 c653900Pe5 = C652510Pbq.LIZ().k;
                if (c653900Pe5 != null) {
                    c653900Pe5LIZ = C653880Pe3.LIZ(c653900Pe5);
                } else {
                    c653900Pe5LIZ = null;
                }
                SoloKtvEditViewModel soloKtvEditViewModel = ((SoloKtvPreviewFragment) aCListenerS52S0100000_15.l0).g;
                if (soloKtvEditViewModel != null) {
                    soloKtvEditViewModel.Yk1(C660040Pnz.LIZ);
                }
                SoloKtvPreviewFragment soloKtvPreviewFragment = (SoloKtvPreviewFragment) aCListenerS52S0100000_15.l0;
                SoloKtvEditViewModel soloKtvEditViewModel2 = soloKtvPreviewFragment.g;
                if (soloKtvEditViewModel2 != null) {
                    TextureView textureView = soloKtvPreviewFragment.d;
                    if (textureView != null) {
                        bitmap = textureView.getBitmap();
                    } else {
                        bitmap = null;
                    }
                    soloKtvEditViewModel2.Yk1(new C660230PoI(c653900Pe5LIZ, null, bitmap));
                }
                ((SoloKtvPreviewFragment) aCListenerS52S0100000_15.l0).AV();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.fra.SoloKtvPreviewFragment$onViewCreated$5", "com_bytedance_android_live_soloktv_fragment_SoloKtvPreviewFragment$onViewCreated$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        SegmentSelectResult selectResult;
        FragmentSelectView fragmentSelectView = ((SoloKtvSegmentSelectFragment) aCListenerS52S0100000_15.l0).f6185m;
        String simpleName = null;
        if (fragmentSelectView != null) {
            selectResult = fragmentSelectView.getSelectResult();
        } else {
            selectResult = null;
        }
        Intent intent = new Intent();
        intent.putExtra("SELECT_SEGMENT_RESULT", selectResult);
        FragmentActivity activity = ((SoloKtvSegmentSelectFragment) aCListenerS52S0100000_15.l0).getActivity();
        if (activity != null) {
            activity.setResult(2, intent);
        }
        FragmentActivity activity2 = ((SoloKtvSegmentSelectFragment) aCListenerS52S0100000_15.l0).getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
        C652710PcA.LJJJ("sing");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.fra.SoloKtvSegmentSelectFragment$onViewCreated$2", "com_bytedance_android_live_soloktv_fragment_SoloKtvSegmentSelectFragment$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        InterfaceC655790Ph8 interfaceC655790Ph8;
        String simpleName;
        KtvMusic music;
        InterfaceC655790Ph8 interfaceC655790Ph82;
        MusicPanel musicPanel = ((CommonSongListItemViewHolder) aCListenerS52S0100000_15.l0).j;
        if (musicPanel != null && (music = musicPanel.getMusic()) != null && music.LJJIIZI()) {
            CommonSongListItemViewHolder commonSongListItemViewHolder = (CommonSongListItemViewHolder) aCListenerS52S0100000_15.l0;
            MusicPanel musicPanel2 = commonSongListItemViewHolder.j;
            if (musicPanel2 != null && (interfaceC655790Ph82 = commonSongListItemViewHolder.a) != null) {
                interfaceC655790Ph82.LIZLLL(musicPanel2, commonSongListItemViewHolder.k);
            }
        } else {
            CommonSongListItemViewHolder commonSongListItemViewHolder2 = (CommonSongListItemViewHolder) aCListenerS52S0100000_15.l0;
            MusicPanel musicPanel3 = commonSongListItemViewHolder2.j;
            if (musicPanel3 != null && (interfaceC655790Ph8 = commonSongListItemViewHolder2.a) != null) {
                interfaceC655790Ph8.LJI(musicPanel3, commonSongListItemViewHolder2.k);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.ka.v.secondleveltab.CommonSongListItemViewHolder$bindClickListener$1", "com_bytedance_android_live_ktv_common_karaokestation_view_secondleveltab_CommonSongListItemViewHolder$bindClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        InterfaceC660600Pot interfaceC660600Pot;
        C653900Pe5 c653900Pe5LIZ;
        Bitmap bitmapVC;
        C653900Pe5 c653900Pe5;
        aCListenerS52S0100000_15.getClass();
        C660290PoO c660290PoO = SaveProgressFloatWindowManager.LJIIJ;
        String simpleName = null;
        if (C656200Phn.LIZ().LIZJ) {
            ((C660330PoS) aCListenerS52S0100000_15.l0).getClass();
            AbstractC660460Pof abstractC660460Pof = C660190PoE.LIZLLL;
            if (!(abstractC660460Pof instanceof C660540Pon) && !(abstractC660460Pof instanceof C660560Pop)) {
                ToastUtil.centerToast(R.string.__res_0x7f11af9a);
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f11af99);
            }
        } else {
            ActivityResultCaller parentFragment = ((C660330PoS) aCListenerS52S0100000_15.l0).getParentFragment();
            if (parentFragment instanceof InterfaceC660600Pot) {
                interfaceC660600Pot = (InterfaceC660600Pot) parentFragment;
            } else {
                interfaceC660600Pot = null;
            }
            FakeViewRoot fakeViewRootLIZ = C618920O9f.LIZ(((C660330PoS) aCListenerS52S0100000_15.l0).getActivity());
            if (fakeViewRootLIZ != null) {
                C660330PoS c660330PoS = (C660330PoS) aCListenerS52S0100000_15.l0;
                C653580PdZ.G.getClass();
                C653490PdQ c653490PdQ = C652510Pbq.LIZ().j;
                if (c653490PdQ != null && (c653900Pe5 = c653490PdQ.LIZ) != null) {
                    c653900Pe5LIZ = C653880Pe3.LIZ(c653900Pe5);
                } else {
                    c653900Pe5LIZ = null;
                }
                SoloKtvEditViewModel soloKtvEditViewModel = c660330PoS.n;
                if (soloKtvEditViewModel != null) {
                    soloKtvEditViewModel.Yk1(C660040Pnz.LIZ);
                }
                SoloKtvEditViewModel soloKtvEditViewModel2 = c660330PoS.n;
                if (soloKtvEditViewModel2 != null) {
                    if (interfaceC660600Pot != null) {
                        bitmapVC = interfaceC660600Pot.vC();
                    } else {
                        bitmapVC = null;
                    }
                    soloKtvEditViewModel2.Yk1(new C660230PoI(c653900Pe5LIZ, fakeViewRootLIZ, bitmapVC));
                }
                c660330PoS.uV();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.fra.SoloKtvEditFragment$initView$10", "com_bytedance_android_live_soloktv_fragment_SoloKtvEditFragment$initView$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        InterfaceC660600Pot interfaceC660600Pot;
        C653900Pe5 c653900Pe5LIZ;
        Bitmap bitmapVC;
        C653900Pe5 c653900Pe5;
        aCListenerS52S0100000_15.getClass();
        C660290PoO c660290PoO = SaveProgressFloatWindowManager.LJIIJ;
        String simpleName = null;
        if (C656200Phn.LIZ().LIZJ) {
            ((C660330PoS) aCListenerS52S0100000_15.l0).getClass();
            AbstractC660460Pof abstractC660460Pof = C660190PoE.LIZLLL;
            if (!(abstractC660460Pof instanceof C660540Pon) && !(abstractC660460Pof instanceof C660560Pop)) {
                ToastUtil.centerToast(R.string.__res_0x7f11af9a);
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f11af99);
            }
        } else {
            ActivityResultCaller parentFragment = ((C660330PoS) aCListenerS52S0100000_15.l0).getParentFragment();
            if (parentFragment instanceof InterfaceC660600Pot) {
                interfaceC660600Pot = (InterfaceC660600Pot) parentFragment;
            } else {
                interfaceC660600Pot = null;
            }
            FakeViewRoot fakeViewRootLIZ = C618920O9f.LIZ(((C660330PoS) aCListenerS52S0100000_15.l0).getActivity());
            if (fakeViewRootLIZ != null) {
                C660330PoS c660330PoS = (C660330PoS) aCListenerS52S0100000_15.l0;
                C653580PdZ.G.getClass();
                C653490PdQ c653490PdQ = C652510Pbq.LIZ().j;
                if (c653490PdQ != null && (c653900Pe5 = c653490PdQ.LIZ) != null) {
                    c653900Pe5LIZ = C653880Pe3.LIZ(c653900Pe5);
                } else {
                    c653900Pe5LIZ = null;
                }
                SoloKtvEditViewModel soloKtvEditViewModel = c660330PoS.n;
                if (soloKtvEditViewModel != null) {
                    soloKtvEditViewModel.Yk1(C660040Pnz.LIZ);
                }
                SoloKtvEditViewModel soloKtvEditViewModel2 = c660330PoS.n;
                if (soloKtvEditViewModel2 != null) {
                    if (interfaceC660600Pot != null) {
                        bitmapVC = interfaceC660600Pot.vC();
                    } else {
                        bitmapVC = null;
                    }
                    soloKtvEditViewModel2.Yk1(new C660240PoJ(c653900Pe5LIZ, fakeViewRootLIZ, bitmapVC));
                }
                c660330PoS.uV();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.fra.SoloKtvEditFragment$initView$9", "com_bytedance_android_live_soloktv_fragment_SoloKtvEditFragment$initView$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        String simpleName;
        KtvMusic music;
        MusicPanel musicPanel = ((SoloKtvSongListItemViewHolder) aCListenerS52S0100000_15.l0).b;
        if (musicPanel != null && (music = musicPanel.getMusic()) != null && music.LJJIIZI()) {
            SoloKtvSongListItemViewHolder soloKtvSongListItemViewHolder = (SoloKtvSongListItemViewHolder) aCListenerS52S0100000_15.l0;
            MusicPanel musicPanel2 = soloKtvSongListItemViewHolder.b;
            if (musicPanel2 != null) {
                soloKtvSongListItemViewHolder.a.LJJJI(musicPanel2, soloKtvSongListItemViewHolder.x);
            }
        } else {
            SoloKtvSongListItemViewHolder soloKtvSongListItemViewHolder2 = (SoloKtvSongListItemViewHolder) aCListenerS52S0100000_15.l0;
            MusicPanel musicPanel3 = soloKtvSongListItemViewHolder2.b;
            if (musicPanel3 != null) {
                soloKtvSongListItemViewHolder2.a.LJJJ(musicPanel3, soloKtvSongListItemViewHolder2.x);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.ka.v.SoloKtvSongListItemViewHolder$bindClickListener$1", "com_bytedance_android_live_soloktv_karaokestation_view_SoloKtvSongListItemViewHolder$bindClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        String simpleName;
        KtvMusic music;
        MusicPanel musicPanel = ((WantListenItemViewHolder) aCListenerS52S0100000_15.l0).b;
        if (musicPanel != null && (music = musicPanel.getMusic()) != null && music.LJJIIZI()) {
            WantListenItemViewHolder wantListenItemViewHolder = (WantListenItemViewHolder) aCListenerS52S0100000_15.l0;
            MusicPanel musicPanel2 = wantListenItemViewHolder.b;
            if (musicPanel2 != null) {
                wantListenItemViewHolder.a.LJJJJIZL(musicPanel2, wantListenItemViewHolder.y);
            }
        } else {
            WantListenItemViewHolder wantListenItemViewHolder2 = (WantListenItemViewHolder) aCListenerS52S0100000_15.l0;
            MusicPanel musicPanel3 = wantListenItemViewHolder2.b;
            if (musicPanel3 != null) {
                wantListenItemViewHolder2.a.LJJIJIL(musicPanel3, wantListenItemViewHolder2.y);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.ka.ktv5.v.secondleveltab.WantListenItemViewHolder$bindClickListener$1", "com_bytedance_android_livesdk_ktvimpl_base_karaokestation_ktvcomponent_view_secondleveltab_WantListenItemViewHolder$bindClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        String simpleName;
        KtvMusic music;
        MusicPanel musicPanel = ((C655950PhO) aCListenerS52S0100000_15.l0).p;
        if (musicPanel != null && (music = musicPanel.getMusic()) != null && music.LJJIIZI()) {
            C655950PhO c655950PhO = (C655950PhO) aCListenerS52S0100000_15.l0;
            MusicPanel musicPanel2 = c655950PhO.p;
            if (musicPanel2 != null) {
                c655950PhO.a.LJJJJIZL(musicPanel2, c655950PhO.q);
            }
        } else {
            C655950PhO c655950PhO2 = (C655950PhO) aCListenerS52S0100000_15.l0;
            MusicPanel musicPanel3 = c655950PhO2.p;
            if (musicPanel3 != null) {
                c655950PhO2.a.LJJIJIL(musicPanel3, c655950PhO2.q);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.ka.ktvmode.v.secondleveltab.SungSongItemViewHolder$bindClickListener$1", "com_bytedance_android_livesdk_ktvimpl_base_karaokestation_ktvmode_view_secondleveltab_SungSongItemViewHolder$bindClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        String simpleName;
        KtvMusic music = ((MusicPanel) aCListenerS52S0100000_15.l0).getMusic();
        MusicPanel musicPanel = (MusicPanel) aCListenerS52S0100000_15.l0;
        KtvContext.L1.getClass();
        InterfaceC1616790s4A<C0PS3> interfaceC1616790s4AAl1 = C0PWP.LJI().Al1();
        C0PS3 c0ps3 = new C0PS3(music.LJIILIIL(), music.LJJIFFI(), false, "order_tab");
        c0ps3.LJ = musicPanel;
        interfaceC1616790s4AAl1.LIZ(c0ps3);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.di.selected.KtvRoomSelectedMusicViewHolder$bind$1", "com_bytedance_android_livesdk_ktvimpl_ktvroom_view_dialog_selected_KtvRoomSelectedMusicViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        String simpleName;
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        KtvRoomViewModel ktvRoomViewModel = ((C649480PSt) aCListenerS52S0100000_15.l0).b;
        if (ktvRoomViewModel != null && (curState = ktvRoomViewModel.getCurState()) != null && (musicPanelLIZIZ = curState.LIZIZ()) != null) {
            C649480PSt c649480PSt = (C649480PSt) aCListenerS52S0100000_15.l0;
            KtvMusic music = musicPanelLIZIZ.getMusic();
            if (music != null) {
                InterfaceC1616790s4A<C0PS3> interfaceC1616790s4AAl1 = c649480PSt.getKtvContext().Al1();
                C0PS3 c0ps3 = new C0PS3(music.LJIILIIL(), music.LJJIFFI(), false, "request_song");
                c0ps3.LJ = musicPanelLIZIZ;
                interfaceC1616790s4AAl1.LIZ(c0ps3);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.w.KtvControlArea$mvItem$1$2", "com_bytedance_android_livesdk_ktvimpl_ktvroom_widget_KtvControlArea$mvItem$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        boolean z;
        String str;
        MusicPanel musicPanelLIZIZ;
        int i;
        C0PVZ curState;
        aCListenerS52S0100000_15.getClass();
        InterfaceC650530PWu interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL();
        if (interfaceC650530PWuLIZLLL != null && interfaceC650530PWuLIZLLL.LJIJJLI()) {
            z = true;
        } else {
            z = false;
        }
        C649480PSt c649480PSt = (C649480PSt) aCListenerS52S0100000_15.l0;
        if (z) {
            str = "原唱开";
        } else {
            str = "原唱关";
        }
        LiveAccessibilityHelper.LIZ(c649480PSt, str);
        C649480PSt c649480PSt2 = (C649480PSt) aCListenerS52S0100000_15.l0;
        boolean z2 = !z;
        KtvRoomViewModel ktvRoomViewModel = c649480PSt2.b;
        String simpleName = null;
        if (ktvRoomViewModel != null && (curState = ktvRoomViewModel.getCurState()) != null) {
            musicPanelLIZIZ = curState.LIZIZ();
        } else {
            musicPanelLIZIZ = null;
        }
        if (KtvUtilsKt.LJIIIIZZ(musicPanelLIZIZ)) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f114fb5));
        } else if (musicPanelLIZIZ != null && !com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJIIZI(musicPanelLIZIZ)) {
            if (!z2) {
                i = R.string.__res_0x7f119e80;
            } else {
                i = R.string.__res_0x7f119e82;
            }
            ToastUtil.centerToast(i);
        } else {
            c649480PSt2.o.setSelected(z2);
            InterfaceC649820PUb value = c649480PSt2.a.vl1().getValue();
            if (value != null) {
                value.uB(z2);
            }
            InterfaceC649050PRc value2 = c649480PSt2.a.tl1().getValue();
            if (value2 != null) {
                value2.LIZLLL(z2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.w.KtvControlArea$originItem$1", "com_bytedance_android_livesdk_ktvimpl_ktvroom_widget_KtvControlArea$originItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        C0PVZ curState;
        InterfaceC1162704Zy<InterfaceC649820PUb> interfaceC1162704ZyVl1;
        InterfaceC649820PUb value;
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1;
        InterfaceC649360PSh value2;
        C649480PSt c649480PSt = (C649480PSt) aCListenerS52S0100000_15.l0;
        KtvContext ktvContext = c649480PSt.a;
        String simpleName = null;
        if (ktvContext != null && (interfaceC1162704ZyOl1 = ktvContext.ol1()) != null && (value2 = interfaceC1162704ZyOl1.getValue()) != null) {
            curState = value2.getCurState();
        } else {
            curState = null;
        }
        boolean z = curState instanceof C0PWB;
        View view2 = c649480PSt.q;
        if (view2 != null) {
            view2.setSelected(!z);
        }
        KtvContext ktvContext2 = c649480PSt.a;
        if (ktvContext2 != null && (interfaceC1162704ZyVl1 = ktvContext2.vl1()) != null && (value = interfaceC1162704ZyVl1.getValue()) != null) {
            value.n5(!z);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.w.KtvControlArea$pauseMusicItem$1", "com_bytedance_android_livesdk_ktvimpl_ktvroom_widget_KtvControlArea$pauseMusicItem$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        String simpleName;
        KtvContext ktvContext;
        InterfaceC1616790s4A<C0PS3> interfaceC1616790s4AAl1;
        OpusMvGuideDialog opusMvGuideDialog = (OpusMvGuideDialog) aCListenerS52S0100000_15.l0;
        C0PWQ c0pwq = opusMvGuideDialog.mvInfo;
        if (c0pwq != null && (ktvContext = opusMvGuideDialog.ktvContext) != null && (interfaceC1616790s4AAl1 = ktvContext.Al1()) != null) {
            interfaceC1616790s4AAl1.LIZ(new C0PS3(c0pwq.LIZ, c0pwq.LIZIZ, true, ""));
        }
        ((OpusMvGuideDialog) aCListenerS52S0100000_15.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.mv.opu.OpusMvGuideDialog$onViewCreated$3$1", "com_bytedance_android_livesdk_ktvimpl_mv_opus_OpusMvGuideDialog$onViewCreated$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$34(Y.ACListenerS52S0100000_15 r5, android.view.View r6) {
        /*
            java.lang.Object r2 = r5.l0
            com.ss.android.ugc.aweme.live.soloktv.widget.SoloKtvHeaderInfoWidget r2 = (com.ss.android.ugc.aweme.live.soloktv.widget.SoloKtvHeaderInfoWidget) r2
            boolean r0 = r2.f
            r4 = 0
            if (r0 == 0) goto L18
            r2.LIZIZ()
        Lc:
            java.lang.Object r1 = r5.l0
            com.ss.android.ugc.aweme.live.soloktv.widget.SoloKtvHeaderInfoWidget r1 = (com.ss.android.ugc.aweme.live.soloktv.widget.SoloKtvHeaderInfoWidget) r1
            boolean r0 = r1.f
            r0 = r0 ^ 1
            r1.f = r0
            goto L98
        L18:
            android.widget.ImageView r1 = r2.p
            if (r1 != 0) goto L22
            java.lang.String r0 = "songPlayBtn"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r1 = r4
        L22:
            r0 = 2131254376(0x7f085c68, float:1.812548E38)
            r1.setImageResource(r0)
            X.0A0p r0 = r2.e
            if (r0 == 0) goto L83
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r0.LIZ()
            if (r0 == 0) goto L83
            X.0AXg r0 = r0.LJIIL()
            if (r0 == 0) goto L83
            java.lang.String r0 = r0.LIZ
            if (r0 == 0) goto L83
            int r0 = r0.length()
            if (r0 == 0) goto L83
            X.0A0p r0 = r2.e
            if (r0 == 0) goto L96
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r0.LIZ()
            if (r0 == 0) goto L96
            X.0AXg r0 = r0.LJIIL()
            if (r0 == 0) goto L96
            java.lang.String r1 = r0.LIZ
        L54:
            kotlin.Lazy r0 = r2.d
            java.lang.Object r0 = r0.getValue()
            com.ss.ttvideoengine.TTVideoEngine r0 = (com.ss.ttvideoengine.TTVideoEngine) r0
            r0.setDirectURL(r1)
            kotlin.Lazy r0 = r2.d
            java.lang.Object r0 = r0.getValue()
            com.ss.ttvideoengine.TTVideoEngine r0 = (com.ss.ttvideoengine.TTVideoEngine) r0
            r0.play()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "playSoloKtvSong, isDangerousCopyrightSong: "
            r1.append(r0)
            boolean r0 = r2.g
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 4
            java.lang.String r0 = "SoloKtvHeaderInfoWidget"
            X.C1EWD.LIZJ(r1, r0, r2)
            goto Lc
        L83:
            X.0A0p r0 = r2.e
            if (r0 == 0) goto L96
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r0.LIZ()
            if (r0 == 0) goto L96
            X.0AXg r0 = r0.LJIIIZ()
            if (r0 == 0) goto L96
            java.lang.String r1 = r0.LIZ
            goto L54
        L96:
            r1 = r4
            goto L54
        L98:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Le4
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Le4
            if (r0 == 0) goto Lf0
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Le4
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Le4
            if (r0 == 0) goto Lf0
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Le4
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Le4
            r2.<init>()     // Catch: java.lang.Exception -> Le4
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Le4
            r2.append(r0)     // Catch: java.lang.Exception -> Le4
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Le4
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> Le4
            r2.append(r0)     // Catch: java.lang.Exception -> Le4
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Le4
            if (r6 == 0) goto Ld1
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> Le4
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Le4
        Ld1:
            r2.append(r4)     // Catch: java.lang.Exception -> Le4
            r2.append(r1)     // Catch: java.lang.Exception -> Le4
            r2.append(r3)     // Catch: java.lang.Exception -> Le4
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Le4
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Le4
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Le4
            return
        Le4:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.l.sol.w.SoloKtvHeaderInfoWidget$install$2"
            java.lang.String r2 = "com_ss_android_ugc_aweme_live_soloktv_widget_SoloKtvHeaderInfoWidget$install$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lf0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS52S0100000_15.LIZ$34(Y.ACListenerS52S0100000_15, android.view.View):void");
    }

    public static void LIZ$35(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        int value;
        TagList tagListPV0;
        C659100PmT c659100PmT = (C659100PmT) aCListenerS52S0100000_15.l0;
        int i = c659100PmT.i;
        GetDressPageListMode getDressPageListMode = GetDressPageListMode.LIST_MODE_PREVIEW;
        if (i == getDressPageListMode.getValue()) {
            value = GetDressPageListMode.LIST_MODE_FULL.getValue();
        } else {
            value = getDressPageListMode.getValue();
        }
        c659100PmT.i = value;
        if (((C659100PmT) aCListenerS52S0100000_15.l0).i == GetDressPageListMode.LIST_MODE_FULL.getValue()) {
            KtvLoggerHelper.LJJJJL("ksong");
        }
        InterfaceC659110PmU interfaceC659110PmU = ((C659100PmT) aCListenerS52S0100000_15.l0).a;
        String simpleName = null;
        if (interfaceC659110PmU != null) {
            tagListPV0 = interfaceC659110PmU.PV0();
        } else {
            tagListPV0 = null;
        }
        C659100PmT c659100PmT2 = (C659100PmT) aCListenerS52S0100000_15.l0;
        c659100PmT2.Ig(tagListPV0, c659100PmT2.i);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.ski.KtvDressWidget$initHonorTagView$2", "com_bytedance_android_livesdk_ktvimpl_base_skin_KtvDressWidget$initHonorTagView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        int value;
        MidiSkinList midiSkinListA31;
        C659100PmT c659100PmT = (C659100PmT) aCListenerS52S0100000_15.l0;
        int i = c659100PmT.q;
        GetDressPageListMode getDressPageListMode = GetDressPageListMode.LIST_MODE_PREVIEW;
        if (i == getDressPageListMode.getValue()) {
            value = GetDressPageListMode.LIST_MODE_FULL.getValue();
        } else {
            value = getDressPageListMode.getValue();
        }
        c659100PmT.q = value;
        if (((C659100PmT) aCListenerS52S0100000_15.l0).q == GetDressPageListMode.LIST_MODE_FULL.getValue()) {
            KtvLoggerHelper.LJJJJL("midi");
        }
        InterfaceC659110PmU interfaceC659110PmU = ((C659100PmT) aCListenerS52S0100000_15.l0).a;
        String simpleName = null;
        if (interfaceC659110PmU != null) {
            midiSkinListA31 = interfaceC659110PmU.a31();
        } else {
            midiSkinListA31 = null;
        }
        C659100PmT c659100PmT2 = (C659100PmT) aCListenerS52S0100000_15.l0;
        c659100PmT2.Jg(midiSkinListA31, c659100PmT2.q);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.ski.KtvDressWidget$initMidiSkinView$1", "com_bytedance_android_livesdk_ktvimpl_base_skin_KtvDressWidget$initMidiSkinView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        ((FormatVoiceChatFragment) aCListenerS52S0100000_15.l0).getClass();
        String simpleName = null;
        if (view != null) {
            String str = (String) C0QE9.LIZIZ.getValue(null, C0QE9.LIZ[0]);
            InterfaceC21093917Zu interfaceC21093917Zu = (InterfaceC21093917Zu) C658270Pl8.LIZ(InterfaceC21093917Zu.class);
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            interfaceC21093917Zu.showHybridDialog(context, uri, null, null, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.for.voi1.fra.FormatVoiceChatFragment$onViewCreated$1", "com_bytedance_android_live_profit_format_voicechat_fragment_FormatVoiceChatFragment$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) throws JSONException {
        String str;
        String simpleName;
        aCListenerS52S0100000_15.getClass();
        InterfaceC312150C5i interfaceC312150C5i = (InterfaceC312150C5i) ServiceManager.getService(InterfaceC312150C5i.class);
        if (interfaceC312150C5i != null && interfaceC312150C5i.isConnected()) {
            ToastUtil.centerToast("相机连接过程中暂不支持设置");
        } else {
            List listLIZIZ = UsbDeviceUtils.LIZIZ();
            if (((ArrayList) listLIZIZ).size() == 1) {
                ((AnchorPerfMonitorDialogNew) aCListenerS52S0100000_15.l0).productId = (String) CollectionsKt___CollectionsKt.first(listLIZIZ);
            } else {
                ((AnchorPerfMonitorDialogNew) aCListenerS52S0100000_15.l0).productId = "";
            }
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.dux.duxswitch.DuxSwitch");
            CompoundButton compoundButton = (CompoundButton) view;
            if (compoundButton.isChecked()) {
                str = "已针对声卡优化音频，建议佩戴耳机";
            } else {
                str = "已关闭声卡音质优化";
            }
            SoundCardModeManager soundCardModeManager = SoundCardModeManager.LIZ;
            SoundCardModeManager.LJ(str, compoundButton.isChecked());
            SoundCardModeManager.LIZLLL(((AnchorPerfMonitorDialogNew) aCListenerS52S0100000_15.l0).productId, compoundButton.isChecked());
            ((AnchorPerfMonitorDialogNew) aCListenerS52S0100000_15.l0).reportSoundCardModeClick(compoundButton.isChecked());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.dis.AnchorPerfMonitorDialogNew$initSoundCardView$2", "com_bytedance_android_live_room_discovery_AnchorPerfMonitorDialogNew$initSoundCardView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS52S0100000_15 aCListenerS52S0100000_15, View view) {
        String simpleName;
        aCListenerS52S0100000_15.getClass();
        C652710PcA.LJJIJIL("done");
        C653560PdX.LIZ.getClass();
        if (C653560PdX.LJIIIIZZ()) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f114fb5));
        } else {
            ((FinishActionHandler) aCListenerS52S0100000_15.l0).sendAction(new C652600Pbz(false));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS52S0100000_15.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.con2.FinishActionHandler$initFuntionView$1", "com_bytedance_android_live_soloktv_controller_FinishActionHandler$initFuntionView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$7(Y.ACListenerS52S0100000_15 r12, android.view.View r13) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS52S0100000_15.LIZ$7(Y.ACListenerS52S0100000_15, android.view.View):void");
    }
}
