package X;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.feed.BaseInteractFeedView;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData;
import com.bytedance.android.live.liveinteract.view.RadioTextBoardView;
import com.bytedance.android.live.liveinteract.voicechat.view.VoiceChatRoomAnchorView;
import com.bytedance.android.live.ui.BackgroundLoadCallback;
import com.bytedance.android.live.ui.LiveThemeController;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.IRoomTextBgMessage;
import com.bytedance.android.livesdk.message.model.RoomTextBg;
import com.bytedance.android.livesdk.model.LiveAudioBgConfig;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBasisData;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0Q5f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668840Q5f extends BaseInteractFeedView implements InterfaceC908770ZeC {
    public Map<Integer, View> g;
    public final String h;
    public MessageHub i;
    public final CompositeDisposable j;
    public final HSImageView k;
    public final HSImageView l;

    /* renamed from: m, reason: collision with root package name */
    public C669300Q6z f1990m;
    public LiveThemeController n;
    public final IKtvComponentFeedView o;
    public final boolean p;
    public boolean q;
    public final C668870Q5i r;

    @Override // com.bytedance.android.live.liveinteract.feed.BaseInteractFeedView, com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void A0(String str, String str2) {
    }

    @Override // com.bytedance.android.live.liveinteract.feed.BaseInteractFeedView
    public final void LIZ() {
    }

    @Override // com.bytedance.android.live.liveinteract.feed.BaseInteractFeedView, com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LIZIZ() {
    }

    @Override // com.bytedance.android.live.liveinteract.feed.BaseInteractFeedView
    public final void LIZJ(C12M5<NewPlayerInfoListData> response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // com.bytedance.android.live.liveinteract.feed.BaseInteractFeedView
    public final void LIZLLL() {
    }

    @Override // com.bytedance.android.live.liveinteract.feed.BaseInteractFeedView, com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJLZIJ(HashMap<String, Boolean> talkStateMap) {
        Intrinsics.checkNotNullParameter(talkStateMap, "talkStateMap");
    }

    @Override // com.bytedance.android.live.liveinteract.feed.BaseInteractFeedView
    public String getFeedViewName() {
        return "RadioRoomFeedView";
    }

    @Override // com.bytedance.android.live.liveinteract.feed.BaseInteractFeedView
    public String getTagName() {
        return "AudioRoomFeedView";
    }

    @Override // com.bytedance.android.live.liveinteract.feed.BaseInteractFeedView, com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void onSeiUpdated(SeiAppData seiAppData) {
    }

    @Override // com.bytedance.android.live.liveinteract.feed.BaseInteractFeedView, com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void onViewHolderUnSelected() {
        this.q = false;
    }

    @Override // com.bytedance.android.live.liveinteract.feed.BaseInteractFeedView, com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setLivePlayerClient(ILivePlayerClient iLivePlayerClient) {
    }

    @Override // com.bytedance.android.live.liveinteract.feed.BaseInteractFeedView, com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public void setLivePlayerView(IRenderView iRenderView) {
    }

    @Override // com.bytedance.android.live.liveinteract.feed.BaseInteractFeedView, com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public IKtvComponentFeedView getKtvComponentFeedView() {
        return this.o;
    }

    @Override // X.InterfaceC908770ZeC
    public final void LJIIIIZZ() {
        IKtvComponentFeedView iKtvComponentFeedView = this.o;
        if (iKtvComponentFeedView != null) {
            iKtvComponentFeedView.LJIIIIZZ();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.feed.BaseInteractFeedView, com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public List<ILinkPlayerInfoBridge> getOnlineList() {
        return new ArrayList();
    }

    @Override // X.InterfaceC908770ZeC
    public String getCurrentSingUserId() {
        String currentSingUserIdString;
        IKtvComponentFeedView iKtvComponentFeedView = this.o;
        if (iKtvComponentFeedView == null || (currentSingUserIdString = iKtvComponentFeedView.getCurrentSingUserIdString()) == null) {
            return "";
        }
        return currentSingUserIdString;
    }

    public String getCurrentSingUserIdString() {
        String currentSingUserIdString;
        IKtvComponentFeedView iKtvComponentFeedView = this.o;
        if (iKtvComponentFeedView == null || (currentSingUserIdString = iKtvComponentFeedView.getCurrentSingUserIdString()) == null) {
            return "";
        }
        return currentSingUserIdString;
    }

    @Override // X.InterfaceC908770ZeC
    public Object getKtvSeiModelObject() {
        IKtvComponentFeedView iKtvComponentFeedView = this.o;
        if (iKtvComponentFeedView != null) {
            return iKtvComponentFeedView.getKtvSeiModelObject();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void reset() {
        IRoomBasisData basisRoomData;
        this.j.clear();
        IKtvComponentFeedView iKtvComponentFeedView = this.o;
        if (iKtvComponentFeedView != null) {
            iKtvComponentFeedView.reset();
        }
        IRoom mRoom$liveinteract_impl_release = getMRoom$liveinteract_impl_release();
        if (mRoom$liveinteract_impl_release != null && (basisRoomData = mRoom$liveinteract_impl_release.getBasisRoomData()) != null && Intrinsics.areEqual(basisRoomData.isCustomizeAudioRoom(), Boolean.TRUE)) {
            ((VoiceChatRoomAnchorView) LJ(R.id.a93)).setVisibility(0);
        }
        MessageHub messageHub = this.i;
        if (messageHub != null) {
            messageHub.removeMessageListener(MessageType.ROOM_TEXT_BG_MESSAGE.getIntType(), this.r);
        }
    }

    @Override // X.InterfaceC908770ZeC
    public final void m0(String sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        IKtvComponentFeedView iKtvComponentFeedView = this.o;
        if (iKtvComponentFeedView != null) {
            iKtvComponentFeedView.LJIILJJIL(sei);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.feed.BaseInteractFeedView, com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void L0(MessageHub hub) {
        IWRDSMessageManager iWRDSMessageManager;
        Intrinsics.checkNotNullParameter(hub, "hub");
        this.i = hub;
        if (this.p) {
            hub.removeMessageListener(MessageType.ROOM_TEXT_BG_MESSAGE.getIntType(), this.r);
            MessageHub messageHub = this.i;
            if ((messageHub instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) messageHub) != null) {
                iWRDSMessageManager.addWRDSMessageListener(MessageType.ROOM_TEXT_BG_MESSAGE.getIntType(), this.r);
            }
        }
    }

    public final View LJ(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.g.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.live.liveinteract.feed.BaseInteractFeedView, com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void LJJJJLI(JSONObject seiObj) {
        RadioTextBoardView radioTextBoardView;
        Intrinsics.checkNotNullParameter(seiObj, "seiObj");
        View viewLJ = LJ(R.id.vb__res_0x7f0a8c27);
        if (viewLJ != null && viewLJ.getVisibility() == 0 && this.p && (radioTextBoardView = (RadioTextBoardView) LJ(R.id.vb__res_0x7f0a8c27)) != null) {
            radioTextBoardView.D1(seiObj);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.f.RadioRoomFeedView", "com_bytedance_android_live_liveinteract_feed_RadioRoomFeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.live.liveinteract.feed.BaseInteractFeedView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.f.RadioRoomFeedView", "com_bytedance_android_live_liveinteract_feed_RadioRoomFeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.live.liveinteract.feed.BaseInteractFeedView, com.bytedance.android.livesdkapi.feed.IInteractFeedView
    public final void updateRoom(final IRoom room) {
        boolean zAreEqual;
        IRoomBasisData basisRoomData;
        final View view;
        IVoiceLiveTheme iVoiceLiveThemeDefaultVoiceLiveTheme;
        Intrinsics.checkNotNullParameter(room, "room");
        this.c = room;
        IRoomBasisData basisRoomData2 = room.getBasisRoomData();
        if (basisRoomData2 != null) {
            zAreEqual = Intrinsics.areEqual(basisRoomData2.isCustomizeAudioRoom(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            IRoom mRoom$liveinteract_impl_release = getMRoom$liveinteract_impl_release();
            if (mRoom$liveinteract_impl_release == null || (iVoiceLiveThemeDefaultVoiceLiveTheme = mRoom$liveinteract_impl_release.getVoiceLiveTheme()) == null || (2 != iVoiceLiveThemeDefaultVoiceLiveTheme.getBgType() && 5 != iVoiceLiveThemeDefaultVoiceLiveTheme.getBgType())) {
                iVoiceLiveThemeDefaultVoiceLiveTheme = LiveAudioBgConfig.defaultVoiceLiveTheme();
            }
            LiveThemeController liveThemeController = this.n;
            if (liveThemeController != null) {
                liveThemeController.unload(iVoiceLiveThemeDefaultVoiceLiveTheme);
            }
            this.f1990m = null;
            this.n = null;
        }
        C0C3V.LIZ.LIZJ(getMRoom$liveinteract_impl_release(), true);
        ((VoiceChatRoomAnchorView) LJ(R.id.a93)).LJI(room);
        ((VoiceChatRoomAnchorView) LJ(R.id.a93)).LJ(1);
        Object parent = getParent();
        if ((parent instanceof View) && (view = (View) parent) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Q5g
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IVoiceLiveTheme voiceLiveTheme;
                    Activity activity;
                    Activity activity2;
                    int iLJIIIZ = (int) (UtilityKotlinExtentionsKt.LJIIIZ(136) * (view.getWidth() / C1621630sBy.LJJI()));
                    LayoutParamExtensionsKt.LJIILL(this.LJ(R.id._08__res_0x7f0ab104), iLJIIIZ);
                    LayoutParamExtensionsKt.LJIIJ(this.LJ(R.id._08__res_0x7f0ab104), iLJIIIZ);
                    int i = (int) (iLJIIIZ * 1.5f);
                    LayoutParamExtensionsKt.LJIILL(this.LJ(R.id.vbz), i);
                    LayoutParamExtensionsKt.LJIIJ(this.LJ(R.id.vbz), i);
                    LayoutParamExtensionsKt.LJIILL(this.LJ(R.id.y_5), i);
                    LayoutParamExtensionsKt.LJIIJ(this.LJ(R.id.y_5), i);
                    LayoutParamExtensionsKt.LJIIJ(this.LJ(R.id.amf), i);
                    if (((ViewGroup) this.LJ(R.id.a9z)).indexOfChild(this.k) < 0) {
                        HSImageView hSImageView = this.k;
                        Context context = this.getContext();
                        if (context instanceof Activity) {
                            activity2 = (Activity) context;
                        } else {
                            activity2 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, new FrameLayout.LayoutParams(-1, C670250QAq.LIZLLL(activity2)));
                        ((ViewGroup) this.LJ(R.id.a9z)).addView(this.k, 0);
                    }
                    if (((ViewGroup) this.LJ(R.id.a9z)).indexOfChild(this.l) < 0) {
                        HSImageView hSImageView2 = this.l;
                        Context context2 = this.getContext();
                        if (context2 instanceof Activity) {
                            activity = (Activity) context2;
                        } else {
                            activity = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView2, new FrameLayout.LayoutParams(-1, C670250QAq.LIZLLL(activity)));
                        ((ViewGroup) this.LJ(R.id.a9z)).addView(this.l, 1);
                    }
                    IVoiceLiveTheme voiceLiveTheme2 = room.getVoiceLiveTheme();
                    if (voiceLiveTheme2 != null) {
                        VoiceChatRoomAnchorView voiceChatRoomAnchorView = (VoiceChatRoomAnchorView) this.LJ(R.id.a93);
                        voiceChatRoomAnchorView.getClass();
                        voiceChatRoomAnchorView.r = voiceLiveTheme2;
                        voiceChatRoomAnchorView.LIZLLL();
                    }
                    C668840Q5f c668840Q5f = this;
                    IRoom mRoom$liveinteract_impl_release2 = c668840Q5f.getMRoom$liveinteract_impl_release();
                    if (mRoom$liveinteract_impl_release2 != null && (voiceLiveTheme = mRoom$liveinteract_impl_release2.getVoiceLiveTheme()) != null && (2 == voiceLiveTheme.getBgType() || 5 == voiceLiveTheme.getBgType())) {
                        LiveThemeController liveThemeController2 = c668840Q5f.n;
                        if (liveThemeController2 != null) {
                            liveThemeController2.changeTheme(voiceLiveTheme);
                        }
                        if (C0Q6W.LJLJJLL() && voiceLiveTheme.isUgcImage()) {
                            c668840Q5f.LJ(R.id.vbt).setVisibility(0);
                        } else {
                            c668840Q5f.LJ(R.id.vbt).setVisibility(8);
                        }
                    } else {
                        LiveThemeController liveThemeController3 = c668840Q5f.n;
                        if (liveThemeController3 != null) {
                            liveThemeController3.changeTheme(LiveAudioBgConfig.defaultVoiceLiveTheme());
                        }
                    }
                    IKtvComponentFeedView iKtvComponentFeedView = this.o;
                    if (iKtvComponentFeedView != null) {
                        iKtvComponentFeedView.updateRoom(room);
                    }
                }
            });
        }
        IRoom mRoom$liveinteract_impl_release2 = getMRoom$liveinteract_impl_release();
        if (mRoom$liveinteract_impl_release2 != null && (basisRoomData = mRoom$liveinteract_impl_release2.getBasisRoomData()) != null && Intrinsics.areEqual(basisRoomData.isCustomizeAudioRoom(), Boolean.TRUE)) {
            ((VoiceChatRoomAnchorView) LJ(R.id.a93)).setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Q5i] */
    public C668840Q5f(Context context, int i) {
        ViewGroup.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        IVoiceLiveTheme voiceLiveTheme;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super(context, i, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = new LinkedHashMap();
        this.h = "AudioRoomFeedView";
        this.j = new CompositeDisposable();
        HSImageView hSImageView = new HSImageView(context);
        this.k = hSImageView;
        HSImageView hSImageView2 = new HSImageView(context);
        this.l = hSImageView2;
        this.p = C668970Q5s.LIZLLL();
        this.r = new OnMessageListener() { // from class: X.0Q5i
            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage iMessage) {
                String anchorId;
                String idStr;
                if (iMessage instanceof IRoomTextBgMessage) {
                    C668840Q5f c668840Q5f = this.a;
                    IRoomTextBgMessage iRoomTextBgMessage = (IRoomTextBgMessage) iMessage;
                    c668840Q5f.getClass();
                    if (C666900Pz3.LIZ(c668840Q5f.getShowFrom()) && c668840Q5f.p) {
                        if (iRoomTextBgMessage.getPlaceholder() == 1) {
                            RoomTextBg textBg = iRoomTextBgMessage.getTextBg();
                            if (textBg != null) {
                                View viewLJ = c668840Q5f.LJ(R.id.vb__res_0x7f0a8c27);
                                if (viewLJ != null) {
                                    viewLJ.setVisibility(0);
                                }
                                RadioTextBoardView radioTextBoardView = (RadioTextBoardView) c668840Q5f.LJ(R.id.vb__res_0x7f0a8c27);
                                if (radioTextBoardView != null) {
                                    radioTextBoardView.H1(C259990A0s.LIZ(textBg));
                                }
                                if (!c668840Q5f.q) {
                                    c668840Q5f.q = true;
                                    HashMap map = new HashMap();
                                    map.put("live_type", "voice_live");
                                    map.put("function_type2", "live");
                                    map.put("voice_mode", "head");
                                    map.put("action_type", "show");
                                    IRoom mRoom$liveinteract_impl_release = c668840Q5f.getMRoom$liveinteract_impl_release();
                                    String str = "0";
                                    if (mRoom$liveinteract_impl_release == null || (anchorId = mRoom$liveinteract_impl_release.getAnchorId()) == null) {
                                        anchorId = "0";
                                    }
                                    map.put("anchor_id", anchorId);
                                    IRoom mRoom$liveinteract_impl_release2 = c668840Q5f.getMRoom$liveinteract_impl_release();
                                    if (mRoom$liveinteract_impl_release2 != null && (idStr = mRoom$liveinteract_impl_release2.getIdStr()) != null) {
                                        str = idStr;
                                    }
                                    map.put("room_id", str);
                                    MiddlewareLiveLogger.inst().sendLog("livesdk_live_text_show_play", map, new Object[0]);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        RadioTextBoardView radioTextBoardView2 = (RadioTextBoardView) c668840Q5f.LJ(R.id.vb__res_0x7f0a8c27);
                        if (radioTextBoardView2 != null) {
                            radioTextBoardView2.E1();
                            radioTextBoardView2.g = null;
                        }
                        View viewLJ2 = c668840Q5f.LJ(R.id.vb__res_0x7f0a8c27);
                        if (viewLJ2 == null) {
                            return;
                        }
                        viewLJ2.setVisibility(8);
                    }
                }
            }
        };
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d428a, this);
        if (C666900Pz3.LIZ(i)) {
            View viewLJ = LJ(R.id.a93);
            layoutParams = viewLJ != null ? viewLJ.getLayoutParams() : null;
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = UtilityKotlinExtentionsKt.LJIIJ(108);
            }
        } else {
            View viewLJ2 = LJ(R.id.a93);
            layoutParams = viewLJ2 != null ? viewLJ2.getLayoutParams() : null;
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams) != null) {
                layoutParams2.topToTop = 0;
                layoutParams2.bottomToBottom = 0;
                layoutParams2.leftToLeft = 0;
                layoutParams2.rightToRight = 0;
                layoutParams2.setMargins(0, 0, 0, 0);
            }
            LJ(R.id.vb__res_0x7f0a8c27).setVisibility(8);
        }
        VoiceChatRoomAnchorView voiceChatRoomAnchorView = (VoiceChatRoomAnchorView) LJ(R.id.a93);
        if (voiceChatRoomAnchorView != null) {
            voiceChatRoomAnchorView.setUserNameVisibility(8);
        }
        setClickable(false);
        this.f1990m = new C669300Q6z(hSImageView, hSImageView2, new BackgroundLoadCallback() { // from class: X.0Q5h
            @Override // com.bytedance.android.live.ui.BackgroundLoadCallback
            public final void onStart(IVoiceLiveTheme theme, IImageModel iImageModel) {
                Intrinsics.checkNotNullParameter(theme, "theme");
                String str = this.LIZ.h;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStart#theme:");
                sb.append(theme);
                ALogger.i(str, StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.android.live.ui.BackgroundLoadCallback
            public final void onComplete(boolean z, IVoiceLiveTheme theme, IImageModel iImageModel) {
                Intrinsics.checkNotNullParameter(theme, "theme");
                String str = this.LIZ.h;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onComplete#success:");
                sb.append(z);
                sb.append(",theme:");
                sb.append(theme);
                ALogger.i(str, StringBuilderCache.release(sb));
            }
        });
        C662690PsG c662690PsG = new C662690PsG();
        C669300Q6z c669300Q6z = this.f1990m;
        Intrinsics.checkNotNull(c669300Q6z);
        c662690PsG.setBackground(c669300Q6z);
        this.n = c662690PsG.create();
        IRoom mRoom$liveinteract_impl_release = getMRoom$liveinteract_impl_release();
        if (mRoom$liveinteract_impl_release != null && (voiceLiveTheme = mRoom$liveinteract_impl_release.getVoiceLiveTheme()) != null && (2 == voiceLiveTheme.getBgType() || 5 == voiceLiveTheme.getBgType())) {
            LiveThemeController liveThemeController = this.n;
            if (liveThemeController != null) {
                liveThemeController.load(voiceLiveTheme);
            }
        } else {
            LiveThemeController liveThemeController2 = this.n;
            if (liveThemeController2 != null) {
                liveThemeController2.load(LiveAudioBgConfig.defaultVoiceLiveTheme());
            }
        }
        IKtvComponentFeedView ktvComponentFeedView = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getKtvComponentFeedView(context, false);
        this.o = ktvComponentFeedView;
        ConstraintLayout.LayoutParams layoutParamsLIZJ = C670250QAq.LIZJ(11, R.id.wmd);
        if (ktvComponentFeedView != null) {
            ktvComponentFeedView.LJJLJ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rmz), layoutParamsLIZJ);
        }
    }
}
