package com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm;

import O.O;
import X.AbstractC658860Pm5;
import X.AbstractC658900Pm9;
import X.AbstractC664820Pvh;
import X.C05F3;
import X.C061G;
import X.C0C7H;
import X.C0CCM;
import X.C0CCT;
import X.C0CI6;
import X.C0PV5;
import X.C0PWP;
import X.C0Q1T;
import X.C0Q6W;
import X.C0Q6Y;
import X.C0Q7B;
import X.C1587250rIW;
import X.C1593530rSe;
import X.C1621630sBy;
import X.C2238731Cd2;
import X.C282380AvJ;
import X.C307120Bu7;
import X.C307130Bu8;
import X.C309360Bxj;
import X.C313870CBy;
import X.C314500CEj;
import X.C649690PTo;
import X.C650050PUy;
import X.C651280PZr;
import X.C651560PaJ;
import X.C654480Pf1;
import X.C658220Pl3;
import X.C658230Pl4;
import X.C658700Plp;
import X.C659270Pmk;
import X.C659310Pmo;
import X.C664550PvG;
import X.C668970Q5s;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1591810rPs;
import X.InterfaceC1891990zE2;
import X.InterfaceC311130C1k;
import X.InterfaceC314030CCo;
import X.InterfaceC639450Ovs;
import X.InterfaceC649360PSh;
import X.InterfaceC649980PUr;
import X.InterfaceC654430Pew;
import X.InterfaceC657900PkX;
import X.InterfaceC663270PtC;
import X.InterfaceC671650QGa;
import X.RunnableC651290PZs;
import X.ViewOnClickListenerC311400C2l;
import Y.AConsumerS102S0100000_15;
import Y.ASListenerS5S0000000_15;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.opengl.GLSurfaceView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.gl.core.RenderConstKt;
import com.bytedance.android.live.core.gl.core.scene.Scene;
import com.bytedance.android.live.core.gl.layer.AnimationLayer;
import com.bytedance.android.live.core.gl.layer.AnimationLayers;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.ViewOutlineProviderUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.SeatAnimManager;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.SeatAnimTaskState;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.KtvSeatAnimationView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.LinkSucAnimationView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.SeatAnimationView;
import com.bytedance.android.live.liveinteract.multianchor.model.MicDress;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfo;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.seatanim.SeatAnimEngineWrapper;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.MicPosTagInfo;
import com.bytedance.android.live.liveinteract.pre.VerticalNitaInflate;
import com.bytedance.android.live.liveinteract.utils.EPointF;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.android.live.liveinteract.view.MicSeatSponsorView;
import com.bytedance.android.live.liveinteract.voicechat.emoji.sound.EmojiSoundManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.BusinessDegradeStrategy;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.bl.MessageConstructHelperKt;
import com.bytedance.android.livesdk.chatroom.ui.DynamicEmojiView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.common.AnchorPauseTipsView;
import com.bytedance.android.livesdk.config.KtvAudioVolumeAnimConfig;
import com.bytedance.android.livesdk.interact.VolumeAnimUtils;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.KtvRoomUserLabel;
import com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.KtvLinkSeatListView;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.KtvRoomSeatDataDispatcher;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.adapter.KtvRoomSeatListAdapter;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.theme.KtvThemeControl;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.video.KtvVideoRegionController;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvInteractElementWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvStageWidget;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveThemeKt;
import com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public class KtvRoomViewManager implements C0CCT, InterfaceC1891990zE2, InterfaceC649980PUr, InterfaceC654430Pew {
    public RecyclerView A;
    public RecyclerView B;
    public View C;
    public FrameLayout D;
    public TextView E;
    public ImageView F;
    public TextView G;
    public View H;
    public final C654480Pf1 H0;
    public VolumeAnimUtils I;

    /* renamed from: J, reason: collision with root package name */
    public final FrameLayout f6735J;
    public Function2<? super Boolean, ? super Long, Unit> K;
    public final String L;
    public InterfaceC649360PSh L0;
    public LinearLayoutManager M;
    public final LinearLayoutManager N;

    /* renamed from: O, reason: collision with root package name */
    public final KtvRoomSeatManager f6736O;
    public int P;
    public final Pair<String, Long> P0;
    public final KtvThemeControl Q;
    public final C658230Pl4 R;
    public final View S;
    public ViewGroup T;
    public final CompositeDisposable U;
    public List<AbstractC664820Pvh> V;
    public final C651560PaJ V0;
    public KtvInteractElementWidget W;

    /* renamed from: X, reason: collision with root package name */
    public IVoiceLiveTheme f6737X;

    /* renamed from: Y, reason: collision with root package name */
    public LinkPlayerInfo f6738Y;
    public C664550PvG Z;
    public final Context a;
    public final ViewGroup b;
    public int b1;
    public final C0PV5 c;
    public final Function0<WidgetManager> d;
    public final InterfaceC639450Ovs e;
    public final KtvContext f;
    public final GLSurfaceView g;
    public final String g1;
    public final KtvRoomSeatDataDispatcher h;
    public boolean i;
    public final Lazy j;
    public final Disposable k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final ViewGroup f6739m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final KtvAudioVolumeAnimConfig p1;
    public final FrameLayout q;
    public InterfaceC657900PkX r;
    public Widget s;

    /* renamed from: t, reason: collision with root package name */
    public KtvLinkSeatListView f6740t;
    public HSImageView u;
    public final int[] u1;
    public AnchorPauseTipsView v;
    public final int[] v1;
    public HSImageView w;
    public View x;
    public final EPointF x1;
    public ViewGroup y;
    public SeatAnimationView z;

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ boolean D6(int i) {
        return true;
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ ArrayList K5(int i) {
        return null;
    }

    @Override // X.C0CCT
    public void LJLLLL(Bitmap bitmap) {
    }

    @Override // X.C0CCT
    public void LJZ(boolean z) {
    }

    @Override // X.C0CCT
    public final void LLFFF() {
    }

    @Override // X.InterfaceC649980PUr
    public final void O10() {
    }

    @Override // X.InterfaceC649980PUr
    public final void Q70() {
    }

    @Override // X.InterfaceC1891990zE2
    public final /* synthetic */ boolean Qb(int i) {
        return true;
    }

    @Override // X.InterfaceC649980PUr
    public final void gp0() {
    }

    @Override // X.InterfaceC1891990zE2
    public final boolean md() {
        return true;
    }

    public void sU0() {
    }

    @Override // X.InterfaceC1891990zE2
    public final ArrayList z9(int i, float f) {
        return null;
    }

    @Override // X.InterfaceC1891990zE2
    public final FrameLayout I4() {
        return this.q;
    }

    @Override // X.InterfaceC654430Pew
    public final Function2<Boolean, Long, Unit> getOneDrawCallback() {
        return this.K;
    }

    @Override // X.InterfaceC654460Pez
    public final String getTypeName() {
        return this.L;
    }

    @Override // X.C0CCT
    public final void LJLLJ() {
        List<AbstractC664820Pvh> list = this.V;
        if (list != null) {
            LJIJ(list);
        }
    }

    @Override // X.C0CCT
    public final void onResume() {
        KtvInteractElementWidget ktvInteractElementWidget = this.W;
        if (ktvInteractElementWidget != null) {
            ktvInteractElementWidget.onResume();
        }
    }

    public final WidgetManager LJIIIIZZ() {
        return this.d.invoke();
    }

    @Override // X.InterfaceC1891990zE2
    public final AnimationLayers Eg() {
        Scene scene;
        GLSurfaceView gLSurfaceView = this.g;
        if (gLSurfaceView != null) {
            scene = RenderConstKt.getScene(gLSurfaceView);
        } else {
            scene = null;
        }
        return new AnimationLayers(null, new AnimationLayer(gLSurfaceView, scene), null, 5, null);
    }

    public final boolean LIZ() {
        Lazy lazy = KtvCommonSettingHelper.LIZ;
        return KtvCommonSettingHelper.LIZ(this.c.getRoomEntity().getAnchorAbMap());
    }

    public final int LJII() {
        int height;
        int[] iArr = new int[2];
        RecyclerView recyclerView = this.A;
        if (recyclerView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(recyclerView, iArr);
        }
        int i = iArr[1];
        RecyclerView recyclerView2 = this.A;
        if (recyclerView2 != null) {
            height = recyclerView2.getHeight();
        } else {
            height = 0;
        }
        return i + (height / 2);
    }

    public void Oe0() {
        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).addBusinessDegradeStrategy((BusinessDegradeStrategy) this.j.getValue());
    }

    public final LinkPlayerInfo LIZJ() {
        ILinkUserInfo iLinkUserInfoZ;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        if (this.f6738Y == null) {
            InterfaceC314030CCo.LJIIIZ.getClass();
            InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
            LinkPlayerInfo linkPlayerInfo = null;
            if (interfaceC314030CCoLIZ != null && (linkUserInfoCenter = interfaceC314030CCoLIZ.getLinkUserInfoCenter()) != null) {
                iLinkUserInfoZ = linkUserInfoCenter.z(this.l, "");
            } else {
                iLinkUserInfoZ = null;
            }
            if (iLinkUserInfoZ instanceof LinkPlayerInfo) {
                linkPlayerInfo = (LinkPlayerInfo) iLinkUserInfoZ;
            }
            this.f6738Y = linkPlayerInfo;
        }
        return this.f6738Y;
    }

    public final EPointF LJI() {
        RecyclerView recyclerView = this.A;
        if (recyclerView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(recyclerView, this.v1);
        }
        int width = 0;
        int i = this.v1[0];
        RecyclerView recyclerView2 = this.A;
        if (recyclerView2 != null) {
            width = recyclerView2.getWidth();
        }
        return new EPointF(i + width + C1621630sBy.LIZJ(34.0f), LJII(), 4);
    }

    public final boolean LJIIIZ() {
        MicPosTagInfo micPosTagInfo;
        String positionTagName;
        MicPosTagInfo micPosTagInfo2;
        LinkPlayerInfo linkPlayerInfoLIZJ = LIZJ();
        if (linkPlayerInfoLIZJ != null && (micPosTagInfo = linkPlayerInfoLIZJ.micPosTagInfo) != null && micPosTagInfo.getTagTypeId() > 0) {
            LinkPlayerInfo linkPlayerInfoLIZJ2 = LIZJ();
            if (linkPlayerInfoLIZJ2 != null && (micPosTagInfo2 = linkPlayerInfoLIZJ2.micPosTagInfo) != null) {
                positionTagName = micPosTagInfo2.getPositionTagName();
            } else {
                positionTagName = null;
            }
            if (!TextUtils.isEmpty(positionTagName)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIILJJIL() {
        LinkPlayerInfo linkPlayerInfoLIZJ = LIZJ();
        if (linkPlayerInfoLIZJ != null && linkPlayerInfoLIZJ.hasSpecialRadioEffect()) {
            LIZIZ();
            return;
        }
        HSImageView hSImageView = this.w;
        if (hSImageView != null) {
            hSImageView.setController(null);
        }
        HSImageView hSImageView2 = this.w;
        if (hSImageView2 != null) {
            hSImageView2.setVisibility(4);
        }
    }

    @Override // X.C0CCT
    public final int LJZL() {
        int itemCount;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
        if (ktvRoomSeatManager != null) {
            RecyclerView recyclerView = this.A;
            KtvRoomSeatListAdapter ktvRoomSeatListAdapter = ktvRoomSeatManager.LJIIIZ;
            int i = 0;
            if (ktvRoomSeatListAdapter != null && (itemCount = ktvRoomSeatListAdapter.getItemCount()) > 0) {
                while (true) {
                    if (recyclerView != null) {
                        viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                    } else {
                        viewHolderFindViewHolderForAdapterPosition = null;
                    }
                    if (viewHolderFindViewHolderForAdapterPosition instanceof C659310Pmo) {
                        return i;
                    }
                    if (i == itemCount) {
                        break;
                    }
                    i++;
                }
            }
        }
        return -1;
    }

    @Override // X.C0CCT
    public final void LLD() {
        KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
        if (ktvRoomSeatManager != null) {
            SeatAnimEngineWrapper seatAnimEngineWrapper = ktvRoomSeatManager.LJI;
            if (seatAnimEngineWrapper != null) {
                seatAnimEngineWrapper.LIZIZ();
            }
            DataCenter dataCenterLIZ = ktvRoomSeatManager.LIZJ.LIZ();
            if (dataCenterLIZ != null) {
                SeatAnimEngineWrapper seatAnimEngineWrapper2 = new SeatAnimEngineWrapper(9, dataCenterLIZ, ktvRoomSeatManager.LIZIZ, ktvRoomSeatManager.LJ);
                ktvRoomSeatManager.LJI = seatAnimEngineWrapper2;
                seatAnimEngineWrapper2.LIZ();
            }
        }
    }

    @Override // X.C0CCT
    public final void clear() {
        KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
        if (ktvRoomSeatManager != null) {
            ktvRoomSeatManager.LJIILJJIL.LIZLLL = null;
            if (KtvSettingHelper.LJIJ()) {
                ktvRoomSeatManager.LJIILJJIL.LJIIJ(true);
            }
        }
        KtvThemeControl ktvThemeControl = this.Q;
        if (ktvThemeControl != null) {
            ktvThemeControl.LJI.dispose();
            ktvThemeControl.LJI = new CompositeDisposable();
            TimonTransmit.android_view_View_removeCallbacks(ktvThemeControl.LIZIZ, ktvThemeControl.LJIIJ);
        }
        InterfaceC649360PSh interfaceC649360PSh = this.L0;
        if (interfaceC649360PSh != null) {
            interfaceC649360PSh.M61(this.V0);
        }
        this.U.clear();
    }

    public void LJIIJJI() {
        ViewGroup viewGroup;
        KtvStageWidget ktvStageWidget = new KtvStageWidget(this.f, this.c);
        this.r = ktvStageWidget;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f6739m, R.id.n24);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            viewGroup = null;
        }
        this.T = viewGroup;
        if (viewGroup != null) {
            UtilityKotlinExtentionsKt.LJIL(viewGroup);
        }
        this.s = ktvStageWidget;
        boolean z = !((Boolean) C668970Q5s.LLII.getValue(null, C668970Q5s.LIZ[107])).booleanValue();
        WidgetManager widgetManagerLJIIIIZZ = LJIIIIZZ();
        if (widgetManagerLJIIIIZZ != null) {
            widgetManagerLJIIIIZZ.load(R.id.n24, this.s, z);
        }
        KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
        if (ktvRoomSeatManager != null) {
            ktvRoomSeatManager.LJIILJJIL.LIZLLL = ktvStageWidget;
        }
        LJIILLIIL(this);
    }

    public void LJIIL() {
        KtvContext ktvContextLJI;
        this.L0 = this.f.ol1().getValue();
        if (KtvSettingHelper.LJIJ()) {
            ktvContextLJI = this.f;
        } else {
            KtvContext.L1.getClass();
            ktvContextLJI = C0PWP.LJI();
        }
        RxUtilKt.LIZIZ(ktvContextLJI.ol1().onValueChanged().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 587), 259)), this.U);
        InterfaceC649360PSh interfaceC649360PSh = this.L0;
        if (interfaceC649360PSh != null) {
            interfaceC649360PSh.oZ0(CollectionsKt__CollectionsKt.arrayListOf("state"), this.V0, false);
        }
    }

    @Override // X.C0CCT
    public final void end() {
        View selfView;
        View selfView2;
        KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
        if (ktvRoomSeatManager != null) {
            SeatAnimEngineWrapper seatAnimEngineWrapper = ktvRoomSeatManager.LJI;
            if (seatAnimEngineWrapper != null) {
                seatAnimEngineWrapper.LIZIZ();
            }
            if (ktvRoomSeatManager.LJII != null) {
                C307130Bu8.e.getClass();
                InterfaceC311130C1k interfaceC311130C1kLIZLLL = C307120Bu7.LIZLLL();
                if (interfaceC311130C1kLIZLLL != null) {
                    interfaceC311130C1kLIZLLL.W8(null);
                }
            }
            if (!ktvRoomSeatManager.LJIIZILJ.isDisposed()) {
                ktvRoomSeatManager.LJIIZILJ.dispose();
            }
            KtvVideoRegionController ktvVideoRegionController = ktvRoomSeatManager.LJIILJJIL;
            IRenderView iRenderView = ktvVideoRegionController.LJ;
            if (iRenderView != null && (selfView2 = iRenderView.getSelfView()) != null) {
                selfView2.removeOnAttachStateChangeListener(ktvVideoRegionController.LJIILJJIL);
            }
            IRenderView iRenderView2 = ktvVideoRegionController.LJ;
            if (iRenderView2 != null && (selfView = iRenderView2.getSelfView()) != null) {
                selfView.removeOnLayoutChangeListener(ktvVideoRegionController.LJIILLIIL);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ() {
        LinkPlayerInfo linkPlayerInfoLIZJ;
        MicDress micDress;
        MicDress.VoiceWave voiceWave;
        IImageModel iImageModel;
        List<String> urls;
        String str;
        AnimatedDrawable2 animatedDrawable2;
        DraweeController controller;
        String str2;
        MicDress micDress2;
        MicDress.VoiceWave voiceWave2;
        LinkPlayerInfo linkPlayerInfoLIZJ2 = LIZJ();
        if (linkPlayerInfoLIZJ2 != null && linkPlayerInfoLIZJ2.hasSpecialRadioEffect()) {
            if (!this.i) {
                String str3 = this.l;
                LinkPlayerInfo linkPlayerInfoLIZJ3 = LIZJ();
                if (linkPlayerInfoLIZJ3 == null || (micDress2 = linkPlayerInfoLIZJ3.micDress) == null || (voiceWave2 = micDress2.voiceWave) == null || (str2 = voiceWave2.dressId) == null) {
                    str2 = "";
                }
                if (C282380AvJ.LIZ() == 9) {
                    HashMap map = new HashMap();
                    Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
                    if (num != null && num.intValue() == 2) {
                        if (this.c.isAnchor()) {
                            map.put("user_type", "anchor");
                        } else {
                            map.put("user_type", "guest");
                        }
                    } else {
                        map.put("user_type", "user");
                    }
                    str3.toString();
                    map.put("to_user_id", str3);
                    map.put("decorate_type", "voice_wave");
                    map.put("decorate_id", str2);
                    MiddlewareLiveLogger.inst().sendLog("livesdk_guest_head_decorate_show", map, IRoom.class);
                    this.i = true;
                }
            }
            HSImageView hSImageView = this.w;
            Animatable animatable = null;
            if ((hSImageView == null || hSImageView.getController() == null) && (linkPlayerInfoLIZJ = LIZJ()) != null && (micDress = linkPlayerInfoLIZJ.micDress) != null && (voiceWave = micDress.voiceWave) != null && (iImageModel = voiceWave.mediumImg) != null && (urls = iImageModel.getUrls()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(urls, 0)) != null) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(str));
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                HSImageView hSImageView2 = this.w;
                if (hSImageView2 != null) {
                    hSImageView2.setController(abstractDraweeControllerBuild);
                }
            }
            HSImageView hSImageView3 = this.w;
            if (hSImageView3 != null && (controller = hSImageView3.getController()) != null) {
                animatable = controller.getAnimatable();
            }
            if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                HSImageView hSImageView4 = this.w;
                if (hSImageView4 != null) {
                    hSImageView4.setVisibility(0);
                }
                animatedDrawable2.stop();
                animatedDrawable2.jumpToFrame(1);
            }
        }
    }

    @Override // X.C0CCT
    public final void LLFZ() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        ArrayList arrayList;
        Widget.WidgetCallback widgetCallback;
        WidgetManager widgetManagerLJIIIIZZ;
        Widget.WidgetCallback widgetCallback2;
        WidgetManager widgetManagerLJIIIIZZ2;
        InterfaceC671650QGa interactAnimationService;
        InterfaceC671650QGa interactAnimationService2;
        this.b.setVisibility(8);
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interactAnimationService2 = iInteractService.getInteractAnimationService()) != null) {
            interactAnimationService2.LIZLLL(2);
        }
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 != null && (interactAnimationService = iInteractService2.getInteractAnimationService()) != null) {
            interactAnimationService.LIZLLL(1);
        }
        Widget widget = this.s;
        if (widget != null && (((widgetCallback2 = widget.widgetCallback) != null && (widgetManagerLJIIIIZZ2 = widgetCallback2.getWidgetManager()) != null) || (widgetManagerLJIIIIZZ2 = LJIIIIZZ()) != null)) {
            widgetManagerLJIIIIZZ2.unload(widget);
        }
        KtvInteractElementWidget ktvInteractElementWidget = this.W;
        if (ktvInteractElementWidget != null && (((widgetCallback = ktvInteractElementWidget.widgetCallback) != null && (widgetManagerLJIIIIZZ = widgetCallback.getWidgetManager()) != null) || (widgetManagerLJIIIIZZ = LJIIIIZZ()) != null)) {
            widgetManagerLJIIIIZZ.unload(ktvInteractElementWidget);
        }
        this.W = null;
        ViewGroup viewGroup = this.y;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        this.i = false;
        this.r = null;
        this.s = null;
        ViewGroup viewGroup2 = this.T;
        if (viewGroup2 != null) {
            try {
                Field declaredField = viewGroup2.getClass().getDeclaredField("mMatchParentChildren");
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(viewGroup2);
                    if ((obj instanceof ArrayList) && (arrayList = (ArrayList) obj) != null) {
                        arrayList.clear();
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv23.uti.ktv24", "clefralaymatpar4chi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public void LJIIJ() {
        HSImageView hSImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        AnchorPauseTipsView anchorPauseTipsView;
        HSImageView hSImageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup;
        FrameLayout frameLayout;
        TextView textView;
        ImageView imageView;
        TextView textView2;
        SeatAnimationView seatAnimationView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ViewGroup viewGroup2;
        KtvLinkSeatListView ktvLinkSeatListView = (KtvLinkSeatListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.n3c);
        this.f6740t = ktvLinkSeatListView;
        if (ktvLinkSeatListView != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(ktvLinkSeatListView, R.id.nxy);
        } else {
            hSImageView = null;
        }
        this.u = hSImageView;
        if (hSImageView != null) {
            hSImageView.setImportantForAccessibility(2);
        }
        KtvLinkSeatListView ktvLinkSeatListView2 = this.f6740t;
        if (ktvLinkSeatListView2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(ktvLinkSeatListView2, R.id.nxz);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.H = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LiveAccessibilityHelper.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C1621630sBy.LJJIII(R.string.__res_0x7f119e4e));
        View view = this.H;
        if (view != null) {
            view.setClickable(true);
        }
        KtvLinkSeatListView ktvLinkSeatListView3 = this.f6740t;
        if (ktvLinkSeatListView3 != null) {
            anchorPauseTipsView = (AnchorPauseTipsView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(ktvLinkSeatListView3, R.id.om0);
        } else {
            anchorPauseTipsView = null;
        }
        this.v = anchorPauseTipsView;
        KtvLinkSeatListView ktvLinkSeatListView4 = this.f6740t;
        if (ktvLinkSeatListView4 != null) {
            hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(ktvLinkSeatListView4, R.id.nx1);
        } else {
            hSImageView2 = null;
        }
        this.w = hSImageView2;
        KtvLinkSeatListView ktvLinkSeatListView5 = this.f6740t;
        if (ktvLinkSeatListView5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(ktvLinkSeatListView5, R.id.nx6);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.x = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        KtvLinkSeatListView ktvLinkSeatListView6 = this.f6740t;
        if (ktvLinkSeatListView6 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(ktvLinkSeatListView6, R.id.nx5);
        } else {
            viewGroup = null;
        }
        this.y = viewGroup;
        KtvLinkSeatListView ktvLinkSeatListView7 = this.f6740t;
        if (ktvLinkSeatListView7 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(ktvLinkSeatListView7, R.id.nx4);
        } else {
            frameLayout = null;
        }
        this.D = frameLayout;
        KtvLinkSeatListView ktvLinkSeatListView8 = this.f6740t;
        if (ktvLinkSeatListView8 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(ktvLinkSeatListView8, R.id.nx7);
        } else {
            textView = null;
        }
        this.E = textView;
        if (textView != null) {
            textView.setImportantForAccessibility(2);
        }
        KtvLinkSeatListView ktvLinkSeatListView9 = this.f6740t;
        if (ktvLinkSeatListView9 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(ktvLinkSeatListView9, R.id.nx3);
        } else {
            imageView = null;
        }
        this.F = imageView;
        KtvLinkSeatListView ktvLinkSeatListView10 = this.f6740t;
        if (ktvLinkSeatListView10 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(ktvLinkSeatListView10, R.id.n20);
        } else {
            textView2 = null;
        }
        this.G = textView2;
        SeatAnimationView seatAnimationView2 = this.z;
        if (seatAnimationView2 == null || ((viewGroup2 = this.y) != null && viewGroup2.indexOfChild(seatAnimationView2) == -1)) {
            KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
            if (ktvRoomSeatManager != null && (seatAnimationView = ktvRoomSeatManager.LJIIIIZZ) != null) {
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                ViewGroup viewGroup3 = this.y;
                if (viewGroup3 != null) {
                    viewGroup3.addView(seatAnimationView, layoutParams);
                }
            } else {
                seatAnimationView = null;
            }
            this.z = seatAnimationView;
        }
        if (((Boolean) C668970Q5s.LLLLILI.getValue(null, C668970Q5s.LIZ[185])).booleanValue()) {
            HSImageView hSImageView3 = this.u;
            if (hSImageView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView3, new ViewOnClickListenerC311400C2l(this.c.getDataCenter(), LIZJ(), this.l));
            }
        } else {
            HSImageView hSImageView4 = this.u;
            if (hSImageView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView4, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 591)));
            }
        }
        KtvLinkSeatListView ktvLinkSeatListView11 = this.f6740t;
        if (ktvLinkSeatListView11 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(ktvLinkSeatListView11, R.id.divider);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.C = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        KtvLinkSeatListView ktvLinkSeatListView12 = this.f6740t;
        if (ktvLinkSeatListView12 != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(ktvLinkSeatListView12, R.id.n0o);
        } else {
            recyclerView = null;
        }
        this.B = recyclerView;
        if (recyclerView != null) {
            recyclerView.setItemAnimator(null);
        }
        RecyclerView recyclerView3 = this.B;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(this.N);
        }
        KtvLinkSeatListView ktvLinkSeatListView13 = this.f6740t;
        if (ktvLinkSeatListView13 != null) {
            recyclerView2 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(ktvLinkSeatListView13, R.id.n2__res_0x7f0a5e12);
        } else {
            recyclerView2 = null;
        }
        this.A = recyclerView2;
        RecyclerView recyclerView4 = this.A;
        if (recyclerView4 != null) {
            C2238731Cd2.LIZ(recyclerView4, new ALambdaS846S0100000_15(this, 432));
        }
        RecyclerView recyclerView5 = this.A;
        if (recyclerView5 != null) {
            recyclerView5.setItemAnimator(null);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.a, 0, false);
        this.M = linearLayoutManager;
        RecyclerView recyclerView6 = this.A;
        if (recyclerView6 != null) {
            recyclerView6.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView7 = this.A;
        if (recyclerView7 != null) {
            recyclerView7.addOnScrollListener(new ASListenerS5S0000000_15(1));
        }
        AnchorPauseTipsView anchorPauseTipsView2 = this.v;
        if (anchorPauseTipsView2 != null) {
            anchorPauseTipsView2.E1();
            anchorPauseTipsView2.H1(6.0f, R.drawable.__res_0x7f086ce8, true);
            ViewOutlineProviderUtils.roundCorner(anchorPauseTipsView2, anchorPauseTipsView2.getLayoutParams().width / 2);
        }
        this.I = new VolumeAnimUtils(this.w);
    }

    public final void LJIILL() {
        KtvRoomUserLabel userKtvRoomLabel;
        int i;
        CharSequence text;
        TextView textView;
        CharSequence text2;
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        CharSequence text3 = null;
        if (iKtvService != null) {
            String str = this.l;
            str.toString();
            userKtvRoomLabel = iKtvService.getUserKtvRoomLabel(str);
        } else {
            userKtvRoomLabel = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchor label = ");
        sb.append(userKtvRoomLabel);
        ALogger.d("ktv_label", StringBuilderCache.release(sb));
        if (userKtvRoomLabel == null) {
            i = -1;
        } else {
            i = C651280PZr.LIZ[userKtvRoomLabel.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a2ca);
                    TextView textView2 = this.E;
                    if (textView2 != null) {
                        text2 = textView2.getText();
                    } else {
                        text2 = null;
                    }
                    if (!TextUtils.equals(strLJJIII, text2)) {
                        FrameLayout frameLayout = this.D;
                        if (frameLayout != null) {
                            UtilityKotlinExtentionsKt.LJIJI(frameLayout);
                        }
                        LJIIZILJ();
                    }
                } else if (LJIIIZ()) {
                    FrameLayout frameLayout2 = this.D;
                    if (frameLayout2 != null) {
                        UtilityKotlinExtentionsKt.LJIJI(frameLayout2);
                    }
                    LJIIZILJ();
                } else {
                    FrameLayout frameLayout3 = this.D;
                    if (frameLayout3 != null) {
                        UtilityKotlinExtentionsKt.LJIL(frameLayout3);
                    }
                    ImageView imageView = this.F;
                    if (imageView != null) {
                        UtilityKotlinExtentionsKt.LJIJI(imageView);
                    }
                    TextView textView3 = this.E;
                    if (textView3 != null) {
                        UtilityKotlinExtentionsKt.LJIL(textView3);
                    }
                    TextView textView4 = this.E;
                    if (textView4 != null) {
                        textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a2cb));
                    }
                    TextView textView5 = this.G;
                    if (textView5 != null) {
                        UtilityKotlinExtentionsKt.LJIJI(textView5);
                    }
                }
            } else if (LJIIIZ()) {
                FrameLayout frameLayout4 = this.D;
                if (frameLayout4 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(frameLayout4);
                }
                LJIIZILJ();
            } else {
                FrameLayout frameLayout5 = this.D;
                if (frameLayout5 != null) {
                    UtilityKotlinExtentionsKt.LJIL(frameLayout5);
                }
                ImageView imageView2 = this.F;
                if (imageView2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(imageView2);
                }
                TextView textView6 = this.E;
                if (textView6 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView6);
                }
                TextView textView7 = this.G;
                if (textView7 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView7);
                }
            }
        } else {
            FrameLayout frameLayout6 = this.D;
            if (frameLayout6 != null) {
                UtilityKotlinExtentionsKt.LJIL(frameLayout6);
            }
            ImageView imageView3 = this.F;
            if (imageView3 != null) {
                UtilityKotlinExtentionsKt.LJIJI(imageView3);
            }
            TextView textView8 = this.E;
            if (textView8 != null) {
                UtilityKotlinExtentionsKt.LJIL(textView8);
            }
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a2cc);
            if (strLJJIII2 != null) {
                TextView textView9 = this.E;
                if (textView9 != null) {
                    text = textView9.getText();
                } else {
                    text = null;
                }
                if (!Intrinsics.areEqual(text, strLJJIII2) && (textView = this.E) != null) {
                    textView.setText(strLJJIII2);
                }
            }
            TextView textView10 = this.G;
            if (textView10 != null) {
                UtilityKotlinExtentionsKt.LJIJI(textView10);
            }
        }
        TextView textView11 = this.E;
        if (textView11 != null && textView11.getVisibility() == 0) {
            View view = this.H;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C1621630sBy.LJJIII(R.string.__res_0x7f119e4e));
            TextView textView12 = this.E;
            if (textView12 != null) {
                text3 = textView12.getText();
            }
            sb2.append((Object) text3);
            LiveAccessibilityHelper.LIZ(view, StringBuilderCache.release(sb2));
        }
    }

    public final void LJIIZILJ() {
        KtvRoomUserLabel userKtvRoomLabel;
        MicPosTagInfo micPosTagInfo;
        Unit unit;
        String positionTagName;
        IRoom value;
        String string;
        String str;
        String ownerUserIdString;
        InterfaceC1162204Zt<IRoom> room;
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        IImageModel iImageModel = null;
        if (iKtvService != null) {
            String str2 = this.l;
            str2.toString();
            userKtvRoomLabel = iKtvService.getUserKtvRoomLabel(str2);
        } else {
            userKtvRoomLabel = null;
        }
        if (userKtvRoomLabel == KtvRoomUserLabel.SINGER) {
            TextView textView = this.G;
            if (textView != null) {
                UtilityKotlinExtentionsKt.LJIJI(textView);
                return;
            }
            return;
        }
        LinkPlayerInfo linkPlayerInfoLIZJ = LIZJ();
        if (linkPlayerInfoLIZJ != null && (micPosTagInfo = linkPlayerInfoLIZJ.micPosTagInfo) != null) {
            if (micPosTagInfo.getTagType() > 0 && (positionTagName = micPosTagInfo.getPositionTagName()) != null && positionTagName.length() > 0) {
                TextView textView2 = this.G;
                if (textView2 == null || textView2.getVisibility() != 0) {
                    InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                    if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null) {
                        value = room.getValue();
                    } else {
                        value = null;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String str3 = "0";
                    if (value == null || (string = Long.valueOf(value.getId()).toString()) == null) {
                        string = "0";
                    }
                    linkedHashMap.put("room_id", string);
                    if (value != null && (ownerUserIdString = value.getOwnerUserIdString()) != null) {
                        str3 = ownerUserIdString;
                    }
                    linkedHashMap.put("anchor_id", str3);
                    KtvLoggerHelper.LJJII(linkedHashMap);
                    if (value != null && value.isLiveTypeAudio()) {
                        str = "voice_live";
                    } else {
                        str = "video_live";
                    }
                    linkedHashMap.put("live_type", str);
                    linkedHashMap.put("user_type", KtvLoggerHelper.LJJIJIIJIL());
                    linkedHashMap.put("show_page_name", "seat");
                    linkedHashMap.put("tag_type", String.valueOf(micPosTagInfo.getTagTypeId()));
                    linkedHashMap.put("resource_name", String.valueOf(micPosTagInfo.getPositionTagName()));
                    linkedHashMap.put("resource_type", "ksong");
                    MiddlewareLiveLogger.inst().sendLog("livesdk_connection_audience_tag_show", linkedHashMap, IRoom.class);
                }
                TextView textView3 = this.G;
                if (textView3 != null) {
                    UtilityKotlinExtentionsKt.LJIL(textView3);
                }
                TextView textView4 = this.G;
                if (textView4 != null) {
                    textView4.setVisibility(0);
                    textView4.setText(micPosTagInfo.getPositionTagName());
                }
                try {
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(micPosTagInfo.getTextColor());
                    if (textView4 != null) {
                        textView4.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.sea388.vm.ktv27", "bilinmic1pos1tagtev", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.i("ktv_seat_view_manager", O.C("text color parse error: ", micPosTagInfo.getTextColor()));
                }
                if (micPosTagInfo.getBgColorImg() != null) {
                    IImageModel bgColorImg = micPosTagInfo.getBgColorImg();
                    if (bgColorImg instanceof IImageModel) {
                        iImageModel = bgColorImg;
                    }
                    KtvUtilsKt.LJIIIZ(textView4, iImageModel);
                }
                unit = Unit.INSTANCE;
            } else {
                TextView textView5 = this.G;
                if (textView5 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(textView5);
                    unit = Unit.INSTANCE;
                }
            }
            if (unit != null) {
                return;
            }
        }
        TextView textView6 = this.G;
        if (textView6 != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0093  */
    @Override // X.C0CCT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.android.live.liveinteract.plantform.model.LinkerHeadRenderInfo> getHeadPointList() {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager.getHeadPointList():java.util.List");
    }

    @Override // X.InterfaceC654430Pew
    public final void setOneDrawCallback(Function2<? super Boolean, ? super Long, Unit> function2) {
        this.K = function2;
    }

    @Override // X.C0CCT
    public final void LJLL(VideoStateSeiData videoStateSeiData) {
        KtvRoomSeatManager ktvRoomSeatManager;
        C0CCM c0ccm;
        if (videoStateSeiData != null && (ktvRoomSeatManager = this.f6736O) != null && (c0ccm = ktvRoomSeatManager.LJIILL) != null) {
            c0ccm.LJI(videoStateSeiData);
        }
    }

    @Override // X.InterfaceC1891990zE2
    public final int Fe(String uidString) {
        Intrinsics.checkNotNullParameter(uidString, "uidString");
        if (Intrinsics.areEqual(uidString, this.l)) {
            return 0;
        }
        KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
        if (ktvRoomSeatManager != null) {
            return ktvRoomSeatManager.LIZ(uidString);
        }
        return -1;
    }

    public final EPointF LIZLLL(View view) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
        return new EPointF(r1[0] + (view.getWidth() / 2.0f), LJII());
    }

    @Override // X.C0CCT
    public final void LL(Map<String, Integer> talkStateMap) {
        Intrinsics.checkNotNullParameter(talkStateMap, "talkStateMap");
        KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
        if (ktvRoomSeatManager != null) {
            ktvRoomSeatManager.LJ(talkStateMap, ktvRoomSeatManager.LJIIJ);
            ktvRoomSeatManager.LJ(talkStateMap, ktvRoomSeatManager.LJIIIZ);
        }
    }

    @Override // X.C0CCT
    public final void LLFF(boolean z) {
        if (z) {
            View view = this.x;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
            }
            LJIILJJIL();
            return;
        }
        View view2 = this.x;
        if (view2 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(view2);
    }

    @Override // X.InterfaceC1891990zE2
    public final EPointF Ud(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        int iFe = Fe(userId);
        if (iFe < 0) {
            return null;
        }
        return Oe(0, iFe);
    }

    @Override // X.InterfaceC1891990zE2
    public final int p7(int i) {
        if (i == 4) {
            return C1621630sBy.LIZJ(50.0f);
        }
        return C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c34);
    }

    @Override // X.InterfaceC1891990zE2
    public final boolean ua(String uidString) {
        SeatAnimEngineWrapper seatAnimEngineWrapper;
        SeatAnimManager seatAnimManager;
        Intrinsics.checkNotNullParameter(uidString, "uidString");
        KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
        if (ktvRoomSeatManager != null && (seatAnimEngineWrapper = ktvRoomSeatManager.LJI) != null && (seatAnimManager = seatAnimEngineWrapper.d) != null && seatAnimManager.LJFF(uidString)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1891990zE2
    public final void yf(String uidString) {
        SeatAnimEngineWrapper seatAnimEngineWrapper;
        SeatAnimManager seatAnimManager;
        Intrinsics.checkNotNullParameter(uidString, "uidString");
        KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
        if (ktvRoomSeatManager != null && (seatAnimEngineWrapper = ktvRoomSeatManager.LJI) != null && (seatAnimManager = seatAnimEngineWrapper.d) != null) {
            uidString.toString();
            seatAnimManager.LJI(uidString);
        }
    }

    @Override // X.C0CCT
    public final void LJLLL(boolean z) {
        int iLJIIIIZZ;
        if (z) {
            iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c30);
        } else {
            iLJIIIIZZ = 0;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f6739m, "translationY", iLJIIIIZZ).setDuration(300L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        duration.start();
    }

    @Override // X.C0CCT
    public final void LJZI(Function0<? extends IRenderView> provider) {
        AbstractC658900Pm9 abstractC658900Pm9;
        Intrinsics.checkNotNullParameter(provider, "provider");
        ALogger.e("ttlive_link_ktv", "player from feed");
        KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
        if (ktvRoomSeatManager != null) {
            ktvRoomSeatManager.LJIILJJIL.LJIIJJI(provider.invoke());
            if (ktvRoomSeatManager.LJIILJJIL.LJ() || ((abstractC658900Pm9 = ktvRoomSeatManager.LJIILJJIL.LJIIZILJ) != null && (abstractC658900Pm9 instanceof AbstractC658860Pm5))) {
                ktvRoomSeatManager.LJIILJJIL.LIZLLL(null, false);
            }
        }
    }

    @Override // X.C0CCT
    public final void LJLLILLLL(int i) {
        HSImageView hSImageView;
        if (((Boolean) C668970Q5s.LLLLJ.getValue(null, C668970Q5s.LIZ[186])).booleanValue()) {
            return;
        }
        if (this.P != i) {
            this.P = i;
            View view = this.x;
            if (view != null && view.getVisibility() == 8) {
                if (this.P > 0) {
                    LJIILIIL(i, null);
                    return;
                }
                VolumeAnimUtils volumeAnimUtils = this.I;
                if (volumeAnimUtils == null) {
                    return;
                }
                volumeAnimUtils.stopWhenAnimEnd();
                return;
            }
            LJIILJJIL();
            return;
        }
        LinkPlayerInfo linkPlayerInfoLIZJ = LIZJ();
        if (linkPlayerInfoLIZJ == null || !linkPlayerInfoLIZJ.hasSpecialRadioEffect() || (hSImageView = this.w) == null) {
            return;
        }
        hSImageView.setVisibility(0);
    }

    @Override // X.InterfaceC1891990zE2
    public final boolean M2(int i) {
        int itemCount;
        KtvRoomSeatListAdapter ktvRoomSeatListAdapter;
        KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
        if (ktvRoomSeatManager != null && (ktvRoomSeatListAdapter = ktvRoomSeatManager.LJIIJ) != null) {
            itemCount = ktvRoomSeatListAdapter.getItemCount();
        } else {
            itemCount = 0;
        }
        if (i >= 0 && i <= itemCount) {
            return true;
        }
        View viewFindViewByPosition = this.M.findViewByPosition((i - itemCount) - 1);
        if (viewFindViewByPosition == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cannot play seat emoji, ");
            sb.append(i);
            sb.append(" itemView is null");
            ALogger.e("interact_emoji", StringBuilderCache.release(sb));
            return false;
        }
        Rect rect = new Rect();
        viewFindViewByPosition.getGlobalVisibleRect(rect);
        if (rect.width() >= C1621630sBy.LIZJ(30.8f)) {
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cannot play seat emoji, avatar not over 70% visible, rect ");
        sb2.append(rect);
        ALogger.e("interact_emoji", StringBuilderCache.release(sb2));
        return false;
    }

    public static void LJIILLIIL(KtvRoomViewManager ktvRoomViewManager) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        int iLIZJ;
        ktvRoomViewManager.getClass();
        int iLIZJ2 = C1621630sBy.LIZJ(195.0f) + ((int) (C1621630sBy.LJJI() * 0.6933333f));
        ViewGroup.LayoutParams layoutParams = ktvRoomViewManager.S.getLayoutParams();
        int iLJIL = (int) (C1621630sBy.LJIL() * 0.6d);
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateMvLayout:");
            sb.append(iLIZJ2);
            ALogger.i("updateMvLayout", StringBuilderCache.release(sb));
            if (ktvRoomViewManager.LIZ()) {
                ((ConstraintLayout.LayoutParams) layoutParams).guideBegin = iLJIL;
                ktvRoomViewManager.b1 = iLJIL;
                RecyclerView recyclerView = ktvRoomViewManager.A;
                if (recyclerView != null) {
                    TimonTransmit.android_view_View_post(recyclerView, new RunnableC651290PZs(ktvRoomViewManager));
                }
            } else {
                ((ConstraintLayout.LayoutParams) layoutParams).guideBegin = iLIZJ2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ktvRoomViewManager.S, layoutParams);
        }
        DataCenter dataCenter = ktvRoomViewManager.c.getDataCenter();
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_live_audio_room_request_text_message_height_change", new C1587250rIW(false, true, "ktv_video"));
        }
        C1593530rSe.A.getClass();
        C1593530rSe c1593530rSeLIZ = C061G.LIZ();
        if (c1593530rSeLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1593530rSeLIZ.b.LIZ(c1593530rSeLIZ, C1593530rSe.B[0])) != null) {
            if (ktvRoomViewManager.LIZ()) {
                iLIZJ = iLJIL - C1621630sBy.LIZJ(21.0f);
            } else {
                iLIZJ = iLIZJ2 - C1621630sBy.LIZJ(21.0f);
            }
            interfaceC1162304Zu.setValue(Integer.valueOf(iLIZJ));
        }
    }

    @Override // X.C0CCT
    public final int LJLLLLLL(String InteractId) {
        ArrayList arrayList;
        IRoom value;
        String idString;
        String idString2;
        InterfaceC1162204Zt<IRoom> room;
        Intrinsics.checkNotNullParameter(InteractId, "InteractId");
        KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
        if (ktvRoomSeatManager != null) {
            DataCenter dataCenterLIZ = ktvRoomSeatManager.LIZJ.LIZ();
            String ownerUserIdString = null;
            if (dataCenterLIZ != null && (arrayList = (ArrayList) dataCenterLIZ.get("data_online_changed_list", (String) new ArrayList())) != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    Object obj = arrayList.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    LinkPlayerInfo linkPlayerInfo = (LinkPlayerInfo) obj;
                    String interactId = linkPlayerInfo.getInteractId();
                    if (interactId != null && interactId.equals(InteractId)) {
                        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null) {
                            value = room.getValue();
                        } else {
                            value = null;
                        }
                        IBaseUser user = linkPlayerInfo.getUser();
                        if (user != null) {
                            idString = user.getIdString();
                        } else {
                            idString = null;
                        }
                        if (value != null) {
                            ownerUserIdString = value.getOwnerUserIdString();
                        }
                        if (Intrinsics.areEqual(idString, ownerUserIdString)) {
                            return 0;
                        }
                        IBaseUser user2 = linkPlayerInfo.getUser();
                        if (user2 == null || (idString2 = user2.getIdString()) == null) {
                            idString2 = "";
                        }
                        return ktvRoomSeatManager.LIZ(idString2);
                    }
                }
                return 0;
            }
            return -1;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x024f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(java.util.List<X.AbstractC664820Pvh> r20) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager.LJIJ(java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x01dd  */
    @Override // X.C0CCT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJLZ(com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme r11) {
        /*
            Method dump skipped, instructions count: 728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager.LJLZ(com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme):void");
    }

    @Override // X.C0CCT
    public void LLF(boolean z) throws Throwable {
        IInteractService iInteractService;
        C0Q7B themeManager;
        RecyclerView recyclerView;
        KtvRoomSeatListAdapter.SeatListType seatListType;
        LinkSucAnimationView linkSucAnimationView;
        DynamicEmojiView dynamicEmojiView;
        HSImageView hSImageView;
        HSImageView hSImageView2;
        MicSeatSponsorView micSeatSponsorView;
        SeatAnimManager seatAnimManager;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        String idString;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2;
        IBaseUser user;
        KtvRoomSeatDataDispatcher ktvRoomSeatDataDispatcher = this.h;
        C0PV5 dataEntityProxy = this.c;
        ktvRoomSeatDataDispatcher.getClass();
        Intrinsics.checkNotNullParameter(dataEntityProxy, "dataEntityProxy");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        do {
            arrayList.add(ktvRoomSeatDataDispatcher.LIZ(i));
            i++;
        } while (i < 8);
        List<C0CI6> listLIZJ = ktvRoomSeatDataDispatcher.LIZJ();
        HSImageView hSImageView3 = null;
        if (listLIZJ != null) {
            for (C0CI6 c0ci6 : listLIZJ) {
                if (c0ci6 != null && (iLinkPlayerInfoBridge2 = c0ci6.LIZ) != null && (user = iLinkPlayerInfoBridge2.getUser()) != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                String owerUid = dataEntityProxy.getOwerUid();
                owerUid.toString();
                if (!Intrinsics.areEqual(idString, owerUid)) {
                    arrayList2.add(new C664550PvG(c0ci6, null, 62));
                }
            }
        }
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList2.get(i2);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.commonwindow.viewbinder.MultiLinkGuestViewBinder.GuestItemData");
            C664550PvG c664550PvG = (C664550PvG) obj;
            C0CI6 c0ci62 = c664550PvG.LJIIJ;
            if (c0ci62 != null && (iLinkPlayerInfoBridge = c0ci62.LIZ) != null && iLinkPlayerInfoBridge.getUser() != null && i2 < arrayList.size()) {
                arrayList.set(i2, c664550PvG);
            }
        }
        this.V = arrayList;
        LJIIJ();
        LIZIZ();
        if (this.u != null) {
            LiveImageUtils.LJIL(this.u, this.c.getRoomEntity().LIZIZ(null), C1621630sBy.LIZJ(36.0f), C1621630sBy.LIZJ(36.0f));
        }
        final KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
        if (ktvRoomSeatManager != null) {
            String ownerUserIdString = this.l;
            Intrinsics.checkNotNullParameter(ownerUserIdString, "ownerUserIdString");
            final SeatAnimationView seatAnimationView = ktvRoomSeatManager.LJIIIIZZ;
            MicSeatScene micSeatScene = MicSeatScene.KTV;
            seatAnimationView.getClass();
            Intrinsics.checkNotNullParameter(micSeatScene, "micSeatScene");
            int iLIZJ = SeatAnimationView.LIZJ(9, micSeatScene, true, null);
            Context context = seatAnimationView.getContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SeatAnimationView");
            sb.append(9);
            View viewLIZ = VerticalNitaInflate.LIZ(iLIZJ, context, seatAnimationView, StringBuilderCache.release(sb), true);
            seatAnimationView.b = viewLIZ;
            if (viewLIZ != null) {
                linkSucAnimationView = (LinkSucAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.oww);
            } else {
                linkSucAnimationView = null;
            }
            seatAnimationView.d = linkSucAnimationView;
            View view = seatAnimationView.b;
            if (view != null) {
                dynamicEmojiView = (DynamicEmojiView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gqo);
            } else {
                dynamicEmojiView = null;
            }
            seatAnimationView.e = dynamicEmojiView;
            View view2 = seatAnimationView.b;
            if (view2 != null) {
                hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.hl6);
            } else {
                hSImageView = null;
            }
            seatAnimationView.f = hSImageView;
            seatAnimationView.l = (KtvSeatAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(seatAnimationView, R.id.n3g);
            View view3 = seatAnimationView.b;
            if (view3 != null) {
                hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ka7);
            } else {
                hSImageView2 = null;
            }
            seatAnimationView.i = hSImageView2;
            View view4 = seatAnimationView.b;
            if (view4 != null) {
                micSeatSponsorView = (MicSeatSponsorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.pl6);
            } else {
                micSeatSponsorView = null;
            }
            seatAnimationView.j = micSeatSponsorView;
            View view5 = seatAnimationView.b;
            if (view5 != null) {
                hSImageView3 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._0gr_res_0x7f0aac74);
            }
            seatAnimationView.k = hSImageView3;
            C0Q1T c0q1t = new C0Q1T();
            seatAnimationView.a = c0q1t;
            Intrinsics.checkNotNull(c0q1t);
            c0q1t.LIZIZ(seatAnimationView.i, seatAnimationView.j, seatAnimationView.k, seatAnimationView.d, seatAnimationView.e, seatAnimationView.f, seatAnimationView.l);
            seatAnimationView.LIZLLL();
            SeatAnimEngineWrapper seatAnimEngineWrapper = ktvRoomSeatManager.LJI;
            if (seatAnimEngineWrapper != null && (seatAnimManager = seatAnimEngineWrapper.d) != null) {
                ownerUserIdString.toString();
                seatAnimManager.LJ(ownerUserIdString, seatAnimationView);
            }
            seatAnimationView.setEmojiCallback(new InterfaceC663270PtC() { // from class: X.0PmZ
                @Override // X.InterfaceC663270PtC
                public void onEmojiAnimEvent(AbstractC659210Pme event) {
                    C659190Pmc c659190Pmc;
                    DynamicEmojiCoreInfo dynamicEmojiCoreInfo;
                    TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji;
                    DynamicEmojiCoreInfo dynamicEmojiCoreInfo2;
                    TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji2;
                    DynamicEmojiCoreInfo dynamicEmojiCoreInfo3;
                    TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji3;
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event instanceof C659180Pmb) {
                        InterfaceC311380C2j.LJJJJJL.getClass();
                        if (C0C2Z.LIZIZ() && (dynamicEmojiCoreInfo3 = ((C659180Pmb) event).LIZ) != null && (talkRoomBaseDynamicEmoji3 = dynamicEmojiCoreInfo3.LIZIZ) != null && talkRoomBaseDynamicEmoji3.isThanksInteractEmoji()) {
                            SeatAnimationView.LJFF(C1621630sBy.LIZJ(52.0f), C1621630sBy.LIZJ(52.0f), seatAnimationView.e);
                        }
                    }
                    if ((event instanceof C659190Pmc) && (dynamicEmojiCoreInfo = (c659190Pmc = (C659190Pmc) event).LIZ) != null && (talkRoomBaseDynamicEmoji = dynamicEmojiCoreInfo.LIZIZ) != null && talkRoomBaseDynamicEmoji.isRandomEmoji) {
                        InterfaceC311380C2j.LJJJJJL.getClass();
                        if (C0C2Z.LIZIZ() && (dynamicEmojiCoreInfo2 = c659190Pmc.LIZ) != null && (talkRoomBaseDynamicEmoji2 = dynamicEmojiCoreInfo2.LIZIZ) != null && talkRoomBaseDynamicEmoji2.isThanksInteractEmoji()) {
                            SeatAnimationView.LJFF(C1621630sBy.LIZJ(44.0f), C1621630sBy.LIZJ(44.0f), seatAnimationView.e);
                        }
                        DataCenter dataCenterLIZ = ktvRoomSeatManager.LIZJ.LIZ();
                        if (dataCenterLIZ != null) {
                            dataCenterLIZ.lambda$put$1("cmd_show_dynamic_emoji_in_comment", MessageConstructHelperKt.INSTANCE.getLinkMicDynamicEmojiMessage(c659190Pmc.LIZ));
                        }
                    }
                }
            });
        }
        LJIILL();
        KtvRoomSeatDataDispatcher ktvRoomSeatDataDispatcher2 = this.h;
        List<AbstractC664820Pvh> list = this.V;
        ktvRoomSeatDataDispatcher2.getClass();
        List hostList = KtvRoomSeatDataDispatcher.LIZIZ(list);
        KtvRoomSeatManager ktvRoomSeatManager2 = this.f6736O;
        if (ktvRoomSeatManager2 != null) {
            RecyclerView recyclerView2 = this.B;
            Intrinsics.checkNotNullParameter(hostList, "hostList");
            ktvRoomSeatManager2.LJIIJJI = new C659270Pmk(recyclerView2);
            KtvRoomSeatListAdapter ktvRoomSeatListAdapter = new KtvRoomSeatListAdapter(recyclerView2, hostList, KtvRoomSeatListAdapter.SeatListType.KTV_HOST, ktvRoomSeatManager2.LJI);
            ktvRoomSeatManager2.LJIIJ = ktvRoomSeatListAdapter;
            VoiceLiveTheme voiceLiveTheme = ktvRoomSeatManager2.LJIJJLI;
            if (voiceLiveTheme != null) {
                ktvRoomSeatListAdapter.LLLLLLJ(voiceLiveTheme);
            }
            if (recyclerView2 != null) {
                recyclerView2.setAdapter(ktvRoomSeatManager2.LJIIJ);
            }
        }
        if (!hostList.isEmpty()) {
            RecyclerView recyclerView3 = this.B;
            if (recyclerView3 != null) {
                recyclerView3.setVisibility(0);
            }
            View view6 = this.C;
            if (view6 != null) {
                LayoutParamExtensionsKt.LJIIL(view6, C1621630sBy.LIZJ(8.0f));
            }
        } else {
            RecyclerView recyclerView4 = this.B;
            if (recyclerView4 != null) {
                recyclerView4.setVisibility(8);
            }
            View view7 = this.C;
            if (view7 != null) {
                LayoutParamExtensionsKt.LJIIL(view7, C1621630sBy.LIZJ(8.0f));
            }
        }
        KtvRoomSeatDataDispatcher ktvRoomSeatDataDispatcher3 = this.h;
        List<AbstractC664820Pvh> list2 = this.V;
        ktvRoomSeatDataDispatcher3.getClass();
        List normalGuestList = KtvRoomSeatDataDispatcher.LIZLLL(list2);
        KtvRoomSeatManager ktvRoomSeatManager3 = this.f6736O;
        if (ktvRoomSeatManager3 != null) {
            RecyclerView recyclerView5 = this.A;
            boolean zLIZ = LIZ();
            Intrinsics.checkNotNullParameter(normalGuestList, "normalGuestList");
            ktvRoomSeatManager3.LJIIL = new C659270Pmk(recyclerView5);
            if (zLIZ) {
                seatListType = KtvRoomSeatListAdapter.SeatListType.OPUS_GUEST;
            } else {
                seatListType = KtvRoomSeatListAdapter.SeatListType.NORMAL_GUEST;
            }
            KtvRoomSeatListAdapter ktvRoomSeatListAdapter2 = new KtvRoomSeatListAdapter(recyclerView5, normalGuestList, seatListType, ktvRoomSeatManager3.LJI);
            ktvRoomSeatManager3.LJIIIZ = ktvRoomSeatListAdapter2;
            VoiceLiveTheme voiceLiveTheme2 = ktvRoomSeatManager3.LJIJJLI;
            if (voiceLiveTheme2 != null) {
                ktvRoomSeatListAdapter2.LLLLLLJ(voiceLiveTheme2);
            }
            if (recyclerView5 != null) {
                recyclerView5.setAdapter(ktvRoomSeatManager3.LJIIIZ);
            }
            List<AbstractC664820Pvh> list3 = ktvRoomSeatManager3.LJIJ;
            if (list3 != null && (!list3.isEmpty())) {
                ktvRoomSeatManager3.LJIJ = list3;
                KtvRoomSeatListAdapter ktvRoomSeatListAdapter3 = ktvRoomSeatManager3.LJIIIZ;
                if (ktvRoomSeatListAdapter3 != null) {
                    ktvRoomSeatListAdapter3.LLLLLL(list3);
                }
            }
        }
        if (LIZ()) {
            if (this.W == null) {
                this.W = new KtvInteractElementWidget(this.f, this.c);
                if (this.b1 > 0 && (recyclerView = this.A) != null) {
                    TimonTransmit.android_view_View_post(recyclerView, new RunnableC651290PZs(this));
                }
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f6739m, R.id.hk7);
                if (viewGroup != null) {
                    WidgetManager widgetManagerLJIIIIZZ = LJIIIIZZ();
                    if (widgetManagerLJIIIIZZ != null) {
                        widgetManagerLJIIIIZZ.load(viewGroup, (Widget) this.W, false);
                    }
                    KtvRoomSeatManager ktvRoomSeatManager4 = this.f6736O;
                    if (ktvRoomSeatManager4 != null) {
                        ktvRoomSeatManager4.LJIILJJIL.LIZLLL = this.W;
                    }
                    UtilityKotlinExtentionsKt.LJIL(viewGroup);
                }
                LJIILLIIL(this);
            }
        } else {
            LJIIJJI();
        }
        final KtvThemeControl ktvThemeControl = this.Q;
        if (ktvThemeControl != null) {
            if (C0Q6W.LJLJJI().LJIIIZ() && z && !ktvThemeControl.LJFF) {
                ktvThemeControl.LIZJ.setAlpha(0.0f);
                ktvThemeControl.LIZIZ.setAlpha(0.0f);
                TimonTransmit.android_view_View_postDelayed(ktvThemeControl.LIZJ, new Runnable() { // from class: X.0Plv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ktvThemeControl.LIZ();
                        ALogger.i("alog_ktv_smooth_enter_room", "removeFeedMockView ;; ktv bg visible time out");
                    }
                }, C0Q6W.LJLJJI().LIZIZ());
            }
            if (ktvThemeControl.LJFF) {
                if (!C0Q6W.LJJJZ().LIZ()) {
                    ktvThemeControl.LIZIZ();
                }
            } else if (C0Q6W.LJJJZ().LIZIZ == 0 || (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) == null || (themeManager = iInteractService.getThemeManager(false)) == null || themeManager.LJIIIZ(1) == null) {
                ktvThemeControl.LIZIZ();
            }
        }
        this.b.setVisibility(0);
    }

    @Override // X.C0CCT
    public void LLFII(String syncKey, Object obj) {
        Intrinsics.checkNotNullParameter(syncKey, "syncKey");
    }

    @Override // X.InterfaceC1891990zE2
    public final int m9(int i, int i2) {
        if (i2 == 4) {
            return C1621630sBy.LIZJ(58.0f);
        }
        return C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c35);
    }

    public final EPointF LJ(int i, int i2) {
        int itemCount;
        boolean z;
        KtvRoomSeatListAdapter ktvRoomSeatListAdapter;
        KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
        if (ktvRoomSeatManager != null && (ktvRoomSeatListAdapter = ktvRoomSeatManager.LJIIJ) != null) {
            itemCount = ktvRoomSeatListAdapter.getItemCount();
        } else {
            itemCount = 0;
        }
        if (i2 >= 0 && i2 <= itemCount) {
            z = true;
        } else {
            z = false;
        }
        if (z && i <= C1621630sBy.LIZJ(44.0f)) {
            View view = this.C;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, this.u1);
            }
            return new EPointF(this.u1[0] + C1621630sBy.LIZJ(34.0f), LJII(), 2);
        }
        if (i <= C1621630sBy.LIZJ(28.0f)) {
            View view2 = this.C;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, this.u1);
            }
            return new EPointF(this.u1[0] - C1621630sBy.LIZJ(34.0f), ((PointF) this.x1).y, 3);
        }
        return null;
    }

    public final void LJIILIIL(int i, C664550PvG c664550PvG) {
        boolean z;
        int gender;
        IVoiceLiveTheme iVoiceLiveTheme;
        MicDress micDress;
        MicDress.VoiceWave voiceWave;
        LinkPlayerInfo linkPlayerInfoLIZJ = LIZJ();
        if (linkPlayerInfoLIZJ != null && linkPlayerInfoLIZJ.hasSpecialRadioEffect()) {
            z = true;
        } else {
            z = false;
        }
        IImageModel volumeAnim = null;
        if (z) {
            VolumeAnimUtils volumeAnimUtils = this.I;
            if (volumeAnimUtils != null) {
                LinkPlayerInfo linkPlayerInfoLIZJ2 = LIZJ();
                if (linkPlayerInfoLIZJ2 != null && (micDress = linkPlayerInfoLIZJ2.micDress) != null && (voiceWave = micDress.voiceWave) != null) {
                    volumeAnim = voiceWave.getAnimByState(i);
                }
                volumeAnimUtils.invalidateStateWithEffect(volumeAnim);
            }
        } else {
            IBaseUser owner = this.c.getRoomEntity().getOwner();
            if (owner != null) {
                gender = owner.getGender();
            } else {
                gender = 0;
            }
            if (c664550PvG != null && (iVoiceLiveTheme = c664550PvG.LIZJ) != null && IVoiceLiveThemeKt.isVoiceAnimInvalid(iVoiceLiveTheme)) {
                IVoiceLiveTheme iVoiceLiveTheme2 = c664550PvG.LIZJ;
                if (iVoiceLiveTheme2 != null) {
                    volumeAnim = IVoiceLiveThemeKt.getVolumeAnim(iVoiceLiveTheme2, 3, i, gender, C658700Plp.LIZ(), false);
                }
                VolumeAnimUtils volumeAnimUtils2 = this.I;
                if (volumeAnimUtils2 != null) {
                    volumeAnimUtils2.invalidateState(volumeAnim);
                }
            } else {
                String str = this.g1;
                String strLIZ = this.p1.LIZ(gender, i, 3);
                if (strLIZ != null) {
                    str = strLIZ;
                }
                VolumeAnimUtils volumeAnimUtils3 = this.I;
                if (volumeAnimUtils3 != null) {
                    volumeAnimUtils3.invalidateState(str);
                }
            }
        }
        HSImageView hSImageView = this.w;
        if (hSImageView != null) {
            hSImageView.setVisibility(0);
        }
    }

    @Override // X.InterfaceC1891990zE2
    public final boolean x7(String fromUserId, String toUserId) {
        SeatAnimManager seatAnimManager;
        SeatAnimTaskState taskState;
        SeatAnimTaskState taskState2;
        SeatAnimTaskState seatAnimTaskState;
        Intrinsics.checkNotNullParameter(fromUserId, "fromUserId");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
        if (ktvRoomSeatManager == null) {
            return true;
        }
        SeatAnimEngineWrapper seatAnimEngineWrapper = ktvRoomSeatManager.LJI;
        if (seatAnimEngineWrapper != null) {
            seatAnimManager = seatAnimEngineWrapper.d;
        } else {
            seatAnimManager = null;
        }
        boolean z = false;
        if (seatAnimManager != null) {
            SeatAnimationView seatAnimationView = (SeatAnimationView) ((LinkedHashMap) seatAnimManager.LIZIZ).get(fromUserId);
            if (seatAnimationView == null || (taskState = seatAnimationView.getTaskState()) == null) {
                taskState = SeatAnimTaskState.IDLE;
            }
            SeatAnimationView seatAnimationView2 = (SeatAnimationView) ((LinkedHashMap) seatAnimManager.LIZIZ).get(toUserId);
            if (seatAnimationView2 == null || (taskState2 = seatAnimationView2.getTaskState()) == null) {
                taskState2 = SeatAnimTaskState.IDLE;
            }
            SeatAnimTaskState seatAnimTaskState2 = SeatAnimTaskState.LINK_SUC_ANIM;
            if (taskState == seatAnimTaskState2 || taskState2 == seatAnimTaskState2 || taskState == (seatAnimTaskState = SeatAnimTaskState.REVENUE_DRESS_ANIM) || taskState2 == seatAnimTaskState) {
                z = true;
            }
        }
        return true ^ z;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015f  */
    @Override // X.InterfaceC1891990zE2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.live.liveinteract.utils.EPointF Oe(int r7, int r8) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager.Oe(int, int):com.bytedance.android.live.liveinteract.utils.EPointF");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015e  */
    @Override // X.InterfaceC1891990zE2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.live.liveinteract.utils.EPointF k8(int r7, int r8) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager.k8(int, int):com.bytedance.android.live.liveinteract.utils.EPointF");
    }

    @Override // X.InterfaceC1891990zE2
    public final void Oc(int i, String id, String url) {
        SeatAnimEngineWrapper seatAnimEngineWrapper;
        EmojiSoundManager emojiSoundManager;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(url, "url");
        KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
        if (ktvRoomSeatManager != null && (seatAnimEngineWrapper = ktvRoomSeatManager.LJI) != null && (emojiSoundManager = seatAnimEngineWrapper.e) != null) {
            emojiSoundManager.LIZLLL(i, id, url);
        }
    }

    @Override // X.InterfaceC1891990zE2
    public final boolean E1(EPointF currentPoint, EPointF startPoint, EPointF endPoint) {
        int width;
        Intrinsics.checkNotNullParameter(currentPoint, "currentPoint");
        Intrinsics.checkNotNullParameter(startPoint, "startPoint");
        Intrinsics.checkNotNullParameter(endPoint, "endPoint");
        float f = ((PointF) currentPoint).x;
        RecyclerView recyclerView = this.A;
        if (recyclerView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(recyclerView, this.v1);
        }
        int i = this.v1[0];
        RecyclerView recyclerView2 = this.A;
        if (recyclerView2 != null) {
            width = recyclerView2.getWidth();
        } else {
            width = 0;
        }
        if (f < i + width) {
            return false;
        }
        return true;
    }

    public final EPointF LJFF(int i, int i2, int i3) {
        int itemCount;
        boolean z;
        KtvRoomSeatListAdapter ktvRoomSeatListAdapter;
        if (i < i2) {
            KtvRoomSeatManager ktvRoomSeatManager = this.f6736O;
            if (ktvRoomSeatManager != null && (ktvRoomSeatListAdapter = ktvRoomSeatManager.LJIIJ) != null) {
                itemCount = ktvRoomSeatListAdapter.getItemCount();
            } else {
                itemCount = 0;
            }
            if (i3 >= 0 && i3 <= itemCount) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                View view = this.C;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, this.u1);
                }
                return new EPointF(this.u1[0] + C1621630sBy.LIZJ(34.0f), LJII(), 2);
            }
            View view2 = this.C;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, this.u1);
            }
            return new EPointF(this.u1[0] - C1621630sBy.LIZJ(34.0f), ((PointF) this.x1).y, 3);
        }
        return LJI();
    }

    @Override // X.InterfaceC1891990zE2
    public final boolean j5(EPointF currentPoint, EPointF startPoint, EPointF endPoint) {
        Intrinsics.checkNotNullParameter(currentPoint, "currentPoint");
        Intrinsics.checkNotNullParameter(startPoint, "startPoint");
        Intrinsics.checkNotNullParameter(endPoint, "endPoint");
        View view = this.C;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, this.u1);
        }
        int i = this.u1[0];
        int i2 = startPoint.a;
        if (i2 == 2) {
            float f = i;
            if (((PointF) endPoint).x < f) {
                if (((PointF) currentPoint).x >= f) {
                    return false;
                }
                return true;
            }
        }
        if (i2 == 3) {
            float f2 = i;
            if (((PointF) endPoint).x > f2) {
                if (((PointF) currentPoint).x <= f2) {
                    return false;
                }
                return true;
            }
        }
        float f3 = ((PointF) startPoint).x;
        float f4 = i;
        if (f3 < f4 && endPoint.a == 2) {
            if (((PointF) currentPoint).x >= f4) {
                return false;
            }
            return true;
        }
        if (f3 > f4 && endPoint.a == 3 && ((PointF) currentPoint).x <= f4) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1891990zE2
    public final EPointF j3(int i, int i2, EPointF startPoint, EPointF endPoint) {
        Intrinsics.checkNotNullParameter(startPoint, "startPoint");
        Intrinsics.checkNotNullParameter(endPoint, "endPoint");
        EPointF ePointF = new EPointF();
        ((PointF) ePointF).y = ((PointF) endPoint).y;
        ((PointF) ePointF).x = (((PointF) startPoint).x + ((PointF) endPoint).x) / 2;
        return ePointF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.0PaJ] */
    public KtvRoomViewManager(Context context, ViewGroup ktvLayout, C0PV5 dataEntity, Function0<? extends WidgetManager> widgetProvider, InterfaceC639450Ovs interfaceC639450Ovs, KtvContext ktvContext, GLSurfaceView gLSurfaceView, KtvRoomSeatDataDispatcher mDataDispatcher) {
        ConstraintLayout.LayoutParams layoutParams;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIsPushingExternalVideo;
        Observable<Boolean> observableOnValueChanged;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ktvLayout, "ktvLayout");
        Intrinsics.checkNotNullParameter(dataEntity, "dataEntity");
        Intrinsics.checkNotNullParameter(widgetProvider, "widgetProvider");
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        Intrinsics.checkNotNullParameter(mDataDispatcher, "mDataDispatcher");
        this.a = context;
        this.b = ktvLayout;
        this.c = dataEntity;
        this.d = widgetProvider;
        this.e = interfaceC639450Ovs;
        this.f = ktvContext;
        this.g = gLSurfaceView;
        this.h = mDataDispatcher;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 210));
        this.l = dataEntity.getRoomEntity().LIZ();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(ktvLayout, R.id.n0y);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f6739m = viewGroup;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 434));
        this.n = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 433));
        this.o = lazy2;
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 435));
        this.p = lazy3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(ktvLayout, R.id.n0t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.q = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.L = "guest_seat";
        this.M = new LinearLayoutManager(context, 0, false);
        this.N = new LinearLayoutManager(context, 0, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(ktvLayout, R.id.n0j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.S = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.U = compositeDisposable;
        C650050PUy c650050PUy = ktvContext.h;
        C654480Pf1 c654480Pf1 = new C654480Pf1();
        this.H0 = c654480Pf1;
        this.P0 = new Pair<>("", 0L);
        final C658220Pl3 c658220Pl3 = (C658220Pl3) this;
        this.V0 = new C649690PTo() { // from class: X.0PaJ
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:19:0x003c A[PHI: r4
              0x003c: PHI (r4v2 long) = (r4v0 long), (r4v3 long) binds: [B:29:0x006f, B:18:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.C649690PTo, X.InterfaceC650100PVd
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C909610ZfY<? extends X.C0PVZ, ? extends X.AbstractC650090PVc, ? extends X.AbstractC650250PVs> r7) {
                /*
                    r6 = this;
                    java.lang.String r0 = "valid"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    STATE r1 = r7.LIZJ
                    X.0PVZ r1 = (X.C0PVZ) r1
                    boolean r0 = r1 instanceof X.C0PWE
                    java.lang.String r3 = "SpatialAudio_ktv"
                    if (r0 != 0) goto L26
                    boolean r0 = r1 instanceof X.C0PWA
                    if (r0 != 0) goto L26
                    boolean r0 = r1 instanceof X.C0PWB
                    if (r0 != 0) goto L26
                    com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager r2 = r1
                    java.util.List<X.0Pvh> r1 = r2.V
                    if (r1 == 0) goto L25
                    java.lang.String r0 = "updateSelfPosition case song finished"
                    com.bytedance.android.live.core.log.ALogger.d(r3, r0)
                    r2.LJIJ(r1)
                L25:
                    return
                L26:
                    com.bytedance.android.livesdk.message.model.MusicPanel r1 = r1.LIZIZ()
                    if (r1 == 0) goto L6d
                    com.bytedance.android.livesdk.message.model.KtvMusic r0 = r1.getMusic()
                    if (r0 == 0) goto L6d
                    long r4 = r0.LJIILIIL()
                L36:
                    java.lang.String r1 = r1.getTopUserIdString()
                    if (r1 != 0) goto L3e
                L3c:
                    java.lang.String r1 = ""
                L3e:
                    com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager r0 = r1
                    kotlin.Pair<java.lang.String, java.lang.Long> r0 = r0.P0
                    java.lang.Object r0 = r0.getFirst()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                    if (r0 == 0) goto L5e
                    com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager r0 = r1
                    kotlin.Pair<java.lang.String, java.lang.Long> r0 = r0.P0
                    java.lang.Object r0 = r0.getSecond()
                    java.lang.Number r0 = (java.lang.Number) r0
                    long r1 = r0.longValue()
                    int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                    if (r0 == 0) goto L25
                L5e:
                    com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.vm.KtvRoomViewManager r2 = r1
                    java.util.List<X.0Pvh> r1 = r2.V
                    if (r1 == 0) goto L25
                    java.lang.String r0 = "updateSelfPosition case sing"
                    com.bytedance.android.live.core.log.ALogger.d(r3, r0)
                    r2.LJIJ(r1)
                    return
                L6d:
                    r4 = 0
                    if (r1 == 0) goto L3c
                    goto L36
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C651560PaJ.LIZ(X.0ZfY):void");
            }
        };
        ktvContext.rl1().onEvent().subscribe(new AConsumerS102S0100000_15(c658220Pl3, 258));
        Disposable disposableSubscribe = null;
        if (dataEntity.getRoomEntity().isAnchor()) {
            IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService != null && (interfaceC1162204ZtIsPushingExternalVideo = iKtvService.isPushingExternalVideo()) != null && (observableOnValueChanged = interfaceC1162204ZtIsPushingExternalVideo.onValueChanged()) != null) {
                disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS890S0100000_6(this, 590), 259));
            }
            this.k = disposableSubscribe;
        }
        ktvContext.i.LIZIZ(this);
        ktvContext.i.LIZIZ(c654480Pf1);
        if (!LIZ()) {
            Lazy lazy4 = KtvCommonSettingHelper.LIZ;
            if (lazy.getValue() != null) {
                HSImageView hSImageView = (HSImageView) lazy.getValue();
                Intrinsics.checkNotNullExpressionValue(hSImageView, "<get-ktvFullScreenThemeBackground>(...)");
                HSImageView hSImageView2 = (HSImageView) lazy2.getValue();
                Intrinsics.checkNotNullExpressionValue(hSImageView2, "<get-ktvBackground>(...)");
                C658230Pl4 c658230Pl4 = new C658230Pl4(ktvContext, ktvLayout, hSImageView, hSImageView2, dataEntity);
                c650050PUy.getClass();
                c650050PUy.b.add(c658230Pl4);
                c658230Pl4.LIZ(c650050PUy.a);
                ktvContext.i.LIZIZ(c658230Pl4);
                this.R = c658230Pl4;
            } else {
                LJIILLIIL(this);
                if (lazy.getValue() != null) {
                    View view = (View) lazy3.getValue();
                    Intrinsics.checkNotNullExpressionValue(view, "<get-ktvTopBar>(...)");
                    HSImageView hSImageView3 = (HSImageView) lazy2.getValue();
                    Intrinsics.checkNotNullExpressionValue(hSImageView3, "<get-ktvBackground>(...)");
                    HSImageView hSImageView4 = (HSImageView) lazy.getValue();
                    Intrinsics.checkNotNullExpressionValue(hSImageView4, "<get-ktvFullScreenThemeBackground>(...)");
                    this.Q = new KtvThemeControl(view, hSImageView3, ktvLayout, hSImageView4, context, dataEntity.getDataCenter());
                }
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(ktvLayout, R.id._4im_res_0x7f0ac605);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.f6735J = frameLayout;
        frameLayout.setVisibility(8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4du_res_0x7f0ac543);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        if (KtvSettingHelper.LJIJ()) {
            viewGroup2.setTag("ktv_video_container_for_mv");
        }
        this.f6736O = new KtvRoomSeatManager(ktvLayout, context, new C314500CEj(c658220Pl3), viewGroup2, interfaceC639450Ovs);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.n24);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 instanceof ViewGroup) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.getLayoutParams();
            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.dimensionRatio = "W,260:375";
                ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, layoutParams);
            }
        }
        LJIIL();
        Disposable disposableSubscribe2 = RxUtilKt.LJ(mDataDispatcher.LJFF).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 586), 259));
        if (disposableSubscribe2 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, compositeDisposable);
        }
        this.g1 = C0Q6Y.LIZ().getKtvTalkEffectUrl();
        this.p1 = C0Q6W.LJJLIIIJ();
        this.u1 = new int[2];
        this.v1 = new int[2];
        EPointF ePointF = new EPointF();
        ((PointF) ePointF).x = C1621630sBy.LIZJ(34.0f);
        ((PointF) ePointF).y = LJII();
        ePointF.a = 1;
        this.x1 = ePointF;
    }
}
