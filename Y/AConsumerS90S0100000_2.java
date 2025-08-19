package Y;

import X.AbstractC424980Gej;
import X.C04IU;
import X.C04L9;
import X.C04LH;
import X.C04MM;
import X.C04MS;
import X.C04NK;
import X.C04NN;
import X.C04O3;
import X.C04OW;
import X.C04S5;
import X.C0BSU;
import X.C1114804Hn;
import X.C1114904Ho;
import X.C1115004Hp;
import X.C1115104Hq;
import X.C1115404Ht;
import X.C1115704Hw;
import X.C1115804Hx;
import X.C1116004Hz;
import X.C1116304Ic;
import X.C1119804Jl;
import X.C1121004Jx;
import X.C1121704Ke;
import X.C1127204Mh;
import X.C1127304Mi;
import X.C1127404Mj;
import X.C1139804Rd;
import X.C12M5;
import X.C1463105hK;
import X.C1483580obJ;
import X.C1563305xU;
import X.C1875507Gc;
import X.C1945507cw;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C285720B1r;
import X.C310300BzF;
import X.C902140ZKn;
import X.C907970Zcu;
import X.InterfaceC1122804Kp;
import X.InterfaceC282640Avj;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.interact.audience.dialog.InteractAudienceGuestAppliedDialogV2;
import com.bytedance.android.live.liveinteract.interact.audience.dialog.fragment.AudienceEditReasonFragment;
import com.bytedance.android.live.liveinteract.interact.audience.dialog.fragment.AudienceInputReasonFragment;
import com.bytedance.android.live.liveinteract.interact.audience.ui.AudienceInteractWaitingView;
import com.bytedance.android.live.liveinteract.voicechat.dialog.LinkInRoomGuestCancelApplyDialog;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.platformplayer.event.LiveBackgroundVideoQualityEvent;
import com.bytedance.android.live.platformplayer.event.LiveSwitchVideoQualityEvent;
import com.bytedance.android.live.room.api.screenrotation.rotate.RotateInnerRequest;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.ApmTraceEvent;
import com.bytedance.android.livesdk.chatroom.event.DisableRotateSensorEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.model.interact.IGetUserWaitingRankResult;
import com.bytedance.android.livesdk.event.OpenToutiaoFloatWindowEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.ChangeCameraStreamEvent;
import com.bytedance.android.livesdkapi.eventbus.VSJumpCameraEvent;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.ui.EcMediaChooseScene;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.ugc.live.sdk.msg.stream.MessageStreamManager;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class AConsumerS90S0100000_2 implements Consumer {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void accept$0(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$1(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final void accept$15(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LinkInRoomGuestCancelApplyDialog) aConsumerS90S0100000_2.l0).lambda$getWaitingRankState$0((C12M5) obj);
    }

    public static final /* synthetic */ void accept$16(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final void accept$17(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).onEvent((LiveEvent) obj);
    }

    public static final /* synthetic */ void accept$18(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final void accept$19(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).onEvent((C04NK) obj);
    }

    public static final /* synthetic */ void accept$2(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final void accept$20(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).onEvent((C1483580obJ) obj);
    }

    public static final void accept$21(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).lambda$onCreate$7((Long) obj);
    }

    public static final void accept$22(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).onEvent((C285720B1r) obj);
    }

    public static final void accept$23(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).lambda$setRefreshStatusObservable$58((Boolean) obj);
    }

    public static final void accept$24(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).lambda$startAutoLoad$57((Long) obj);
    }

    public static final void accept$25(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).onEvent((LiveSwitchVideoQualityEvent) obj);
    }

    public static final void accept$26(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).lambda$checkAndShowSlideGuide$62((Boolean) obj);
    }

    public static final void accept$27(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).onEvent((LiveBackgroundVideoQualityEvent) obj);
    }

    public static final /* synthetic */ void accept$28(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final void accept$29(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).onEvent((VSJumpCameraEvent) obj);
    }

    public static final /* synthetic */ void accept$3(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final void accept$30(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) throws Resources.NotFoundException {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).onEvent((ChangeCameraStreamEvent) obj);
    }

    public static final void accept$31(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).onEvent((C1127304Mi) obj);
    }

    public static final void accept$32(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).onEvent((OpenToutiaoFloatWindowEvent) obj);
    }

    public static final void accept$33(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).lambda$handleFeedViewFrameView$40((Long) obj);
    }

    public static final void accept$34(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).onEvent((C04NN) obj);
    }

    public static final void accept$35(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).onEvent((C04LH) obj);
    }

    public static final void accept$36(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).onEvent((C902140ZKn) obj);
    }

    public static final void accept$37(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).lambda$setScrollStatusObservable$59((Boolean) obj);
    }

    public static final /* synthetic */ void accept$38(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$4(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final void accept$41(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).onEvent((C04S5) obj);
    }

    public static final void accept$42(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).onEvent((C1127204Mh) obj);
    }

    public static final void accept$43(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).lambda$initRtcSeiWatcher$34((C04O3) obj);
    }

    public static final /* synthetic */ void accept$44(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final void accept$45(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).onEvent((C1119804Jl) obj);
    }

    public static final void accept$46(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).lambda$registerRotate$100((RotateInnerRequest) obj);
    }

    public static final void accept$47(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).onEvent((DisableRotateSensorEvent) obj);
    }

    public static final /* synthetic */ void accept$48(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$49(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$5(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$50(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$51(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$52(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final void accept$53(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).lambda$initDrawViewModel$71((Boolean) obj);
    }

    public static final /* synthetic */ void accept$54(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$55(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$58(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$59(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$62(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$63(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final void accept$65(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).onApmTraceEvent((ApmTraceEvent) obj);
    }

    public static final void accept$66(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).lambda$handleDislikeSaaS$78((Throwable) obj);
    }

    public static final void accept$67(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).onEvent((C1127404Mj) obj);
    }

    public static final void accept$68(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).lambda$changeViewPagerStateWhenLock$118((Boolean) obj);
    }

    public static final void accept$69(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((LivePlayFragment) aConsumerS90S0100000_2.l0).onEvent((C1139804Rd) obj);
    }

    public static final /* synthetic */ void accept$7(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$70(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$71(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$72(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$73(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$74(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$75(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$76(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$77(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$8(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$80(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$81(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$82(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$83(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$84(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$85(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$86(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$87(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$89(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$9(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$90(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$91(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$92(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$93(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$94(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$95(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$96(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$97(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$98(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$99(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((Function1) aConsumerS90S0100000_2.l0).invoke(obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final /* synthetic */ void accept(Object obj) throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
            case 10:
                accept$10(this, obj);
                break;
            case 11:
                accept$11(this, obj);
                break;
            case 12:
                accept$12(this, obj);
                break;
            case 13:
                accept$13(this, obj);
                break;
            case 14:
                accept$14(this, obj);
                break;
            case 15:
                accept$15(this, obj);
                break;
            case 16:
                accept$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                accept$17(this, obj);
                break;
            case 18:
                accept$18(this, obj);
                break;
            case 19:
                accept$19(this, obj);
                break;
            case 20:
                accept$20(this, obj);
                break;
            case 21:
                accept$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                accept$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                accept$23(this, obj);
                break;
            case 24:
                accept$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                accept$25(this, obj);
                break;
            case 26:
                accept$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                accept$27(this, obj);
                break;
            case 28:
                accept$28(this, obj);
                break;
            case 29:
                accept$29(this, obj);
                break;
            case 30:
                accept$30(this, obj);
                break;
            case 31:
                accept$31(this, obj);
                break;
            case 32:
                accept$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                accept$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                accept$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                accept$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                accept$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                accept$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                accept$38(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                accept$39(this, obj);
                break;
            case 40:
                accept$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                accept$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                accept$42(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                accept$43(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                accept$44(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                accept$45(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                accept$46(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                accept$47(this, obj);
                break;
            case 48:
                accept$48(this, obj);
                break;
            case 49:
                accept$49(this, obj);
                break;
            case 50:
                accept$50(this, obj);
                break;
            case 51:
                accept$51(this, obj);
                break;
            case 52:
                accept$52(this, obj);
                break;
            case 53:
                accept$53(this, obj);
                break;
            case 54:
                accept$54(this, obj);
                break;
            case 55:
                accept$55(this, obj);
                break;
            case 56:
                accept$56(this, obj);
                break;
            case 57:
                accept$57(this, obj);
                break;
            case 58:
                accept$58(this, obj);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                accept$59(this, obj);
                break;
            case 60:
                accept$60(this, obj);
                break;
            case 61:
                accept$61(this, obj);
                break;
            case BaseNotice.CREATOR /* 62 */:
                accept$62(this, obj);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                accept$63(this, obj);
                break;
            case 64:
                accept$64(this, obj);
                break;
            case 65:
                accept$65(this, obj);
                break;
            case 66:
                accept$66(this, obj);
                break;
            case 67:
                accept$67(this, obj);
                break;
            case 68:
                accept$68(this, obj);
                break;
            case 69:
                accept$69(this, obj);
                break;
            case 70:
                accept$70(this, obj);
                break;
            case 71:
                accept$71(this, obj);
                break;
            case 72:
                accept$72(this, obj);
                break;
            case 73:
                accept$73(this, obj);
                break;
            case 74:
                accept$74(this, obj);
                break;
            case 75:
                accept$75(this, obj);
                break;
            case 76:
                accept$76(this, obj);
                break;
            case 77:
                accept$77(this, obj);
                break;
            case 78:
                accept$78(this, obj);
                break;
            case 79:
                accept$79(this, obj);
                break;
            case 80:
                accept$80(this, obj);
                break;
            case 81:
                accept$81(this, obj);
                break;
            case 82:
                accept$82(this, obj);
                break;
            case 83:
                accept$83(this, obj);
                break;
            case 84:
                accept$84(this, obj);
                break;
            case 85:
                accept$85(this, obj);
                break;
            case 86:
                accept$86(this, obj);
                break;
            case 87:
                accept$87(this, obj);
                break;
            case 88:
                accept$88(this, obj);
                break;
            case 89:
                accept$89(this, obj);
                break;
            case 90:
                accept$90(this, obj);
                break;
            case 91:
                accept$91(this, obj);
                break;
            case 92:
                accept$92(this, obj);
                break;
            case 93:
                accept$93(this, obj);
                break;
            case 94:
                accept$94(this, obj);
                break;
            case 95:
                accept$95(this, obj);
                break;
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                accept$96(this, obj);
                break;
            case 97:
                accept$97(this, obj);
                break;
            case 98:
                accept$98(this, obj);
                break;
            case 99:
                accept$99(this, obj);
                break;
            case 100:
                accept$100(this, obj);
                break;
            case 101:
                accept$101(this, obj);
                break;
            case 102:
                accept$102(this, obj);
                break;
            case 103:
                accept$103(this, obj);
                break;
            case 104:
                accept$104(this, obj);
                break;
            case 105:
                accept$105(this, obj);
                break;
            case 106:
                accept$106(this, obj);
                break;
            case 107:
                accept$107(this, obj);
                break;
            case 108:
                accept$108(this, obj);
                break;
            case 109:
                accept$109(this, obj);
                break;
            case 110:
                accept$110(this, obj);
                break;
            case 111:
                accept$111(this, obj);
                break;
            case 112:
                accept$112(this, obj);
                break;
            case 113:
                accept$113(this, obj);
                break;
            case 114:
                accept$114(this, obj);
                break;
            case 115:
                accept$115(this, obj);
                break;
            case 116:
                accept$116(this, obj);
                break;
            case 117:
                accept$117(this, obj);
                break;
            case 118:
                accept$118(this, obj);
                break;
            case 119:
                accept$119(this, obj);
                break;
            case 120:
                accept$120(this, obj);
                break;
            case BuildConfig.VERSION_CODE /* 121 */:
                accept$121(this, obj);
                break;
            case 122:
                accept$122(this, obj);
                break;
            case 123:
                accept$123(this, obj);
                break;
            case 124:
                accept$124(this, obj);
                break;
            case 125:
                accept$125(this, obj);
                break;
            case 126:
                accept$126(this, obj);
                break;
            case NitaOptAB.OPEN_ALL /* 127 */:
                accept$127(this, obj);
                break;
        }
    }

    public AConsumerS90S0100000_2(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public static final void accept$101(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((InterfaceC282640Avj) aConsumerS90S0100000_2.l0).getRealAction().QG().dispose();
    }

    public static final void accept$103(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((C1115104Hq) aConsumerS90S0100000_2.l0).onEvent((VSJumpCameraEvent) obj);
    }

    public static final void accept$104(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((C1115104Hq) aConsumerS90S0100000_2.l0).onEvent((ChangeCameraStreamEvent) obj);
    }

    public static final void accept$105(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((C04OW) aConsumerS90S0100000_2.l0).onEvent((C285720B1r) obj);
    }

    public static final void accept$106(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((C1114904Ho) aConsumerS90S0100000_2.l0).onEvent((C1119804Jl) obj);
    }

    public static final void accept$107(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((C1114904Ho) aConsumerS90S0100000_2.l0).onEvent((C1483580obJ) obj);
    }

    public static final void accept$109(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((C1114904Ho) aConsumerS90S0100000_2.l0).LJIILLIIL("timeout");
    }

    public static final void accept$112(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((C1114804Hn) aConsumerS90S0100000_2.l0).onEvent((C1139804Rd) obj);
    }

    public static final void accept$115(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((C1116304Ic) aConsumerS90S0100000_2.l0).onEvent((C285720B1r) obj);
    }

    public static final void accept$117(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((C1116304Ic) aConsumerS90S0100000_2.l0).onEvent((C04LH) obj);
    }

    public static final void accept$118(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((C1116304Ic) aConsumerS90S0100000_2.l0).onEvent((C04S5) obj);
    }

    public static final void accept$120(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((C1116304Ic) aConsumerS90S0100000_2.l0).onEvent((LiveSwitchVideoQualityEvent) obj);
    }

    public static final void accept$121(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((C1116304Ic) aConsumerS90S0100000_2.l0).onEvent((LiveBackgroundVideoQualityEvent) obj);
    }

    public static final void accept$122(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((C1116304Ic) aConsumerS90S0100000_2.l0).onEvent((C902140ZKn) obj);
    }

    public static final void accept$123(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((C1116304Ic) aConsumerS90S0100000_2.l0).onEvent((C04NK) obj);
    }

    public static final void accept$124(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((C1116304Ic) aConsumerS90S0100000_2.l0).onEvent((C04NN) obj);
    }

    public static final void accept$125(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((C1116304Ic) aConsumerS90S0100000_2.l0).onApmTraceEvent((ApmTraceEvent) obj);
    }

    public static final void accept$126(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((C1116304Ic) aConsumerS90S0100000_2.l0).onEvent((C1127304Mi) obj);
    }

    public static final void accept$127(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((C1115004Hp) aConsumerS90S0100000_2.l0).onEvent((LiveEvent) obj);
    }

    public static final void accept$56(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        RoomContext roomContext = (RoomContext) aConsumerS90S0100000_2.l0;
        if (roomContext != null) {
            roomContext.Qn1().setValue(Boolean.FALSE);
        }
    }

    public static final void accept$57(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        RoomContext roomContext = (RoomContext) aConsumerS90S0100000_2.l0;
        if (roomContext != null) {
            roomContext.Qn1().setValue(Boolean.FALSE);
        }
    }

    public static final void accept$60(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        RoomContext roomContext = (RoomContext) aConsumerS90S0100000_2.l0;
        if (roomContext != null) {
            roomContext.Qn1().setValue(Boolean.FALSE);
        }
    }

    public static final void accept$61(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        RoomContext roomContext = (RoomContext) aConsumerS90S0100000_2.l0;
        if (roomContext != null) {
            roomContext.Qn1().setValue(Boolean.FALSE);
        }
    }

    public static final void accept$64(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        C1483580obJ c1483580obJ = (C1483580obJ) obj;
        C1463105hK c1463105hK = (C1463105hK) aConsumerS90S0100000_2.l0;
        Intrinsics.checkNotNull(c1483580obJ);
        c1463105hK.onEvent(c1483580obJ);
    }

    public static final void accept$78(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        DmtToast.makeNeutralToast((Context) aConsumerS90S0100000_2.l0, "已超出最大字数限制").show();
    }

    public static final void accept$79(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        DmtToast.makeNeutralToast((Context) aConsumerS90S0100000_2.l0, "已超出最大字数限制").show();
    }

    public AConsumerS90S0100000_2(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void accept$108(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        C1114904Ho c1114904Ho = (C1114904Ho) aConsumerS90S0100000_2.l0;
        c1114904Ho.getClass();
        if (((LiveEvent) obj).getAction() == 7) {
            c1114904Ho.LJIILLIIL("live_end");
        }
    }

    public static final void accept$11(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((InteractAudienceGuestAppliedDialogV2) aConsumerS90S0100000_2.l0).dismiss();
        ExceptionUtils.handleException(((InteractAudienceGuestAppliedDialogV2) aConsumerS90S0100000_2.l0).getContext(), (Throwable) obj);
    }

    public static final void accept$110(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        C1945507cw c1945507cw;
        C1121704Ke c1121704Ke = (C1121704Ke) ((C1114804Hn) aConsumerS90S0100000_2.l0).b.LIZIZ("RoomDataConst_live_room_slide_context");
        if (((Boolean) obj).booleanValue() && (c1945507cw = c1121704Ke.LIZJ) != null) {
            c1945507cw.Jg();
        }
    }

    public static final void accept$111(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((InterfaceC1122804Kp) ((C1114804Hn) aConsumerS90S0100000_2.l0).b.LIZ(InterfaceC1122804Kp.class)).Ct().Bp(((Boolean) obj).booleanValue());
    }

    public static final void accept$114(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        C1114804Hn c1114804Hn = (C1114804Hn) aConsumerS90S0100000_2.l0;
        c1114804Hn.getClass();
        c1114804Hn.onEvent(((RotateInnerRequest) obj).LIZIZ());
    }

    public static final void accept$119(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        C1127204Mh c1127204Mh = (C1127204Mh) obj;
        C907970Zcu c907970Zcu = ((C1116304Ic) aConsumerS90S0100000_2.l0).e.LIZJ;
        if (c907970Zcu != null) {
            c907970Zcu.LIZJ(c1127204Mh.LIZJ, C1875507Gc.LIZIZ(Integer.valueOf(c1127204Mh.LIZ)));
        }
    }

    public static final void accept$12(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        ((AudienceEditReasonFragment) aConsumerS90S0100000_2.l0).dismiss();
        ExceptionUtils.handleException(((AudienceEditReasonFragment) aConsumerS90S0100000_2.l0).getContext(), (Throwable) obj);
    }

    public static final void accept$13(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        Throwable th = (Throwable) obj;
        ExceptionUtils.handleException(((AudienceInputReasonFragment) aConsumerS90S0100000_2.l0).getContext(), th);
        if (th instanceof ApiServerException) {
            String prompt = ((ApiServerException) th).getPrompt();
            if (prompt == null) {
                prompt = "";
            }
            C310300BzF.LIZLLL(prompt);
        }
    }

    public static final void accept$39(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        C1115704Hw c1115704Hw = (C1115704Hw) aConsumerS90S0100000_2.l0;
        C1127404Mj c1127404Mj = (C1127404Mj) obj;
        c1115704Hw.getClass();
        if (c1127404Mj != null) {
            c1115704Hw.b = c1127404Mj.LIZ;
            if (!TextUtils.isEmpty(c1127404Mj.LIZIZ)) {
                c1115704Hw.c = c1127404Mj.LIZIZ;
            }
        }
    }

    public static final void accept$40(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        C1115404Ht c1115404Ht = (C1115404Ht) aConsumerS90S0100000_2.l0;
        c1115404Ht.getClass();
        if (((LiveEvent) obj).getAction() == 7) {
            c1115404Ht.LJIILL("live_end");
        }
    }

    public static final void accept$6(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        if (((Dialog) aConsumerS90S0100000_2.l0).isShowing()) {
            ((Dialog) aConsumerS90S0100000_2.l0).dismiss();
        }
    }

    public static final void accept$88(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f113425, ((EcMediaChooseScene) aConsumerS90S0100000_2.l0).requireSceneContext().getApplicationContext());
        }
    }

    public AConsumerS90S0100000_2(RoomContext roomContext, int i) {
        this.$t = i;
        switch (i) {
            case 56:
            case 60:
                this.l0 = roomContext;
                break;
            case 57:
            case 58:
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
            default:
                this.l0 = roomContext;
                break;
        }
    }

    public static final void accept$102(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        C1116004Hz c1116004Hz = (C1116004Hz) aConsumerS90S0100000_2.l0;
        c1116004Hz.getClass();
        String str = ((C04O3) obj).LIZ;
        MessageStreamManager value = C04IU.LIZLLL(c1116004Hz.d).Sm1().getValue();
        if (value != null) {
            C1563305xU.LIZ(str, new C04L9(value));
        }
    }

    public static final void accept$113(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        C1121004Jx c1121004Jx;
        C1114804Hn c1114804Hn = (C1114804Hn) aConsumerS90S0100000_2.l0;
        C04MM c04mm = c1114804Hn.f;
        if (c04mm != null) {
            if (c04mm.LIZJ && (c1121004Jx = c04mm.LIZIZ) != null) {
                c1121004Jx.disable();
                c04mm.LIZJ = false;
            }
            C04MM c04mm2 = c1114804Hn.f;
            C1115804Hx c1115804Hx = c1114804Hn.s;
            if (c1115804Hx != null) {
                c04mm2.LIZ.remove(c1115804Hx);
            } else {
                c04mm2.getClass();
            }
            c1114804Hn.f = null;
        }
    }

    public static final void accept$10(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        IImageModel avatarThumb;
        int totalCount;
        IBaseUser baseOwner;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        if (extraResponse != null) {
            ImageView imageView = (ImageView) ((InteractAudienceGuestAppliedDialogV2) aConsumerS90S0100000_2.l0).findViewById(R.id.alt);
            IRoom room = ((InteractAudienceGuestAppliedDialogV2) aConsumerS90S0100000_2.l0).getRoom();
            if (room != null && (baseOwner = room.getBaseOwner()) != null) {
                avatarThumb = baseOwner.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
            ImageUtil.LJIIL(imageView, avatarThumb);
            AudienceInteractWaitingView audienceInteractWaitingView = (AudienceInteractWaitingView) ((InteractAudienceGuestAppliedDialogV2) aConsumerS90S0100000_2.l0).findViewById(R.id._479_res_0x7f0aca10);
            if (audienceInteractWaitingView != null) {
                audienceInteractWaitingView.LIZ(((InteractAudienceGuestAppliedDialogV2) aConsumerS90S0100000_2.l0).getCurrentUser(), ((IGetUserWaitingRankResult) extraResponse.LIZJ).getWaitingUsers());
            }
            TextView textView = (TextView) ((InteractAudienceGuestAppliedDialogV2) aConsumerS90S0100000_2.l0).findViewById(R.id._472_res_0x7f0aca09);
            if (textView != null) {
                InteractAudienceGuestAppliedDialogV2 interactAudienceGuestAppliedDialogV2 = (InteractAudienceGuestAppliedDialogV2) aConsumerS90S0100000_2.l0;
                IGetUserWaitingRankResult iGetUserWaitingRankResult = (IGetUserWaitingRankResult) extraResponse.LIZJ;
                if (iGetUserWaitingRankResult != null) {
                    totalCount = (int) iGetUserWaitingRankResult.getTotalCount();
                } else {
                    totalCount = 0;
                }
                textView.setText(interactAudienceGuestAppliedDialogV2.getWaitingCount(totalCount));
            }
        }
    }

    public static final void accept$100(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        Pair pair = (Pair) obj;
        Object first = pair.getFirst();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        AbstractC424980Gej abstractC424980Gej = (AbstractC424980Gej) aConsumerS90S0100000_2.l0;
        int size = ((ArrayList) abstractC424980Gej.LIZJ).size();
        int size2 = 0;
        for (int i = 0; i < size; i++) {
            Pair pair2 = (Pair) ((ArrayList) abstractC424980Gej.LIZJ).get(i);
            Object first2 = pair2.getFirst();
            List list = (List) pair2.getSecond();
            size2 += list.size();
            if (size2 >= iIntValue && list.contains(first)) {
                abstractC424980Gej.LIZ(first2, false);
                return;
            }
        }
    }

    public static final void accept$116(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        C1116304Ic c1116304Ic = (C1116304Ic) aConsumerS90S0100000_2.l0;
        OpenToutiaoFloatWindowEvent openToutiaoFloatWindowEvent = (OpenToutiaoFloatWindowEvent) obj;
        if (openToutiaoFloatWindowEvent != null) {
            if (((C04MS) c1116304Ic.d.LJII).U3().getCurRoom() != null && c1116304Ic.d.LIZLLL != null) {
                HashMap map = new HashMap();
                map.put("open_path", openToutiaoFloatWindowEvent.LIZ.getLogString());
                C2359291HGy.LIZLLL().sendLog("livesdk_small_window_open", map, C274780Aj3.class, Room.class);
                return;
            }
            return;
        }
        c1116304Ic.getClass();
    }

    public static final void accept$14(AConsumerS90S0100000_2 aConsumerS90S0100000_2, Object obj) {
        C0BSU c0bsu = (C0BSU) aConsumerS90S0100000_2.l0;
        Throwable th = (Throwable) obj;
        c0bsu.getClass();
        if (th instanceof CustomApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (!TextUtils.isEmpty(apiServerException.getPrompt())) {
                ToastUtil.centerToast(apiServerException.getPrompt());
            }
            c0bsu.v.setChecked(true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(apiServerException.getErrorCode());
            ALogger.e("ttlive_link", StringBuilderCache.release(sb));
            return;
        }
        ALogger.e("ttlive_link", th.getMessage());
    }
}
