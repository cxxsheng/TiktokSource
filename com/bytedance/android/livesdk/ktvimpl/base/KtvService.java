package com.bytedance.android.livesdk.ktvimpl.base;

import X.AbstractC1429590nCE;
import X.AbstractC653060Pcj;
import X.AbstractC654000PeF;
import X.C067E;
import X.C078W;
import X.C07ED;
import X.C0C07;
import X.C0C61;
import X.C0C62;
import X.C0C8C;
import X.C0C95;
import X.C0CC0;
import X.C0CC1;
import X.C0CC2;
import X.C0CC3;
import X.C0CCM;
import X.C0CDU;
import X.C0CF1;
import X.C0PCZ;
import X.C0PMM;
import X.C0PO0;
import X.C0PO1;
import X.C0PQ6;
import X.C0PQW;
import X.C0PR0;
import X.C0PR1;
import X.C0PS0;
import X.C0PSC;
import X.C0PSE;
import X.C0PU0;
import X.C0PVZ;
import X.C0PW2;
import X.C0PWA;
import X.C0PWF;
import X.C0PWG;
import X.C0PWJ;
import X.C0PWK;
import X.C0PWL;
import X.C0PWM;
import X.C0PWN;
import X.C0PWO;
import X.C0PWP;
import X.C0PWW;
import X.C0PXH;
import X.C0PY3;
import X.C0Q6W;
import X.C1295704vQ;
import X.C1627510sLS;
import X.C1634230sWI;
import X.C1732906jk;
import X.C183P;
import X.C183Q;
import X.C1944807cp;
import X.C268680AYd;
import X.C269190Aa2;
import X.C269530Aaa;
import X.C269690Aaq;
import X.C269730Aau;
import X.C269750Aaw;
import X.C269780Aaz;
import X.C269790Ab0;
import X.C269830Ab4;
import X.C269920AbD;
import X.C269950AbG;
import X.C270760AcZ;
import X.C271160AdD;
import X.C289910BHu;
import X.C298690BgW;
import X.C307620Buv;
import X.C309360Bxj;
import X.C309490Bxw;
import X.C310440BzT;
import X.C310600Bzj;
import X.C311420C2n;
import X.C313120C9b;
import X.C313670CBe;
import X.C313870CBy;
import X.C313880CBz;
import X.C314320CDr;
import X.C648140PNp;
import X.C648290POe;
import X.C648300POf;
import X.C648340POj;
import X.C648350POk;
import X.C648360POl;
import X.C648770PQa;
import X.C648950PQs;
import X.C649510PSw;
import X.C650040PUx;
import X.C650330PWa;
import X.C653690Pdk;
import X.C654320Pel;
import X.C654560Pf9;
import X.C654590PfC;
import X.C668970Q5s;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1564405xf;
import X.InterfaceC1591810rPs;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC2359281HGx;
import X.InterfaceC269540Aab;
import X.InterfaceC269770Aay;
import X.InterfaceC269810Ab2;
import X.InterfaceC271070Ad4;
import X.InterfaceC311570C3c;
import X.InterfaceC313370CAa;
import X.InterfaceC313580CAv;
import X.InterfaceC313930CCe;
import X.InterfaceC314030CCo;
import X.InterfaceC639450Ovs;
import X.InterfaceC644870PBa;
import X.InterfaceC648780PQb;
import X.InterfaceC648860PQj;
import X.InterfaceC649360PSh;
import X.InterfaceC649520PSx;
import X.InterfaceC650530PWu;
import X.InterfaceC653610Pdc;
import X.InterfaceC653770Pds;
import X.InterfaceC654080PeN;
import X.InterfaceC654660PfJ;
import X.InterfaceC656580PiP;
import X.InterfaceC669620Q8f;
import X.InterfaceC670190QAk;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.live.ktv.common.ordersong.feedback.KtvFeedbackDialog;
import com.bytedance.android.live.ktv.common.speech.CoverSpeechRecognizer;
import com.bytedance.android.live.ktv.common.speech.LinkSpeechRecognizer;
import com.bytedance.android.live.ktv.common.speech.LyricsRecognizer;
import com.bytedance.android.live.ktv.common.speech.SpeechRecognizer;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkMatchType;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkerHeadRenderInfo;
import com.bytedance.android.live.multilink.ktv.SongUniqueInfo;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.android.livesdk.ktvapi.AbsKtvControlWidget;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.KtvConflictScene;
import com.bytedance.android.livesdk.ktvapi.KtvSingerChangedEvent;
import com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.base.lyricmodule.ScrollLyricService;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt;
import com.bytedance.android.livesdk.ktvimpl.base.view.KtvGroupListDialogFragment;
import com.bytedance.android.livesdk.ktvimpl.crossplatform.earmonitor.KtvEarMonitor;
import com.bytedance.android.livesdk.ktvimpl.feed.KtvRoomFeedContainer;
import com.bytedance.android.livesdk.ktvimpl.ksong.base.view.KtvComponentFeedView;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.behavior.ToolbarKtvRoomSelectSongBehavior;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.previewsongs.KtvPreviewSongsViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.switchmode.KTVSingModeSettingDialog;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.card.KtvRoomCardWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvGroupViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvRoomAnchorWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvRoomGuestWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.anchor.RealTimeChorusAnchorWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.guest.RealTimeChorusGuestWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.video.VideoChorusFeedWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.video.VideoChorusWidget;
import com.bytedance.android.livesdk.ktvimpl.speech.LyricsRecognitionContext;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData;
import com.bytedance.android.livesdk.message.linker.LinkmicInfoWithRtcInfoData;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OpenKSongEvent;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.LiveComponentStrategySwitch;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerChangeMediaInfoContent;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class KtvService implements IKtvService {
    public static final C0PWL Companion = new Object() { // from class: X.0PWL
    };
    public String enterRoomType;
    public WeakReference<KtvContext> mKtvContextRef;
    public WeakReference<InterfaceC649360PSh> mRoomWidgetViewModelRef;

    @Deprecated(message = "")
    public static /* synthetic */ void getMKtvContextRef$annotations() {
    }

    @Deprecated(message = "")
    public static /* synthetic */ void getMRoomWidgetViewModelRef$annotations() {
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public int getTtliveViewKtvRoomFeedResId(boolean z) {
        return z ? R.layout.__res_0x7f0d4275 : R.layout.__res_0x7f0d4273;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isEnableMvStage() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public String getEnterRoomType() {
        return this.enterRoomType;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC670190QAk getKtvComponentFeedViewService() {
        return new InterfaceC670190QAk() { // from class: X.0PWI
            @Override // X.InterfaceC670190QAk
            public final IKtvComponentFeedView getKtvComponentFeedView() {
                return ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getKtvComponentFeedView(C1621630sBy.LJI(), false);
            }
        };
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Widget createConcertWidget() {
        return new C0PO0();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC669620Q8f createVideoChorusFeedWidget() {
        return new VideoChorusFeedWidget();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Widget createVideoChorusWidget() {
        return new VideoChorusWidget();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public LayerDescriptor<MiddlewareBaseLayerContext> getKtvAudioRoomWidgetDescriptor() {
        return new C067E<MiddlewareBaseLayerContext>() { // from class: X.06Es
            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getWidgetClassByType(AbsKtvControlWidget.WidgetType.KTV_AUDIO_ROOM);
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_3;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return C1616906Eq.LIZ(layerContext2);
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getKtvRoomAccess();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                int iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070dbb);
                ElementConstraint elementConstraint = new ElementConstraint(0.0f, 3);
                ElementConstraint.Side side = ElementConstraint.Side.BOTTOM;
                elementConstraint.LJ(side, side, UtilityKotlinExtentionsKt.LJIIJJI(iLJIIIIZZ));
                ElementConstraint.Side side2 = ElementConstraint.Side.RIGHT;
                elementConstraint.LJ(side2, side2, 12.0f);
                return elementConstraint;
            }
        };
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public String getKtvRoomCurrentSingerIdStr() {
        return getKtvRoomCurrentSingerIdString();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isKtvChallengeOpened() {
        return C0PSE.LIZ();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isKtvComponentV2Enable() {
        ArrayList<Integer> arrayList = C269830Ab4.LIZ;
        C309490Bxw.LIZJ();
        return true;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void onChallengeIconShow() {
        KtvLoggerHelper.LJJJLIIL("link_interact_panel_tab");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC653770Pds prepareMvService() {
        return new C653690Pdk();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public C078W provideKtvRoomBehavior() {
        return new ToolbarKtvRoomSelectSongBehavior();
    }

    public KtvService() {
        ServiceManager.registerService(IKtvService.class, this);
        this.enterRoomType = "";
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public C0PWO createOpusMvService() {
        return new C0PXH();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC269540Aab getChorusService() {
        C307620Buv.f.getClass();
        return C269530Aaa.LIZJ();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public HashMap<String, String> getGiftReportParam() {
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null) {
            return ktvContextLJI.e;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC1162204Zt<Integer> getKtvComponentStatusChangedObservable() {
        KtvContext.L1.getClass();
        return C0PWP.LJI().ll1();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public C0PWN getOpusPreviewDialogBuilder() {
        return new C654590PfC();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean hasEnterMultiChorusQueue() {
        C298690BgW.f.getClass();
        return C271160AdD.LIZJ();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isCurrentUserIsSinger() {
        KtvContext.L1.getClass();
        return C0PWP.LJI().Fl1();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isInRealTimeChorus() {
        C311420C2n.c.getClass();
        return C648770PQa.LJI();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Pair<String, InterfaceC2359281HGx> provideKtvBizParamInjector() {
        return new Pair<>("KtvBizParamInjectorId", new InterfaceC2359281HGx() { // from class: X.0BzI
            public static final Set<String> b = SetsKt__SetsKt.setOf((Object[]) new String[]{"livesdk_live_music_icon_show", "livesdk_live_music_icon_click", "livesdk_anchor_playmode_open_success", "livesdk_anchor_playmode_over", "livesdk_anchor_ksong_show", "livesdk_anchor_ksong_request_song_show", "livesdk_anchor_ksong_request_button_click", "livesdk_ksong_request_song_success", "livesdk_anchor_ksong_play", "livesdk_anchor_ksong_play_duration", "livesdk_anchor_ksong_button_click", "livesdk_anchor_ksong_allow_button_click", "livesdk_anchor_ksong_allow_button_click_result", "livesdk_anchor_ksong_apply_msg_show", "livesdk_anchor_ksong_accept_button_click", "livesdk_anchor_ksong_popup_show", "livesdk_anchor_ksong_popup_click", "livesdk_anchor_audience_connection_pass", "livesdk_anchor_audience_connection_open_success", "livesdk_anchor_audience_connection_over", "livesdk_audience_playmode_room_watch", "livesdk_audience_playmode_room_watch_duration", "livesdk_audience_ksong_want_listen_button_click", "livesdk_guest_connection_pre_apply", "livesdk_guest_connection_apply", "livesdk_guest_apply_withdraw", "livesdk_guest_connection_success", "livesdk_guest_connection_over", "livesdk_anchor_ksong_collect_icon_click", "livesdk_anchor_ksong_request_search", "livesdk_anchor_ksong_request_search_click", "livesdk_anchor_ksong_request_search_success", "livesdk_audience_ksong_icon_click", "livesdk_audience_ksong_icon_show"});

            @Override // X.InterfaceC2359281HGx
            public final void A1() {
            }

            @Override // X.InterfaceC2359281HGx
            public final void LJJJLIIL() {
            }

            @Override // X.InterfaceC2359281HGx
            public final void f9(String eventName, Map<String, String> params) {
                String strLJJJLIIL;
                C0C3O multiDataHolderExternal;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                if (eventName.length() > 0 && b.contains(eventName)) {
                    String str = KtvLoggerHelper.LIZLLL;
                    IMultiLinkServiceExternal iMultiLinkServiceExternal = (IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class);
                    if (iMultiLinkServiceExternal == null || (multiDataHolderExternal = iMultiLinkServiceExternal.getMultiDataHolderExternal()) == null || (strLJJJLIIL = multiDataHolderExternal.LJJJLIIL()) == null) {
                        strLJJJLIIL = "";
                    }
                    params.put(str, strLJJJLIIL);
                }
            }
        });
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Pair<String, InterfaceC2359281HGx> provideStageModeLogInjector() {
        return new Pair<>("KtvStageModeLogInjectorId", new InterfaceC2359281HGx() { // from class: X.0BeA
            @Override // X.InterfaceC2359281HGx
            public final void A1() {
            }

            @Override // X.InterfaceC2359281HGx
            public final void LJJJLIIL() {
            }

            @Override // X.InterfaceC2359281HGx
            public final void f9(String eventName, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                params.put("ktv_stage_mode", UGCMonitor.TYPE_VIDEO);
            }
        });
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void tryAutoFastMatch() {
        C0CC1.LJIIJJI.getClass();
        C0CC1 c0cc1LIZ = C0CC0.LIZ();
        if (c0cc1LIZ != null) {
            c0cc1LIZ.tryAutoFastMatch();
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Object cameraManager() {
        InterfaceC314030CCo.LJIIIZ.getClass();
        InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
        if (interfaceC314030CCoLIZ != null) {
            return interfaceC314030CCoLIZ.cameraManager();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC1162204Zt<Boolean> getCurrentIsMultipleKtvModeObservable() {
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null) {
            return (InterfaceC1162204Zt) ktvContextLJI.f6674O.LIZ(ktvContextLJI, KtvContext.P1[28]);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC1162704Zy<KtvMusic> getCurrentSongOfSelf() {
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null) {
            return (InterfaceC1162704Zy) ktvContextLJI.f6678t.LIZ(ktvContextLJI, KtvContext.P1[9]);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC1162204Zt<Boolean> getHasBgm() {
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null) {
            return ktvContextLJI.gl1();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean getHideLyricsWhenSubtitleOpenSwitch() {
        C269730Aau c269730Aau;
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null && (c269730Aau = (C269730Aau) mutableLiveDataLIZIZ.getValue()) != null) {
            return c269730Aau.LIZLLL;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Observable<Integer> getKtvAllStateObservable() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtIl1;
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162204ZtIl1 = ktvContextLJI.il1()) != null) {
            return interfaceC1162204ZtIl1.onValueChanged();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public C0PW2 getKtvRoomInfo() {
        InterfaceC1162204Zt<C0PW2> interfaceC1162204ZtQl1;
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162204ZtQl1 = ktvContextLJI.ql1()) != null) {
            return interfaceC1162204ZtQl1.getValue();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC313370CAa getLinkmicReturnRoomParams() {
        C0CC1.LJIIJJI.getClass();
        C0CC1 c0cc1LIZ = C0CC0.LIZ();
        if (c0cc1LIZ != null) {
            return c0cc1LIZ.getLinkmicReturnRoomParams();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC644870PBa getLyricsRecognizer() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(LyricsRecognitionContext.class);
        if (!(c1627510sLSLJFF instanceof LyricsRecognitionContext)) {
            c1627510sLSLJFF = null;
        }
        LyricsRecognitionContext lyricsRecognitionContext = (LyricsRecognitionContext) c1627510sLSLJFF;
        if (lyricsRecognitionContext == null) {
            return null;
        }
        return (LyricsRecognizer) lyricsRecognitionContext.b.getValue();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Observable<C0PQ6> getMusicPlayProgressObservable() {
        InterfaceC1162704Zy<KtvCoreController> interfaceC1162704ZyNl1;
        KtvCoreController value;
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162704ZyNl1 = ktvContextLJI.nl1()) != null && (value = interfaceC1162704ZyNl1.getValue()) != null) {
            return value.LJIIIZ;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Object getRealTimeChorusMicManager() {
        InterfaceC648860PQj.LLLIIIL.getClass();
        InterfaceC648860PQj interfaceC648860PQjLIZ = C314320CDr.LIZ();
        if (interfaceC648860PQjLIZ != null) {
            return interfaceC648860PQjLIZ.getRealTimeChorusMicManager();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public kotlin.Pair<String, Map<String, Map<String, List<Object>>>> getRoomWrdsListenerData() {
        InterfaceC648860PQj.LLLIIIL.getClass();
        InterfaceC648860PQj interfaceC648860PQjLIZ = C314320CDr.LIZ();
        if (interfaceC648860PQjLIZ != null) {
            return interfaceC648860PQjLIZ.getRoomWrdsListenerData();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isAudienceSingEnableSwitchOn() {
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyJl1;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyJl1 = c650330PWaLIZ.jl1()) != null) {
            return Intrinsics.areEqual(interfaceC1162704ZyJl1.getValue(), Boolean.TRUE);
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isKtvIsSingingState() {
        C0PVZ curState;
        KtvContext.L1.getClass();
        InterfaceC649360PSh value = C0PWP.LJI().ol1().getValue();
        if (value != null) {
            curState = value.getCurState();
        } else {
            curState = null;
        }
        return curState instanceof C0PWA;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC1162204Zt<Boolean> isPushingExternalVideo() {
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null) {
            return ktvContextLJI.Il1();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC1162704Zy<Integer> ktvCardState() {
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null) {
            return ktvContextLJI.jl1();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC1616790s4A<KtvSingerChangedEvent> ktvComponentSingerChangedEvent() {
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null) {
            return ktvContextLJI.kl1();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public OrderInfo ktvCurrentSingerOrderInfo() {
        InterfaceC1162704Zy<OrderInfo> interfaceC1162704ZyPl1;
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162704ZyPl1 = ktvContextLJI.pl1()) != null) {
            return interfaceC1162704ZyPl1.getValue();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC1616790s4A<?> ktvStageReadyEvent() {
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null) {
            return (InterfaceC1616790s4A) ktvContextLJI.E.LIZ(ktvContextLJI, KtvContext.P1[20]);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC1616790s4A<?> orderedListChangeEvent() {
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null) {
            return ktvContextLJI.rl1();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC1616790s4A<?> stageChangeToIdleEvent() {
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null) {
            return (InterfaceC1616790s4A) ktvContextLJI.z.LIZ(ktvContextLJI, KtvContext.P1[15]);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC1616790s4A<?> stageChangeToPreparedEvent() {
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null) {
            return (InterfaceC1616790s4A) ktvContextLJI.A.LIZ(ktvContextLJI, KtvContext.P1[16]);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean canSilenceSelf() {
        if (C310600Bzj.LIZ()) {
            C0CF1.LLLIIIIL.getClass();
            C0CF1 c0cf1LIZ = C0CC3.LIZ();
            if (c0cf1LIZ == null) {
                return false;
            }
            return c0cf1LIZ.canSilenceSelf();
        }
        InterfaceC314030CCo.LJIIIZ.getClass();
        InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
        if (interfaceC314030CCoLIZ == null) {
            return false;
        }
        return interfaceC314030CCoLIZ.canSilenceSelf();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC644870PBa createSpeechRecognizer() {
        if (KtvSettingHelper.LJIL().LJIIIIZZ()) {
            return new LinkSpeechRecognizer();
        }
        if (KtvSettingHelper.LJIL().LJII()) {
            return new CoverSpeechRecognizer();
        }
        return new SpeechRecognizer();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean currentIsMultipleKtvMode() {
        InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ;
        C310440BzT value;
        InterfaceC1162204Zt<Set<Integer>> interfaceC1162204ZtBl1;
        Set<Integer> value2;
        C0C62 c0c62LJFF = C309360Bxj.LJFF();
        if (c0c62LJFF != null && (interfaceC1702406epLJIJ = c0c62LJFF.LJIJ()) != null && (value = interfaceC1702406epLJIJ.getValue()) != null && (interfaceC1162204ZtBl1 = value.bl1()) != null && (value2 = interfaceC1162204ZtBl1.getValue()) != null) {
            return value2.contains(10);
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean currentIsMultipleKtvModeV2() {
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyJl1;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ == null || (interfaceC1162704ZyJl1 = c650330PWaLIZ.jl1()) == null || !Intrinsics.areEqual(interfaceC1162704ZyJl1.getValue(), Boolean.TRUE)) {
            return false;
        }
        ArrayList<Integer> arrayList = C269830Ab4.LIZ;
        if (!C269830Ab4.LIZ.contains(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()))) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void finishAudioTalk() {
        C311420C2n.c.getClass();
        if (C648770PQa.LJI()) {
            C0PQW.LLLIIII.getClass();
            C0PQW c0pqwLIZ = C0CC2.LIZ();
            if (c0pqwLIZ != null) {
                c0pqwLIZ.finishAudioTalk();
                return;
            }
            return;
        }
        InterfaceC313930CCe.LJIIJ.getClass();
        InterfaceC313930CCe interfaceC313930CCeLIZ = C313880CBz.LIZ();
        if (interfaceC313930CCeLIZ == null) {
            return;
        }
        interfaceC313930CCeLIZ.finishAudioTalk();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Object getInteractAnimationService() {
        if (C310600Bzj.LIZ()) {
            C0CF1.LLLIIIIL.getClass();
            C0CF1 c0cf1LIZ = C0CC3.LIZ();
            if (c0cf1LIZ == null) {
                return null;
            }
            return c0cf1LIZ.getInteractAnimationService();
        }
        InterfaceC314030CCo.LJIIIZ.getClass();
        InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
        if (interfaceC314030CCoLIZ == null) {
            return null;
        }
        return interfaceC314030CCoLIZ.getInteractAnimationService();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean getKtvComponentLyricsViewShowStatus() {
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        NextLiveData<Boolean> nextLiveData;
        Boolean value2;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (nextLiveData = value.f1951m) != null && (value2 = nextLiveData.getValue()) != null) {
            return value2.booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public String getKtvRoomCurrentSingerIdString() {
        InterfaceC649360PSh interfaceC649360PSh;
        C0PVZ curState;
        MusicPanel musicPanelLIZIZ;
        KtvMusic music;
        OrderInfo orderInfoLJJ;
        InteractiveSongUserInfo interactiveSongUserInfo;
        String idString;
        WeakReference<InterfaceC649360PSh> weakReference = this.mRoomWidgetViewModelRef;
        if (weakReference == null || (interfaceC649360PSh = weakReference.get()) == null || (curState = interfaceC649360PSh.getCurState()) == null || (musicPanelLIZIZ = curState.LIZIZ()) == null || (music = musicPanelLIZIZ.getMusic()) == null || (orderInfoLJJ = music.LJJ()) == null || (interactiveSongUserInfo = orderInfoLJJ.topUser) == null || (idString = interactiveSongUserInfo.getIdString()) == null) {
            return "";
        }
        return idString;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public ILinkUserInfoCenter<ILinkPlayerInfoBridge> getLinkUserInfoCenter() {
        if (C310600Bzj.LIZ()) {
            C0CF1.LLLIIIIL.getClass();
            C0CF1 c0cf1LIZ = C0CC3.LIZ();
            if (c0cf1LIZ == null) {
                return null;
            }
            return c0cf1LIZ.getLinkUserInfoCenter();
        }
        InterfaceC314030CCo.LJIIIZ.getClass();
        InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
        if (interfaceC314030CCoLIZ == null) {
            return null;
        }
        return interfaceC314030CCoLIZ.getLinkUserInfoCenter();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public String getRecentSongInfo() {
        List<String> list;
        KtvContext.L1.getClass();
        StringBuilder sb = new StringBuilder();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (list = ktvContextLJI.f6673J) != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public C0CDU getVideoChorusService() {
        InterfaceC1702506eq interfaceC1702506eq;
        C648350POk.f.getClass();
        C648350POk c648350POkLIZ = C648300POf.LIZ();
        if (c648350POkLIZ != null && (interfaceC1702506eq = (InterfaceC1702506eq) c648350POkLIZ.c.LIZ(c648350POkLIZ, C648350POk.g[1])) != null) {
            return (C0CDU) interfaceC1702506eq.getValue();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean hasSelfPrivateSong() {
        C0PS0 orderedSongDataContext$default = getOrderedSongDataContext$default(this, false, 1, null);
        if (orderedSongDataContext$default == null) {
            return false;
        }
        for (SongUniqueInfo songUniqueInfo : orderedSongDataContext$default.bl1()) {
            if (Intrinsics.areEqual(songUniqueInfo.getUserId(), ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
                if (songUniqueInfo == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean inMultipleKtv() {
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyJl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtCl1;
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162204ZtCl1 = ktvContextLJI.cl1()) != null && interfaceC1162204ZtCl1.getValue().intValue() == 3) {
            return true;
        }
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyJl1 = c650330PWaLIZ.jl1()) != null && Intrinsics.areEqual(interfaceC1162704ZyJl1.getValue(), Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean inMultipleKtvOld() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtCl1;
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162204ZtCl1 = ktvContextLJI.cl1()) != null && interfaceC1162204ZtCl1.getValue().intValue() == 3) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isEngineOn() {
        if (C310600Bzj.LIZ()) {
            C0CF1.LLLIIIIL.getClass();
            C0CF1 c0cf1LIZ = C0CC3.LIZ();
            if (c0cf1LIZ == null) {
                return false;
            }
            return c0cf1LIZ.isEngineOn();
        }
        InterfaceC314030CCo.LJIIIZ.getClass();
        InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
        if (interfaceC314030CCoLIZ == null) {
            return false;
        }
        return interfaceC314030CCoLIZ.isEngineOn();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isKtvComponentOpen() {
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        Integer value;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyDl1 = c650330PWaLIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null && value.intValue() == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isMultiChorusEnable() {
        C269730Aau c269730Aau;
        C650330PWa c650330PWaLIZ;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        Integer value;
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ == null || (c269730Aau = (C269730Aau) mutableLiveDataLIZIZ.getValue()) == null || !c269730Aau.LIZIZ || (c650330PWaLIZ = C268680AYd.LIZ()) == null || (interfaceC1162704ZyDl1 = c650330PWaLIZ.dl1()) == null || (value = interfaceC1162704ZyDl1.getValue()) == null || value.intValue() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Object muteManager() {
        if (C310600Bzj.LIZ()) {
            C0CF1.LLLIIIIL.getClass();
            C0CF1 c0cf1LIZ = C0CC3.LIZ();
            if (c0cf1LIZ == null) {
                return null;
            }
            return c0cf1LIZ.muteManager();
        }
        InterfaceC314030CCo.LJIIIZ.getClass();
        InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
        if (interfaceC314030CCoLIZ == null) {
            return null;
        }
        return interfaceC314030CCoLIZ.muteManager();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void removeKtvComponent() {
        InterfaceC1162704Zy<C269780Aaz> interfaceC1162704ZyCl1;
        ArrayList<Integer> arrayList = C269830Ab4.LIZ;
        C309490Bxw.LIZJ();
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyCl1 = c650330PWaLIZ.cl1()) != null) {
            interfaceC1162704ZyCl1.setValue(new C269780Aaz(0, null, null, null, null, null, null, null, 254));
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean currentIsAudienceSingEnable() {
        String ownerUserIdString;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyJl1;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ == null || (interfaceC1162704ZyJl1 = c650330PWaLIZ.jl1()) == null || !Intrinsics.areEqual(interfaceC1162704ZyJl1.getValue(), Boolean.TRUE)) {
            ArrayList<Integer> arrayList = C269830Ab4.LIZ;
            InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
            if (interfaceC1591810rPsLJIIJ == null || (room = interfaceC1591810rPsLJIIJ.getRoom()) == null || (value = room.getValue()) == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
                ownerUserIdString = "";
            }
            int i = C648360POl.g;
            C648360POl c648360POlLIZ = C269790Ab0.LIZ();
            if (c648360POlLIZ == null) {
                return false;
            }
            Iterator it = ((ArrayList) c648360POlLIZ.dl1()).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!Intrinsics.areEqual(((SongUniqueInfo) next).getUserId(), ownerUserIdString)) {
                    if (next == null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public List<LinkerHeadRenderInfo> getHeadPointList() {
        if (C310600Bzj.LIZ()) {
            if (C270760AcZ.LJIIIIZZ()) {
                C0PQW.LLLIIII.getClass();
                C0PQW c0pqwLIZ = C0CC2.LIZ();
                if (c0pqwLIZ == null) {
                    return null;
                }
                return c0pqwLIZ.getHeadPointList();
            }
            InterfaceC648860PQj.LLLIIIL.getClass();
            InterfaceC648860PQj interfaceC648860PQjLIZ = C314320CDr.LIZ();
            if (interfaceC648860PQjLIZ == null) {
                return null;
            }
            return interfaceC648860PQjLIZ.getHeadPointList();
        }
        if (C270760AcZ.LJIIIIZZ()) {
            InterfaceC313930CCe.LJIIJ.getClass();
            InterfaceC313930CCe interfaceC313930CCeLIZ = C313880CBz.LIZ();
            if (interfaceC313930CCeLIZ == null) {
                return null;
            }
            return interfaceC313930CCeLIZ.getHeadPointList();
        }
        C0CC1.LJIIJJI.getClass();
        C0CC1 c0cc1LIZ = C0CC0.LIZ();
        if (c0cc1LIZ == null) {
            return null;
        }
        return c0cc1LIZ.getHeadPointList();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public int getSelfSilenceType() {
        if (C310600Bzj.LIZ()) {
            C0PQW.LLLIIII.getClass();
            C0PQW c0pqwLIZ = C0CC2.LIZ();
            if (c0pqwLIZ != null) {
                return c0pqwLIZ.getSelfSilenceType();
            }
            InterfaceC648860PQj.LLLIIIL.getClass();
            InterfaceC648860PQj interfaceC648860PQjLIZ = C314320CDr.LIZ();
            if (interfaceC648860PQjLIZ == null) {
                return 0;
            }
            return interfaceC648860PQjLIZ.getSelfSilenceType();
        }
        InterfaceC313930CCe.LJIIJ.getClass();
        InterfaceC313930CCe interfaceC313930CCeLIZ = C313880CBz.LIZ();
        if (interfaceC313930CCeLIZ != null) {
            return interfaceC313930CCeLIZ.getSelfSilenceType();
        }
        C0CC1.LJIIJJI.getClass();
        C0CC1 c0cc1LIZ = C0CC0.LIZ();
        if (c0cc1LIZ == null) {
            return 0;
        }
        return c0cc1LIZ.getSelfSilenceType();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Widget createKtvRoomGuestWidget(RadioStateCallback radioStateCallback) {
        return new KtvRoomGuestWidget(radioStateCallback);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Widget createRealTimeChorusRoomGuestWidget(RadioStateCallback radioStateCallback) {
        return new RealTimeChorusGuestWidget(radioStateCallback);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isMultipleKtvEnable(DataCenter dataCenter) {
        return C0PMM.LIZ(dataCenter);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void saveEnterRoomType(String enterRoomType) {
        Intrinsics.checkNotNullParameter(enterRoomType, "enterRoomType");
        this.enterRoomType = enterRoomType;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC669620Q8f createConcertFeedWidget(final String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new InterfaceC669620Q8f(enterFrom) { // from class: X.0POh
            public final String a;
            public ViewGroup b;
            public C648420POr c;

            @Override // X.InterfaceC669620Q8f
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC669620Q8f
            public final void unload() {
                C648420POr c648420POr = this.c;
                if (c648420POr != null) {
                    c648420POr.LIZIZ();
                }
            }

            @Override // X.InterfaceC669620Q8f
            public final void LIZ() {
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
            }

            @Override // X.InterfaceC669620Q8f
            public final void LJ() {
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
            }

            {
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                this.a = enterFrom;
            }

            @Override // X.InterfaceC669620Q8f
            public final void LIZIZ(C648310POg params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.b = params.LJIIIIZZ;
                this.c = new C648420POr();
                C648420POr c648420POr = this.c;
                if (c648420POr != null) {
                    c648420POr.LIZ(params);
                }
                C648420POr c648420POr2 = this.c;
                if (c648420POr2 != null) {
                    c648420POr2.LIZJ(params.LIZIZ, params.LIZJ, this.a, true);
                }
            }
        };
    }

    public final C0PS0 getOrderedSongDataContext(boolean z) {
        if (z) {
            int i = C648950PQs.g;
            return C269920AbD.LIZ();
        }
        int i2 = C648360POl.g;
        return C269790Ab0.LIZ();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isInKtvState(int i) {
        KtvContext.L1.getClass();
        return C0PWP.LIZJ(i);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Disposable observeMultiChorusSwitchState(Consumer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C298690BgW.f.getClass();
        return C271160AdD.LJII(observer);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void onClickToolbar(int i) {
        C0CC1.LJIIJJI.getClass();
        C0CC1 c0cc1LIZ = C0CC0.LIZ();
        if (c0cc1LIZ != null) {
            c0cc1LIZ.onClickToolbar(i);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void setKtvContext(Object obj) {
        if (obj instanceof KtvContext) {
            this.mKtvContextRef = new WeakReference<>(obj);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void setKtvCoreViewModel(Object obj) {
        if (obj instanceof InterfaceC649360PSh) {
            this.mRoomWidgetViewModelRef = new WeakReference<>(obj);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void enablePreviewSong(boolean z) {
        InterfaceC1162704Zy<KtvPreviewSongsViewModel> interfaceC1162704ZyDl1;
        KtvPreviewSongsViewModel value;
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null && (interfaceC1162704ZyDl1 = c650040PUxLIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null) {
            value.fl1("enablePreviewSong", z);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public JsonObject handleKtvCommonJsbGetAction(JsonObject jsonObject) {
        C648340POj.d.getClass();
        C0PWJ c0pwjLIZ = C648290POe.LIZ();
        if (c0pwjLIZ != null) {
            return c0pwjLIZ.handleDynamicJsbGetAction(jsonObject);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public JsonObject handleKtvCommonJsbUpdateAction(JsonObject extraData) {
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        C648340POj.d.getClass();
        C0PWJ c0pwjLIZ = C648290POe.LIZ();
        if (c0pwjLIZ != null) {
            return c0pwjLIZ.handleDynamicJsbUpdateAction(extraData);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public AbstractC1429590nCE<Void> providerSchemaActionImpl(String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (Intrinsics.areEqual(host, "webcast_inroom_ktv_order_panel")) {
            return new AbstractC1429590nCE<Void>() { // from class: X.07Qi
                @Override // X.AbstractC1429590nCE
                public final void LIZJ(Map<String, Object> map) {
                    String string;
                    String string2;
                    Integer numValueOf;
                    String strOptString;
                    Integer numValueOf2;
                    InterfaceC1162304Zu interfaceC1162304Zu;
                    InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl1;
                    DataCenter value;
                    String string3;
                    Integer num;
                    String string4;
                    HashMap map2 = (HashMap) map;
                    Object obj = map2.get("sourceParams");
                    if (obj != null) {
                        string = obj.toString();
                    } else {
                        string = null;
                    }
                    Object obj2 = map2.get("tab_name");
                    if (obj2 == null && (obj2 = map2.get("ktv_order_label_name")) == null) {
                        string2 = null;
                    } else {
                        string2 = obj2.toString();
                    }
                    Object obj3 = map2.get("first_level_tab_ser");
                    if (obj3 != null && (string4 = obj3.toString()) != null) {
                        numValueOf = Integer.valueOf(Integer.parseInt(string4));
                    } else {
                        numValueOf = null;
                    }
                    Object obj4 = map2.get("apply_source");
                    if (obj4 != null) {
                        strOptString = obj4.toString();
                    } else {
                        strOptString = null;
                    }
                    boolean z = false;
                    if (!TextUtils.isEmpty(string)) {
                        JSONObject jSONObject = new JSONObject(string);
                        Integer numValueOf3 = Integer.valueOf(jSONObject.optInt("first_level_tab_ser", -1));
                        if (numValueOf3.intValue() > 0) {
                            numValueOf = Integer.valueOf(numValueOf3.intValue());
                        } else {
                            Integer numValueOf4 = Integer.valueOf(jSONObject.optInt("first_level_tab", -1));
                            if (numValueOf4.intValue() > 0) {
                                int iIntValue = numValueOf4.intValue();
                                if (iIntValue != 0) {
                                    if (iIntValue == 1) {
                                        num = 3;
                                    }
                                } else {
                                    num = 2;
                                }
                                if (num != null) {
                                    numValueOf = Integer.valueOf(num.intValue());
                                }
                            }
                        }
                        String strOptString2 = jSONObject.optString("tab_name");
                        if ((!TextUtils.isEmpty(strOptString2)) && strOptString2 != null) {
                            string2 = strOptString2;
                        }
                        strOptString = jSONObject.optString("apply_source", null);
                    }
                    ALogger.i("KtvOrderPannalAction", String.valueOf(map));
                    Object obj5 = map2.get(Scene.SCENE_SERVICE);
                    if (obj5 != null && (string3 = obj5.toString()) != null) {
                        numValueOf2 = Integer.valueOf(Integer.parseInt(string3));
                    } else {
                        numValueOf2 = null;
                    }
                    if (numValueOf != null) {
                        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                        if (iKtvService != null && iKtvService.isInKtvState(1)) {
                            z = true;
                        }
                        if (numValueOf2 != null && numValueOf2.intValue() != 9 && !z) {
                            if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isKtvComponentV2Enable()) {
                                Boolean bool = Boolean.TRUE;
                                ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).sendKtvComponentV2Command(new C269780Aaz(1, bool, "", null, bool, null, null, null, CameraPositionSearchWaitTime.DEFAULT));
                            } else {
                                MiddlewareRoomContext.y8.getClass();
                                MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
                                if (middlewareRoomContextLIZ != null && (interfaceC1162704ZyYl1 = middlewareRoomContextLIZ.yl1()) != null && (value = interfaceC1162704ZyYl1.getValue()) != null) {
                                    value.lambda$put$1("cmd_open_ktv_component_with_link_check", new kotlin.Pair(Boolean.TRUE, null));
                                }
                            }
                        }
                        MiddlewareRoomContext.y8.getClass();
                        MiddlewareRoomContext middlewareRoomContextLIZ2 = C04YF.LIZ(0L, null);
                        if (middlewareRoomContextLIZ2 != null) {
                            C951570alE c951570alE = middlewareRoomContextLIZ2.t7;
                            KProperty<?>[] kPropertyArr = MiddlewareRoomContext.z8;
                            InterfaceC1162304Zu interfaceC1162304Zu2 = (InterfaceC1162304Zu) c951570alE.LIZ(middlewareRoomContextLIZ2, kPropertyArr[244]);
                            if (interfaceC1162304Zu2 != null) {
                                if (string2 == null) {
                                    string2 = "";
                                }
                                interfaceC1162304Zu2.setValue(new kotlin.Pair(numValueOf, string2));
                            }
                            ((InterfaceC1162304Zu) middlewareRoomContextLIZ2.u7.LIZ(middlewareRoomContextLIZ2, kPropertyArr[245])).setValue(strOptString);
                        }
                    } else if (string2 != null) {
                        MiddlewareRoomContext.y8.getClass();
                        MiddlewareRoomContext middlewareRoomContextLIZ3 = C04YF.LIZ(0L, null);
                        if (middlewareRoomContextLIZ3 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) middlewareRoomContextLIZ3.s7.LIZ(middlewareRoomContextLIZ3, MiddlewareRoomContext.z8[243])) != null) {
                            interfaceC1162304Zu.setValue(string2);
                        }
                    }
                    LIZIZ(null);
                }
            };
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean requestConflictCheck(KtvConflictScene toScene) {
        Intrinsics.checkNotNullParameter(toScene, "toScene");
        if (requestConflictCheckForScene(toScene) == KtvConflictScene.SCENE_NONE) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void sendKtvComponentV2Command(InterfaceC269810Ab2 interfaceC269810Ab2) {
        InterfaceC1162304Zu interfaceC1162304ZuCl1;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162304ZuCl1 = c650330PWaLIZ.cl1()) != null) {
            if (!(interfaceC269810Ab2 instanceof C269780Aaz)) {
                interfaceC269810Ab2 = null;
            }
            interfaceC1162304ZuCl1.setValue(interfaceC269810Ab2);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void createKtvGroup(Context context) {
        InterfaceC1702406ep<KtvGroupViewModel> interfaceC1702406epZk1;
        KtvGroupViewModel value;
        Intrinsics.checkNotNullParameter(context, "context");
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null && (interfaceC1702406epZk1 = c650040PUxLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
            value.Zk1(context, "sing_rank");
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void enableAtmosphere(boolean z) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) ktvContextLJI.V.LIZ(ktvContextLJI, KtvContext.P1[34])) != null) {
            interfaceC1162304Zu.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void enableVideoChorus(C269690Aaq model) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        Intrinsics.checkNotNullParameter(model, "model");
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c650330PWaLIZ.d.LIZ(c650330PWaLIZ, C650330PWa.o[2])) != null) {
            interfaceC1162304Zu.setValue(model);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Class<? extends Widget> getWidgetClassByType(AbsKtvControlWidget.WidgetType widgetType) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        if (C0PWG.LIZ[widgetType.ordinal()] == 1) {
            return KtvRoomCardWidget.class;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type ");
        sb.append(widgetType.name());
        sb.append(" has not implemented yet.");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public JsonObject handleDynamicJsbGetAction(JsonObject jsonObject) {
        C648140PNp c648140PNp;
        InterfaceC1702406ep<C0PO1> interfaceC1702406epZk1;
        C0PO1 value;
        C648140PNp.c.getClass();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C648140PNp.class);
        if (!(c1627510sLSLJFF instanceof C648140PNp) || (c648140PNp = (C648140PNp) c1627510sLSLJFF) == null || (interfaceC1702406epZk1 = c648140PNp.Zk1()) == null || (value = interfaceC1702406epZk1.getValue()) == null) {
            return null;
        }
        return value.handleDynamicJsbGetAction(jsonObject);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public JsonObject handleDynamicJsbUpdateAction(JsonObject extraData) {
        C648140PNp c648140PNp;
        InterfaceC1702406ep<C0PO1> interfaceC1702406epZk1;
        C0PO1 value;
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        C648140PNp.c.getClass();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C648140PNp.class);
        if (!(c1627510sLSLJFF instanceof C648140PNp) || (c648140PNp = (C648140PNp) c1627510sLSLJFF) == null || (interfaceC1702406epZk1 = c648140PNp.Zk1()) == null || (value = interfaceC1702406epZk1.getValue()) == null) {
            return null;
        }
        return value.handleDynamicJsbUpdateAction(extraData);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void handleSettingUpdate(List<? extends ILinkmicSetting> settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        ((InterfaceC1616790s4A) ktvContextLJI.n.LIZ(ktvContextLJI, KtvContext.P1[5])).LIZ(ModelXCastToKt.castToRealModelList(settings));
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void invite(Object params) {
        InterfaceC314030CCo interfaceC314030CCoLIZ;
        C0CF1 c0cf1LIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params instanceof C313120C9b) {
            if (C310600Bzj.LIZ()) {
                if (C0CF1.LLLIIIIL != null && (c0cf1LIZ = C0CC3.LIZ()) != null) {
                    c0cf1LIZ.invite((C313120C9b) params);
                    return;
                }
                return;
            }
            if (InterfaceC314030CCo.LJIIIZ == null || (interfaceC314030CCoLIZ = C313870CBy.LIZ()) == null) {
                return;
            }
            interfaceC314030CCoLIZ.invite((C313120C9b) params);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Boolean isGuestCameraOpen(String interactId) {
        C0CCM c0ccmCameraManager;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        InterfaceC314030CCo.LJIIIZ.getClass();
        InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
        if (interfaceC314030CCoLIZ != null && (c0ccmCameraManager = interfaceC314030CCoLIZ.cameraManager()) != null) {
            return Boolean.valueOf(c0ccmCameraManager.LJII(interactId));
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean isUserSelectMusic(String uid) {
        List<SongUniqueInfo> listHl1;
        Intrinsics.checkNotNullParameter(uid, "uid");
        C0PS0 orderedSongDataContext$default = getOrderedSongDataContext$default(this, false, 1, null);
        if (orderedSongDataContext$default == null || (listHl1 = orderedSongDataContext$default.hl1()) == null) {
            return false;
        }
        for (Object obj : listHl1) {
            if (Intrinsics.areEqual(((SongUniqueInfo) obj).getUserId(), uid)) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void kickOut(IBaseUser targetUser) {
        Intrinsics.checkNotNullParameter(targetUser, "targetUser");
        if (C310600Bzj.LIZ()) {
            C0CF1.LLLIIIIL.getClass();
            C0CF1 c0cf1LIZ = C0CC3.LIZ();
            if (c0cf1LIZ != null) {
                c0cf1LIZ.kickOut(targetUser);
                return;
            }
            return;
        }
        InterfaceC314030CCo.LJIIIZ.getClass();
        InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
        if (interfaceC314030CCoLIZ == null) {
            return;
        }
        interfaceC314030CCoLIZ.kickOut(targetUser);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void moveOrderedSongToOtherRoom(long j) {
        InterfaceC1616790s4A interfaceC1616790s4A;
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) ktvContextLJI.W.LIZ(ktvContextLJI, KtvContext.P1[35])) != null) {
            interfaceC1616790s4A.LIZ(Long.valueOf(j));
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void onPermitSuccess(String uid) {
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        InterfaceC1616790s4A interfaceC1616790s4A;
        Intrinsics.checkNotNullParameter(uid, "uid");
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) value.r.LIZ(value, C0PWW.f1950t[1])) != null) {
            interfaceC1616790s4A.LIZ(uid);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void sendKtvComponentV2Command(C269780Aaz cmd) {
        InterfaceC1162704Zy<C269780Aaz> interfaceC1162704ZyCl1;
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyCl1 = c650330PWaLIZ.cl1()) != null) {
            interfaceC1162704ZyCl1.setValue(cmd);
        }
        if (LiveComponentStrategySwitch.enableAnchorStrategy() && C268680AYd.LIZ() == null) {
            KtvContext.L1.getClass();
            KtvContext ktvContextLJI = C0PWP.LJI();
            ((InterfaceC1162304Zu) ktvContextLJI.H1.LIZ(ktvContextLJI, KtvContext.P1[50])).setValue(cmd);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void setInviteCallback(InterfaceC313580CAv interfaceC313580CAv) {
        if (C310600Bzj.LIZ()) {
            C0CF1.LLLIIIIL.getClass();
            C0CF1 c0cf1LIZ = C0CC3.LIZ();
            if (c0cf1LIZ != null) {
                c0cf1LIZ.setInviteCallback(interfaceC313580CAv);
                return;
            }
            return;
        }
        InterfaceC314030CCo.LJIIIZ.getClass();
        InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
        if (interfaceC314030CCoLIZ == null) {
            return;
        }
        interfaceC314030CCoLIZ.setInviteCallback(interfaceC313580CAv);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void setPermitCallback(C0C95 c0c95) {
        if (C310600Bzj.LIZ()) {
            C0CF1.LLLIIIIL.getClass();
            C0CF1 c0cf1LIZ = C0CC3.LIZ();
            if (c0cf1LIZ != null) {
                c0cf1LIZ.setPermitCallback(c0c95);
                return;
            }
            return;
        }
        InterfaceC314030CCo.LJIIIZ.getClass();
        InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
        if (interfaceC314030CCoLIZ == null) {
            return;
        }
        interfaceC314030CCoLIZ.setPermitCallback(c0c95);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void setVoiceKtvSwitchTime(long j) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) ktvContextLJI.u1.LIZ(ktvContextLJI, KtvContext.P1[46])) != null) {
            interfaceC1162304Zu.setValue(Long.valueOf(j));
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void updateKtvComponentLyricsViewShowStatus(boolean z) {
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        NextLiveData<Boolean> nextLiveData;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (nextLiveData = value.f1951m) != null) {
            nextLiveData.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void enableHardwareEcho(boolean z) {
        MutableLiveData<Boolean> mutableLiveDataLJIILLIIL;
        Boolean value;
        KtvEarMonitor ktvEarMonitorLJ;
        PluginProperty<Boolean> pluginProperty = C0C07.LJIIJJI;
        Boolean boolValueOf = Boolean.valueOf(z);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        if (C310600Bzj.LIZJ()) {
            C648350POk.f.getClass();
            C0PCZ c0pczLIZIZ = C648300POf.LIZIZ();
            if (c0pczLIZIZ != null && (ktvEarMonitorLJ = c0pczLIZIZ.LJ()) != null) {
                if (ktvEarMonitorLJ.LIZJ) {
                    if (!z) {
                        ktvEarMonitorLJ.LIZ(z, false);
                    }
                } else if (z && ktvEarMonitorLJ.LJIILJJIL()) {
                    ktvEarMonitorLJ.LJIIJ();
                }
            } else {
                return;
            }
        }
        InterfaceC650530PWu interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL();
        boolean zIsCurrentUserIsSinger = isCurrentUserIsSinger();
        if (interfaceC650530PWuLIZLLL != null && (mutableLiveDataLJIILLIIL = interfaceC650530PWuLIZLLL.LJIILLIIL()) != null && (value = mutableLiveDataLJIILLIIL.getValue()) != null && value.booleanValue()) {
            if (!z && interfaceC650530PWuLIZLLL != null) {
                interfaceC650530PWuLIZLLL.LJJI(false);
                return;
            }
            return;
        }
        if (!z || !zIsCurrentUserIsSinger || interfaceC650530PWuLIZLLL == null || !interfaceC650530PWuLIZLLL.LIZLLL()) {
            return;
        }
        interfaceC650530PWuLIZLLL.LIZ();
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public List<KtvMusic> getKtvRoomCurSelfOrderList(String uid) {
        ArrayList arrayList;
        String idString;
        InteractiveSongUserInfo interactiveSongUserInfo;
        Intrinsics.checkNotNullParameter(uid, "uid");
        KtvContext.L1.getClass();
        KtvContext ktvContext = C0PWP.LJI();
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        C0PS0 c0ps0LIZLLL = C269950AbG.LIZLLL(ktvContext.Gl1());
        if (c0ps0LIZLLL != null) {
            List<MusicPanel> listAl1 = c0ps0LIZLLL.al1();
            arrayList = new ArrayList();
            for (Object obj : listAl1) {
                OrderInfo orderInfo = ((MusicPanel) obj).getOrderInfo();
                if (orderInfo == null || (interactiveSongUserInfo = orderInfo.topUser) == null || (idString = interactiveSongUserInfo.getIdString()) == null) {
                    idString = "";
                }
                if (Intrinsics.areEqual(idString, uid)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = new ArrayList();
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((MusicPanel) it.next()).getMusic());
        }
        return arrayList2;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void onSwitchSceneMessage(ILinkMicMessageBridge iLinkMicMessageBridge) {
        Object flexOriginInstance;
        FlexModel flexOriginInstance2;
        ILinkMicMessageBridge iLinkMicMessageBridge2;
        C311420C2n.c.getClass();
        if (C648770PQa.LJI()) {
            C0PQW.LLLIIII.getClass();
            C0PQW c0pqwLIZ = C0CC2.LIZ();
            if (c0pqwLIZ != null) {
                c0pqwLIZ.onSwitchSceneMessage(iLinkMicMessageBridge);
            }
            InterfaceC648860PQj.LLLIIIL.getClass();
            InterfaceC648860PQj interfaceC648860PQjLIZ = C314320CDr.LIZ();
            if (interfaceC648860PQjLIZ != null) {
                interfaceC648860PQjLIZ.onSwitchSceneMessage(iLinkMicMessageBridge);
                return;
            }
            return;
        }
        InterfaceC313930CCe.LJIIJ.getClass();
        InterfaceC313930CCe interfaceC313930CCeLIZ = C313880CBz.LIZ();
        ILinkMicMessageBridge iLinkMicMessageBridge3 = null;
        if (interfaceC313930CCeLIZ != null) {
            if (iLinkMicMessageBridge != null) {
                flexOriginInstance2 = ModelXCastToKt.getFlexOriginInstance(iLinkMicMessageBridge);
            } else {
                flexOriginInstance2 = null;
            }
            if (flexOriginInstance2 instanceof ILinkMicMessageBridge) {
                iLinkMicMessageBridge2 = (ILinkMicMessageBridge) flexOriginInstance2;
            } else {
                iLinkMicMessageBridge2 = null;
            }
            interfaceC313930CCeLIZ.onSwitchSceneMessage(iLinkMicMessageBridge2);
        }
        C0CC1.LJIIJJI.getClass();
        C0CC1 c0cc1LIZ = C0CC0.LIZ();
        if (c0cc1LIZ == null) {
            return;
        }
        if (iLinkMicMessageBridge != null) {
            flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(iLinkMicMessageBridge);
        } else {
            flexOriginInstance = null;
        }
        if (flexOriginInstance instanceof ILinkMicMessageBridge) {
            iLinkMicMessageBridge3 = (ILinkMicMessageBridge) flexOriginInstance;
        }
        c0cc1LIZ.onSwitchSceneMessage(iLinkMicMessageBridge3);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void prepareDownloadSongMaterials(List<KtvMusic> list) {
        ArrayList arrayList;
        String strLJIIIZ;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (KtvMusic ktvMusic : list) {
                String strLIZIZ = ktvMusic.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                MusicPanel.MusicPanelSource musicPanelSource = MusicPanel.MusicPanelSource.KTV;
                C0C62 c0c62LJFF = C309360Bxj.LJFF();
                if (c0c62LJFF != null) {
                    strLJIIIZ = c0c62LJFF.LJIIIZ();
                } else {
                    strLJIIIZ = null;
                }
                arrayList.add(new MusicPanel(ktvMusic, 0, strLIZIZ, false, musicPanelSource, strLJIIIZ, null, 536870806));
            }
        } else {
            arrayList = new ArrayList();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            KtvMusicManager.LJ(KtvMusicManager.LIZ, (MusicPanel) it.next(), new InterfaceC271070Ad4() { // from class: X.0AZx
                @Override // X.InterfaceC271070Ad4
                public final void LIZJ(int i, MusicPanel musicPanel) {
                }

                @Override // X.InterfaceC271070Ad4
                public final void LIZ(MusicPanel musicPanel, int i, String str) {
                    String title;
                    String idString;
                    KtvMusic music;
                    KtvMusic music2;
                    OrderInfo orderInfoLJJ;
                    InteractiveSongUserInfo interactiveSongUserInfo;
                    KtvMusic music3;
                    String title2;
                    KtvMusic music4;
                    Long lValueOf = null;
                    if (((Boolean) KtvSettingHelper.LJJJIL.getValue()).booleanValue()) {
                        Object[] objArr = new Object[1];
                        if (musicPanel != null && (music4 = musicPanel.getMusic()) != null) {
                            title2 = music4.getTitle();
                        } else {
                            title2 = null;
                        }
                        objArr[0] = title2;
                        ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f119eaa, objArr));
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("prepareDownloadSongMaterials onFailed ; title:");
                    if (musicPanel != null && (music3 = musicPanel.getMusic()) != null) {
                        title = music3.getTitle();
                    } else {
                        title = null;
                    }
                    sb.append(title);
                    sb.append(" ; idString:");
                    if (musicPanel != null && (music2 = musicPanel.getMusic()) != null && (orderInfoLJJ = music2.LJJ()) != null && (interactiveSongUserInfo = orderInfoLJJ.topUser) != null) {
                        idString = interactiveSongUserInfo.getIdString();
                    } else {
                        idString = null;
                    }
                    sb.append(idString);
                    sb.append(" ; musicId :");
                    if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
                        lValueOf = Long.valueOf(music.getId());
                    }
                    sb.append(lValueOf);
                    sb.append(" ; errorCode :");
                    sb.append(i);
                    sb.append(" ; errorMsg :");
                    sb.append(str);
                    String strRelease = StringBuilderCache.release(sb);
                    String strLIZIZ2 = C269880Ab9.LIZIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(", invoke class :");
                    sb2.append(C269140AZx.class.getSimpleName());
                    ALogger.i(strLIZIZ2, StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC271070Ad4
                public final void LIZIZ(MusicPanel musicPanel, String str, String str2) {
                    String title;
                    String idString;
                    KtvMusic music;
                    KtvMusic music2;
                    OrderInfo orderInfoLJJ;
                    InteractiveSongUserInfo interactiveSongUserInfo;
                    KtvMusic music3;
                    String title2;
                    KtvMusic music4;
                    Long lValueOf = null;
                    if (((Boolean) KtvSettingHelper.LJJJIL.getValue()).booleanValue()) {
                        Object[] objArr = new Object[1];
                        if (musicPanel != null && (music4 = musicPanel.getMusic()) != null) {
                            title2 = music4.getTitle();
                        } else {
                            title2 = null;
                        }
                        objArr[0] = title2;
                        ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f119eab, objArr));
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("prepareDownloadSongMaterials onSuccessed ; title:");
                    if (musicPanel != null && (music3 = musicPanel.getMusic()) != null) {
                        title = music3.getTitle();
                    } else {
                        title = null;
                    }
                    sb.append(title);
                    sb.append(" ; idString:");
                    if (musicPanel != null && (music2 = musicPanel.getMusic()) != null && (orderInfoLJJ = music2.LJJ()) != null && (interactiveSongUserInfo = orderInfoLJJ.topUser) != null) {
                        idString = interactiveSongUserInfo.getIdString();
                    } else {
                        idString = null;
                    }
                    sb.append(idString);
                    sb.append(" ; musicId :");
                    if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
                        lValueOf = Long.valueOf(music.getId());
                    }
                    sb.append(lValueOf);
                    sb.append(' ');
                    String strRelease = StringBuilderCache.release(sb);
                    String strLIZIZ2 = C269880Ab9.LIZIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(", invoke class :");
                    sb2.append(C269140AZx.class.getSimpleName());
                    ALogger.i(strLIZIZ2, StringBuilderCache.release(sb2));
                }
            }, false, null, true, 8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.android.livesdk.ktvapi.KtvRoomUserLabel getUserKtvRoomLabel(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "userId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            X.0PWP r0 = com.bytedance.android.livesdk.ktvimpl.base.KtvContext.L1
            r0.getClass()
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r2 = X.C0PWP.LJI()
            java.lang.String r0 = "ktvContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
            boolean r0 = r0.Gl1()
            if (r0 == 0) goto L89
            int r0 = X.C648950PQs.g
            X.0PQs r0 = X.C269920AbD.LIZ()
        L23:
            if (r0 == 0) goto L87
            java.util.List r1 = r0.dl1()
        L29:
            X.04Zy r0 = r2.ol1()
            java.lang.Object r0 = r0.getValue()
            X.0PSh r0 = (X.InterfaceC649360PSh) r0
            r3 = 1
            r2 = 0
            if (r0 == 0) goto L5c
            X.0PVZ r0 = r0.getState()
            if (r0 == 0) goto L5c
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = r0.LIZIZ()
            if (r0 == 0) goto L5c
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r0.getMusic()
            if (r0 == 0) goto L5c
            boolean r0 = r0.LJJIJ(r5)
            if (r0 != r3) goto L5c
            if (r1 == 0) goto L93
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r3) goto L5e
        L59:
            com.bytedance.android.livesdk.ktvapi.KtvRoomUserLabel r0 = com.bytedance.android.livesdk.ktvapi.KtvRoomUserLabel.SINGER
            return r0
        L5c:
            if (r1 == 0) goto L93
        L5e:
            java.util.Iterator r1 = r1.iterator()
        L62:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L93
            java.lang.Object r0 = r1.next()
            com.bytedance.android.live.multilink.ktv.SongUniqueInfo r0 = (com.bytedance.android.live.multilink.ktv.SongUniqueInfo) r0
            java.lang.String r0 = r0.getUserId()
            r0.toString()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L84
            if (r2 < 0) goto L93
            if (r2 == 0) goto L59
            if (r2 != r3) goto L90
            com.bytedance.android.livesdk.ktvapi.KtvRoomUserLabel r0 = com.bytedance.android.livesdk.ktvapi.KtvRoomUserLabel.NEXT
            return r0
        L84:
            int r2 = r2 + 1
            goto L62
        L87:
            r1 = 0
            goto L29
        L89:
            int r0 = X.C648360POl.g
            X.0POl r0 = X.C269790Ab0.LIZ()
            goto L23
        L90:
            com.bytedance.android.livesdk.ktvapi.KtvRoomUserLabel r0 = com.bytedance.android.livesdk.ktvapi.KtvRoomUserLabel.ORDERED
            return r0
        L93:
            com.bytedance.android.livesdk.ktvapi.KtvRoomUserLabel r0 = com.bytedance.android.livesdk.ktvapi.KtvRoomUserLabel.UNKNOWN
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.KtvService.getUserKtvRoomLabel(java.lang.String):com.bytedance.android.livesdk.ktvapi.KtvRoomUserLabel");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public ViewModel installKtvContext(DataCenter dataCenter) {
        C1627510sLS c1627510sLS;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        C1627510sLS value = null;
        Object obj = dataCenter.get("ktvContext", (String) null);
        if (obj instanceof KtvContext) {
            c1627510sLS = (C1627510sLS) obj;
        } else {
            c1627510sLS = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取ktvContext:");
        sb.append(c1627510sLS);
        ALogger.i("coreVm-check", StringBuilderCache.release(sb));
        C1627510sLS ktvContext = c1627510sLS;
        if (c1627510sLS == null) {
            Companion.getClass();
            if (((Boolean) C668970Q5s.LLIILZL.getValue(null, C668970Q5s.LIZ[117])).booleanValue()) {
                kotlin.Pair pairLIZ = C183P.LIZ(AFLambdaS312S0000000_15.get$arr$(145));
                KtvContext ktvContext2 = (KtvContext) pairLIZ.getFirst();
                ktvContext2.b = (Disposable) pairLIZ.getSecond();
                ktvContext = ktvContext2;
            } else {
                ktvContext = new KtvContext();
            }
        }
        C183Q.LIZ(KtvContext.class, ktvContext);
        InterfaceC1162704Zy<C1627510sLS> interfaceC1162704ZyLIZ = C309360Bxj.LJFF().LIZ();
        if (interfaceC1162704ZyLIZ != null) {
            interfaceC1162704ZyLIZ.setValue(ktvContext);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("RoomContextInitHelper:");
        sb2.append(ktvContext);
        sb2.append("---");
        InterfaceC1162704Zy<C1627510sLS> interfaceC1162704ZyLIZ2 = C309360Bxj.LJFF().LIZ();
        if (interfaceC1162704ZyLIZ2 != null) {
            value = interfaceC1162704ZyLIZ2.getValue();
        }
        sb2.append(value);
        ALogger.i("coreVm排查", StringBuilderCache.release(sb2));
        return ktvContext;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void loadKtvControlWidget(C0PWF absInteractionFragment) {
        final InterfaceC1564405xf layerManager;
        final RecyclableWidgetManager widgetManager;
        IRoom value;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyKtvCardState;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJm1;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value2;
        IRoomSpecificSceneTypeInfo sceneTypeInfo;
        InterfaceC1591810rPs interfaceC1591810rPsLJ;
        InterfaceC1162204Zt<IRoom> room2;
        Intrinsics.checkNotNullParameter(absInteractionFragment, "absInteractionFragment");
        Fragment fragment = absInteractionFragment.getFragment();
        if (fragment != null && absInteractionFragment.getLiveLayerContext() != null && (layerManager = absInteractionFragment.getLayerManager()) != null && (widgetManager = absInteractionFragment.getWidgetManager()) != null) {
            InterfaceC639450Ovs liveStream = absInteractionFragment.getLiveStream();
            InterfaceC1591810rPs interfaceC1591810rPsLJ2 = C313670CBe.LJ();
            AbsKtvControlWidget ktvControlWidget = null;
            if (interfaceC1591810rPsLJ2 != null && (room2 = interfaceC1591810rPsLJ2.getRoom()) != null) {
                value = room2.getValue();
            } else {
                value = null;
            }
            if (C1732906jk.LIZ(value, "KtvControl") && (interfaceC1591810rPsLJ = C313670CBe.LJ()) != null && Intrinsics.areEqual(interfaceC1591810rPsLJ.isAnchor(), Boolean.FALSE)) {
                return;
            }
            InterfaceC1591810rPs interfaceC1591810rPsLJ3 = C313670CBe.LJ();
            if (interfaceC1591810rPsLJ3 != null && (room = interfaceC1591810rPsLJ3.getRoom()) != null && (value2 = room.getValue()) != null && (sceneTypeInfo = value2.getSceneTypeInfo()) != null && sceneTypeInfo.isLandscapeVerticalRoom() == 1) {
                return;
            }
            if (C0Q6W.LJIIJ() != 0 && absInteractionFragment.getKtvControlWidget() != null) {
                ALogger.i("AbsInteractionFragment", "loadKtvControlWidget repeat intercept");
                return;
            }
            IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService != null) {
                ktvControlWidget = iKtvService.getKtvControlWidget(new InterfaceC269770Aay() { // from class: X.066m
                    @Override // X.InterfaceC269770Aay
                    public final void LLILLIZIL(Widget widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        widgetManager.unload(widget);
                    }

                    {
                        new SparseArray();
                    }

                    @Override // X.InterfaceC269770Aay
                    public final void LIZ(AbsKtvControlWidget.WidgetType type, Widget widget) {
                        Intrinsics.checkNotNullParameter(type, "type");
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        switch (C650660PXh.LIZ[type.ordinal()]) {
                            case 1:
                            case 2:
                            case 3:
                                if (!widgetManager.widgets.contains(widget)) {
                                    widgetManager.load(R.id.nzi, widget);
                                    break;
                                }
                                break;
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                                if (!widgetManager.widgets.contains(widget)) {
                                    widgetManager.load(widget);
                                    break;
                                }
                                break;
                        }
                    }
                }, liveStream);
            }
            absInteractionFragment.setKtvControlWidget(ktvControlWidget);
            widgetManager.load(ktvControlWidget);
            absInteractionFragment.setMIsKtvLoaded(true);
            MiddlewareRoomContext middlewareDataContext = absInteractionFragment.getMiddlewareDataContext();
            if (middlewareDataContext != null && (interfaceC1162204ZtJm1 = middlewareDataContext.jm1()) != null && (observableOnValueChanged = interfaceC1162204ZtJm1.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(C1634230sWI.LIZLLL(fragment))) != null) {
                interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3(absInteractionFragment, 253));
            }
            IKtvService iKtvService2 = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService2 == null || (interfaceC1162704ZyKtvCardState = iKtvService2.ktvCardState()) == null || interfaceC1162704ZyKtvCardState.onValueChanged() == null) {
                return;
            }
            ((InterfaceC918970Zue) interfaceC1162704ZyKtvCardState.onValueChanged().as(C1634230sWI.LIZLLL(fragment))).LIZ(new AConsumerS91S0100000_3(absInteractionFragment, 258));
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void openKsong(String source) {
        InterfaceC1616790s4A interfaceC1616790s4A;
        Intrinsics.checkNotNullParameter(source, "source");
        if (KtvSettingHelper.LJFF().getKtvEnabled() > 0) {
            OpenKSongEvent openKSongEvent = new OpenKSongEvent(new MusicPanel(new KtvMusic(0L, "0", "", "", 3, "", null, 0L, 0.0f, null, null, "", null, null, "", false, null, null, null, null, null, null, 0, "", 0L, null, 0, null, null, null, null, null, null), 0, null, false, null, null, null, 536870910), source);
            KtvContext.L1.getClass();
            KtvContext ktvContextLJI = C0PWP.LJI();
            if (ktvContextLJI != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) ktvContextLJI.g.LIZ(ktvContextLJI, KtvContext.P1[0])) != null) {
                interfaceC1616790s4A.LIZ(openKSongEvent);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x004a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0019 A[SYNTHETIC] */
    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.android.livesdk.ktvapi.KtvConflictScene requestConflictCheckForScene(com.bytedance.android.livesdk.ktvapi.KtvConflictScene r8) {
        /*
            r7 = this;
            java.lang.String r0 = "toScene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.util.Map<com.bytedance.android.livesdk.ktvapi.KtvConflictScene, java.util.List<X.0PWH>> r0 = X.C651250PZo.LIZ
            java.util.Map<com.bytedance.android.livesdk.ktvapi.KtvConflictScene, java.util.List<X.0PWH>> r0 = X.C651250PZo.LIZ
            java.lang.Object r0 = r0.get(r8)
            if (r0 != 0) goto L13
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L13:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r6 = r0.iterator()
        L19:
            boolean r0 = r6.hasNext()
            r5 = 0
            if (r0 == 0) goto L52
            java.lang.Object r4 = r6.next()
            r3 = r4
            X.0PWH r3 = (X.C0PWH) r3
            com.bytedance.android.livesdk.ktvapi.KtvConflictScene r0 = r3.LIZ
            int[] r1 = X.C651260PZp.LIZ
            int r0 = r0.ordinal()
            r2 = r1[r0]
            r1 = 1
            if (r2 == r1) goto L71
            r0 = 2
            if (r2 == r0) goto L65
            r0 = 3
            if (r2 == r0) goto L5b
            r0 = 4
            if (r2 != r0) goto L19
            X.0PWP r0 = com.bytedance.android.livesdk.ktvimpl.base.KtvContext.L1
            r0.getClass()
            r0 = 32
            boolean r0 = X.C0PWP.LIZJ(r0)
        L48:
            if (r0 == 0) goto L19
            int r0 = r3.LIZIZ
            if (r0 <= 0) goto L51
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
        L51:
            r5 = r4
        L52:
            X.0PWH r5 = (X.C0PWH) r5
            if (r5 == 0) goto L85
            com.bytedance.android.livesdk.ktvapi.KtvConflictScene r0 = r5.LIZ
            if (r0 == 0) goto L85
            return r0
        L5b:
            X.0PWP r0 = com.bytedance.android.livesdk.ktvimpl.base.KtvContext.L1
            r0.getClass()
            boolean r0 = X.C0PWP.LIZJ(r1)
            goto L48
        L65:
            X.0PWP r0 = com.bytedance.android.livesdk.ktvimpl.base.KtvContext.L1
            r0.getClass()
            r0 = 8
            boolean r0 = X.C0PWP.LIZJ(r0)
            goto L48
        L71:
            java.lang.String r0 = "SoundRepelContext"
            X.0sLS r1 = X.C183P.LJFF(r0)
            boolean r0 = r1 instanceof com.bytedance.android.live.effect.soundeffect.SoundRepelContext
            if (r0 == 0) goto L7c
            r5 = r1
        L7c:
            com.bytedance.android.live.effect.soundeffect.SoundRepelContext r5 = (com.bytedance.android.live.effect.soundeffect.SoundRepelContext) r5
            if (r5 == 0) goto L19
            boolean r0 = r5.getSoundEffectUsing()
            goto L48
        L85:
            com.bytedance.android.livesdk.ktvapi.KtvConflictScene r0 = com.bytedance.android.livesdk.ktvapi.KtvConflictScene.SCENE_NONE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.KtvService.requestConflictCheckForScene(com.bytedance.android.livesdk.ktvapi.KtvConflictScene):com.bytedance.android.livesdk.ktvapi.KtvConflictScene");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public IKtvComponentFeedView getKtvComponentFeedView(Context context, boolean z) {
        if (context == null) {
            return null;
        }
        return new KtvComponentFeedView(context, null, 0);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public AbsKtvControlWidget getKtvControlWidget(InterfaceC269770Aay interfaceC269770Aay, InterfaceC639450Ovs interfaceC639450Ovs) {
        if (interfaceC269770Aay == null) {
            return null;
        }
        return new KtvControlWidget(interfaceC269770Aay);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public IInteractFeedView getRealTimeChorusFeedView(Context context, int i) {
        if (context == null) {
            return null;
        }
        return new C654320Pel(context, i);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void openKtvChallenge(String str, Context context) {
        C0PR0.d.getClass();
        C0PSC c0pscLIZIZ = C0PR1.LIZIZ();
        if (c0pscLIZIZ != null) {
            c0pscLIZIZ.VD0(context, str);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public <T> InterfaceC656580PiP<T> createMvPreviewList(Context context, InterfaceC654660PfJ<T> provider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new C654560Pf9(context, provider, null);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean interceptCloseRoom(Runnable runnable, boolean z) {
        C0CC1.LJIIJJI.getClass();
        C0CC1 c0cc1LIZ = C0CC0.LIZ();
        if (c0cc1LIZ != null && c0cc1LIZ.interceptCloseRoom(runnable, z)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void ktvContainerPositionUpdate(Float f, Integer num) {
        InterfaceC1616790s4A<C269750Aaw> interfaceC1616790s4AMl1;
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1616790s4AMl1 = ktvContextLJI.ml1()) != null) {
            C269750Aaw c269750Aaw = new C269750Aaw();
            c269750Aaw.LIZ = f;
            c269750Aaw.LIZIZ = num;
            interfaceC1616790s4AMl1.LIZ(c269750Aaw);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void onChangeMediaInfo(ILinkerChangeMediaInfoContent info, int i) {
        Intrinsics.checkNotNullParameter(info, "info");
        InterfaceC314030CCo.LJIIIZ.getClass();
        InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
        if (interfaceC314030CCoLIZ != null) {
            interfaceC314030CCoLIZ.onChangeMediaInfo(info, i);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void openEffectMusicSelect(String str, InterfaceC649520PSx ktvMusicSelectedCallBack) {
        Intrinsics.checkNotNullParameter(ktvMusicSelectedCallBack, "ktvMusicSelectedCallBack");
        RxBus.LIZJ().LIZ(new C649510PSw(str, ktvMusicSelectedCallBack));
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void showKtvSingModeSettingDialog(FragmentManager fm, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        KTVSingModeSettingDialog.Companion.getClass();
        KTVSingModeSettingDialog kTVSingModeSettingDialog = new KTVSingModeSettingDialog();
        kTVSingModeSettingDialog.dataCenter = dataCenter;
        kTVSingModeSettingDialog.show(fm, "KTVSingModeSettingDialog");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void switchVoiceSceneWithCheck(Context context, String toScene) {
        Intrinsics.checkNotNullParameter(toScene, "toScene");
        InterfaceC313930CCe.LJIIJ.getClass();
        InterfaceC313930CCe interfaceC313930CCeLIZ = C313880CBz.LIZ();
        if (interfaceC313930CCeLIZ != null) {
            interfaceC313930CCeLIZ.switchVoiceSceneWithCheck(context, toScene);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void updateRealtimeChorusGuestStatus(String toUsers, long j) {
        Intrinsics.checkNotNullParameter(toUsers, "toUsers");
        C311420C2n.c.getClass();
        InterfaceC648780PQb interfaceC648780PQbLIZJ = C648770PQa.LIZJ();
        if (interfaceC648780PQbLIZJ != null) {
            interfaceC648780PQbLIZJ.d4(j, toUsers, null);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void accept(String id, String secUid) {
        InterfaceC314030CCo interfaceC314030CCoLIZ;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        if (C310600Bzj.LIZ()) {
            C0CF1.LLLIIIIL.getClass();
            C0CF1 c0cf1LIZ = C0CC3.LIZ();
            if (c0cf1LIZ != null) {
                c0cf1LIZ.accept(id, secUid);
                return;
            }
            return;
        }
        if (InterfaceC314030CCo.LJIIIZ == null || (interfaceC314030CCoLIZ = C313870CBy.LIZ()) == null) {
            return;
        }
        interfaceC314030CCoLIZ.accept(id, secUid);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void inviteToKtvGroup(long j, String str) {
        InterfaceC1702406ep<KtvGroupViewModel> interfaceC1702406epZk1;
        KtvGroupViewModel value;
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null && (interfaceC1702406epZk1 = c650040PUxLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
            if (str == null) {
                str = "";
            }
            value.bl1(j, str);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void onSei(String sei, C0C61 info) {
        C0CC1 c0cc1LIZ;
        Intrinsics.checkNotNullParameter(sei, "sei");
        Intrinsics.checkNotNullParameter(info, "info");
        if (C310600Bzj.LIZ()) {
            InterfaceC648860PQj.LLLIIIL.getClass();
            InterfaceC648860PQj interfaceC648860PQjLIZ = C314320CDr.LIZ();
            if (interfaceC648860PQjLIZ != null) {
                interfaceC648860PQjLIZ.onSei(sei, info);
                return;
            }
            return;
        }
        if (C0CC1.LJIIJJI == null || (c0cc1LIZ = C0CC0.LIZ()) == null) {
            return;
        }
        c0cc1LIZ.onSei(sei, info);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void openKtvRoomDialog(Context context, DataCenter dataCenter) {
        if (context != null && dataCenter != null) {
            KtvLoggerHelper.LIZ.LJIILLIIL("bottom", "", "", null, "0");
            KtvContext.L1.getClass();
            KtvContext ktvContextLJI = C0PWP.LJI();
            ktvContextLJI.zl1().LIZ(new C0PU0("bottom", ktvContextLJI.Fl1(), null));
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void showLinkFollowDialog(boolean z, C07ED callback) {
        C0CC1 c0cc1LIZ;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C311420C2n.c.getClass();
        if (C648770PQa.LJI()) {
            InterfaceC648860PQj.LLLIIIL.getClass();
            InterfaceC648860PQj interfaceC648860PQjLIZ = C314320CDr.LIZ();
            if (interfaceC648860PQjLIZ != null) {
                interfaceC648860PQjLIZ.LLFZ(false, z, callback);
                return;
            }
            return;
        }
        if (C0CC1.LJIIJJI == null || (c0cc1LIZ = C0CC0.LIZ()) == null) {
            return;
        }
        c0cc1LIZ.showFollowGuideDialog(z, callback);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void tryOpenOrCloseGuestCamera(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.String r0 = "interactId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "userIdStr"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            X.0CBy r0 = X.InterfaceC314030CCo.LJIIIZ
            r0.getClass()
            X.0CCo r0 = X.C313870CBy.LIZ()
            if (r0 == 0) goto L3a
            X.0CCM r2 = r0.cameraManager()
            if (r2 == 0) goto L3b
            boolean r1 = r2.LJII(r4)
        L1f:
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)
            r0 = r0 ^ 1
            if (r0 == 0) goto L33
            if (r1 == 0) goto L34
            if (r2 == 0) goto L2e
            r2.LJ(r5)
        L2e:
            r0 = r1 ^ 1
            com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.LJJIIZI(r5, r0)
        L33:
            return
        L34:
            if (r2 == 0) goto L2e
            r2.LIZIZ(r5)
            goto L2e
        L3a:
            r2 = 0
        L3b:
            r1 = 0
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.KtvService.tryOpenOrCloseGuestCamera(java.lang.String, java.lang.String):void");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public boolean continueAnchorLinkMic(int i, ILinkmicInfoWithRtcInfoData iLinkmicInfoWithRtcInfoData) {
        Object flexOriginInstance;
        Object flexOriginInstance2;
        InterfaceC313930CCe.LJIIJ.getClass();
        LinkmicInfoWithRtcInfoData linkmicInfoWithRtcInfoData = null;
        if (C313880CBz.LIZ() != null) {
            InterfaceC313930CCe interfaceC313930CCeLIZ = C313880CBz.LIZ();
            if (interfaceC313930CCeLIZ != null) {
                if (iLinkmicInfoWithRtcInfoData != null) {
                    flexOriginInstance2 = ModelXCastToKt.getFlexOriginInstance(iLinkmicInfoWithRtcInfoData);
                } else {
                    flexOriginInstance2 = null;
                }
                if (flexOriginInstance2 instanceof LinkmicInfoWithRtcInfoData) {
                    linkmicInfoWithRtcInfoData = (LinkmicInfoWithRtcInfoData) flexOriginInstance2;
                }
                interfaceC313930CCeLIZ.LLLLZLLIL(i, linkmicInfoWithRtcInfoData);
            }
            return true;
        }
        C0PQW.LLLIIII.getClass();
        if (C0CC2.LIZ() != null) {
            C0PQW c0pqwLIZ = C0CC2.LIZ();
            if (c0pqwLIZ != null) {
                if (iLinkmicInfoWithRtcInfoData != null) {
                    flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(iLinkmicInfoWithRtcInfoData);
                } else {
                    flexOriginInstance = null;
                }
                if (flexOriginInstance instanceof LinkmicInfoWithRtcInfoData) {
                    linkmicInfoWithRtcInfoData = (LinkmicInfoWithRtcInfoData) flexOriginInstance;
                }
                c0pqwLIZ.LLLLZLLIL(i, linkmicInfoWithRtcInfoData);
            }
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void openKtvGroupUserList(Context context, String groupdId) {
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(groupdId, "groupdId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openKtvGroupUserList:");
        sb.append(groupdId);
        ALogger.i("KtvService", StringBuilderCache.release(sb));
        try {
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
            if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null && (!supportFragmentManager.isStateSaved())) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new KtvGroupListDialogFragment(context, Long.parseLong(groupdId)));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.ktv18", "opktgrusli", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("openKtvGroupUserList error:");
            sb2.append(e.getMessage());
            ALogger.i("KtvService", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Widget createKtvRoomAnchorWidget(InterfaceC639450Ovs liveStream, RadioStateCallback radioStateCallback, boolean z) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        return new KtvRoomAnchorWidget(liveStream, radioStateCallback, z);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Widget createRealTimeChorusRoomAnchorWidget(InterfaceC639450Ovs liveStream, RadioStateCallback radioStateCallback, boolean z) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        return new RealTimeChorusAnchorWidget(liveStream, radioStateCallback, z);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public IInteractFeedView getKtvRoomFeedView(Context context, boolean z, int i) {
        if (context == null) {
            return null;
        }
        return new KtvRoomFeedContainer(context, z, i);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void cancelApply(Consumer<Boolean> consumer, boolean z, String str) {
        C0CC1.LJIIJJI.getClass();
        C0CC1 c0cc1LIZ = C0CC0.LIZ();
        if (c0cc1LIZ != null) {
            c0cc1LIZ.cancelApply(null, true, null);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public C0PO1 loadChorusDynamicJsbService(Context context, DataCenter dataCenter, C0C8C c0c8c) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        ChorusJsbService chorusJsbService = new ChorusJsbService(context, dataCenter, c0c8c);
        chorusJsbService.LIZJ();
        return chorusJsbService;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public Disposable observerCurrentIsSinger(LifecycleOwner lifecycleOwner, boolean z, Consumer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        KtvContext.L1.getClass();
        return C0PWP.LJI().Kl1(lifecycleOwner, z, observer);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Pci] */
    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC653610Pdc createLyricService(Context context, int i, ScrollLyricConfigV2 scrollLyricConfigV2) {
        ScrollLyricConfigV2 scrollLyricConfigV22;
        Intrinsics.checkNotNullParameter(context, "context");
        C0PWK c0pwk = new C0PWK(i);
        c0pwk.LIZ = scrollLyricConfigV2;
        if (i != 1) {
            return null;
        }
        AbstractC654000PeF abstractC654000PeF = c0pwk.LIZ;
        if (!(abstractC654000PeF instanceof ScrollLyricConfigV2) || (scrollLyricConfigV22 = (ScrollLyricConfigV2) abstractC654000PeF) == null) {
            scrollLyricConfigV22 = new ScrollLyricConfigV2();
        }
        return new ScrollLyricService(context, scrollLyricConfigV22, new C0PY3(), new AbstractC653060Pcj(scrollLyricConfigV22) { // from class: X.0Pci
            public final ScrollLyricConfigV2 LJIIIZ;
            public final Map<String, Float> LJIIJ;

            @Override // X.InterfaceC656740Pif
            public final void clear() {
                this.LIZIZ.clear();
                this.LIZJ = 0;
                this.LIZLLL = 0;
                Iterator<Function1<List<C652880PcR>, Unit>> it = this.LJFF.iterator();
                while (it.hasNext()) {
                    it.next().invoke(this.LIZIZ);
                }
                ((LinkedHashMap) this.LJIIJ).clear();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(scrollLyricConfigV22);
                Intrinsics.checkNotNullParameter(scrollLyricConfigV22, "config");
                this.LJIIIZ = scrollLyricConfigV22;
                this.LJIIJ = new LinkedHashMap();
            }

            public final float LJII(String str) {
                Float fValueOf;
                if (str != null) {
                    if (((LinkedHashMap) this.LJIIJ).get(str) != null) {
                        fValueOf = (Float) ((LinkedHashMap) this.LJIIJ).get(str);
                    } else {
                        float fMeasureText = this.LJIIIZ.LIZIZ.measureText(str);
                        this.LJIIJ.put(str, Float.valueOf(fMeasureText));
                        fValueOf = Float.valueOf(fMeasureText);
                    }
                    if (fValueOf != null) {
                        return fValueOf.floatValue();
                    }
                    return 0.0f;
                }
                return 0.0f;
            }

            @Override // X.InterfaceC656740Pif
            public final void LIZIZ(long j) {
                float fLJII;
                kotlin.Pair pair;
                String str;
                LJFF(j);
                int i2 = this.LIZLLL;
                if (i2 >= 0 && i2 < this.LIZIZ.size()) {
                    C652880PcR c652880PcR = this.LIZIZ.get(this.LIZLLL);
                    Intrinsics.checkNotNullExpressionValue(c652880PcR, "get(...)");
                    C652880PcR lyricsLineInfo = c652880PcR;
                    Intrinsics.checkNotNullParameter(lyricsLineInfo, "lyricsLineInfo");
                    float fFloatValue = 0.0f;
                    if (TextUtils.isEmpty(lyricsLineInfo.LIZLLL)) {
                        pair = new kotlin.Pair(Float.valueOf(0.0f), Float.valueOf(0.0f));
                    } else {
                        float fLJII2 = LJII(lyricsLineInfo.LIZLLL);
                        long j2 = lyricsLineInfo.LIZIZ;
                        if (j < j2) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("calculateLineProgressPercent error, playTime:");
                            sb.append(j);
                            sb.append(", startTime:");
                            sb.append(lyricsLineInfo.LIZIZ);
                            String strRelease = StringBuilderCache.release(sb);
                            String strLIZIZ = C269880Ab9.LIZIZ();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strRelease);
                            sb2.append(", invoke class :");
                            sb2.append(C652880PcR.class.getSimpleName());
                            ALogger.e(strLIZIZ, StringBuilderCache.release(sb2));
                            pair = new kotlin.Pair(Float.valueOf(0.0f), Float.valueOf(0.0f));
                        } else {
                            long j3 = j - j2;
                            StringBuilder sb3 = new StringBuilder();
                            int[] iArr = lyricsLineInfo.LJI;
                            if (iArr != null) {
                                int length = iArr.length;
                                long j4 = 0;
                                for (int i3 = 0; i3 < length; i3++) {
                                    long j5 = iArr[i3];
                                    j4 += j5;
                                    String[] strArr = lyricsLineInfo.LJFF;
                                    if (strArr == null || (str = strArr[i3]) == null) {
                                        str = "";
                                    }
                                    if (j3 < j4) {
                                        if (i3 > 0) {
                                            j3 -= j4 - j5;
                                        }
                                        fLJII = (LJII(str) / iArr[i3]) * j3;
                                        pair = new kotlin.Pair(Float.valueOf(fLJII2), Float.valueOf(fLJII + LJII(sb3.toString())));
                                    } else {
                                        sb3.append(str);
                                    }
                                }
                                fLJII = 0.0f;
                                pair = new kotlin.Pair(Float.valueOf(fLJII2), Float.valueOf(fLJII + LJII(sb3.toString())));
                            } else {
                                fLJII = 0.0f;
                                pair = new kotlin.Pair(Float.valueOf(fLJII2), Float.valueOf(fLJII + LJII(sb3.toString())));
                            }
                        }
                    }
                    if (((Number) pair.getFirst()).floatValue() > 0.0f) {
                        fFloatValue = ((Number) pair.getSecond()).floatValue() / ((Number) pair.getFirst()).floatValue();
                    }
                    this.LJIIIZ.LJIIIZ.setValue(Float.valueOf(fFloatValue));
                }
            }

            @Override // X.InterfaceC656740Pif
            public final void LJ(int i2, long j, List list) {
                Integer numValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addLyrics ");
                if (list != null) {
                    numValueOf = Integer.valueOf(list.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                ALogger.i("CommonLyricDisplayModel", StringBuilderCache.release(sb));
                clear();
                int i3 = 3;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C652880PcR c652880PcR = (C652880PcR) it.next();
                        if (!TextUtils.isEmpty(c652880PcR.LIZLLL)) {
                            AbstractC654000PeF abstractC654000PeF2 = this.LIZ;
                            Paint toolPaint = abstractC654000PeF2.LIZJ;
                            float f = abstractC654000PeF2.LJ;
                            Intrinsics.checkNotNullParameter(toolPaint, "toolPaint");
                            String str = c652880PcR.LIZLLL;
                            this.LIZJ = 0;
                            if (toolPaint.measureText(str) <= f) {
                                int i4 = this.LJ + 1;
                                this.LJ = i4;
                                if (this.LIZJ < i4) {
                                    this.LIZIZ.add(c652880PcR);
                                }
                            } else if (i2 != 2) {
                                if (i2 == i3) {
                                    C652880PcR c652880PcR2 = new C652880PcR();
                                    C652880PcR c652880PcR3 = new C652880PcR();
                                    StringBuilder sb2 = new StringBuilder();
                                    String[] strArr = c652880PcR.LJFF;
                                    if (strArr != null) {
                                        ArrayList arrayList = new ArrayList();
                                        ArrayList arrayList2 = new ArrayList();
                                        ArrayList arrayList3 = new ArrayList();
                                        StringBuilder sb3 = new StringBuilder();
                                        StringBuilder sb4 = new StringBuilder();
                                        ArrayList arrayList4 = new ArrayList();
                                        int i5 = c652880PcR.LIZIZ;
                                        int length = strArr.length;
                                        for (int i6 = 0; i6 < length; i6++) {
                                            String str2 = strArr[i6];
                                            sb2.append(str2);
                                            if (toolPaint.measureText(sb2.toString()) > f) {
                                                arrayList3.add(str2);
                                                sb4.append(str2);
                                                int[] iArr = c652880PcR.LJI;
                                                if (iArr != null && i6 < iArr.length) {
                                                    arrayList4.add(Integer.valueOf(iArr[i6]));
                                                }
                                            } else {
                                                arrayList.add(str2);
                                                sb3.append(str2);
                                                int[] iArr2 = c652880PcR.LJI;
                                                if (iArr2 != null && i6 < iArr2.length) {
                                                    arrayList2.add(Integer.valueOf(iArr2[i6]));
                                                    i5 += iArr2[i6];
                                                }
                                            }
                                        }
                                        c652880PcR2.LIZIZ = c652880PcR.LIZIZ;
                                        c652880PcR2.LJFF = (String[]) arrayList.toArray(new String[0]);
                                        c652880PcR2.LJI = new int[arrayList2.size()];
                                        int size = arrayList2.size();
                                        for (int i7 = 0; i7 < size; i7++) {
                                            int[] iArr3 = c652880PcR2.LJI;
                                            if (iArr3 != null) {
                                                Object obj = arrayList2.get(i7);
                                                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                                                iArr3[i7] = ((Number) obj).intValue();
                                            }
                                        }
                                        String string = sb3.toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        c652880PcR2.LIZLLL = StringsKt__StringsKt.trim((CharSequence) string).toString();
                                        int i8 = this.LJ + 1;
                                        this.LJ = i8;
                                        if (this.LIZJ < i8) {
                                            this.LIZIZ.add(c652880PcR2);
                                        }
                                        c652880PcR3.LIZIZ = i5;
                                        c652880PcR3.LJFF = (String[]) arrayList3.toArray(new String[0]);
                                        c652880PcR3.LJI = new int[arrayList4.size()];
                                        int size2 = arrayList4.size();
                                        for (int i9 = 0; i9 < size2; i9++) {
                                            int[] iArr4 = c652880PcR3.LJI;
                                            if (iArr4 != null) {
                                                Object obj2 = arrayList4.get(i9);
                                                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                                                iArr4[i9] = ((Number) obj2).intValue();
                                            }
                                        }
                                        c652880PcR3.LIZLLL = sb4.toString();
                                        int i10 = this.LJ + 1;
                                        this.LJ = i10;
                                        if (this.LIZJ < i10) {
                                            this.LIZIZ.add(c652880PcR3);
                                        }
                                    }
                                }
                            } else {
                                C652880PcR c652880PcR4 = new C652880PcR();
                                C652880PcR c652880PcR5 = new C652880PcR();
                                StringBuilder sb5 = new StringBuilder();
                                StringBuilder sb6 = new StringBuilder();
                                StringBuilder sb7 = new StringBuilder();
                                String str3 = c652880PcR.LIZLLL;
                                if (str3 != null) {
                                    int length2 = str3.length();
                                    for (int i11 = 0; i11 < length2; i11++) {
                                        char cCharAt = str3.charAt(i11);
                                        sb5.append(cCharAt);
                                        if (toolPaint.measureText(sb5.toString()) > f) {
                                            sb7.append(cCharAt);
                                        } else {
                                            sb6.append(cCharAt);
                                        }
                                    }
                                    c652880PcR4.LIZIZ = c652880PcR.LIZIZ;
                                    c652880PcR4.LIZLLL = sb6.toString();
                                    int i12 = this.LJ + 1;
                                    this.LJ = i12;
                                    if (this.LIZJ < i12) {
                                        this.LIZIZ.add(c652880PcR4);
                                    }
                                    c652880PcR5.LIZIZ = c652880PcR.LIZIZ + ReportExperiment.REPORT_RANDOM_MAX;
                                    c652880PcR5.LIZLLL = sb7.toString();
                                    int i13 = this.LJ + 1;
                                    this.LJ = i13;
                                    if (this.LIZJ < i13) {
                                        this.LIZIZ.add(c652880PcR5);
                                    }
                                }
                            }
                            i3 = 3;
                        }
                    }
                }
                this.LIZLLL = LJFF(j);
                Iterator<Function1<List<C652880PcR>, Unit>> it2 = this.LJFF.iterator();
                while (it2.hasNext()) {
                    it2.next().invoke(this.LIZIZ);
                }
                if (this.LIZIZ.size() == 0) {
                    return;
                }
                ArrayList<C652880PcR> arrayList5 = this.LIZIZ;
                C652880PcR c652880PcR6 = new C652880PcR();
                c652880PcR6.LIZ = 3;
                arrayList5.add(c652880PcR6);
                this.LJI.clear();
                this.LJI.addAll(this.LIZIZ);
                LJI();
            }
        });
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public LiveDialogFragment getKtvFeedbackDialog(String requestPage, InterfaceC654080PeN interfaceC654080PeN, boolean z) {
        String str;
        int i;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        C0PWM c0pwm = KtvFeedbackDialog.Companion;
        KtvContext.L1.getClass();
        if (C0PWP.LIZJ(1)) {
            str = "ksong";
        } else {
            str = "";
        }
        if (!C0PWP.LIZJ(8) && !C0PWP.LIZJ(32)) {
            i = 0;
        } else {
            i = 9;
        }
        boolean zLIZJ = C0PWP.LIZJ(8);
        boolean zLIZJ2 = C0PWP.LIZJ(32);
        boolean zLIZJ3 = C0PWP.LIZJ(1);
        c0pwm.getClass();
        KtvFeedbackDialog ktvFeedbackDialog = new KtvFeedbackDialog();
        ktvFeedbackDialog.requestPage = requestPage;
        ktvFeedbackDialog.listener = interfaceC654080PeN;
        ktvFeedbackDialog.thirdParty = str;
        ktvFeedbackDialog.scene = i;
        ktvFeedbackDialog.isRealTimeChorus = zLIZJ2;
        ktvFeedbackDialog.isKtv = zLIZJ;
        ktvFeedbackDialog.isKsong = zLIZJ3;
        ktvFeedbackDialog.isOnlyFeedbackMode = z;
        return ktvFeedbackDialog;
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void switchScene(int i, int i2, int i3, String str) {
        InterfaceC313930CCe.LJIIJ.getClass();
        InterfaceC313930CCe interfaceC313930CCeLIZ = C313880CBz.LIZ();
        if (interfaceC313930CCeLIZ != null) {
            interfaceC313930CCeLIZ.switchScene(i, i2, i3, str);
        }
    }

    public static /* synthetic */ C0PS0 getOrderedSongDataContext$default(KtvService ktvService, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                KtvContext.L1.getClass();
                z = C0PWP.LJI().Gl1();
            }
            return ktvService.getOrderedSongDataContext(z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOrderedSongDataContext");
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public IInteractFeedView getKtvRoomFeedView(View inflatedKtvFeedView, Context context, boolean z, int i) {
        Intrinsics.checkNotNullParameter(inflatedKtvFeedView, "inflatedKtvFeedView");
        if (context == null) {
            return null;
        }
        return new KtvRoomFeedContainer(context, z, i);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void logHighScoreSongLabelClick(String requestPage, String toUserId, String toUserType, String liveType) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(toUserType, "toUserType");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        KtvLoggerHelper.LJJIJIL(requestPage, toUserId, toUserType, liveType);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void logHighScoreSongLabelShow(String requestPage, String toUserId, String toUserType, String liveType) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(toUserType, "toUserType");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        KtvLoggerHelper.LJJIJL(requestPage, toUserId, toUserType, liveType);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void checkAndApply(int i, String applySource, int i2, String fromSource) {
        C0CC1 c0cc1LIZ;
        Intrinsics.checkNotNullParameter(applySource, "applySource");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        if (C310600Bzj.LIZ()) {
            InterfaceC648860PQj.LLLIIIL.getClass();
            InterfaceC648860PQj interfaceC648860PQjLIZ = C314320CDr.LIZ();
            if (interfaceC648860PQjLIZ != null) {
                interfaceC648860PQjLIZ.checkAndApply(i, applySource, i2, fromSource);
                return;
            }
            return;
        }
        if (C0CC1.LJIIJJI == null || (c0cc1LIZ = C0CC0.LIZ()) == null) {
            return;
        }
        c0cc1LIZ.checkAndApply(i, applySource, i2, fromSource);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void checkAndReply(long j, String secToUserId, String toUserIdString, int i) {
        C0CC1 c0cc1LIZ;
        Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
        Intrinsics.checkNotNullParameter(toUserIdString, "toUserIdString");
        if (C310600Bzj.LIZ()) {
            InterfaceC648860PQj.LLLIIIL.getClass();
            InterfaceC648860PQj interfaceC648860PQjLIZ = C314320CDr.LIZ();
            if (interfaceC648860PQjLIZ != null) {
                interfaceC648860PQjLIZ.checkAndReply(j, secToUserId, toUserIdString, i);
                return;
            }
            return;
        }
        if (C0CC1.LJIIJJI == null || (c0cc1LIZ = C0CC0.LIZ()) == null) {
            return;
        }
        c0cc1LIZ.checkAndReply(j, secToUserId, toUserIdString, i);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void showHighScoreSongListDialog(Context context, String str, String str2, String str3) {
        String str4;
        if (context == null) {
            return;
        }
        boolean zIsInKtvState = isInKtvState(1);
        boolean zIsInKtvState2 = isInKtvState(8);
        if (zIsInKtvState) {
            str4 = "0";
        } else if (zIsInKtvState2) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "2";
        }
        if (str3 == null) {
            str3 = "";
        }
        C1944807cp.LIZ(context, str, str2, str3, str4);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void disconnect(int i, boolean z, boolean z2, boolean z3, final Function1<? super Boolean, Unit> function1) {
        InterfaceC311570C3c interfaceC311570C3c;
        if (function1 != null) {
            interfaceC311570C3c = new InterfaceC311570C3c() { // from class: X.0AZ1
                @Override // X.InterfaceC311570C3c
                public final void LIZ() {
                    function1.invoke(Boolean.FALSE);
                }

                @Override // X.InterfaceC311570C3c
                public final void LIZIZ() {
                    function1.invoke(Boolean.TRUE);
                }
            };
        } else {
            interfaceC311570C3c = null;
        }
        C311420C2n.c.getClass();
        if (C648770PQa.LJI()) {
            InterfaceC648860PQj.LLLIIIL.getClass();
            InterfaceC648860PQj interfaceC648860PQjLIZ = C314320CDr.LIZ();
            if (interfaceC648860PQjLIZ != null) {
                interfaceC648860PQjLIZ.disconnect(i, z, z2, z3, interfaceC311570C3c);
                return;
            }
            return;
        }
        C0CC1.LJIIJJI.getClass();
        C0CC1 c0cc1LIZ = C0CC0.LIZ();
        if (c0cc1LIZ == null) {
            return;
        }
        c0cc1LIZ.disconnect(i, z, z2, z3, interfaceC311570C3c);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public InterfaceC269810Ab2 createKtvComponentCmd(Integer num, Boolean bool, String str, Boolean bool2, String str2, Integer num2) {
        return new C269780Aaz(num, bool, str, null, bool2, str2, num2, null, 128);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void checkMatchAndApply(int i, String applySource, int i2, LinkMatchType matchType, String fromSource, String taskName) {
        C0CC1 c0cc1LIZ;
        Intrinsics.checkNotNullParameter(applySource, "applySource");
        Intrinsics.checkNotNullParameter(matchType, "matchType");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        if (C0CC1.LJIIJJI != null && (c0cc1LIZ = C0CC0.LIZ()) != null) {
            c0cc1LIZ.checkAndApply(i, applySource, i2, matchType, fromSource, taskName);
        }
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public void switchAudioByClient(boolean z, List<IAnchorLinkUserBridge> data, ClientUIInfo clientUIInfo, long j, Map<Long, ? extends IRoomLinkerContentBridge> map, String reason) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (C310600Bzj.LIZ()) {
            C0CF1.LLLIIIIL.getClass();
            C0CF1 c0cf1LIZ = C0CC3.LIZ();
            if (c0cf1LIZ != null) {
                Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Long, com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent>");
                c0cf1LIZ.switchAudioByClient(z, data, clientUIInfo, j, map, reason);
                return;
            }
            return;
        }
        InterfaceC313930CCe.LJIIJ.getClass();
        InterfaceC313930CCe interfaceC313930CCeLIZ = C313880CBz.LIZ();
        if (interfaceC313930CCeLIZ != null) {
            Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Long, com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent>");
            interfaceC313930CCeLIZ.switchAudioByClient(z, data, clientUIInfo, j, map, reason);
        }
        C0CC1.LJIIJJI.getClass();
        C0CC1 c0cc1LIZ = C0CC0.LIZ();
        if (c0cc1LIZ == null) {
            return;
        }
        Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.Long, com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent>");
        c0cc1LIZ.switchAudioByClient(z, data, clientUIInfo, j, map, reason);
    }

    @Override // com.bytedance.android.livesdk.ktvapi.IKtvService
    public C269780Aaz createKtvCommand(Integer num, Boolean bool, String str, MusicPanel musicPanel, Boolean bool2, String str2, Integer num2) {
        return new C269780Aaz(num, bool, str, musicPanel, bool2, str2, num2, null, 128);
    }
}
