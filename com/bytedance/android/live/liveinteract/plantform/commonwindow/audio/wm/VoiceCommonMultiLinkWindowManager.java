package com.bytedance.android.live.liveinteract.plantform.commonwindow.audio.wm;

import X.AbstractC664820Pvh;
import X.AbstractC665900PxR;
import X.C061G;
import X.C0BP5;
import X.C0BRS;
import X.C0BRT;
import X.C0BST;
import X.C0C2F;
import X.C0C2Z;
import X.C0C3A;
import X.C0C3E;
import X.C0C7H;
import X.C0C7J;
import X.C0C8B;
import X.C0C8C;
import X.C0C8G;
import X.C0C93;
import X.C0CAX;
import X.C0CBI;
import X.C0CCV;
import X.C0CD2;
import X.C0CDK;
import X.C0CFE;
import X.C0CFM;
import X.C0CFS;
import X.C0CHZ;
import X.C0CI3;
import X.C0CI6;
import X.C0CID;
import X.C0CJ2;
import X.C0CLA;
import X.C0CLR;
import X.C0Q6W;
import X.C0Q70;
import X.C0Q7C;
import X.C0QHG;
import X.C12M5;
import X.C1593530rSe;
import X.C1621630sBy;
import X.C183P;
import X.C2238731Cd2;
import X.C266130AOi;
import X.C292570BSa;
import X.C299060Bh7;
import X.C299920BiV;
import X.C306470Bt4;
import X.C306480Bt5;
import X.C308510BwM;
import X.C308770Bwm;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310900C0n;
import X.C311630C3i;
import X.C311770C3w;
import X.C313810CBs;
import X.C313820CBt;
import X.C313830CBu;
import X.C314530CEm;
import X.C315230CHe;
import X.C316880CNn;
import X.C651750Pac;
import X.C659270Pmk;
import X.C659340Pmr;
import X.C663070Pss;
import X.C663570Ptg;
import X.C663620Ptl;
import X.C663830Pu6;
import X.C664080PuV;
import X.C664310Pus;
import X.C664340Puv;
import X.C664430Pv4;
import X.C664450Pv6;
import X.C664490PvA;
import X.C664550PvG;
import X.C664560PvH;
import X.C664570PvI;
import X.C664680PvT;
import X.C664720PvX;
import X.C665820PxJ;
import X.C666080Pxj;
import X.C666190Pxu;
import X.C666200Pxv;
import X.C666540PyT;
import X.C666690Pyi;
import X.C666700Pyj;
import X.C667060PzJ;
import X.C667990Q1y;
import X.C668000Q1z;
import X.C668340Q3h;
import X.C668890Q5k;
import X.C668910Q5m;
import X.C668970Q5s;
import X.C960003iN;
import X.C966803jT;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1591810rPs;
import X.InterfaceC292650BSi;
import X.InterfaceC308290Bw0;
import X.InterfaceC309820ByT;
import X.InterfaceC311380C2j;
import X.InterfaceC313400CAd;
import X.InterfaceC314510CEk;
import X.InterfaceC316240CLb;
import X.InterfaceC639450Ovs;
import X.InterfaceC659280Pml;
import X.InterfaceC663840Pu7;
import X.InterfaceC665780PxF;
import X.InterfaceC666280Py3;
import X.InterfaceC668390Q3m;
import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Path;
import android.graphics.drawable.ColorDrawable;
import android.opengl.GLSurfaceView;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.card.AnnieCard;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.gl.core.RenderConstKt;
import com.bytedance.android.live.core.gl.layer.AnimationLayer;
import com.bytedance.android.live.core.gl.layer.AnimationLayers;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.event.LinkInRoomAudioEvent;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.SeatAnimManager;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.SeatAnimTaskState;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.SeatAnimationView;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkMicRecyclerView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.audio.VoiceCommonLinkSeatWindowView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.LinkMicRecyclerViewContainer;
import com.bytedance.android.live.liveinteract.plantform.datamerge.WindowListHelper;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IUpdateMediaInfoNotify;
import com.bytedance.android.live.liveinteract.plantform.model.LinkerHeadRenderInfo;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.dialog.CrossRoomLinkmicOperationDialog;
import com.bytedance.android.live.liveinteract.utils.EPointF;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.android.live.liveinteract.view.RadioTextBoardView;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.liveinteract.voicechat.dialog.LinkInRoomGuestCancelApplyDialog;
import com.bytedance.android.live.liveinteract.voicechat.dialog.LinkInRoomGuestManageDialog;
import com.bytedance.android.live.liveinteract.voicechat.emoji.VoiceChatInteractEmojiPanel;
import com.bytedance.android.live.liveinteract.voicechat.emoji.sound.EmojiSoundManager;
import com.bytedance.android.live.liveinteract.voicechat.match.viewmodel.ChatMatchViewModel;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.ui.BaseLiveBackground;
import com.bytedance.android.live.ui.IVideoThemeView;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.bl.IMessageConstructHelper;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicUILayout;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.bytedance.android.livesdk.message.model.IRoomTextBgMessage;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerChangeMediaInfoContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkmicMediaParam;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS157S0101000_12;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS8S0101100_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class VoiceCommonMultiLinkWindowManager extends BaseMultiLinkWindowManager implements C0QHG, OnMessageListener, Observer<KVData>, C0CLA {

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ int f5915Y = 0;
    public final View H;
    public final GLSurfaceView I;

    /* renamed from: J, reason: collision with root package name */
    public final EmojiSoundManager f5916J;
    public final SeatAnimManager K;
    public IMessageManager L;
    public IRoomTextBgMessage M;
    public C668890Q5k N;

    /* renamed from: O, reason: collision with root package name */
    public final C664450Pv6 f5917O;
    public C0CDK P;
    public boolean Q;
    public boolean R;
    public final ConcurrentHashMap<Integer, ArrayList<AnimatorSet>> S;
    public final boolean T;
    public boolean U;
    public boolean V;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f5918X;

    @Override // X.C0CA4
    public final /* synthetic */ void A2() {
    }

    @Override // X.C0CLA
    public final void A3(ILinkerMessageBridge msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0CLA
    public final /* synthetic */ void B() {
    }

    @Override // X.InterfaceC316060CKj
    public final void C2(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ boolean D6(int i) {
        return true;
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ boolean E1(EPointF ePointF, EPointF ePointF2, EPointF ePointF3) {
        C316880CNn.LIZIZ(ePointF, ePointF2, ePointF3);
        return false;
    }

    @Override // X.InterfaceC313320C9v
    public final void Fb(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.C0CLA
    public final void K9(ILinkMicMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final int LJIILJJIL() {
        return 2;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final C0Q70 LJIJI() {
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJJIJL() {
    }

    @Override // X.C0CLA
    public final /* synthetic */ void LJJJJ() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJJJJI() {
    }

    @Override // X.InterfaceC316050CKi
    public final void LLFII(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.C0CLA
    public final void LLIIII(ILinkMicMessageBridge msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.InterfaceC299950BiY
    public final /* synthetic */ void LLLLL(long j, OperateType operateType, BaseCheckException baseCheckException) {
        C299920BiV.LIZ(operateType, baseCheckException);
    }

    @Override // X.InterfaceC299950BiY
    public final void LLLLLLLLL(long j, OperateType operationType) {
        Intrinsics.checkNotNullParameter(operationType, "operationType");
    }

    @Override // X.C0CLA
    public final /* synthetic */ void LLLLLLLZIL() {
    }

    @Override // X.C0CLA
    public final void LLLZIL(ILinkMicMessageBridge msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0CLA
    public final void LLZLL(C0CLR error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // X.InterfaceC316050CKi
    public final void LLZZ(long j, C12M5 response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ void Oc(int i, String str, String str2) {
        C316880CNn.LIZJ(str, str2);
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ boolean Qb(int i) {
        return true;
    }

    @Override // X.InterfaceC316350CLm
    public final void T8(int i, int i2, Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
    }

    @Override // X.C0CLA
    public final void W2(ILinkMicMessageBridge msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0CA3
    public final /* synthetic */ void W4() {
    }

    @Override // X.InterfaceC313320C9v
    public final InterfaceC316240CLb Xa(String liveCoreSetting) {
        Intrinsics.checkNotNullParameter(liveCoreSetting, "liveCoreSetting");
        return null;
    }

    @Override // X.InterfaceC316070CKk
    public final void Z1(long j, C12M5 response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC316070CKk
    public final void Z6(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.InterfaceC316080CKl
    public final void ab(long j, C12M5 response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC313320C9v
    public final void cb(long j, InterfaceC316240CLb client) {
        Intrinsics.checkNotNullParameter(client, "client");
    }

    @Override // X.InterfaceC316060CKj
    public final void e5(long j, C12M5 response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.C0CAV
    public final boolean g(String str) {
        return false;
    }

    @Override // X.InterfaceC316260CLd
    public final /* synthetic */ void g1(Client client, String str) {
        C0C93.LIZIZ(client, str);
    }

    @Override // X.InterfaceC316350CLm
    public final /* synthetic */ void ha(int i, int i2, int i3) {
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ boolean j5(EPointF ePointF, EPointF ePointF2, EPointF ePointF3) {
        C316880CNn.LIZ(ePointF, ePointF2, ePointF3);
        return true;
    }

    @Override // X.InterfaceC316040CKh
    public final void ja(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ boolean md() {
        return false;
    }

    @Override // X.InterfaceC316260CLd
    public final /* synthetic */ void mg(InterfaceC316240CLb interfaceC316240CLb, String str) {
        C0C93.LIZ(interfaceC316240CLb, str);
    }

    @Override // X.InterfaceC316040CKh
    public final void n7(long j, C12M5 response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC316260CLd
    public final /* synthetic */ void o0() {
    }

    @Override // X.InterfaceC316080CKl
    public final void oe(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.InterfaceC316290CLg
    public final void p3(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.InterfaceC316260CLd
    public final /* synthetic */ void q0() {
    }

    @Override // X.InterfaceC316290CLg
    public final void q1(long j, Client client) {
        Intrinsics.checkNotNullParameter(client, "client");
    }

    @Override // X.C0CLA
    public final /* synthetic */ void q9() {
    }

    @Override // X.C0CLA
    public final void u(ILinkMicMessageBridge msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.InterfaceC316280CLf
    public final /* synthetic */ void ue(Client client, int i, long j, Exception exc) {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJI() {
        super.LJI();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void q() {
        LJL();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final boolean LJJIIZ() {
        return C309430Bxq.LJJIII();
    }

    @Override // X.InterfaceC1891990zE2
    public final FrameLayout I4() {
        View view = this.H;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        return (FrameLayout) view;
    }

    public final C0C8G LJJLIIIJJIZ() {
        C0C8C c0c8c = this.j;
        if (c0c8c != null) {
            return (C0C8G) c0c8c.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
        }
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final RecyclerView getMicSeatRecyclerView() {
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null) {
            return abstractC665900PxR.getRecyclerView();
        }
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final FrameLayout m() {
        VoiceCommonLinkSeatWindowView voiceCommonLinkSeatWindowView = (VoiceCommonLinkSeatWindowView) this.f5922m;
        if (voiceCommonLinkSeatWindowView != null) {
            return voiceCommonLinkSeatWindowView.getInteractiveSongMvBg();
        }
        return null;
    }

    @Override // X.InterfaceC1891990zE2
    public final AnimationLayers Eg() {
        GLSurfaceView gLSurfaceView = this.I;
        return new AnimationLayers(null, new AnimationLayer(gLSurfaceView, RenderConstKt.getScene(gLSurfaceView)), null, 5, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final C0CAX LJIIJJI() {
        return new C0CD2(this.c.LJIIJ(), this.c.LJIJJ(), this.c.LJIILIIL(), null, 24);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJIILLIIL() {
        if (this.w) {
            C664450Pv6 c664450Pv6 = this.f5917O;
            LinkWindowLayoutConfig config = this.c;
            c664450Pv6.getClass();
            Intrinsics.checkNotNullParameter(config, "config");
            c664450Pv6.LIZIZ = config;
            c664450Pv6.LIZLLL = C664450Pv6.LIZIZ(config);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final boolean LJJIII() {
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ != null && iVoiceChatGuestServiceLIZ.isEngineOn()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void P() {
        VoiceCommonLinkSeatWindowView voiceCommonLinkSeatWindowView;
        this.x = false;
        if (!this.w && (voiceCommonLinkSeatWindowView = (VoiceCommonLinkSeatWindowView) this.f5922m) != null) {
            voiceCommonLinkSeatWindowView.E2();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final boolean isDynamicAnimating() {
        InterfaceC666280Py3 rvLayoutManager;
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null && (rvLayoutManager = abstractC665900PxR.getRvLayoutManager()) != null) {
            return rvLayoutManager.isDynamicAnimating();
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final C0BRT LJFF() {
        if (C311630C3i.LJ(this.c.LJIJJ())) {
            return new C0BRS(this.c.LJIJJ(), new ColorDrawable(C1621630sBy.LJ(R.color.__res_0x7f062061)));
        }
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.InterfaceC666120Pxn
    public final void LJJLIIIJ() {
        InterfaceC313400CAd interfaceC313400CAdMw;
        ILinkMediaManager iLinkMediaManagerLIZ;
        if (C309430Bxq.LJIIL()) {
            C0C8G c0c8gLJJLIIIJJIZ = LJJLIIIJJIZ();
            if (c0c8gLJJLIIIJJIZ != null && (interfaceC313400CAdMw = c0c8gLJJLIIIJJIZ.mw()) != null && (iLinkMediaManagerLIZ = interfaceC313400CAdMw.LIZ()) != null) {
                iLinkMediaManagerLIZ.LLIFFJFJJ();
                return;
            }
            return;
        }
        LJJLIIIJLJLI(false);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void Q() {
        IRoom value;
        InterfaceC292650BSi interfaceC292650BSiLIZ;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && (interfaceC292650BSiLIZ = C0C8B.LIZ()) != null) {
            interfaceC292650BSiLIZ.ns(this.a, value, null, null, -1);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final FrameLayout j() {
        if (this.f5922m != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.l3a);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            return (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.l3b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        return (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void end() {
        C0CBI c0cbiLJLJLJ;
        VoiceCommonLinkSeatWindowView voiceCommonLinkSeatWindowView;
        if (!this.w && (voiceCommonLinkSeatWindowView = (VoiceCommonLinkSeatWindowView) this.f5922m) != null) {
            voiceCommonLinkSeatWindowView.E2();
        }
        super.end();
        this.f5916J.LIZJ();
        ((LinkedHashMap) this.K.LIZIZ).clear();
        IMessageManager iMessageManager = this.L;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.n.clear();
        LinkInRoomAudioEvent linkInRoomAudioEvent = new LinkInRoomAudioEvent(false);
        RxBus.LIZJ().LIZ(linkInRoomAudioEvent);
        DataCenter dataCenter = this.f;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_interact_audio", linkInRoomAudioEvent);
        }
        LJJLJ(null, "", false);
        LJJLJLI(true);
        LJLIL(-1);
        DataCenter dataCenter2 = this.f;
        if (dataCenter2 != null) {
            dataCenter2.removeObserver(this);
        }
        C0C8G c0c8gLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (c0c8gLJJLIIIJJIZ != null && (c0cbiLJLJLJ = c0c8gLJJLIIIJJIZ.LJLJLJ()) != null) {
            c0cbiLJLJLJ.LJII(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJL() {
        /*
            r7 = this;
            boolean r0 = r7.w
            if (r0 == 0) goto L5
            return
        L5:
            X.0PxR r0 = r7.f5922m
            com.bytedance.android.live.liveinteract.plantform.commonwindow.audio.VoiceCommonLinkSeatWindowView r0 = (com.bytedance.android.live.liveinteract.plantform.commonwindow.audio.VoiceCommonLinkSeatWindowView) r0
            if (r0 == 0) goto L13
            boolean r1 = r0.D2()
            r0 = 1
            if (r1 != r0) goto L13
            return
        L13:
            X.0CHZ r6 = r7.e
            com.bytedance.android.live.liveinteract.plantform.datamerge.handler.RtcHandler r0 = r6.LJJIIJ
            java.lang.String r3 = ""
            r1 = 0
            if (r0 == 0) goto L93
            java.util.List<X.0CI3> r0 = r0.c
            if (r0 == 0) goto L93
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            java.util.Iterator r5 = r0.iterator()
        L26:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L91
            java.lang.Object r4 = r5.next()
            r0 = r4
            X.0CI3 r0 = (X.C0CI3) r0
            java.lang.String r2 = r0.LIZ
            X.0C58 r0 = X.C0C58.LJIIL()
            java.lang.String r0 = r0.LJIIJ()
            if (r0 != 0) goto L40
            r0 = r3
        L40:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L26
        L46:
            X.0CI3 r4 = (X.C0CI3) r4
            if (r4 == 0) goto L93
            android.view.View r2 = r4.LIZIZ
        L4c:
            boolean r0 = r2 instanceof android.view.SurfaceView
            if (r0 == 0) goto L5d
            if (r2 == 0) goto L5d
            r1 = r2
        L53:
            X.0PxR r0 = r7.f5922m
            com.bytedance.android.live.liveinteract.plantform.commonwindow.audio.VoiceCommonLinkSeatWindowView r0 = (com.bytedance.android.live.liveinteract.plantform.commonwindow.audio.VoiceCommonLinkSeatWindowView) r0
            if (r0 == 0) goto L5c
            r0.q2(r1)
        L5c:
            return
        L5d:
            X.0C8C r2 = r6.LJFF
            java.lang.Class<X.0C8G> r0 = X.C0C8G.class
            X.0AdB r0 = r2.getScopeServiceOrNullInMultiLinkRoom(r0)
            X.0C8G r0 = (X.C0C8G) r0
            if (r0 == 0) goto L88
            X.0CAd r0 = r0.mw()
            if (r0 == 0) goto L88
            com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager r2 = r0.LIZ()
            if (r2 == 0) goto L88
            X.0C58 r0 = X.C0C58.LJIIL()
            java.lang.String r0 = r0.LJIIJ()
            if (r0 == 0) goto L80
            r3 = r0
        L80:
            X.0CLT r0 = r2.LLIIJLIL(r3)
            if (r0 == 0) goto L88
            java.lang.Object r1 = r0.LIZ
        L88:
            boolean r0 = r1 instanceof android.view.SurfaceView
            if (r0 == 0) goto L5c
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L5c
            goto L53
        L91:
            r4 = r1
            goto L46
        L93:
            r2 = r1
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.commonwindow.audio.wm.VoiceCommonMultiLinkWindowManager.LJL():void");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final List<LinkerHeadRenderInfo> getHeadPointList() {
        InterfaceC668390Q3m interfaceC668390Q3mI9;
        View viewGQ;
        View hybridView;
        View hybridView2;
        LinkMicRecyclerView recyclerView;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        List<AbstractC664820Pvh> value = null;
        if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
            interfaceC668390Q3mI9 = interfaceC314510CEkDynamicService.i9();
        } else {
            interfaceC668390Q3mI9 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHeadPointList hybridView: ");
        sb.append(interfaceC668390Q3mI9);
        sb.append('-');
        if (interfaceC668390Q3mI9 != null) {
            viewGQ = interfaceC668390Q3mI9.GQ();
        } else {
            viewGQ = null;
        }
        sb.append(viewGQ instanceof LynxView);
        sb.append(" ;hybridView.getHybridView(): ");
        if (interfaceC668390Q3mI9 != null) {
            hybridView = interfaceC668390Q3mI9.getHybridView();
        } else {
            hybridView = null;
        }
        sb.append(hybridView);
        sb.append('-');
        if (interfaceC668390Q3mI9 != null) {
            hybridView2 = interfaceC668390Q3mI9.getHybridView();
        } else {
            hybridView2 = null;
        }
        sb.append(hybridView2 instanceof LynxView);
        ALogger.d("VoiceCommonMultiLinkWindowManager", StringBuilderCache.release(sb));
        if (BaseMultiLinkWindowManager.LJJII(interfaceC668390Q3mI9)) {
            WindowListHelper windowListHelper = this.q;
            if (windowListHelper != null && (behaviorSubject = windowListHelper.LJ) != null) {
                value = behaviorSubject.getValue();
            }
            return C659340Pmr.LIZJ(interfaceC668390Q3mI9, value);
        }
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null) {
            recyclerView = abstractC665900PxR.getRecyclerView();
        } else {
            recyclerView = null;
        }
        return C659340Pmr.LIZIZ(recyclerView, this.r, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final C666080Pxj getLinkmicAreaFrameInfo() {
        LinkMicRecyclerView recyclerView;
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null && (recyclerView = abstractC665900PxR.getRecyclerView()) != null) {
            C666080Pxj c666080PxjLJ = C666200Pxv.LJ(recyclerView, this.c.LJIJJ());
            C666190Pxu c666190Pxu = c666080PxjLJ.LIZJ;
            LinkWindowLayoutConfig linkWindowLayoutConfig = this.c;
            c666190Pxu.LJ = linkWindowLayoutConfig.LJIILIIL;
            List<Integer> list = linkWindowLayoutConfig.LJIILLIIL;
            if (list != null) {
                c666080PxjLJ.LIZIZ = list;
            }
            return c666080PxjLJ;
        }
        boolean z = C668340Q3h.LIZ;
        Integer numValueOf = Integer.valueOf(this.c.LJIJJ());
        IRoom value = null;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        }
        C666080Pxj c666080PxjLIZ = null;
        if (C668340Q3h.LJIIIIZZ(numValueOf, 0, value)) {
            LinkWindowLayoutConfig linkWindowLayoutConfig2 = this.c;
            if (!(linkWindowLayoutConfig2 instanceof LinkWindowLayoutConfig) || linkWindowLayoutConfig2 == null) {
                return null;
            }
            Pair<Integer, Integer> pairLJIILIIL = LJIILIIL(LJIIIIZZ(), LJII());
            c666080PxjLIZ = C666200Pxv.LIZ(linkWindowLayoutConfig2, pairLJIILIIL.getFirst().intValue(), pairLJIILIIL.getSecond().intValue());
            c666080PxjLIZ.LIZJ.LJ = linkWindowLayoutConfig2.LJIILIIL;
            List<Integer> list2 = linkWindowLayoutConfig2.LJIILLIIL;
            if (list2 != null) {
                c666080PxjLIZ.LIZIZ = list2;
            }
        }
        return c666080PxjLIZ;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final C666190Pxu getTopLeftSeatFrameInfo() {
        Object objFindViewHolderForAdapterPosition;
        Float fValueOf;
        Float fValueOf2;
        Integer numValueOf;
        int x;
        int y;
        int measuredWidth;
        C659270Pmk c659270Pmk = this.r;
        C666190Pxu c666190Pxu = null;
        Integer numValueOf2 = null;
        c666190Pxu = null;
        c666190Pxu = null;
        if (c659270Pmk != null) {
            RecyclerView recyclerView = c659270Pmk.LIZ;
            int measuredHeight = 0;
            if (recyclerView != null) {
                objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(0);
            } else {
                objFindViewHolderForAdapterPosition = null;
            }
            if (objFindViewHolderForAdapterPosition instanceof InterfaceC659280Pml) {
                Iterator it = ((ArrayList) ((InterfaceC659280Pml) objFindViewHolderForAdapterPosition).LJJJJJL().b).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    InterfaceC663840Pu7 interfaceC663840Pu7 = (InterfaceC663840Pu7) it.next();
                    if (interfaceC663840Pu7 instanceof C664720PvX) {
                        C664720PvX c664720PvX = (C664720PvX) interfaceC663840Pu7;
                        c664720PvX.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("userInfoContainer x: ");
                        ViewGroup viewGroup = c664720PvX.E;
                        if (viewGroup != null) {
                            fValueOf = Float.valueOf(viewGroup.getX());
                        } else {
                            fValueOf = null;
                        }
                        sb.append(fValueOf);
                        sb.append(" y: ");
                        ViewGroup viewGroup2 = c664720PvX.E;
                        if (viewGroup2 != null) {
                            fValueOf2 = Float.valueOf(viewGroup2.getX());
                        } else {
                            fValueOf2 = null;
                        }
                        sb.append(fValueOf2);
                        sb.append(" w: ");
                        ViewGroup viewGroup3 = c664720PvX.E;
                        if (viewGroup3 != null) {
                            numValueOf = Integer.valueOf(viewGroup3.getWidth());
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        sb.append(" h: ");
                        ViewGroup viewGroup4 = c664720PvX.E;
                        if (viewGroup4 != null) {
                            numValueOf2 = Integer.valueOf(viewGroup4.getHeight());
                        }
                        sb.append(numValueOf2);
                        ALogger.d("MultiLinkHamletAvatarUserInfoLayer", StringBuilderCache.release(sb));
                        ViewGroup viewGroup5 = c664720PvX.E;
                        if (viewGroup5 != null) {
                            x = (int) viewGroup5.getX();
                        } else {
                            x = 0;
                        }
                        int iLJJIJ = (int) C1621630sBy.LJJIJ(x);
                        ViewGroup viewGroup6 = c664720PvX.E;
                        if (viewGroup6 != null) {
                            y = (int) viewGroup6.getY();
                        } else {
                            y = 0;
                        }
                        int iLJJIJ2 = (int) C1621630sBy.LJJIJ(y);
                        ViewGroup viewGroup7 = c664720PvX.E;
                        if (viewGroup7 != null) {
                            measuredWidth = viewGroup7.getMeasuredWidth();
                        } else {
                            measuredWidth = 0;
                        }
                        int iLJJIJ3 = (int) C1621630sBy.LJJIJ(measuredWidth);
                        ViewGroup viewGroup8 = c664720PvX.E;
                        if (viewGroup8 != null) {
                            measuredHeight = viewGroup8.getMeasuredHeight();
                        }
                        c666190Pxu = new C666190Pxu(iLJJIJ, iLJJIJ2, iLJJIJ3, (int) C1621630sBy.LJJIJ(measuredHeight));
                    }
                }
            }
        }
        return c666190Pxu;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJJJ() {
        int iIntValue;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        InterfaceC1162304Zu interfaceC1162304ZuAl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl12;
        if (this.c.LJIJJ() == 30) {
            Integer num = (Integer) this.f.get("data_enlarge_stage_bottom_pos", (String) 0);
            if (num != null && num.intValue() == 0) {
                LinkWindowLayoutConfig linkWindowLayoutConfig = this.c;
                Intrinsics.checkNotNull(linkWindowLayoutConfig, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig");
                C667060PzJ c667060PzJ = linkWindowLayoutConfig.LJIILL;
                if (c667060PzJ != null) {
                    C1593530rSe.A.getClass();
                    C1593530rSe c1593530rSeLIZ = C061G.LIZ();
                    if (c1593530rSeLIZ != null && (interfaceC1162204ZtAl12 = c1593530rSeLIZ.al1()) != null) {
                        interfaceC1162204ZtAl12.setValue(Integer.valueOf(c667060PzJ.LIZJ.LIZIZ + c667060PzJ.LIZLLL.get(0).LIZLLL + c667060PzJ.LIZLLL.get(0).LJFF + C1621630sBy.LIZJ(30.0f) + C1621630sBy.LIZJ(62.0f)));
                    }
                }
            } else {
                C1593530rSe.A.getClass();
                C1593530rSe c1593530rSeLIZ2 = C061G.LIZ();
                if (c1593530rSeLIZ2 != null && (interfaceC1162304ZuAl1 = c1593530rSeLIZ2.al1()) != null) {
                    Object obj = this.f.get("data_enlarge_stage_bottom_pos", (String) 0);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    interfaceC1162304ZuAl1.setValue(obj);
                }
            }
            this.f.lambda$put$1("data_adjust_public_screen_for_subtitle", 0);
            return;
        }
        C315230CHe c315230CHe = C0C3A.LIZ;
        Integer numValueOf = Integer.valueOf(this.c.LJIILIIL());
        Integer numValueOf2 = Integer.valueOf(this.c.LJIJJ());
        if (numValueOf2 != null) {
            iIntValue = numValueOf2.intValue();
        } else {
            iIntValue = 0;
        }
        if (!LinkMicUILayout.isVoiceChat1v8(iIntValue) && ((numValueOf2 == null || (numValueOf2.intValue() != 22 && numValueOf2.intValue() != 26)) && (numValueOf == null || numValueOf.intValue() != 3))) {
            return;
        }
        LinkWindowLayoutConfig linkWindowLayoutConfig2 = this.c;
        Intrinsics.checkNotNull(linkWindowLayoutConfig2, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig");
        C667060PzJ c667060PzJ2 = linkWindowLayoutConfig2.LJIILL;
        if (c667060PzJ2 != null) {
            C1593530rSe.A.getClass();
            C1593530rSe c1593530rSeLIZ3 = C061G.LIZ();
            if (c1593530rSeLIZ3 != null && (interfaceC1162204ZtAl1 = c1593530rSeLIZ3.al1()) != null) {
                C0CFS c0cfs = c667060PzJ2.LIZJ;
                interfaceC1162204ZtAl1.setValue(Integer.valueOf(c0cfs.LIZIZ + c0cfs.LIZLLL));
            }
        }
        this.f.lambda$put$1("data_adjust_public_screen_for_subtitle", 0);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((KVData) obj);
    }

    @Override // X.InterfaceC1891990zE2
    public final int Fe(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return c(uid);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.InterfaceC666120Pxn
    public final void LJJIIZI(C663070Pss itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        LJJL(itemData, false);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void setDynamicAnimatorListener(Function0<Unit> function0) {
        InterfaceC666280Py3 rvLayoutManager;
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null && (rvLayoutManager = abstractC665900PxR.getRvLayoutManager()) != null) {
            rvLayoutManager.setDynamicAnimatorListener(function0);
        }
    }

    @Override // X.InterfaceC1891990zE2
    public final boolean ua(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return this.K.LJFF(uid);
    }

    @Override // X.InterfaceC1891990zE2
    public final void yf(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.K.LJI(uid);
    }

    @Override // X.InterfaceC1891990zE2
    public final EPointF Ud(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        int iC = c(userId);
        if (iC < 0) {
            return null;
        }
        return LJJLIIIJL(iC);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.InterfaceC666120Pxn
    public final void LJJLI(C663620Ptl itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        if (this.w) {
            InterfaceC309820ByT.LJJJJL.getClass();
            InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
            if (interfaceC309820ByTLIZ != null) {
                interfaceC309820ByTLIZ.showInviteAndPermitDialog(false, "seat", itemData.LJIIJ);
                return;
            }
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11b27f);
    }

    public final void LJLJI(boolean z) {
        int i;
        int iIntValue;
        if (z) {
            Integer numLJI = C309430Bxq.LJI();
            if (numLJI != null) {
                iIntValue = numLJI.intValue();
            } else {
                iIntValue = 0;
            }
            if (C0CFE.LIZ(iIntValue)) {
                return;
            } else {
                i = -C1621630sBy.LIZJ(90.0f);
            }
        } else {
            i = 0;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.b, "translationY", i).setDuration(300L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        duration.start();
    }

    @Override // X.InterfaceC1891990zE2
    public final int p7(int i) {
        if (this.c.LJIJJ() != 22) {
            if (i == 4) {
                return C1621630sBy.LIZJ(90.0f);
            }
            return C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070e18);
        }
        return C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070e19);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.InterfaceC666120Pxn
    public final void LJJIIJZLJL(C663570Ptg itemData) {
        int i;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null) {
            if (num.intValue() == 0) {
                if (C308770Bwm.LJ() && C308510BwM.LJI(null)) {
                    i = itemData.LJIIL;
                } else {
                    i = -1;
                }
                LJLIIL(i, 108, "from_pre_online_seat");
                return;
            }
            if (num.intValue() != 1) {
                return;
            }
            IVoiceChatGuestService.Companion.getClass();
            IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
            if (iVoiceChatGuestServiceLIZ == null) {
                return;
            }
            iVoiceChatGuestServiceLIZ.showFastMatchDialog("seat");
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJJIL(List<? extends AbstractC664820Pvh> windowList) {
        int size;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        List<T> onlineUserList;
        Intrinsics.checkNotNullParameter(windowList, "windowList");
        LJJIZ(windowList);
        if (this.c.LJIJJ() == 7) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != 0) {
                size = onlineUserList.size();
            } else {
                size = 0;
            }
            C314530CEm.LJFF(size, this.w);
        }
        IRoomTextBgMessage iRoomTextBgMessage = this.M;
        if (iRoomTextBgMessage != null) {
            this.M = null;
            AbstractC665900PxR abstractC665900PxR = this.f5922m;
            if (abstractC665900PxR != null) {
                C2238731Cd2.LIZ(abstractC665900PxR, new ALambdaS540S0200000_15(this, iRoomTextBgMessage, 21));
            }
        }
        LJJLIIIJJI(windowList);
    }

    public final void LJJLJLI(boolean z) {
        BaseLiveBackground baseLiveBackgroundM;
        if (this.c.LJIJJ() == 16) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleDanmuGameClip, isShowPlayer: ");
            sb.append(this.f5918X);
            sb.append(", isEnd: ");
            sb.append(z);
            ALogger.i("VoiceCommonMultiLinkWindowManager", StringBuilderCache.release(sb));
            C0C3E c0c3eLIZ = C292570BSa.LIZ();
            if (c0c3eLIZ != null) {
                baseLiveBackgroundM = c0c3eLIZ.m();
            } else {
                baseLiveBackgroundM = null;
            }
            if (z) {
                LJLIL(-1);
                if (baseLiveBackgroundM != null) {
                    baseLiveBackgroundM.LJI();
                    return;
                }
                return;
            }
            if (C309430Bxq.LJJIII()) {
                if (this.f5918X) {
                    LJLIL(C651750Pac.LIZ(16));
                    if (baseLiveBackgroundM != null) {
                        baseLiveBackgroundM.LIZLLL();
                        return;
                    }
                    return;
                }
                LJLIL(-1);
                if (baseLiveBackgroundM == null) {
                    return;
                }
                baseLiveBackgroundM.LJI();
                return;
            }
            if (baseLiveBackgroundM == null) {
                return;
            }
            baseLiveBackgroundM.LJI();
        }
    }

    public final void LJLIL(int i) {
        float fLIZJ;
        float fLIZJ2;
        Path path;
        BaseLiveBackground baseLiveBackgroundM;
        Path path2 = new Path();
        if (C664310Pus.LIZ.getValue().booleanValue() && (this.c.LJIJJ() == 27 || this.c.LJIJJ() == 30)) {
            fLIZJ = C1621630sBy.LIZJ(8.0f);
            fLIZJ2 = C1621630sBy.LIZJ(8.0f);
        } else {
            fLIZJ = 0.0f;
            fLIZJ2 = 0.0f;
        }
        C0Q7C c0q7c = this.l;
        if (c0q7c != null) {
            path = c0q7c.LIZ(fLIZJ, fLIZJ2, i);
        } else {
            path = new Path();
        }
        path2.addPath(path);
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        if (c0c3eLIZ != null && (baseLiveBackgroundM = c0c3eLIZ.m()) != null) {
            baseLiveBackgroundM.LJII(path2);
        }
    }

    @Override // X.InterfaceC1891990zE2
    public final boolean M2(int i) {
        if (this.c.LJIJJ() != 24) {
            return true;
        }
        boolean z = false;
        Integer numLJI = C309430Bxq.LJI();
        IRoom value = null;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        }
        if (C668340Q3h.LJIIIIZZ(numLJI, 0, value)) {
            C667990Q1y.h.getClass();
            InterfaceC314510CEk interfaceC314510CEkLIZJ = C668000Q1z.LIZJ(null);
            if (interfaceC314510CEkLIZJ != null && interfaceC314510CEkLIZJ.isDynamicAnimating()) {
                z = true;
            }
            return !z;
        }
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null && abstractC665900PxR.T1()) {
            z = true;
        }
        return !z;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0068  */
    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    /* renamed from: LJJIJLIJ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(com.bytedance.ies.sdk.widgets.KVData r9) {
        /*
            r8 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            super.onChanged(r9)
            java.lang.String r2 = r9.getKey()
            int r1 = r2.hashCode()
            r0 = -759613521(0xffffffffd2b937af, float:-3.97751583E11)
            if (r1 != r0) goto Lc1
            java.lang.String r0 = "data_hamlet_avatar_layout_animate"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc1
            java.lang.Object r4 = r9.getData()
            if (r4 == 0) goto Lc1
            java.util.List r0 = r8.w()
            r1 = 0
            r2 = -1
            if (r0 == 0) goto L8c
            java.util.Iterator r7 = r0.iterator()
            r6 = 0
        L30:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L8c
            java.lang.Object r3 = r7.next()
            int r5 = r6 + 1
            if (r6 >= 0) goto L41
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L41:
            X.0Pvh r3 = (X.AbstractC664820Pvh) r3
            boolean r0 = r3 instanceof X.C664550PvG
            if (r0 == 0) goto L68
            r0 = r3
            X.0PvG r0 = (X.C664550PvG) r0
            X.0CI6 r0 = r0.LJIIJ
            if (r0 == 0) goto L66
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r0.LIZ
            if (r0 == 0) goto L66
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L66
            java.lang.String r0 = r0.getIdString()
        L5c:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L68
            int r2 = r3.LIZ
        L64:
            r6 = r5
            goto L30
        L66:
            r0 = r1
            goto L5c
        L68:
            boolean r0 = r3 instanceof X.C664560PvH
            if (r0 == 0) goto L64
            r0 = r3
            X.0PvG r0 = (X.C664550PvG) r0
            X.0CI6 r0 = r0.LJIIJ
            if (r0 == 0) goto L8a
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r0.LIZ
            if (r0 == 0) goto L8a
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L8a
            java.lang.String r0 = r0.getIdString()
        L81:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L64
            int r2 = r3.LIZ
            goto L64
        L8a:
            r0 = r1
            goto L81
        L8c:
            X.0PxR r0 = r8.f5922m
            if (r0 == 0) goto L9a
            com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkMicRecyclerView r0 = r0.getRecyclerView()
            if (r0 == 0) goto L9a
            androidx.recyclerview.widget.RecyclerView$ViewHolder r1 = r0.findViewHolderForAdapterPosition(r2)
        L9a:
            boolean r0 = r1 instanceof X.C664150Puc
            if (r0 == 0) goto Lae
            X.0Puc r1 = (X.C664150Puc) r1
            X.0Pu6<X.0PvG> r0 = r1.a
            if (r0 == 0) goto Lc1
            X.0PvT r0 = r0.LJIIJJI()
            if (r0 == 0) goto Lc1
            r0.LJJIFFI()
            return
        Lae:
            boolean r0 = r1 instanceof X.C664050PuS
            if (r0 == 0) goto Lc1
            X.0PuS r1 = (X.C664050PuS) r1
            X.0Pu6<X.0PvG> r0 = r1.a
            if (r0 == 0) goto Lc1
            X.0PvT r0 = r0.LJIIJJI()
            if (r0 == 0) goto Lc1
            r0.LJJIFFI()
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.commonwindow.audio.wm.VoiceCommonMultiLinkWindowManager.onChanged(com.bytedance.ies.sdk.widgets.KVData):void");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJJIZ(List<? extends AbstractC664820Pvh> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        int iLJIJJ = this.c.LJIJJ();
        int i = 128;
        if (C0BP5.LIZ(Integer.valueOf(this.c.LJIILIIL()), Integer.valueOf(iLJIJJ))) {
            if (list.size() >= 2) {
                BaseMultiLinkWindowManager.LJJJI(this, 128, 2);
                return;
            } else {
                BaseMultiLinkWindowManager.LJJJI(this, 0, 3);
                return;
            }
        }
        C315230CHe c315230CHe = C0C3A.LIZ;
        if (C0C3A.LIZLLL(null, Integer.valueOf(iLJIJJ))) {
            if (FoldScreenUtils.LJ() || PadConfigUtils.LIZJ()) {
                i = 256;
            }
            BaseMultiLinkWindowManager.LJJJI(this, i, 2);
            return;
        }
        if (C0C3A.LIZIZ(null, Integer.valueOf(iLJIJJ))) {
            if (FoldScreenUtils.LJ() || PadConfigUtils.LIZJ()) {
                i = 256;
            }
            if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
                if (list.size() > 1) {
                    BaseMultiLinkWindowManager.LJJJI(this, i, 2);
                    return;
                } else {
                    BaseMultiLinkWindowManager.LJJJI(this, 0, 3);
                    return;
                }
            }
            BaseMultiLinkWindowManager.LJJJI(this, i, 2);
            return;
        }
        Integer numValueOf = Integer.valueOf(iLJIJJ);
        if (numValueOf != null && numValueOf.intValue() == 28) {
            if (FoldScreenUtils.LJ() || PadConfigUtils.LIZJ()) {
                i = 256;
            }
            BaseMultiLinkWindowManager.LJJJI(this, i, 2);
            return;
        }
        if (C0C3A.LJI(null, Integer.valueOf(iLJIJJ))) {
            BaseMultiLinkWindowManager.LJJJI(this, LJIIJ(), 2);
        } else if (iLJIJJ == 30) {
            BaseMultiLinkWindowManager.LJJJI(this, LJIIJ(), 2);
        } else {
            BaseMultiLinkWindowManager.LJJJI(this, 0, 3);
        }
    }

    public final void LJJLIIIJJI(List<? extends AbstractC664820Pvh> list) {
        boolean z = C668340Q3h.LIZ;
        Integer numValueOf = Integer.valueOf(this.c.LJIJJ());
        IRoom value = null;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        }
        if (!C668340Q3h.LJIIIIZZ(numValueOf, 0, value) && this.c.LJIJJ() != 30) {
            return;
        }
        if (CollectionsKt___CollectionsKt.firstOrNull((List) list) instanceof C664570PvI) {
            if (!this.W) {
                VoiceCommonLinkSeatWindowView voiceCommonLinkSeatWindowView = (VoiceCommonLinkSeatWindowView) this.f5922m;
                if (voiceCommonLinkSeatWindowView != null) {
                    voiceCommonLinkSeatWindowView.v2(this.c);
                }
                this.W = true;
                return;
            }
            return;
        }
        if (this.c.LJIJJ() == 30 && (CollectionsKt___CollectionsKt.firstOrNull((List) list) instanceof C664560PvH)) {
            InteractiveSongContext.x.getClass();
            if (C0CID.LJFF()) {
                if (this.W) {
                    return;
                }
                VoiceCommonLinkSeatWindowView voiceCommonLinkSeatWindowView2 = (VoiceCommonLinkSeatWindowView) this.f5922m;
                if (voiceCommonLinkSeatWindowView2 != null) {
                    voiceCommonLinkSeatWindowView2.v2(this.c);
                }
                this.W = true;
                return;
            }
        }
        if (!this.W) {
            return;
        }
        VoiceCommonLinkSeatWindowView voiceCommonLinkSeatWindowView3 = (VoiceCommonLinkSeatWindowView) this.f5922m;
        if (voiceCommonLinkSeatWindowView3 != null) {
            voiceCommonLinkSeatWindowView3.z2();
        }
        this.W = false;
    }

    public final void LJJLIIIJLJLI(boolean z) {
        AbstractC664820Pvh abstractC664820Pvh;
        C0CI6 c0ci6;
        int iIntValue;
        C664550PvG c664550PvG;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        if (!C668970Q5s.LJJLI().LIZLLL()) {
            return;
        }
        if (!C309430Bxq.LJIIJJI() || (C668970Q5s.LJJLI().LJ() && !this.f5918X && C309430Bxq.LJ() != 16)) {
            this.R = false;
            LJLIL(-1);
            return;
        }
        IRoom value2 = null;
        if (z) {
            C0Q7C c0q7c = this.l;
            if ((c0q7c instanceof C299060Bh7) && c0q7c != null) {
                c0q7c.LIZ.clear();
            }
        }
        WindowListHelper windowListHelper = this.q;
        if (windowListHelper != null && (behaviorSubject = windowListHelper.LJ) != null && (value = behaviorSubject.getValue()) != null) {
            abstractC664820Pvh = (AbstractC664820Pvh) CollectionsKt___CollectionsKt.firstOrNull((List) value);
        } else {
            abstractC664820Pvh = null;
        }
        if ((abstractC664820Pvh instanceof C664550PvG) && (c664550PvG = (C664550PvG) abstractC664820Pvh) != null) {
            c0ci6 = c664550PvG.LJIIJ;
        } else {
            c0ci6 = null;
        }
        C0CID c0cid = InteractiveSongContext.x;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value2 = room.getValue();
        }
        Integer numLJI = C309430Bxq.LJI();
        c0cid.getClass();
        if (C0CID.LJ(value2, numLJI)) {
            Integer numLJI2 = C309430Bxq.LJI();
            if (numLJI2 != null) {
                iIntValue = numLJI2.intValue();
            } else {
                iIntValue = 0;
            }
            if (C0CID.LIZLLL(c0cid, c0ci6, iIntValue, false, 4)) {
                if (!this.R || z) {
                    this.R = true;
                    LJLIL(0);
                    return;
                }
                return;
            }
        }
        if (!this.R && !z) {
            return;
        }
        this.R = false;
        LJLIL(-1);
    }

    public final void LJLILLLLZI(int i) {
        IRoom value;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLinkedPosition toPosition  : ");
        sb.append(i);
        ALogger.d("VoiceCommonMultiLinkWindowManager", StringBuilderCache.release(sb));
        if (!((Boolean) C0Q6W.S1.getValue(null, C0Q6W.LIZ[380])).booleanValue() || this.Q) {
            return;
        }
        this.Q = true;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.n.add(((LinkApi) LiveClient.get().getService(LinkApi.class)).updateLinkerPosition(value.getId(), value.getId(), i, 5L).subscribeOn(Schedulers.io()).flatMap(new AFunctionS445S0100000_12((Function1) AFLambdaS358S0000000_6.get$arr$(79), 1)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS8S0101100_6(this, i, jCurrentTimeMillis, 5), 3), new AConsumerS99S0100000_12((Function1) new ALambdaS8S0101100_6(this, i, jCurrentTimeMillis, 6), 3)));
            int iFe = Fe(LJJJJJL());
            TalkRoomLogUtils.LLIIZ(iFe, i, Integer.valueOf(C308510BwM.LIZLLL(iFe)), Integer.valueOf(C308510BwM.LIZLLL(i)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.live.liveinteract.utils.EPointF LJJLIIIJL(int r8) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.commonwindow.audio.wm.VoiceCommonMultiLinkWindowManager.LJJLIIIJL(int):com.bytedance.android.live.liveinteract.utils.EPointF");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.InterfaceC666120Pxn
    public final void LJJLIIJ(C664550PvG itemData) {
        IRoom value;
        String idString;
        String ownerUserIdString;
        boolean z;
        InterfaceC1591810rPs interfaceC1591810rPsLJIILJJIL;
        InterfaceC1162204Zt<Integer> cleanMode;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ != null && !iVoiceChatGuestServiceLIZ.isEngineOn() && (interfaceC1591810rPsLJIILJJIL = C309360Bxj.LJIILJJIL(0L, this.f)) != null && (cleanMode = interfaceC1591810rPsLJIILJJIL.getCleanMode()) != null && cleanMode.getValue().intValue() == 2 && C0Q6W.LJJLIIIJLLLLLLLZ()) {
            ALogger.w("VoiceCommonMultiLinkWindowManager", "rejected guest stub click for pure clean mode");
            return;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        String idString2 = null;
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        boolean zLJJIIJ = LJJIIJ(itemData.LJIIJ.LIZ.getUser());
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = itemData.LJIIJ.LIZ;
        IBaseUser user = iLinkPlayerInfoBridge.getUser();
        if (user != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        if (value != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        if (Intrinsics.areEqual(idString, ownerUserIdString)) {
            boolean z2 = C0BST.LIZ;
            this.f.lambda$put$1("cmd_open_interact_manage_dialog_by_anchor", Boolean.TRUE);
            BaseMultiLinkWindowManager.LJJIJIIJI(itemData);
            return;
        }
        BaseMultiLinkWindowManager.LJJIJIIJI(itemData);
        if (zLJJIIJ && ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isEnableTalkRoomEmoji()) {
            DataCenter dataCenter = this.f;
            if (iLinkPlayerInfoBridge.getSilenceStatus() != 0) {
                z = true;
            } else {
                z = false;
            }
            dataCenter.lambda$put$1("data_self_is_silenced", Boolean.valueOf(z));
            if (C0C7H.LJIIJ().LJIIL()) {
                C0C2F c0c2f = new C0C2F();
                c0c2f.LJ(this.a);
                c0c2f.LJFF(this.f);
                c0c2f.LJI(true);
                c0c2f.LIZLLL = "seat";
                c0c2f.LIZJ().showDialog();
                return;
            }
            if (C0C7H.LJIIJ().LJIIJJI()) {
                RxBus rxBusLIZJ = RxBus.LIZJ();
                UserProfileEvent userProfileEvent = new UserProfileEvent(iLinkPlayerInfoBridge.getUser());
                userProfileEvent.setClickUserPosition("linked_audience_multiaudience");
                userProfileEvent.setReportSource("audience_audio");
                userProfileEvent.setReportType("data_card_linked_audience_mutiaudience");
                userProfileEvent.setShowSendGift(true);
                rxBusLIZJ.LIZ(userProfileEvent);
                return;
            }
        }
        if (C309430Bxq.LJJJLIIL() && (this.w || (!zLJJIIJ && C0C7H.LJIIJ().LJIIL()))) {
            C0CDK c0cdk = this.P;
            if ((c0cdk instanceof VoiceChatInteractEmojiPanel) && c0cdk != null && c0cdk.isDialogShowing()) {
                return;
            }
            C310900C0n c310900C0n = new C310900C0n(this.a, this.f, iLinkPlayerInfoBridge);
            c310900C0n.LJ = "seat";
            c310900C0n.LIZLLL = !C311770C3w.LIZIZ(iLinkPlayerInfoBridge);
            C0CDK c0cdkLIZ = c310900C0n.LIZ();
            this.P = c0cdkLIZ;
            c0cdkLIZ.showDialog();
            return;
        }
        boolean zLJIIL = C0C7H.LJIIJ().LJIIL();
        boolean zIsTalkRoomAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin();
        if (!this.w && ((!zIsTalkRoomAdmin || (!zLJIIL && !C311770C3w.LIZIZ(iLinkPlayerInfoBridge))) && !zLJJIIJ)) {
            if (zIsTalkRoomAdmin && !zLJIIL) {
                C306480Bt5.h.getClass();
                InterfaceC308290Bw0 interfaceC308290Bw0LIZJ = C306470Bt4.LIZJ();
                Intrinsics.checkNotNull(interfaceC308290Bw0LIZJ);
                CrossRoomLinkmicOperationDialog crossRoomLinkmicOperationDialogLIZ = interfaceC308290Bw0LIZJ.LIZ(this.a, iLinkPlayerInfoBridge);
                if (crossRoomLinkmicOperationDialogLIZ != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(crossRoomLinkmicOperationDialogLIZ);
                    return;
                }
                return;
            }
            IBaseUser user2 = iLinkPlayerInfoBridge.getUser();
            if (user2 != null) {
                idString2 = user2.getIdString();
            }
            if (Intrinsics.areEqual(idString2, LJJJJJL())) {
                return;
            }
            RxBus rxBusLIZJ2 = RxBus.LIZJ();
            UserProfileEvent userProfileEvent2 = new UserProfileEvent(iLinkPlayerInfoBridge.getUser());
            userProfileEvent2.setClickUserPosition("linked_audience_multiaudience");
            userProfileEvent2.setReportSource("audience_audio");
            userProfileEvent2.setReportType("data_card_linked_audience_mutiaudience");
            userProfileEvent2.setShowSendGift(true);
            rxBusLIZJ2.LIZ(userProfileEvent2);
            return;
        }
        LinkInRoomGuestManageDialog linkInRoomGuestManageDialog = new LinkInRoomGuestManageDialog(this.a, this.f, iLinkPlayerInfoBridge, this.w);
        linkInRoomGuestManageDialog.setParams("seat");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(linkInRoomGuestManageDialog);
    }

    public final void LJJZZI(IRoomTextBgMessage iRoomTextBgMessage) {
        LinkMicRecyclerView recyclerView;
        AbstractC665900PxR abstractC665900PxR;
        InterfaceC666280Py3 rvLayoutManager;
        int top;
        LinkMicRecyclerView recyclerView2;
        LinkMicRecyclerViewContainer recyclerViewContainer;
        List<C664340Puv> list;
        int i;
        int i2;
        int i3;
        int i4;
        ConstraintLayout.LayoutParams curRvLayoutParams;
        List<C664340Puv> list2;
        RadioTextBoardView radioTextBoardView;
        C668890Q5k c668890Q5k = this.N;
        C664340Puv c664340Puv = null;
        int top2 = 0;
        if (c668890Q5k == null) {
            AbstractC665900PxR abstractC665900PxR2 = this.f5922m;
            if (abstractC665900PxR2 != null) {
                radioTextBoardView = (RadioTextBoardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(abstractC665900PxR2, R.id.vb__res_0x7f0a8c27);
            } else {
                radioTextBoardView = null;
            }
            if (!(radioTextBoardView instanceof RadioTextBoardView)) {
                radioTextBoardView = null;
            }
            c668890Q5k = new C668890Q5k(radioTextBoardView, 0, this.f);
        }
        this.N = c668890Q5k;
        if (c668890Q5k.LIZIZ()) {
            if (this.N != null && C668890Q5k.LIZJ(iRoomTextBgMessage)) {
                boolean z = C668340Q3h.LIZ;
                Integer numValueOf = Integer.valueOf(this.c.LJIJJ());
                IRoom value = null;
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null) {
                    value = room.getValue();
                }
                if (C668340Q3h.LJIIIIZZ(numValueOf, 0, value)) {
                    C667060PzJ c667060PzJ = this.c.LJIILL;
                    if (c667060PzJ != null && (list = c667060PzJ.LIZLLL) != null && list.size() > 0) {
                        C667060PzJ c667060PzJ2 = this.c.LJIILL;
                        if (c667060PzJ2 != null && (list2 = c667060PzJ2.LIZLLL) != null && (c664340Puv = (C664340Puv) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                            i = c664340Puv.LIZJ;
                        } else {
                            i = 0;
                        }
                        Integer numValueOf2 = Integer.valueOf(i);
                        if (c664340Puv != null) {
                            i2 = c664340Puv.LIZLLL;
                        } else {
                            i2 = 0;
                        }
                        Pair pair = TuplesKt.to(numValueOf2, Integer.valueOf(i2));
                        if (c664340Puv != null) {
                            i3 = c664340Puv.LJ;
                        } else {
                            i3 = 0;
                        }
                        Integer numValueOf3 = Integer.valueOf(i3);
                        if (c664340Puv != null) {
                            i4 = c664340Puv.LJFF;
                        } else {
                            i4 = 0;
                        }
                        Pair pair2 = TuplesKt.to(numValueOf3, Integer.valueOf(i4));
                        AbstractC665900PxR abstractC665900PxR3 = this.f5922m;
                        if (abstractC665900PxR3 != null && (curRvLayoutParams = abstractC665900PxR3.getCurRvLayoutParams()) != null) {
                            top2 = ((ViewGroup.MarginLayoutParams) curRvLayoutParams).topMargin;
                        }
                        C668890Q5k c668890Q5k2 = this.N;
                        if (c668890Q5k2 != null) {
                            c668890Q5k2.LIZ(top2 + ((Number) pair.getSecond()).intValue() + ((Number) pair2.getSecond()).intValue(), iRoomTextBgMessage);
                            return;
                        }
                        return;
                    }
                    return;
                }
                AbstractC665900PxR abstractC665900PxR4 = this.f5922m;
                if (abstractC665900PxR4 != null && (recyclerView = abstractC665900PxR4.getRecyclerView()) != null && recyclerView.getChildCount() > 0 && (abstractC665900PxR = this.f5922m) != null && (rvLayoutManager = abstractC665900PxR.getRvLayoutManager()) != null) {
                    Pair<Integer, Integer> pairLJIIJ = rvLayoutManager.LJIIJ(0);
                    Pair<Integer, Integer> pairLJIIIZ = rvLayoutManager.LJIIIZ(0);
                    AbstractC665900PxR abstractC665900PxR5 = this.f5922m;
                    if (abstractC665900PxR5 != null && (recyclerViewContainer = abstractC665900PxR5.getRecyclerViewContainer()) != null) {
                        top = recyclerViewContainer.getTop();
                    } else {
                        top = 0;
                    }
                    AbstractC665900PxR abstractC665900PxR6 = this.f5922m;
                    if (abstractC665900PxR6 != null && (recyclerView2 = abstractC665900PxR6.getRecyclerView()) != null) {
                        top2 = recyclerView2.getTop();
                    }
                    int i5 = top + top2;
                    C668890Q5k c668890Q5k3 = this.N;
                    if (c668890Q5k3 != null) {
                        c668890Q5k3.LIZ(i5 + pairLJIIJ.getSecond().intValue() + pairLJIIIZ.getSecond().intValue(), iRoomTextBgMessage);
                        return;
                    }
                    return;
                }
                return;
            }
            C668890Q5k c668890Q5k4 = this.N;
            if (c668890Q5k4 != null) {
                c668890Q5k4.LIZLLL(iRoomTextBgMessage);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        LinkMicRecyclerView recyclerView;
        ILinkerChangeMediaInfoContent linkerChangeMediaInfoContent;
        ILinkmicMediaParam linkmicMediaParam;
        IUpdateMediaInfoNotify updateMediaInfoNotify;
        InterfaceC668390Q3m interfaceC668390Q3mI9;
        View viewGQ;
        View hybridView;
        View hybridView2;
        String idString;
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        LinkMicRecyclerView recyclerView2 = null;
        View hybridView3 = null;
        if (iMessage instanceof ILinkMicDynamicEmojiMessage) {
            ILinkMicDynamicEmojiMessage iLinkMicDynamicEmojiMessage = (ILinkMicDynamicEmojiMessage) iMessage;
            if (iLinkMicDynamicEmojiMessage.isThanksInteractEmoji()) {
                InterfaceC311380C2j.LJJJJJL.getClass();
                if (!C0C2Z.LIZIZ()) {
                    return;
                }
            }
            if (iLinkMicDynamicEmojiMessage.isFriendTreeInteractEmoji()) {
                return;
            }
            if (iLinkMicDynamicEmojiMessage.isSoundEmoji()) {
                this.f5916J.LJ(iLinkMicDynamicEmojiMessage);
            }
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
                interfaceC668390Q3mI9 = interfaceC314510CEkDynamicService.i9();
            } else {
                interfaceC668390Q3mI9 = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getHeadPointList hybridView: ");
            sb.append(interfaceC668390Q3mI9);
            sb.append('-');
            if (interfaceC668390Q3mI9 != null) {
                viewGQ = interfaceC668390Q3mI9.GQ();
            } else {
                viewGQ = null;
            }
            sb.append(viewGQ instanceof AnnieCard);
            sb.append(" ;hybridView.getHybridView(): ");
            if (interfaceC668390Q3mI9 != null) {
                hybridView = interfaceC668390Q3mI9.getHybridView();
            } else {
                hybridView = null;
            }
            sb.append(hybridView);
            sb.append('-');
            if (interfaceC668390Q3mI9 != null) {
                hybridView2 = interfaceC668390Q3mI9.getHybridView();
            } else {
                hybridView2 = null;
            }
            sb.append(hybridView2 instanceof LynxView);
            ALogger.d("VoiceCommonMultiLinkWindowManager", StringBuilderCache.release(sb));
            if (BaseMultiLinkWindowManager.LJJII(interfaceC668390Q3mI9)) {
                if (interfaceC668390Q3mI9 != null) {
                    hybridView3 = interfaceC668390Q3mI9.getHybridView();
                }
                if (hybridView3 instanceof LynxView) {
                    IBaseUser fromUser = iLinkMicDynamicEmojiMessage.getFromUser();
                    if (fromUser == null || (idString = fromUser.getIdString()) == null) {
                        idString = "";
                    }
                    int iC = c(idString);
                    View hybridView4 = interfaceC668390Q3mI9.getHybridView();
                    Intrinsics.checkNotNull(hybridView4, "null cannot be cast to non-null type com.lynx.tasm.LynxView");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("micseat_container_");
                    sb2.append(iC);
                    View viewFindViewByName = ((LynxView) hybridView4).findViewByName(StringBuilderCache.release(sb2));
                    View hybridView5 = interfaceC668390Q3mI9.getHybridView();
                    Intrinsics.checkNotNull(hybridView5, "null cannot be cast to non-null type com.lynx.tasm.LynxView");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("micseat_guest_avatar_");
                    sb3.append(iC);
                    View viewFindViewByName2 = ((LynxView) hybridView5).findViewByName(StringBuilderCache.release(sb3));
                    if ((viewFindViewByName instanceof ViewGroup) && viewFindViewByName2 != null) {
                        SeatAnimManager seatAnimManager = this.K;
                        DynamicEmojiCoreInfo dynamicEmojiCoreMsg = IMessageConstructHelper.getDynamicEmojiCoreMsg(iLinkMicDynamicEmojiMessage);
                        Intrinsics.checkNotNullExpressionValue(dynamicEmojiCoreMsg, "getDynamicEmojiCoreMsg(...)");
                        seatAnimManager.LIZJ(C0CJ2.LIZ(dynamicEmojiCoreMsg), iLinkMicDynamicEmojiMessage, (ViewGroup) viewFindViewByName, viewFindViewByName2);
                        return;
                    }
                    return;
                }
                return;
            }
            SeatAnimManager seatAnimManager2 = this.K;
            DynamicEmojiCoreInfo dynamicEmojiCoreMsg2 = IMessageConstructHelper.getDynamicEmojiCoreMsg(iLinkMicDynamicEmojiMessage);
            Intrinsics.checkNotNullExpressionValue(dynamicEmojiCoreMsg2, "getDynamicEmojiCoreMsg(...)");
            seatAnimManager2.LIZIZ(C0CJ2.LIZ(dynamicEmojiCoreMsg2));
            return;
        }
        if (iMessage instanceof ILinkerMessageBridge) {
            ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) iMessage;
            if (iLinkerMessageBridge.getMType() == 53 && (linkerChangeMediaInfoContent = iLinkerMessageBridge.getLinkerChangeMediaInfoContent()) != null && (linkmicMediaParam = linkerChangeMediaInfoContent.getLinkmicMediaParam()) != null && (updateMediaInfoNotify = linkmicMediaParam.getUpdateMediaInfoNotify()) != null && updateMediaInfoNotify.getNeedUpdate()) {
                this.g.j9(C266130AOi.LIZIZ((int) updateMediaInfoNotify.getPosition()), C266130AOi.LIZ((int) updateMediaInfoNotify.getPosition()));
                return;
            }
            return;
        }
        if (iMessage instanceof IRoomTextBgMessage) {
            boolean z = C668340Q3h.LIZ;
            Integer numValueOf = Integer.valueOf(this.c.LJIJJ());
            IRoom value = null;
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null) {
                value = room.getValue();
            }
            if (C668340Q3h.LJIIIIZZ(numValueOf, 0, value)) {
                LJJZZI((IRoomTextBgMessage) iMessage);
                return;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.vb__res_0x7f0a8c27);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof RadioTextBoardView) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                AbstractC665900PxR abstractC665900PxR = this.f5922m;
                if (abstractC665900PxR != null) {
                    recyclerView2 = abstractC665900PxR.getRecyclerView();
                }
                if (C668910Q5m.LIZ(recyclerView2)) {
                    LJJZZI((IRoomTextBgMessage) iMessage);
                    return;
                }
            }
            AbstractC665900PxR abstractC665900PxR2 = this.f5922m;
            if (abstractC665900PxR2 != null && (recyclerView = abstractC665900PxR2.getRecyclerView()) != null && recyclerView.getChildCount() > 0) {
                AbstractC665900PxR abstractC665900PxR3 = this.f5922m;
                if (abstractC665900PxR3 != null) {
                    C2238731Cd2.LIZ(abstractC665900PxR3, new ALambdaS540S0200000_15(this, iMessage, 22));
                    return;
                }
                return;
            }
            this.M = (IRoomTextBgMessage) iMessage;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, android.animation.AnimatorSet] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v11, types: [T, android.animation.AnimatorSet] */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, android.animation.AnimatorSet] */
    @Override // X.InterfaceC1891990zE2
    public final ArrayList K5(final int i) {
        Object objFindViewHolderForAdapterPosition;
        InterfaceC668390Q3m interfaceC668390Q3mI9;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        C664490PvA c664490PvALJIJ;
        View viewLJJJJJL;
        C664680PvT c664680PvTLJIIJJI;
        View viewLJJJJJL2;
        C664490PvA c664490PvALJIJ2;
        View viewLJJJJJL3;
        C664680PvT c664680PvTLJIIJJI2;
        View viewLJJJJJL4;
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        boolean z;
        View hybridView;
        View viewFindViewByName;
        InterfaceC314510CEk interfaceC314510CEkDynamicService2;
        LinkMicRecyclerView recyclerView;
        ArrayList<AnimatorSet> arrayList = this.S.get(Integer.valueOf(i));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        if (arrayList != null) {
            Iterator<AnimatorSet> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                if (it.next().isRunning()) {
                    return null;
                }
            }
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ArrayList();
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null && (recyclerView = abstractC665900PxR.getRecyclerView()) != null) {
            objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
        } else {
            objFindViewHolderForAdapterPosition = null;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interfaceC314510CEkDynamicService2 = iInteractService.dynamicService()) != null) {
            interfaceC668390Q3mI9 = interfaceC314510CEkDynamicService2.i9();
        } else {
            interfaceC668390Q3mI9 = null;
        }
        if (BaseMultiLinkWindowManager.LJJII(interfaceC668390Q3mI9) && this.T) {
            if (interfaceC668390Q3mI9 != null) {
                hybridView = interfaceC668390Q3mI9.getHybridView();
            } else {
                hybridView = null;
            }
            LynxView lynxView = (LynxView) hybridView;
            if (lynxView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("micseat_guest_avatar_ct_");
                sb.append(i);
                viewFindViewByName = lynxView.findViewByName(StringBuilderCache.release(sb));
            } else {
                viewFindViewByName = null;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = viewFindViewByName;
            view = null;
        } else if (objFindViewHolderForAdapterPosition instanceof InterfaceC659280Pml) {
            IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService2 != null && (interfaceC314510CEkDynamicService = iInteractService2.dynamicService()) != null) {
                interfaceC314510CEkDynamicService.i9();
            }
            InterfaceC659280Pml interfaceC659280Pml = (InterfaceC659280Pml) objFindViewHolderForAdapterPosition;
            C663830Pu6 c663830Pu6LJJJJJL = interfaceC659280Pml.LJJJJJL();
            if (c663830Pu6LJJJJJL != null && (c664680PvTLJIIJJI2 = c663830Pu6LJJJJJL.LJIIJJI()) != null && (viewLJJJJJL4 = c664680PvTLJIIJJI2.LJJJJJL()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJJL4, R.id._0_v_res_0x7f0ab16b);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
            }
            C663830Pu6 c663830Pu6LJJJJJL2 = interfaceC659280Pml.LJJJJJL();
            if (c663830Pu6LJJJJJL2 != null && (c664490PvALJIJ2 = c663830Pu6LJJJJJL2.LJIJ()) != null && (viewLJJJJJL3 = c664490PvALJIJ2.LJJJJJL()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJJL3, R.id._1bo_res_0x7f0ab204);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            C663830Pu6 c663830Pu6LJJJJJL3 = interfaceC659280Pml.LJJJJJL();
            if (c663830Pu6LJJJJJL3 != null && (c664680PvTLJIIJJI = c663830Pu6LJJJJJL3.LJIIJJI()) != null && (viewLJJJJJL2 = c664680PvTLJIIJJI.LJJJJJL()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJJL2, R.id._08__res_0x7f0ab102);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            C663830Pu6 c663830Pu6LJJJJJL4 = interfaceC659280Pml.LJJJJJL();
            if (c663830Pu6LJJJJJL4 != null && (c664490PvALJIJ = c663830Pu6LJJJJJL4.LJIJ()) != null && (viewLJJJJJL = c664490PvALJIJ.LJJJJJL()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJJL, R.id._1bn_res_0x7f0ab203);
            }
            view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        } else {
            view = null;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getVisibility() == 0) {
            ((ArrayList) objectRef.element).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((ArrayList) objectRef.element).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            ArrayList arrayList2 = (ArrayList) objectRef.element;
            ViewParent parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            arrayList2.add(parent);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getVisibility() == 0) {
            ((ArrayList) objectRef.element).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        if (view != null && view.getVisibility() == 0) {
            ((ArrayList) objectRef.element).add(view);
            ArrayList arrayList3 = (ArrayList) objectRef.element;
            ViewParent parent2 = view.getParent();
            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
            arrayList3.add(parent2);
        }
        AnimatorSet animatorSetLIZ = C960003iN.LIZ(1.0f, 1.2f, 200L, (ArrayList) objectRef.element);
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = C960003iN.LIZ(1.2f, 1.0f, 200L, (ArrayList) objectRef.element);
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = C960003iN.LIZ(1.0f, 1.1f, 200L, (ArrayList) objectRef.element);
        final Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
        objectRef4.element = C960003iN.LIZ(1.1f, 1.0f, 200L, (ArrayList) objectRef.element);
        animatorSetLIZ.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        AnimatorSet animatorSet = (AnimatorSet) objectRef2.element;
        if (animatorSet != null) {
            animatorSet.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        }
        AnimatorSet animatorSet2 = (AnimatorSet) objectRef3.element;
        if (animatorSet2 != null) {
            animatorSet2.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        }
        AnimatorSet animatorSet3 = (AnimatorSet) objectRef4.element;
        if (animatorSet3 != null) {
            animatorSet3.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        }
        TimonTransmit.android_animation_Animator_addListener(animatorSetLIZ, new C966803jT() { // from class: X.03jP
            public DelegateAnimatorListener _d_p;

            @Override // X.C966803jT, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                AnimatorSet animatorSet4 = objectRef2.element;
                if (animatorSet4 != null) {
                    animatorSet4.start();
                }
            }

            @Override // X.C966803jT, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (this.S.contains(Integer.valueOf(i))) {
                    this.S.remove(Integer.valueOf(i));
                }
                Iterator<View> it2 = objectRef.element.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    View next = it2.next();
                    if (next != null) {
                        next.setScaleY(1.0f);
                        next.setScaleX(1.0f);
                    }
                }
            }
        });
        Animator animator = (Animator) objectRef2.element;
        if (animator != null) {
            TimonTransmit.android_animation_Animator_addListener(animator, new C966803jT() { // from class: X.03jQ
                public DelegateAnimatorListener _d_p;

                @Override // X.C966803jT, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    AnimatorSet animatorSet4 = objectRef3.element;
                    if (animatorSet4 != null) {
                        animatorSet4.start();
                    }
                }

                @Override // X.C966803jT, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (this.S.contains(Integer.valueOf(i))) {
                        this.S.remove(Integer.valueOf(i));
                    }
                    Iterator<View> it2 = objectRef.element.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        View next = it2.next();
                        if (next != null) {
                            next.setScaleY(1.0f);
                            next.setScaleX(1.0f);
                        }
                    }
                }
            });
        }
        Animator animator2 = (Animator) objectRef3.element;
        if (animator2 != null) {
            TimonTransmit.android_animation_Animator_addListener(animator2, new C966803jT() { // from class: X.03jR
                public DelegateAnimatorListener _d_p;

                @Override // X.C966803jT, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    AnimatorSet animatorSet4 = objectRef4.element;
                    if (animatorSet4 != null) {
                        animatorSet4.start();
                    }
                }

                @Override // X.C966803jT, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (this.S.contains(Integer.valueOf(i))) {
                        this.S.remove(Integer.valueOf(i));
                    }
                    Iterator<View> it2 = objectRef.element.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        View next = it2.next();
                        if (next != null) {
                            next.setScaleY(1.0f);
                            next.setScaleX(1.0f);
                        }
                    }
                }
            });
        }
        Animator animator3 = (Animator) objectRef4.element;
        if (animator3 != null) {
            TimonTransmit.android_animation_Animator_addListener(animator3, new C966803jT() { // from class: X.03jS
                public DelegateAnimatorListener _d_p;

                @Override // X.C966803jT, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (this.a.S.contains(Integer.valueOf(i))) {
                        this.a.S.remove(Integer.valueOf(i));
                    }
                }

                @Override // X.C966803jT, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (this.a.S.contains(Integer.valueOf(i))) {
                        this.a.S.remove(Integer.valueOf(i));
                    }
                    Iterator<View> it2 = objectRef.element.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        View next = it2.next();
                        if (next != null) {
                            next.setScaleY(1.0f);
                            next.setScaleX(1.0f);
                        }
                    }
                }
            });
        }
        ArrayList<AnimatorSet> arrayList4 = new ArrayList<>();
        Intrinsics.checkNotNull(animatorSetLIZ);
        arrayList4.add(animatorSetLIZ);
        T t2 = objectRef2.element;
        Intrinsics.checkNotNull(t2);
        arrayList4.add(t2);
        T t3 = objectRef3.element;
        Intrinsics.checkNotNull(t3);
        arrayList4.add(t3);
        T t4 = objectRef4.element;
        Intrinsics.checkNotNull(t4);
        arrayList4.add(t4);
        animatorSetLIZ.start();
        this.S.put(Integer.valueOf(i), arrayList4);
        return arrayList4;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public void onRoomRootViewTouchEvent(View view, MotionEvent motionEvent) {
        super.onRoomRootViewTouchEvent(view, motionEvent);
    }

    @Override // X.InterfaceC1891990zE2
    public final EPointF Oe(int i, int i2) {
        return LJJLIIIJL(i2);
    }

    @Override // X.InterfaceC1891990zE2
    public final EPointF k8(int i, int i2) {
        return LJJLIIIJL(i);
    }

    @Override // X.C0QHG
    public final EmojiSoundManager V0(String fromUid, String toUid) {
        Intrinsics.checkNotNullParameter(fromUid, "fromUid");
        Intrinsics.checkNotNullParameter(toUid, "toUid");
        return this.f5916J;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJJI(int i, int i2) {
        LJIIZILJ(i, i2);
        C0Q70 c0q70 = this.k;
        if (c0q70 != null) {
            HSImageView staticBackground = c0q70.getStaticBackground();
            if (staticBackground != null) {
                staticBackground.setAlpha(0.0f);
            }
            HSImageView animateBackground = c0q70.getAnimateBackground();
            if (animateBackground != null) {
                animateBackground.setAlpha(0.0f);
            }
            IVideoThemeView videoBackground = c0q70.getVideoBackground();
            if (videoBackground != null) {
                videoBackground.setThemeViewAlpha(0.0f);
            }
            HSImageView auditingMaskView = c0q70.getAuditingMaskView();
            if (auditingMaskView != null) {
                auditingMaskView.setAlpha(0.0f);
            }
            ImageView videoDarkMask = c0q70.getVideoDarkMask();
            if (videoDarkMask != null) {
                videoDarkMask.setAlpha(0.0f);
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJJJJZ(int i, int i2) {
        super.LJJJJZ(i, i2);
        if (this.c.LJIJJ() == 30 || this.c.LJIJJ() == 27) {
            LJJLIIIJLJLI(true);
        }
        if (this.c.LJIJJ() == 16) {
            LJJLJLI(false);
        }
    }

    public final void LJJZZIII(boolean z, IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        ChatMatchViewModel chatMatchViewModel = (ChatMatchViewModel) C183P.LJ(ChatMatchViewModel.class, "ChatMatchWidget");
        if (chatMatchViewModel != null) {
            chatMatchViewModel.dl1(z);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LinkInRoomGuestCancelApplyDialog(this.a, this.f, room));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final C666690Pyi LJ(int i, int i2) {
        float fLJIIZILJ = this.c.LJIIZILJ(i2);
        float fLJIJ = this.c.LJIJ(i, i2);
        boolean z = C666540PyT.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createImageViewStrategy, containerWidth = ");
        sb.append(i);
        sb.append(", containerHeight = ");
        sb.append(i2);
        sb.append(", sx = ");
        sb.append(0.0f);
        sb.append(", sy = ");
        sb.append(fLJIIZILJ);
        sb.append(", windowWidth = ");
        sb.append(i);
        sb.append(", windowHeight = ");
        sb.append(fLJIJ);
        C666540PyT.LIZ("ScreenAdjust", StringBuilderCache.release(sb), false);
        return C666700Pyj.LIZ(i, i2, this.c);
    }

    @Override // X.InterfaceC1891990zE2
    public final boolean x7(String fromUserId, String toUSerId) {
        SeatAnimTaskState taskState;
        SeatAnimTaskState taskState2;
        SeatAnimTaskState seatAnimTaskState;
        Intrinsics.checkNotNullParameter(fromUserId, "fromUserId");
        Intrinsics.checkNotNullParameter(toUSerId, "toUSerId");
        SeatAnimManager seatAnimManager = this.K;
        SeatAnimationView seatAnimationView = (SeatAnimationView) ((LinkedHashMap) seatAnimManager.LIZIZ).get(fromUserId);
        if (seatAnimationView == null || (taskState = seatAnimationView.getTaskState()) == null) {
            taskState = SeatAnimTaskState.IDLE;
        }
        SeatAnimationView seatAnimationView2 = (SeatAnimationView) ((LinkedHashMap) seatAnimManager.LIZIZ).get(toUSerId);
        if (seatAnimationView2 == null || (taskState2 = seatAnimationView2.getTaskState()) == null) {
            taskState2 = SeatAnimTaskState.IDLE;
        }
        SeatAnimTaskState seatAnimTaskState2 = SeatAnimTaskState.LINK_SUC_ANIM;
        boolean z = false;
        if (taskState == seatAnimTaskState2 || taskState2 == seatAnimTaskState2 || taskState == (seatAnimTaskState = SeatAnimTaskState.REVENUE_DRESS_ANIM) || taskState2 == seatAnimTaskState) {
            return false;
        }
        if (this.c.LJIJJ() != 24) {
            return true;
        }
        Integer numLJI = C309430Bxq.LJI();
        IRoom value = null;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        }
        if (C668340Q3h.LJIIIIZZ(numLJI, 0, value)) {
            C667990Q1y.h.getClass();
            InterfaceC314510CEk interfaceC314510CEkLIZJ = C668000Q1z.LIZJ(null);
            if (interfaceC314510CEkLIZJ != null && interfaceC314510CEkLIZJ.isDynamicAnimating()) {
                z = true;
            }
            return !z;
        }
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null && abstractC665900PxR.T1()) {
            z = true;
        }
        return !z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.InterfaceC666120Pxn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJL(X.C663070Pss r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.commonwindow.audio.wm.VoiceCommonMultiLinkWindowManager.LJJL(X.0Pss, boolean):void");
    }

    public final void LJJLL(String str, List list) {
        AbstractC664820Pvh abstractC664820Pvh;
        C664550PvG c664550PvG;
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        IBaseUser user;
        String idString;
        Object next;
        int iIntValue;
        String str2;
        String str3;
        String idString2;
        C664550PvG c664550PvG2;
        C0CI6 c0ci62;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2;
        IBaseUser user2;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[3d-avatar] handleFirstSeatVirtualAvatar isEnableVirtualAvatarLayer=");
        C0CID c0cid = InteractiveSongContext.x;
        IRoom iRoomLIZLLL = C309430Bxq.LIZLLL();
        Integer numValueOf = Integer.valueOf(this.c.LJIJJ());
        c0cid.getClass();
        sb.append(C0CID.LJ(iRoomLIZLLL, numValueOf));
        sb.append(", source=");
        sb.append(str);
        ALogger.i("VoiceCommonMultiLinkWindowManager", StringBuilderCache.release(sb));
        boolean z = C668340Q3h.LIZ;
        Integer numValueOf2 = Integer.valueOf(this.c.LJIJJ());
        IRoom value2 = null;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value2 = room.getValue();
        }
        if (!C668340Q3h.LJIIIIZZ(numValueOf2, 0, value2)) {
            return;
        }
        String str4 = "";
        View view = null;
        if (C0CID.LJ(C309430Bxq.LIZLLL(), Integer.valueOf(this.c.LJIJJ()))) {
            WindowListHelper windowListHelper = this.q;
            if (windowListHelper != null && (behaviorSubject = windowListHelper.LJ) != null && (value = behaviorSubject.getValue()) != null) {
                abstractC664820Pvh = value.get(0);
            } else {
                abstractC664820Pvh = null;
            }
            boolean z2 = abstractC664820Pvh instanceof C664570PvI;
            if (z2 || (this.c.LJIJJ() == 30 && (abstractC664820Pvh instanceof C664560PvH))) {
                if (this.c.LJIJJ() == 30) {
                    if ((abstractC664820Pvh instanceof C664560PvH) && (c664550PvG2 = (C664550PvG) abstractC664820Pvh) != null && (c0ci62 = c664550PvG2.LJIIJ) != null && (iLinkPlayerInfoBridge2 = c0ci62.LIZ) != null && (user2 = iLinkPlayerInfoBridge2.getUser()) != null) {
                        idString = user2.getIdString();
                    } else {
                        return;
                    }
                } else if (z2 && (c664550PvG = (C664550PvG) abstractC664820Pvh) != null && (c0ci6 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
                    idString = user.getIdString();
                } else {
                    return;
                }
                if (idString != null && idString.length() != 0) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            IBaseUser user3 = ((C0CI6) next).LIZ.getUser();
                            if (user3 != null) {
                                idString2 = user3.getIdString();
                            } else {
                                idString2 = null;
                            }
                            if (Intrinsics.areEqual(idString2, idString)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C0CI6 c0ci63 = (C0CI6) next;
                    C0CID c0cid2 = InteractiveSongContext.x;
                    Integer numLJI = C309430Bxq.LJI();
                    if (numLJI != null) {
                        iIntValue = numLJI.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (C0CID.LIZLLL(c0cid2, c0ci63, iIntValue, false, 4)) {
                        if (c0ci63 != null) {
                            C0CI3 c0ci3 = c0ci63.LIZIZ;
                            if (c0ci3 != null) {
                                view = c0ci3.LIZIZ;
                            }
                            C0CI3 c0ci32 = c0ci63.LIZIZ;
                            if (c0ci32 != null && (str3 = c0ci32.LIZ) != null) {
                                str4 = str3;
                            }
                        }
                        LJJLJ(view, str4, true);
                        return;
                    }
                    if (c0ci63 != null) {
                        C0CI3 c0ci33 = c0ci63.LIZIZ;
                        if (c0ci33 != null) {
                            view = c0ci33.LIZIZ;
                        }
                        C0CI3 c0ci34 = c0ci63.LIZIZ;
                        if (c0ci34 != null && (str2 = c0ci34.LIZ) != null) {
                            str4 = str2;
                        }
                    }
                    LJJLJ(view, str4, false);
                    return;
                }
                return;
            }
            LJJLJ(null, "", false);
            return;
        }
        LJJLJ(null, "", false);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ad  */
    @Override // X.InterfaceC1891990zE2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m9(int r8, int r9) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.commonwindow.audio.wm.VoiceCommonMultiLinkWindowManager.m9(int, int):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, android.animation.AnimatorSet] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.util.ArrayList] */
    @Override // X.InterfaceC1891990zE2
    public final ArrayList z9(final int i, float f) {
        Object objFindViewHolderForAdapterPosition;
        InterfaceC668390Q3m interfaceC668390Q3mI9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        C664490PvA c664490PvALJIJ;
        View viewLJJJJJL;
        C664680PvT c664680PvTLJIIJJI;
        View viewLJJJJJL2;
        C664490PvA c664490PvALJIJ2;
        View viewLJJJJJL3;
        C664680PvT c664680PvTLJIIJJI2;
        View viewLJJJJJL4;
        View hybridView;
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        LinkMicRecyclerView recyclerView;
        ArrayList<AnimatorSet> arrayList = this.S.get(Integer.valueOf(i));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        if (arrayList != null) {
            Iterator<AnimatorSet> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                if (it.next().isRunning()) {
                    return null;
                }
            }
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ArrayList();
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null && (recyclerView = abstractC665900PxR.getRecyclerView()) != null) {
            objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
        } else {
            objFindViewHolderForAdapterPosition = null;
        }
        if (objFindViewHolderForAdapterPosition instanceof C664080PuV) {
            return null;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
            interfaceC668390Q3mI9 = interfaceC314510CEkDynamicService.i9();
        } else {
            interfaceC668390Q3mI9 = null;
        }
        if (BaseMultiLinkWindowManager.LJJII(interfaceC668390Q3mI9) && this.T) {
            if (interfaceC668390Q3mI9 != null) {
                hybridView = interfaceC668390Q3mI9.getHybridView();
            } else {
                hybridView = null;
            }
            LynxView lynxView = (LynxView) hybridView;
            if (lynxView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("micseat_guest_avatar_ct_");
                sb.append(i);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = lynxView.findViewByName(StringBuilderCache.release(sb));
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ((ArrayList) objectRef.element).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    ((ArrayList) objectRef.element).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                    ArrayList arrayList2 = (ArrayList) objectRef.element;
                    ViewParent parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    arrayList2.add(parent);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    ((ArrayList) objectRef.element).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    ((ArrayList) objectRef.element).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                }
            }
        } else if (objFindViewHolderForAdapterPosition instanceof InterfaceC659280Pml) {
            InterfaceC659280Pml interfaceC659280Pml = (InterfaceC659280Pml) objFindViewHolderForAdapterPosition;
            C663830Pu6 c663830Pu6LJJJJJL = interfaceC659280Pml.LJJJJJL();
            if (c663830Pu6LJJJJJL != null && (c664680PvTLJIIJJI2 = c663830Pu6LJJJJJL.LJIIJJI()) != null && (viewLJJJJJL4 = c664680PvTLJIIJJI2.LJJJJJL()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJJL4, R.id._0_v_res_0x7f0ab16b);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            C663830Pu6 c663830Pu6LJJJJJL2 = interfaceC659280Pml.LJJJJJL();
            if (c663830Pu6LJJJJJL2 != null && (c664490PvALJIJ2 = c663830Pu6LJJJJJL2.LJIJ()) != null && (viewLJJJJJL3 = c664490PvALJIJ2.LJJJJJL()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJJL3, R.id._1bo_res_0x7f0ab204);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            C663830Pu6 c663830Pu6LJJJJJL3 = interfaceC659280Pml.LJJJJJL();
            if (c663830Pu6LJJJJJL3 != null && (c664680PvTLJIIJJI = c663830Pu6LJJJJJL3.LJIIJJI()) != null && (viewLJJJJJL2 = c664680PvTLJIIJJI.LJJJJJL()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJJL2, R.id._08__res_0x7f0ab102);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
            }
            C663830Pu6 c663830Pu6LJJJJJL4 = interfaceC659280Pml.LJJJJJL();
            if (c663830Pu6LJJJJJL4 != null && (c664490PvALJIJ = c663830Pu6LJJJJJL4.LJIJ()) != null && (viewLJJJJJL = c664490PvALJIJ.LJJJJJL()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJJL, R.id._1bn_res_0x7f0ab203);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
                ((ArrayList) objectRef.element).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getVisibility() == 0) {
                ((ArrayList) objectRef.element).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                ArrayList arrayList22 = (ArrayList) objectRef.element;
                ViewParent parent2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getParent();
                Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                arrayList22.add(parent2);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getVisibility() == 0) {
                ((ArrayList) objectRef.element).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getVisibility() == 0) {
                ((ArrayList) objectRef.element).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            }
        }
        AnimatorSet animatorSetLIZ = C960003iN.LIZ(1.0f, f, 250L, (ArrayList) objectRef.element);
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = C960003iN.LIZ(f, 1.0f, 200L, (ArrayList) objectRef.element);
        animatorSetLIZ.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        TimonTransmit.android_animation_Animator_addListener(animatorSetLIZ, new Animator.AnimatorListener() { // from class: X.03jN
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                AnimatorSet animatorSet = objectRef2.element;
                if (animatorSet != null) {
                    animatorSet.start();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (this.S.contains(Integer.valueOf(i))) {
                    this.S.remove(Integer.valueOf(i));
                }
                Iterator<View> it2 = objectRef.element.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    View next = it2.next();
                    if (next != null) {
                        next.setScaleY(1.0f);
                        next.setScaleX(1.0f);
                    }
                }
            }
        });
        Animator animator = (Animator) objectRef2.element;
        if (animator != null) {
            TimonTransmit.android_animation_Animator_addListener(animator, new Animator.AnimatorListener() { // from class: X.03jO
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (this.a.S.contains(Integer.valueOf(i))) {
                        this.a.S.remove(Integer.valueOf(i));
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (this.a.S.contains(Integer.valueOf(i))) {
                        this.a.S.remove(Integer.valueOf(i));
                    }
                    Iterator<View> it2 = objectRef.element.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        View next = it2.next();
                        if (next != null) {
                            next.setScaleY(1.0f);
                            next.setScaleX(1.0f);
                        }
                    }
                }
            });
        }
        ArrayList<AnimatorSet> arrayList3 = new ArrayList<>();
        Intrinsics.checkNotNull(animatorSetLIZ);
        arrayList3.add(animatorSetLIZ);
        T t2 = objectRef2.element;
        Intrinsics.checkNotNull(t2);
        arrayList3.add(t2);
        animatorSetLIZ.start();
        this.S.put(Integer.valueOf(i), arrayList3);
        return arrayList3;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final /* bridge */ /* synthetic */ void K(InterfaceC665780PxF interfaceC665780PxF, Boolean bool, String str) {
        LJJJLIIL(interfaceC665780PxF, bool.booleanValue(), str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void o(boolean z, String str, int i) {
        IVoiceChatAdminService.Companion.getClass();
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ = C313810CBs.LIZ();
        if (iVoiceChatAdminServiceLIZ != null) {
            Intrinsics.checkNotNull(str);
            iVoiceChatAdminServiceLIZ.showInviteAndPermitDialog(z, str, i);
        }
    }

    public static void LJLIIL(int i, int i2, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryCheckAndApply position applySource fromSource : ");
        sb.append(i);
        sb.append(" - ");
        sb.append(i2);
        sb.append(" - ");
        sb.append(str);
        ALogger.d("VoiceCommonMultiLinkWindowManager", StringBuilderCache.release(sb));
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ != null) {
            iVoiceChatGuestServiceLIZ.checkAndApply(i, String.valueOf(i2), LinkApplyType.NORMAL.getValue(), str);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJJJLIIL(InterfaceC665780PxF interfaceC665780PxF, boolean z, String str) {
        LinkWindowLayoutConfig linkWindowLayoutConfig;
        super.LJJJLIIL(interfaceC665780PxF, z, str);
        if ((interfaceC665780PxF instanceof LinkWindowLayoutConfig) && (linkWindowLayoutConfig = (LinkWindowLayoutConfig) interfaceC665780PxF) != null && new SSettingKey<Boolean>() { // from class: X.0OfR
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && this.w) {
            C664450Pv6 c664450Pv6 = this.f5917O;
            c664450Pv6.getClass();
            c664450Pv6.LIZIZ = linkWindowLayoutConfig;
            c664450Pv6.LIZLLL = C664450Pv6.LIZIZ(linkWindowLayoutConfig);
        }
        LJIIZILJ(LJIIIIZZ(), LJII());
        LJJLIIIJLJLI(true);
        LJJLJLI(false);
    }

    public final void LJJLJ(View view, String str, boolean z) {
        C0C3E c0c3eLIZ;
        BaseLiveBackground baseLiveBackgroundM;
        C0C8G c0c8gLJJLIIIJJIZ;
        InterfaceC313400CAd interfaceC313400CAdMw;
        ILinkMediaManager iLinkMediaManagerLIZ;
        C0C3E c0c3eLIZ2;
        BaseLiveBackground baseLiveBackgroundM2;
        C0C8G c0c8gLJJLIIIJJIZ2;
        InterfaceC313400CAd interfaceC313400CAdMw2;
        ILinkMediaManager iLinkMediaManagerLIZ2;
        VoiceCommonLinkSeatWindowView voiceCommonLinkSeatWindowView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[3d-avatar] handleAvatarVideoDisplay showAvatarVideo=");
        sb.append(z);
        sb.append(", surfaview=");
        sb.append(view);
        sb.append(", interactId=");
        sb.append(str);
        sb.append(", isAvatarVideoShowing=");
        sb.append(this.U);
        sb.append(", linkmicStatusChange=");
        sb.append(this.V);
        ALogger.i("VoiceCommonMultiLinkWindowManager", StringBuilderCache.release(sb));
        if (z) {
            if (!this.U || (this.U && this.V)) {
                this.U = true;
                if (this.V) {
                    this.V = false;
                }
                if (view != null && (voiceCommonLinkSeatWindowView = (VoiceCommonLinkSeatWindowView) this.f5922m) != null) {
                    VoiceCommonLinkSeatWindowView.F2(voiceCommonLinkSeatWindowView, str, view);
                }
                if (C309430Bxq.LJIIL() && (c0c8gLJJLIIIJJIZ2 = LJJLIIIJJIZ()) != null && (interfaceC313400CAdMw2 = c0c8gLJJLIIIJJIZ2.mw()) != null && (iLinkMediaManagerLIZ2 = interfaceC313400CAdMw2.LIZ()) != null) {
                    iLinkMediaManagerLIZ2.LLIFFJFJJ();
                }
                LJJLIIIJLJLI(false);
                if (C668970Q5s.LJJLI().LJFF() && (c0c3eLIZ2 = C292570BSa.LIZ()) != null && (baseLiveBackgroundM2 = c0c3eLIZ2.m()) != null) {
                    baseLiveBackgroundM2.LIZLLL();
                    return;
                }
                return;
            }
            return;
        }
        if (!this.U) {
            return;
        }
        this.U = false;
        VoiceCommonLinkSeatWindowView voiceCommonLinkSeatWindowView2 = (VoiceCommonLinkSeatWindowView) this.f5922m;
        if (voiceCommonLinkSeatWindowView2 != null) {
            voiceCommonLinkSeatWindowView2.E2();
        }
        if (C309430Bxq.LJIIL() && (c0c8gLJJLIIIJJIZ = LJJLIIIJJIZ()) != null && (interfaceC313400CAdMw = c0c8gLJJLIIIJJIZ.mw()) != null && (iLinkMediaManagerLIZ = interfaceC313400CAdMw.LIZ()) != null) {
            iLinkMediaManagerLIZ.LLIFFJFJJ();
        }
        LJJLIIIJLJLI(false);
        if (!C668970Q5s.LJJLI().LJFF() || (c0c3eLIZ = C292570BSa.LIZ()) == null || (baseLiveBackgroundM = c0c3eLIZ.m()) == null) {
            return;
        }
        baseLiveBackgroundM.LJI();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void v(Pair livePlayerVideoSize, Pair livePlayerLayoutSize, boolean z) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        C0CBI c0cbiLJLJLJ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        Observable<Boolean> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        Intrinsics.checkNotNullParameter(livePlayerVideoSize, "livePlayerVideoSize");
        Intrinsics.checkNotNullParameter(livePlayerLayoutSize, "livePlayerLayoutSize");
        super.v(livePlayerVideoSize, livePlayerLayoutSize, z);
        RxUtilKt.LIZIZ(RxUtilKt.LJ(this.e.LJI).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS899S0100000_15(this, 198), 3)), this.n);
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null && (interfaceC1162204ZtFl1 = interactiveSongContextLIZIZ.fl1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtFl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS899S0100000_15(this, 199), 3))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.n);
        }
        IMessageManager iMessageManager = (IMessageManager) this.f.get("data_message_manager", (String) null);
        this.L = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC_DYNAMIC_EMOJI_MESSAGE.getKey(), this);
        }
        IMessageManager iMessageManager2 = this.L;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.LINK_MIC_FRIEND_ONLINE_MESSAGE.getKey(), this);
        }
        IMessageManager iMessageManager3 = this.L;
        if (iMessageManager3 != null) {
            iMessageManager3.addMessageListener(MessageType.LINKER.getKey(), this);
        }
        IMessageManager iMessageManager4 = this.L;
        if (iMessageManager4 != null && (iMessageManager4 instanceof IWRDSMessageManager)) {
            Intrinsics.checkNotNull(iMessageManager4, "null cannot be cast to non-null type com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager");
            ((IWRDSMessageManager) iMessageManager4).addWRDSMessageListener(MessageType.ROOM_TEXT_BG_MESSAGE.getIntType(), this);
        }
        LinkInRoomAudioEvent linkInRoomAudioEvent = new LinkInRoomAudioEvent(true);
        RxBus.LIZJ().LIZ(linkInRoomAudioEvent);
        DataCenter dataCenter = this.f;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_interact_audio", linkInRoomAudioEvent);
        }
        LJJLIIIJLJLI(false);
        LJJLJLI(false);
        DataCenter dataCenter2 = this.f;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("data_multi_link_dynamic_frame_info_change", new C664430Pv4("frame_info", null, null, null, null, null, 126));
        }
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C665820PxJ.class).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS890S0100000_6(this, 258), 3)), this.n);
        DataCenter dataCenter3 = this.f;
        if (dataCenter3 != null) {
            dataCenter3.observeForever("data_hamlet_avatar_layout_animate", this);
        }
        C0C8G c0c8gLJJLIIIJJIZ = LJJLIIIJJIZ();
        if (c0c8gLJJLIIIJJIZ != null && (c0cbiLJLJLJ = c0c8gLJJLIIIJJIZ.LJLJLJ()) != null) {
            c0cbiLJLJLJ.LJIJJ(this);
        }
        InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ2 != null && (interfaceC1162204ZtJl1 = interactiveSongContextLIZIZ2.jl1()) != null && (observableOnValueChanged = interfaceC1162204ZtJl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS899S0100000_15(this, CameraPositionSearchWaitTime.DEFAULT), 3))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.n);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00a5 A[SYNTHETIC] */
    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJIJIIJIL(java.util.List<X.C641740OzZ> r16, java.util.Map<java.lang.String, java.lang.Integer> r17, java.util.Map<java.lang.String, ? extends java.lang.Object> r18) {
        /*
            Method dump skipped, instructions count: 523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.commonwindow.audio.wm.VoiceCommonMultiLinkWindowManager.LJJIJIIJIL(java.util.List, java.util.Map, java.util.Map):int");
    }

    @Override // X.InterfaceC316280CLf
    public final void L2(Client client, int i, long j, Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS157S0101000_12(i, this, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0138  */
    @Override // X.InterfaceC1891990zE2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.live.liveinteract.utils.EPointF j3(int r18, int r19, com.bytedance.android.live.liveinteract.utils.EPointF r20, com.bytedance.android.live.liveinteract.utils.EPointF r21) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.commonwindow.audio.wm.VoiceCommonMultiLinkWindowManager.j3(int, int, com.bytedance.android.live.liveinteract.utils.EPointF, com.bytedance.android.live.liveinteract.utils.EPointF):com.bytedance.android.live.liveinteract.utils.EPointF");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceCommonMultiLinkWindowManager(Context context, ConstraintLayout containerView, LinkWindowLayoutConfig layoutConfig, C0CCV c0ccv, C0CHZ dataMergeCenter, DataCenter dataCenter, C0CFM callBack, LifecycleOwner lifecycleOwner, View interactEmojiLayout, GLSurfaceView renderContainer, InterfaceC639450Ovs interfaceC639450Ovs, C0C8C c0c8c) {
        super(context, containerView, layoutConfig, c0ccv, dataMergeCenter, dataCenter, callBack, lifecycleOwner, interfaceC639450Ovs, c0c8c);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(dataMergeCenter, "dataMergeCenter");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(interactEmojiLayout, "interactEmojiLayout");
        Intrinsics.checkNotNullParameter(renderContainer, "renderContainer");
        this.H = interactEmojiLayout;
        this.I = renderContainer;
        this.f5916J = new EmojiSoundManager(context, this.w, interfaceC639450Ovs);
        this.K = new SeatAnimManager(layoutConfig.LJIIJ());
        this.f5917O = new C664450Pv6(dataMergeCenter, layoutConfig, c0c8c);
        this.S = new ConcurrentHashMap<>();
        this.T = C0C7J.LIZ.getValue().enableFlymicEffectFix();
    }
}
