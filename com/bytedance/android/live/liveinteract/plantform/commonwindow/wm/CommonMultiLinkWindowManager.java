package com.bytedance.android.live.liveinteract.plantform.commonwindow.wm;

import X.AbstractC664820Pvh;
import X.AbstractC665900PxR;
import X.C05H1;
import X.C0BP5;
import X.C0BTP;
import X.C0C2Z;
import X.C0C3A;
import X.C0C7H;
import X.C0C7S;
import X.C0C8C;
import X.C0CAX;
import X.C0CB3;
import X.C0CCV;
import X.C0CFM;
import X.C0CHZ;
import X.C0CI3;
import X.C0CI6;
import X.C0CJ2;
import X.C0Q1G;
import X.C0Q4F;
import X.C0Q6W;
import X.C0Q6Z;
import X.C0Q70;
import X.C0Q7C;
import X.C0QGB;
import X.C0QGC;
import X.C0QHG;
import X.C1621630sBy;
import X.C183P;
import X.C266130AOi;
import X.C302690Bmy;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C312800C7v;
import X.C313420CAf;
import X.C314530CEm;
import X.C314870CFu;
import X.C315230CHe;
import X.C316880CNn;
import X.C648480POx;
import X.C651750Pac;
import X.C659340Pmr;
import X.C663070Pss;
import X.C663620Ptl;
import X.C664180Puf;
import X.C664340Puv;
import X.C664450Pv6;
import X.C664550PvG;
import X.C665700Px7;
import X.C667060PzJ;
import X.C668340Q3h;
import X.InterfaceC1162204Zt;
import X.InterfaceC309910Byc;
import X.InterfaceC309940Byf;
import X.InterfaceC311380C2j;
import X.InterfaceC314510CEk;
import X.InterfaceC639450Ovs;
import X.InterfaceC668390Q3m;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.opengl.GLSurfaceView;
import android.os.SystemClock;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.card.AnnieCard;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService;
import com.bytedance.android.live.core.gl.core.RenderConstKt;
import com.bytedance.android.live.core.gl.layer.AnimationLayer;
import com.bytedance.android.live.core.gl.layer.AnimationLayers;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.api.IMiddlewareLiveComposerManager;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.SeatAnimManager;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.VideoTalkRoomApplyCancelDialog;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.CommonLinkSeatWindowView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkMicRecyclerView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager;
import com.bytedance.android.live.liveinteract.plantform.datamerge.WindowListHelper;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IUpdateMediaInfoNotify;
import com.bytedance.android.live.liveinteract.plantform.model.LinkerHeadRenderInfo;
import com.bytedance.android.live.liveinteract.utils.EPointF;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.android.live.liveinteract.voicechat.emoji.sound.EmojiSoundManager;
import com.bytedance.android.live.liveinteract.voicechat.match.viewmodel.ChatMatchViewModel;
import com.bytedance.android.live.liveinteract.widget.widget.ChatRoomGuestAppliedDialog;
import com.bytedance.android.live.ui.ClipFrameLayout;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.bl.IMessageConstructHelper;
import com.bytedance.android.livesdk.chatroom.event.EqualTalkRoomEvent;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerChangeMediaInfoContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkmicMediaParam;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS119S0101000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public class CommonMultiLinkWindowManager extends BaseMultiLinkWindowManager implements C0QHG, OnMessageListener {
    public final View H;
    public final GLSurfaceView I;

    /* renamed from: J, reason: collision with root package name */
    public final EmojiSoundManager f5924J;
    public final SeatAnimManager K;
    public IMessageManager L;
    public C648480POx M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public final C664450Pv6 f5925O;
    public C665700Px7 P;
    public final Rect Q;
    public final GestureDetector R;

    @Override // X.InterfaceC1891990zE2
    public /* synthetic */ boolean D6(int i) {
        return true;
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ boolean E1(EPointF ePointF, EPointF ePointF2, EPointF ePointF3) {
        C316880CNn.LIZIZ(ePointF, ePointF2, ePointF3);
        return false;
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ ArrayList K5(int i) {
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final int LJIILJJIL() {
        return 3;
    }

    @Override // X.InterfaceC1891990zE2
    public /* synthetic */ boolean M2(int i) {
        return true;
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ void Oc(int i, String str, String str2) {
        C316880CNn.LIZJ(str, str2);
    }

    @Override // X.InterfaceC1891990zE2
    public /* synthetic */ boolean Qb(int i) {
        return true;
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ boolean j5(EPointF ePointF, EPointF ePointF2, EPointF ePointF3) {
        C316880CNn.LIZ(ePointF, ePointF2, ePointF3);
        return true;
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ boolean md() {
        return false;
    }

    @Override // X.InterfaceC1891990zE2
    public final boolean x7(String fromUserId, String toUSerId) {
        Intrinsics.checkNotNullParameter(fromUserId, "fromUserId");
        Intrinsics.checkNotNullParameter(toUSerId, "toUSerId");
        return true;
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ ArrayList z9(int i, float f) {
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJI() {
        super.LJI();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public void q() {
        LJJLJLI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:341:0x074f  */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0Pv8, X.0Pww] */
    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int LJJIJIIJIL(java.util.List<X.C641740OzZ> r32, java.util.Map<java.lang.String, java.lang.Integer> r33, java.util.Map<java.lang.String, ? extends java.lang.Object> r34) {
        /*
            Method dump skipped, instructions count: 2285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager.LJJIJIIJIL(java.util.List, java.util.Map, java.util.Map):int");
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

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public void P() {
        this.x = false;
        LJJLL();
        this.g.q8().clear();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final RecyclerView getMicSeatRecyclerView() {
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null) {
            return abstractC665900PxR.getRecyclerView();
        }
        return null;
    }

    @Override // X.InterfaceC1891990zE2
    public final AnimationLayers Eg() {
        GLSurfaceView gLSurfaceView = this.I;
        return new AnimationLayers(null, new AnimationLayer(gLSurfaceView, RenderConstKt.getScene(gLSurfaceView)), null, 5, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public C0CAX LJIIJJI() {
        return new C0CB3(this.c.LJIIJ(), this.c.LJIJJ(), this.c.LJIILIIL(), 0, 0, 24);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final boolean LJJIII() {
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null && interfaceC309940ByfLIZ.isEngineOn()) {
            return true;
        }
        return false;
    }

    public final void LJJLJLI() {
        SurfaceView surfaceViewLLLLLL;
        CommonLinkSeatWindowView commonLinkSeatWindowView;
        if (!this.w && (surfaceViewLLLLLL = this.g.LLLLLL()) != null && (commonLinkSeatWindowView = (CommonLinkSeatWindowView) this.f5922m) != null) {
            commonLinkSeatWindowView.q2(surfaceViewLLLLLL);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final FrameLayout j() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.l3a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJJJJI() {
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        Disposable disposableSubscribe;
        WindowListHelper windowListHelper = this.q;
        if (windowListHelper != null && (behaviorSubject = windowListHelper.LJ) != null && (disposableSubscribe = behaviorSubject.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 229), 96))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.n);
        }
    }

    public final void LJJLL() {
        SurfaceView surfaceViewLLLLLL;
        CommonLinkSeatWindowView commonLinkSeatWindowView;
        if (!this.w && (surfaceViewLLLLLL = this.g.LLLLLL()) != null && (commonLinkSeatWindowView = (CommonLinkSeatWindowView) this.f5922m) != null && commonLinkSeatWindowView.F.indexOfChild(surfaceViewLLLLLL) != -1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(commonLinkSeatWindowView.F, surfaceViewLLLLLL);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final int getUserCount() {
        List<AbstractC664820Pvh> dataList;
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        int i = 0;
        if (abstractC665900PxR != null && (dataList = abstractC665900PxR.getDataList()) != null && (!(dataList instanceof Collection) || !dataList.isEmpty())) {
            Iterator<T> it = dataList.iterator();
            while (it.hasNext()) {
                if ((it.next() instanceof C664550PvG) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJIILLIIL() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        InterfaceC639450Ovs interfaceC639450Ovs = this.i;
        if (interfaceC639450Ovs != null && interfaceC639450Ovs.getLiveCore() != null && this.w && (room = C309360Bxj.LJIIJ().getRoom()) != null && (value = room.getValue()) != null) {
            this.M = new C648480POx(value, this.c.LJIJJ(), this.j);
            C664450Pv6 c664450Pv6 = this.f5925O;
            LinkWindowLayoutConfig config = this.c;
            Intrinsics.checkNotNull(config, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig");
            c664450Pv6.getClass();
            Intrinsics.checkNotNullParameter(config, "config");
            c664450Pv6.LIZIZ = config;
            c664450Pv6.LIZLLL = C664450Pv6.LIZIZ(config);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJJIJL() {
        if (!this.w) {
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ == null || !interfaceC309940ByfLIZ.isEngineOn()) {
                return;
            }
        }
        int iLJIIJ = this.c.LJIIJ();
        int iLJIJJ = this.c.LJIJJ();
        if (iLJIJJ != 15 && iLJIJJ != 16) {
            switch (iLJIJJ) {
                case 109:
                case 110:
                case 111:
                case 112:
                    break;
                default:
                    if (iLJIIJ != 8) {
                        if (iLJIIJ != 12 && iLJIIJ != 16) {
                        }
                    } else if (iLJIJJ != 4) {
                    }
                    AbstractC665900PxR abstractC665900PxR = this.f5922m;
                    if (abstractC665900PxR != null) {
                        TimonTransmit.android_view_View_post(abstractC665900PxR, new Runnable() { // from class: X.0Pxh
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                int iLJIIIIZZ = this.a.LJIIIIZZ();
                                int iLJII = this.a.LJII();
                                EqualTalkRoomEvent equalTalkRoomEvent = new EqualTalkRoomEvent(0);
                                equalTalkRoomEvent.bottom = (int) (this.a.c.LJIIZILJ(iLJII) + this.a.c.LJIJ(iLJIIIIZZ, iLJII));
                                this.a.f.lambda$put$1("cmd_equal_talkroom_state_change", equalTalkRoomEvent);
                            }
                        });
                        break;
                    }
                    break;
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public void end() {
        LJJLL();
        super.end();
        C648480POx c648480POx = this.M;
        if (c648480POx != null) {
            CompositeDisposable compositeDisposable = c648480POx.LJIILIIL;
            if (compositeDisposable != null) {
                compositeDisposable.dispose();
            }
            if (c648480POx.LJIILLIIL) {
                Client clientLIZ = c648480POx.LIZ();
                c648480POx.LJIILJJIL = clientLIZ;
                if (clientLIZ != null) {
                    clientLIZ.LJJLIIIJLJLI();
                }
                Client client = c648480POx.LJIILJJIL;
                if (client != null) {
                    client.LJJLIIIJLLLLLLLZ();
                }
                c648480POx.LJIILJJIL = null;
            }
            c648480POx.LJII.clear();
            c648480POx.LJI.clear();
        }
        this.M = null;
        C665700Px7 c665700Px7 = this.P;
        if (c665700Px7 != null) {
            C0Q1G c0q1g = c665700Px7.LIZ;
            IMiddlewareLiveComposerManager iMiddlewareLiveComposerManagerLIZ = C314870CFu.LIZ(c0q1g.LIZ);
            if (iMiddlewareLiveComposerManagerLIZ != null) {
                iMiddlewareLiveComposerManagerLIZ.removeCurrentStickerChangeListener(c0q1g.LJFF);
            }
            ALogger.i("CommonLokiEffectManager", "[unregistEffectListener]");
        }
        this.f5924J.LIZJ();
        ((LinkedHashMap) this.K.LIZIZ).clear();
        IMessageManager iMessageManager = this.L;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.n.clear();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public List<LinkerHeadRenderInfo> getHeadPointList() {
        InterfaceC668390Q3m interfaceC668390Q3mI9;
        View viewGQ;
        View hybridView;
        View hybridView2;
        LinkMicRecyclerView recyclerView;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        List<AbstractC664820Pvh> dataList = null;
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
                dataList = behaviorSubject.getValue();
            }
            return C659340Pmr.LIZJ(interfaceC668390Q3mI9, dataList);
        }
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null) {
            recyclerView = abstractC665900PxR.getRecyclerView();
        } else {
            recyclerView = null;
        }
        AbstractC665900PxR abstractC665900PxR2 = this.f5922m;
        if (abstractC665900PxR2 != null) {
            dataList = abstractC665900PxR2.getDataList();
        }
        return C659340Pmr.LIZIZ(recyclerView, this.r, dataList);
    }

    @Override // X.InterfaceC1891990zE2
    public final int p7(int i) {
        return C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070ded);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public void A(View view) {
        CommonLinkSeatWindowView commonLinkSeatWindowView;
        if (view != null && (commonLinkSeatWindowView = (CommonLinkSeatWindowView) this.f5922m) != null) {
            commonLinkSeatWindowView.q2(view);
        }
    }

    @Override // X.InterfaceC1891990zE2
    public final int Fe(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return c(uid);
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

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.InterfaceC666120Pxn
    public void LJJLI(C663620Ptl itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        if (this.w) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                interfaceC309910BycLIZ.LJJJLZIJ(0, "seat", itemData.LJIIJ, null);
            }
        }
    }

    @Override // X.InterfaceC1891990zE2
    public EPointF Ud(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        int iC = c(userId);
        if (iC < 0) {
            return null;
        }
        return LJJLIIIJJIZ(iC);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public void LJJIL(List<? extends AbstractC664820Pvh> windowList) {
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
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.InterfaceC666120Pxn
    public void LJJIIZI(C663070Pss itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        if (this.w) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                interfaceC309910BycLIZ.LJJJLZIJ(0, "seat", itemData.LIZIZ(), null);
                return;
            }
            return;
        }
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num == null) {
            return;
        }
        if (num.intValue() == 0) {
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ == null) {
                return;
            }
            interfaceC309940ByfLIZ.yg(itemData.LIZIZ, 101, "video_empty_stub_click", null, null);
            return;
        }
        if (num.intValue() == 1) {
            LJJLIIIJLJLI(itemData.LIZIZ());
        } else {
            if (num.intValue() != 2) {
                return;
            }
            LJJLIIIJL(itemData.LIZIZ());
        }
    }

    public void LJJLIIIJL(int i) {
        IRoom value;
        if (C0C7S.LIZ(this.w)) {
            if (!((Boolean) C0Q6W.T2.getValue(null, C0Q6W.LIZ[433])).booleanValue()) {
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null && (value = room.getValue()) != null) {
                    Context context = this.a;
                    Boolean bool = Boolean.TRUE;
                    C0C7S.LJFF(context, value, i, false, bool, bool, new ALambdaS119S0101000_15(this, i, 8));
                    return;
                }
                return;
            }
            C0C7S.LJ(i, false);
            return;
        }
        LJJJLZIJ(i);
    }

    public void LJJLIIIJLJLI(final int i) {
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            if (C0BTP.LIZ(value)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ChatRoomGuestAppliedDialog(this.a, this.f, new C05H1() { // from class: X.0Px6
                    @Override // X.C05H1
                    public final void show() {
                        this.LIZ.LJJLJ(i, true);
                    }
                }));
                return;
            }
            if (C302690Bmy.LIZ(value)) {
                InterfaceC309940Byf.o2.getClass();
                InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                if (interfaceC309940ByfLIZ == null) {
                    return;
                }
                interfaceC309940ByfLIZ.Hd(null);
                return;
            }
            if (C0BTP.LIZIZ()) {
                LJJLJ(i, false);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new VideoTalkRoomApplyCancelDialog(this.a, this.f, i, false));
            }
        }
    }

    public void LJJZZIII(final List<? extends AbstractC664820Pvh> windowList) {
        InterfaceC1162204Zt<Boolean> clearScreen;
        ClipFrameLayout clipFrameLayout;
        ClipFrameLayout clipFrameLayout2;
        Intrinsics.checkNotNullParameter(windowList, "windowList");
        if (this.c.LJIJJ() != 7 && this.c.LJIJJ() != 15) {
            ViewGroup viewGroupE = e();
            if ((viewGroupE instanceof ClipFrameLayout) && (clipFrameLayout2 = (ClipFrameLayout) viewGroupE) != null) {
                clipFrameLayout2.setMClipPath(null);
                return;
            }
            return;
        }
        IGameDataService iGameDataServiceLIZ = C309360Bxj.LIZ();
        if (iGameDataServiceLIZ != null && (clearScreen = iGameDataServiceLIZ.getClearScreen()) != null && clearScreen.getValue().booleanValue()) {
            ViewGroup viewGroupE2 = e();
            if ((viewGroupE2 instanceof ClipFrameLayout) && (clipFrameLayout = (ClipFrameLayout) viewGroupE2) != null) {
                clipFrameLayout.setMClipPath(null);
                return;
            }
            return;
        }
        TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: X.0Pws
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ClipFrameLayout clipFrameLayout3;
                C664550PvG c664550PvG;
                int iLJIJ;
                int i;
                Path path;
                Path path2 = new Path();
                List<AbstractC664820Pvh> list = windowList;
                CommonMultiLinkWindowManager commonMultiLinkWindowManager = this;
                for (AbstractC664820Pvh abstractC664820Pvh : list) {
                    if ((abstractC664820Pvh instanceof C664550PvG) && (c664550PvG = (C664550PvG) abstractC664820Pvh) != null) {
                        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = c664550PvG.LJIIJ.LIZ;
                        if (iLinkPlayerInfoBridge.getUser() != null && C309430Bxq.LJIJ(Integer.valueOf(iLinkPlayerInfoBridge.getLinkType())) && (iLJIJ = commonMultiLinkWindowManager.LJIJ(iLinkPlayerInfoBridge.getInteractId())) != 0) {
                            C667060PzJ c667060PzJ = commonMultiLinkWindowManager.c.LJIILL;
                            int i2 = 0;
                            if (c667060PzJ != null) {
                                C0CFS c0cfs = c667060PzJ.LIZJ;
                                int i3 = c0cfs.LIZ;
                                if (i3 <= 0) {
                                    i3 = 0;
                                }
                                int i4 = c0cfs.LIZIZ;
                                if (i4 > 0) {
                                    i2 = i4;
                                }
                                i = i2;
                                i2 = i3;
                            } else {
                                i = 0;
                            }
                            C0Q7C c0q7c = commonMultiLinkWindowManager.l;
                            if (c0q7c == null || (path = c0q7c.LIZIZ(iLJIJ, -i2, -i)) == null) {
                                path = new Path();
                            }
                            path2.addPath(path);
                        }
                    }
                }
                ViewGroup viewGroupE3 = this.e();
                if ((viewGroupE3 instanceof ClipFrameLayout) && (clipFrameLayout3 = (ClipFrameLayout) viewGroupE3) != null) {
                    clipFrameLayout3.setMClipPath(path2);
                }
            }
        });
    }

    @Override // X.C0CAV
    public final boolean g(String interactId) {
        C0CI3 c0ci3;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        C0CI6 c0ci6LJIIIZ = LJIIIZ(interactId);
        if (c0ci6LJIIIZ != null && (c0ci3 = c0ci6LJIIIZ.LIZIZ) != null && !c0ci3.LIZJ) {
            if (C0Q6Z.LIZJ().supportMixStreamOpt() || ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).currentIsMultipleKtvMode() || ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).currentIsAudienceSingEnable()) {
                C0CI6 c0ci6LJIIIZ2 = LJIIIZ(interactId);
                if (c0ci6LJIIIZ2 != null && (iLinkPlayerInfoBridge = c0ci6LJIIIZ2.LIZ) != null && (numValueOf = Integer.valueOf(iLinkPlayerInfoBridge.getLinkType())) != null) {
                    if (numValueOf.intValue() != 1 && numValueOf.intValue() != 3) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJJIZ(List<? extends AbstractC664820Pvh> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        int iLJIJJ = this.c.LJIJJ();
        if (C0BP5.LIZ(Integer.valueOf(this.c.LJIILIIL()), Integer.valueOf(iLJIJJ))) {
            if (list.size() >= 2) {
                BaseMultiLinkWindowManager.LJJJI(this, LJIIJ(), 2);
                return;
            } else {
                BaseMultiLinkWindowManager.LJJJI(this, 0, 3);
                return;
            }
        }
        C315230CHe c315230CHe = C0C3A.LIZ;
        if (!C0C3A.LIZLLL(null, Integer.valueOf(iLJIJJ)) && !C0C3A.LJIIIZ(null, Integer.valueOf(iLJIJJ)) && !C0C3A.LJFF(null, Integer.valueOf(iLJIJJ))) {
            if (C0C3A.LIZIZ(null, Integer.valueOf(iLJIJJ))) {
                int iLJIIJ = LJIIJ();
                if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
                    if (list.size() > 1) {
                        BaseMultiLinkWindowManager.LJJJI(this, iLJIIJ, 2);
                        return;
                    } else {
                        BaseMultiLinkWindowManager.LJJJI(this, 0, 3);
                        return;
                    }
                }
                BaseMultiLinkWindowManager.LJJJI(this, iLJIIJ, 2);
                return;
            }
            if (C0C3A.LJI(null, Integer.valueOf(iLJIJJ))) {
                BaseMultiLinkWindowManager.LJJJI(this, LJIIJ(), 2);
                return;
            } else {
                BaseMultiLinkWindowManager.LJJJI(this, 0, 3);
                return;
            }
        }
        BaseMultiLinkWindowManager.LJJJI(this, LJIIJ(), 2);
    }

    public final EPointF LJJLIIIJJIZ(int i) {
        InterfaceC668390Q3m interfaceC668390Q3mI9;
        LinkMicRecyclerView recyclerView;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        float scaleX;
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        View hybridView = null;
        if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
            interfaceC668390Q3mI9 = interfaceC314510CEkDynamicService.i9();
        } else {
            interfaceC668390Q3mI9 = null;
        }
        if (BaseMultiLinkWindowManager.LJJII(interfaceC668390Q3mI9)) {
            if (interfaceC668390Q3mI9 != null) {
                hybridView = interfaceC668390Q3mI9.getHybridView();
            }
            if (hybridView instanceof LynxView) {
                View hybridView2 = interfaceC668390Q3mI9.getHybridView();
                Intrinsics.checkNotNull(hybridView2, "null cannot be cast to non-null type com.lynx.tasm.LynxView");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("micseat_container_");
                sb.append(i);
                View viewFindViewByName = ((LynxView) hybridView2).findViewByName(StringBuilderCache.release(sb));
                if (viewFindViewByName != null) {
                    scaleX = viewFindViewByName.getScaleX();
                } else {
                    scaleX = 1.0f;
                }
                View hybridView3 = interfaceC668390Q3mI9.getHybridView();
                Intrinsics.checkNotNull(hybridView3, "null cannot be cast to non-null type com.lynx.tasm.LynxView");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("micseat_guest_avatar_");
                sb2.append(i);
                View viewFindViewByName2 = ((LynxView) hybridView3).findViewByName(StringBuilderCache.release(sb2));
                if (C659340Pmr.LJIIIIZZ(viewFindViewByName2)) {
                    return C659340Pmr.LJFF(scaleX, viewFindViewByName);
                }
                return C659340Pmr.LJFF(scaleX, viewFindViewByName2);
            }
            return new EPointF(0.0f, 0.0f);
        }
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null && (recyclerView = abstractC665900PxR.getRecyclerView()) != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i)) != null) {
            return LJJLIIIJJI(this, viewHolderFindViewHolderForAdapterPosition.itemView);
        }
        return new EPointF();
    }

    public final void LJJZZI(final List<? extends AbstractC664820Pvh> list) {
        Path path;
        C664550PvG c664550PvG;
        Path path2;
        if (C0Q4F.LIZIZ()) {
            Path path3 = new Path();
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                AbstractC664820Pvh abstractC664820Pvh = (AbstractC664820Pvh) obj;
                if ((abstractC664820Pvh instanceof C664550PvG) && (c664550PvG = (C664550PvG) abstractC664820Pvh) != null) {
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge = c664550PvG.LJIIJ.LIZ;
                    if (iLinkPlayerInfoBridge.getUser() != null && C309430Bxq.LJIJ(Integer.valueOf(iLinkPlayerInfoBridge.getLinkType()))) {
                        C0Q7C c0q7c = this.l;
                        if (c0q7c != null) {
                            path2 = c0q7c.LIZ(0.0f, 0.0f, i);
                        } else {
                            path2 = new Path();
                        }
                        path3.addPath(path2);
                    }
                }
                i = i2;
            }
            if (this.c.LJIJJ() == 16 && C309430Bxq.LJJIII()) {
                int iLIZ = C651750Pac.LIZ(this.c.LJIJJ());
                C0Q7C c0q7c2 = this.l;
                if (c0q7c2 != null) {
                    path = c0q7c2.LIZ(0.0f, 0.0f, iLIZ);
                } else {
                    path = new Path();
                }
                path3.addPath(path);
            }
            C0Q70 c0q70 = this.k;
            if (c0q70 != null) {
                c0q70.LJII(path3);
            }
            C0QGB.LJJJI.getClass();
            C0QGB c0qgbLIZ = C0QGC.LIZ();
            if (c0qgbLIZ != null) {
                c0qgbLIZ.Ne(path3);
            }
        } else {
            TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: X.0Pwr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Path path4;
                    C664550PvG c664550PvG2;
                    Path path5;
                    Path path6 = new Path();
                    List<AbstractC664820Pvh> list2 = list;
                    CommonMultiLinkWindowManager commonMultiLinkWindowManager = this;
                    for (AbstractC664820Pvh abstractC664820Pvh2 : list2) {
                        if ((abstractC664820Pvh2 instanceof C664550PvG) && (c664550PvG2 = (C664550PvG) abstractC664820Pvh2) != null) {
                            ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = c664550PvG2.LJIIJ.LIZ;
                            if (iLinkPlayerInfoBridge2.getUser() != null && C309430Bxq.LJIJ(Integer.valueOf(iLinkPlayerInfoBridge2.getLinkType()))) {
                                int iLJIJ = commonMultiLinkWindowManager.LJIJ(iLinkPlayerInfoBridge2.getInteractId());
                                C0Q7C c0q7c3 = commonMultiLinkWindowManager.l;
                                if (c0q7c3 != null) {
                                    path5 = c0q7c3.LIZ(0.0f, 0.0f, iLJIJ);
                                } else {
                                    path5 = new Path();
                                }
                                path6.addPath(path5);
                            }
                        }
                    }
                    if (this.c.LJIJJ() == 16) {
                        this.getClass();
                        if (C309430Bxq.LJJIII()) {
                            int iLIZ2 = C651750Pac.LIZ(this.c.LJIJJ());
                            C0Q7C c0q7c4 = this.l;
                            if (c0q7c4 != null) {
                                path4 = c0q7c4.LIZ(0.0f, 0.0f, iLIZ2);
                            } else {
                                path4 = new Path();
                            }
                            path6.addPath(path4);
                        }
                    }
                    C0Q70 c0q702 = this.k;
                    if (c0q702 != null) {
                        c0q702.LJII(path6);
                    }
                    C0QGB.LJJJI.getClass();
                    C0QGB c0qgbLIZ2 = C0QGC.LIZ();
                    if (c0qgbLIZ2 != null) {
                        c0qgbLIZ2.Ne(path6);
                    }
                }
            });
        }
        if (C0Q6W.LLFF().getEnableClipPath()) {
            LJJZZIII(list);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0064 A[SYNTHETIC] */
    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C666790Pys> N(boolean r18) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager.N(boolean):java.util.List");
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public void onMessage(IMessage iMessage) {
        ILinkerChangeMediaInfoContent linkerChangeMediaInfoContent;
        ILinkmicMediaParam linkmicMediaParam;
        IUpdateMediaInfoNotify updateMediaInfoNotify;
        InterfaceC668390Q3m interfaceC668390Q3mI9;
        View viewGQ;
        View hybridView;
        View hybridView2;
        String idString;
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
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
                this.f5924J.LJ(iLinkMicDynamicEmojiMessage);
            }
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            View hybridView3 = null;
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
                    if (viewFindViewByName instanceof ViewGroup) {
                        SeatAnimManager seatAnimManager = this.K;
                        DynamicEmojiCoreInfo dynamicEmojiCoreMsg = IMessageConstructHelper.getDynamicEmojiCoreMsg(iLinkMicDynamicEmojiMessage);
                        Intrinsics.checkNotNullExpressionValue(dynamicEmojiCoreMsg, "getDynamicEmojiCoreMsg(...)");
                        C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070dec);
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
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x017e, code lost:
    
        if (r10 != false) goto L68;
     */
    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.InterfaceC666120Pxn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJLIIJ(X.C664550PvG r16) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager.LJJLIIJ(X.0PvG):void");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJJI(int i, int i2) {
        super.LJJI(i, i2);
    }

    @Override // X.InterfaceC1891990zE2
    public final EPointF Oe(int i, int i2) {
        return LJJLIIIJJIZ(i2);
    }

    @Override // X.InterfaceC1891990zE2
    public final int m9(int i, int i2) {
        return C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070dec);
    }

    @Override // X.C0QHG
    public EmojiSoundManager V0(String fromUid, String toUid) {
        Intrinsics.checkNotNullParameter(fromUid, "fromUid");
        Intrinsics.checkNotNullParameter(toUid, "toUid");
        return this.f5924J;
    }

    public final void LJJLJ(int i, boolean z) {
        ChatMatchViewModel chatMatchViewModel = (ChatMatchViewModel) C183P.LJ(ChatMatchViewModel.class, "ChatMatchWidget");
        if (chatMatchViewModel != null) {
            chatMatchViewModel.dl1(z);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new VideoTalkRoomApplyCancelDialog(this.a, this.f, i, false));
        }
    }

    public static EPointF LJJLIIIJJI(CommonMultiLinkWindowManager commonMultiLinkWindowManager, View view) {
        commonMultiLinkWindowManager.getClass();
        Rect rect = new Rect();
        if (view != null) {
            view.getGlobalVisibleRect(rect);
        }
        EPointF ePointF = new EPointF();
        ((PointF) ePointF).x = rect.centerX();
        ((PointF) ePointF).y = rect.centerY();
        return ePointF;
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public void LJJJJZ(int i, int i2) {
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        super.LJJJJZ(i, i2);
        if (C0Q4F.LIZIZ()) {
            WindowListHelper windowListHelper = this.q;
            if (windowListHelper != null && (behaviorSubject = windowListHelper.LJ) != null && (value = behaviorSubject.getValue()) != null) {
                LJJZZI(value);
                return;
            }
            return;
        }
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR == null) {
            return;
        }
        TimonTransmit.android_view_View_post(abstractC665900PxR, new Runnable() { // from class: X.0Px2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject2;
                List<AbstractC664820Pvh> value2;
                WindowListHelper windowListHelper2 = this.a.q;
                if (windowListHelper2 != null && (behaviorSubject2 = windowListHelper2.LJ) != null && (value2 = behaviorSubject2.getValue()) != null) {
                    this.a.LJJZZI(value2);
                }
            }
        });
    }

    @Override // X.InterfaceC1891990zE2
    public final EPointF k8(int i, int i2) {
        InterfaceC668390Q3m interfaceC668390Q3mI9;
        LinkMicRecyclerView recyclerView;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        float scaleX;
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        View hybridView = null;
        if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
            interfaceC668390Q3mI9 = interfaceC314510CEkDynamicService.i9();
        } else {
            interfaceC668390Q3mI9 = null;
        }
        if (BaseMultiLinkWindowManager.LJJII(interfaceC668390Q3mI9)) {
            if (interfaceC668390Q3mI9 != null) {
                hybridView = interfaceC668390Q3mI9.getHybridView();
            }
            if (hybridView instanceof LynxView) {
                View hybridView2 = interfaceC668390Q3mI9.getHybridView();
                Intrinsics.checkNotNull(hybridView2, "null cannot be cast to non-null type com.lynx.tasm.LynxView");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("micseat_container_");
                sb.append(i);
                View viewFindViewByName = ((LynxView) hybridView2).findViewByName(StringBuilderCache.release(sb));
                if (viewFindViewByName != null) {
                    scaleX = viewFindViewByName.getScaleX();
                } else {
                    scaleX = 1.0f;
                }
                View hybridView3 = interfaceC668390Q3mI9.getHybridView();
                Intrinsics.checkNotNull(hybridView3, "null cannot be cast to non-null type com.lynx.tasm.LynxView");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("micseat_guest_avatar_");
                sb2.append(i);
                View viewFindViewByName2 = ((LynxView) hybridView3).findViewByName(StringBuilderCache.release(sb2));
                if (C659340Pmr.LJIIIIZZ(viewFindViewByName2)) {
                    return C659340Pmr.LJFF(scaleX, viewFindViewByName);
                }
                return C659340Pmr.LJFF(scaleX, viewFindViewByName2);
            }
            return new EPointF(0.0f, 0.0f);
        }
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null && (recyclerView = abstractC665900PxR.getRecyclerView()) != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i)) != null) {
            return LJJLIIIJJI(this, viewHolderFindViewHolderForAdapterPosition.itemView);
        }
        return new EPointF();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public void onRoomRootViewTouchEvent(View view, MotionEvent motionEvent) {
        View view2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        List<C664340Puv> list;
        C664340Puv c664340Puv;
        ConstraintLayout.LayoutParams curRvLayoutParams;
        super.onRoomRootViewTouchEvent(view, motionEvent);
        int iLJIJJ = this.c.LJIJJ();
        int i6 = 0;
        if (iLJIJJ != 1 && iLJIJJ != 6 && iLJIJJ != 9 && iLJIJJ != 7 && iLJIJJ != 15) {
            C315230CHe c315230CHe = C0C3A.LIZ;
            if (!C0C3A.LJIIIZ(Integer.valueOf(this.c.LJIILIIL()), Integer.valueOf(this.c.LJIJJ()))) {
                return;
            }
        }
        if (view != null && motionEvent != null) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
            Integer numLJI = C309430Bxq.LJI();
            IRoom value = null;
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null) {
                value = room.getValue();
            }
            if (C668340Q3h.LJIIIIZZ(numLJI, 0, value)) {
                AbstractC665900PxR abstractC665900PxR = this.f5922m;
                if (abstractC665900PxR != null && (curRvLayoutParams = abstractC665900PxR.getCurRvLayoutParams()) != null) {
                    i = ((ViewGroup.MarginLayoutParams) curRvLayoutParams).topMargin;
                    i2 = ((ViewGroup.MarginLayoutParams) curRvLayoutParams).leftMargin;
                } else {
                    i = 0;
                    i2 = 0;
                }
                C667060PzJ c667060PzJ = this.c.LJIILL;
                if (c667060PzJ != null && (list = c667060PzJ.LIZLLL) != null && (c664340Puv = (C664340Puv) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                    i3 = c664340Puv.LIZJ;
                    i4 = c664340Puv.LIZLLL;
                    i5 = c664340Puv.LJ;
                    i6 = c664340Puv.LJFF;
                } else {
                    i3 = 0;
                    i4 = 0;
                    i5 = 0;
                }
                int i7 = i2 + i3;
                int iLJJII = i + i4 + C1621630sBy.LJJII();
                if (((int) motionEvent.getRawX()) > i7 && ((int) motionEvent.getRawX()) < i7 + i5 && ((int) motionEvent.getRawY()) > iLJJII && ((int) motionEvent.getRawY()) < iLJJII + i6) {
                    this.R.onTouchEvent(motionEvent);
                    return;
                }
                return;
            }
            AbstractC665900PxR abstractC665900PxR2 = this.f5922m;
            if (abstractC665900PxR2 == null) {
                return;
            }
            LinkMicRecyclerView recyclerView = abstractC665900PxR2.getRecyclerView();
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(0);
            }
            if (!(viewHolderFindViewHolderForAdapterPosition instanceof C664180Puf) || (view2 = viewHolderFindViewHolderForAdapterPosition.itemView) == null) {
                return;
            }
            if (motionEvent.getAction() == 0 && this.Q.isEmpty()) {
                view2.getGlobalVisibleRect(this.Q);
            }
            if (!this.Q.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                return;
            }
            this.R.onTouchEvent(motionEvent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c4  */
    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void v(kotlin.Pair r5, kotlin.Pair r6, boolean r7) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager.v(kotlin.Pair, kotlin.Pair, boolean):void");
    }

    @Override // X.InterfaceC1891990zE2
    public final EPointF j3(int i, int i2, EPointF startPoint, EPointF endPoint) {
        Intrinsics.checkNotNullParameter(startPoint, "startPoint");
        Intrinsics.checkNotNullParameter(endPoint, "endPoint");
        EPointF ePointF = new EPointF();
        float f = ((PointF) startPoint).x;
        float f2 = ((PointF) endPoint).x;
        boolean z = true;
        if (f == f2) {
            ((PointF) ePointF).x = f;
            ((PointF) ePointF).y = (((PointF) startPoint).y + ((PointF) endPoint).y) / 2.0f;
            return ePointF;
        }
        float f3 = ((PointF) startPoint).y;
        if (f3 != ((PointF) endPoint).y) {
            z = false;
        }
        if (z) {
            ((PointF) ePointF).x = (f + f2) / 2;
            ((PointF) ePointF).y = f3 - (Math.abs(((PointF) endPoint).x - ((PointF) startPoint).x) / 3.0f);
            return ePointF;
        }
        float f4 = 2;
        ((PointF) ePointF).x = ((f2 + f) / f4) + C1621630sBy.LIZIZ(45.0f);
        ((PointF) ePointF).y = ((((PointF) endPoint).y + ((PointF) startPoint).y) / f4) - C1621630sBy.LIZIZ(35.0f);
        return ePointF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonMultiLinkWindowManager(Context context, ConstraintLayout containerView, LinkWindowLayoutConfig layoutConfig, C0CCV c0ccv, C0CHZ dataMergeCenter, DataCenter dataCenter, C0CFM callBack, LifecycleOwner lifecycleOwner, View interactEmojiLayout, GLSurfaceView renderContainer, InterfaceC639450Ovs interfaceC639450Ovs, C0C8C c0c8c) {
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
        this.f5924J = new EmojiSoundManager(context, this.w, interfaceC639450Ovs);
        this.K = new SeatAnimManager(layoutConfig.LJIIJ());
        this.f5925O = new C664450Pv6(dataMergeCenter, layoutConfig, c0c8c);
        this.Q = new Rect();
        this.R = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.0PxL
            public long a;
            public final long b = ((Number) C0Q6W.L3.getValue(null, C0Q6W.LIZ[476])).longValue();

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a = SystemClock.elapsedRealtime();
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                List<AbstractC664820Pvh> value;
                BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
                C664550PvG c664550PvG;
                Intrinsics.checkNotNullParameter(e, "e");
                if (SystemClock.elapsedRealtime() - this.a < this.b) {
                    return false;
                }
                CommonMultiLinkWindowManager commonMultiLinkWindowManager = this.c;
                AbstractC665900PxR abstractC665900PxR = commonMultiLinkWindowManager.f5922m;
                AbstractC664820Pvh abstractC664820Pvh = null;
                if (abstractC665900PxR == null || (value = abstractC665900PxR.getDataList()) == null) {
                    WindowListHelper windowListHelper = commonMultiLinkWindowManager.q;
                    if (windowListHelper != null && (behaviorSubject = windowListHelper.LJ) != null) {
                        value = behaviorSubject.getValue();
                    } else {
                        value = null;
                    }
                }
                if (C311760C3v.LIZIZ(value)) {
                    if (value != null) {
                        abstractC664820Pvh = value.get(0);
                    }
                    if ((abstractC664820Pvh instanceof C664300Pur) && (c664550PvG = (C664550PvG) abstractC664820Pvh) != null) {
                        commonMultiLinkWindowManager.LJJLIIJ(c664550PvG);
                    }
                }
                return false;
            }
        });
    }
}
