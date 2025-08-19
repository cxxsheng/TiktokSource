package com.bytedance.android.live.liveinteract.videotalk.themecompetition;

import X.AbstractC307930BvQ;
import X.C078W;
import X.C0C8O;
import X.C0C8P;
import X.C0CAV;
import X.C0CHZ;
import X.C0CKT;
import X.C0Q6W;
import X.C12M5;
import X.C1384805Nj;
import X.C1472005il;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1812906we;
import X.C183P;
import X.C183Q;
import X.C21248617yr;
import X.C297370BeO;
import X.C297540Bef;
import X.C300370BjE;
import X.C307100Bu5;
import X.C307110Bu6;
import X.C307120Bu7;
import X.C307130Bu8;
import X.C307150BuA;
import X.C307160BuB;
import X.C307170BuC;
import X.C307180BuD;
import X.C307230BuI;
import X.C307420Bub;
import X.C307490Bui;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C309750ByM;
import X.C310440BzT;
import X.C312800C7v;
import X.C313420CAf;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC267380ATd;
import X.InterfaceC307140Bu9;
import X.InterfaceC307200BuF;
import X.InterfaceC309910Byc;
import X.InterfaceC309940Byf;
import X.InterfaceC311130C1k;
import Y.AConsumerS94S0100000_6;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.playmode.IncompatibleTag;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.model.IUpdatePerformerResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IPlayModeInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IScore;
import com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.SelectionType;
import com.bytedance.android.livesdk.chatroom.model.interact.ThemedCompetitionPerformerUpdateType;
import com.bytedance.android.livesdk.chatroom.model.interact.ThemedCompetitionStatus;
import com.bytedance.android.livesdk.chatroom.model.interact.ThemedCompetitionWinType;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionMessage;
import com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionOnceMoreContent;
import com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionScoreChangeContent;
import com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionShowTimeStartContent;
import com.bytedance.android.livesdk.message.model.ILinkmicThemedCompetitionStartContent;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS2S1110100_6;
import kotlin.jvm.internal.ALambdaS3S0110100_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class ThemedCompetitionWidget extends AbstractC307930BvQ implements InterfaceC311130C1k, OnMessageListener {
    public IMessageManager a;
    public final CompositeDisposable b = new CompositeDisposable();
    public C307130Bu8 c;
    public ThemedCompetitionViewManager d;
    public C307230BuI e;

    @Override // X.InterfaceC311130C1k
    public final void ae() {
    }

    @Override // X.AbstractC307930BvQ, X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC307520Bul
    public final void tryStartPlayMode(HashMap<String, Object> map) {
    }

    @Override // X.InterfaceC307520Bul
    public final void tryStopPlayMode(HashMap<String, Object> map) {
    }

    @Override // X.InterfaceC311130C1k
    public final void K8() {
        C307150BuA.LIZ("ThemedCompetitionWidget", "[onRtcStartSuccess] pre initThemedCompetitionSticker");
    }

    @Override // X.InterfaceC311130C1k
    public final C078W getToolbarBehavior() {
        return new C297370BeO();
    }

    public final boolean isAnchor() {
        return DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false);
    }

    @Override // X.InterfaceC307520Bul
    public final boolean isOpen() {
        C307130Bu8.e.getClass();
        return C307120Bu7.LJII();
    }

    @Override // X.InterfaceC311130C1k
    public final boolean b1() {
        if (C309430Bxq.LJJIJL() || C309430Bxq.LJ() == 5 || C309430Bxq.LJIILIIL() || C309430Bxq.LJIJI()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC307520Bul
    public final C307420Bub getPlayModeInfo() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b148);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return new C307420Bub(22, strLJJIII);
    }

    public static C0CAV Jg() {
        C0CAV c0cavLJJIJIIJI;
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ == null || (c0cavLJJIJIIJI = interfaceC309940ByfLIZ.LJJIJIIJI()) == null) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                return interfaceC309910BycLIZ.LJJIJIIJI();
            }
            return null;
        }
        return c0cavLJJIJIIJI;
    }

    @Override // X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C307130Bu8.e.getClass();
        if (C307120Bu7.LJII()) {
            if (isAnchor()) {
                C307100Bu5.LIZLLL();
            } else {
                C307100Bu5.LJFF();
            }
        }
        IMessageManager iMessageManager = this.a;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        C307230BuI c307230BuI = this.e;
        if (c307230BuI != null) {
            C0C8O.e.getClass();
            C0CHZ c0chzLIZIZ = C0C8P.LIZIZ();
            if (c0chzLIZIZ != null) {
                c0chzLIZIZ.LJJIIJ(c307230BuI);
            }
        }
        this.b.dispose();
    }

    public final void Ig() {
        ThemedCompetitionStatus value;
        InterfaceC1162204Zt<ThemedCompetitionStatus> interfaceC1162204ZtAl1;
        C0CAV c0cavJg = Jg();
        if (c0cavJg != null) {
            c0cavJg.H();
        }
        C307230BuI c307230BuI = this.e;
        if (c307230BuI != null && c307230BuI.b) {
            C307130Bu8.e.getClass();
            C307130Bu8 c307130Bu8LIZ = C307120Bu7.LIZ();
            if (c307130Bu8LIZ == null || (interfaceC1162204ZtAl1 = c307130Bu8LIZ.al1()) == null || (value = interfaceC1162204ZtAl1.getValue()) == null) {
                value = ThemedCompetitionStatus.UNKNOWN;
            }
            if (value.getValue() == ThemedCompetitionStatus.START.getValue()) {
                c307230BuI.LIZ().LJIIJ(true);
            } else {
                c307230BuI.LIZ().LJIIJ(false);
            }
            c307230BuI.c = true;
            c307230BuI.d = null;
            ((LinkedHashMap) c307230BuI.e).clear();
            c307230BuI.LJ();
        }
    }

    @Override // X.InterfaceC307520Bul
    public final ArrayList<C307490Bui> getIncompatibleSourceList() {
        IncompatibleTag incompatibleTag = IncompatibleTag.PLAY_MODE;
        return CollectionsKt__CollectionsKt.arrayListOf(new C307490Bui(incompatibleTag, 5), new C307490Bui(incompatibleTag, 7, ""), new C307490Bui(incompatibleTag, 16, ""), new C307490Bui(incompatibleTag, 11, ""), new C307490Bui(incompatibleTag, 6, ""), new C307490Bui(incompatibleTag, 17, ""), new C307490Bui(incompatibleTag, 19, ""), new C307490Bui(incompatibleTag, 29, ""));
    }

    @Override // X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        IMessageManager iMessageManager;
        List<Long> playModes;
        ArrayList<Integer> value;
        InterfaceC1162704Zy<ArrayList<Integer>> interfaceC1162704ZyLIZIZ;
        ArrayList<Integer> value2;
        Map<String, String> playModeDetail;
        String str;
        C310440BzT value3;
        super.onCreate();
        C0C8O.e.getClass();
        C0CHZ c0chzLIZIZ = C0C8P.LIZIZ();
        if (c0chzLIZIZ != null) {
            C307230BuI c307230BuI = new C307230BuI();
            this.e = c307230BuI;
            Intrinsics.checkNotNull(c307230BuI);
            c0chzLIZIZ.LJIJJLI(c307230BuI);
        }
        Pair pairLIZ = C183P.LIZ(ThemedCompetitionWidget$initDataContext$pair$1.INSTANCE);
        C307130Bu8 c307130Bu8 = (C307130Bu8) pairLIZ.getFirst();
        ((InterfaceC1702506eq) c307130Bu8.b.LIZ(c307130Bu8, C307130Bu8.f[0])).LIZLLL(this);
        C183Q.LIZ(InterfaceC307140Bu9.class, c307130Bu8);
        this.c = c307130Bu8;
        this.b.add((Disposable) pairLIZ.getSecond());
        DataCenter dataCenter = this.dataCenter;
        LiveMode value4 = null;
        if (dataCenter != null) {
            iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        } else {
            iMessageManager = null;
        }
        this.a = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.THEMED_COMPETITION_MESSAGE.getKey(), this);
        }
        ThemedCompetitionViewManager themedCompetitionViewManager = (ThemedCompetitionViewManager) this.dataCenter.get("data_themed_competition_view_manager", (String) new ThemedCompetitionViewManager(null, null));
        if ((themedCompetitionViewManager instanceof InterfaceC307200BuF) && themedCompetitionViewManager != null) {
            W8(themedCompetitionViewManager);
            this.dataCenter.lambda$put$1("data_themed_competition_view_manager", null);
        }
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        ILinkerDetail linkerDetail = DataCenterMiddlewareExKt.middlewareRoom(dataCenter2).getLinkerDetail();
        if (linkerDetail != null) {
            playModes = linkerDetail.getPlayModes();
        } else {
            playModes = null;
        }
        if (LinkMicPlayMode.hasThemedCompetitionPlayMode(playModes)) {
            InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJI(this).LJIJ();
            if (interfaceC1702406epLJIJ != null && (value3 = interfaceC1702406epLJIJ.getValue()) != null) {
                value3.Zk1(22);
            }
            DataCenter dataCenter3 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
            ILinkerDetail linkerDetail2 = DataCenterMiddlewareExKt.middlewareRoom(dataCenter3).getLinkerDetail();
            if (linkerDetail2 != null && (playModeDetail = linkerDetail2.getPlayModeDetail()) != null && (str = playModeDetail.get("22")) != null) {
                IThemedCompetitionInfo iThemedCompetitionInfo = (IThemedCompetitionInfo) C21248617yr.LIZLLL(IThemedCompetitionInfo.class);
                IThemedCompetitionSetting iThemedCompetitionSetting = (IThemedCompetitionSetting) C21248617yr.LIZLLL(IThemedCompetitionSetting.class);
                String string = JSONObjectProtectorUtils.getString(new JSONObject(str), "selection_type");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                iThemedCompetitionSetting.setSelectionType(Integer.parseInt(string));
                iThemedCompetitionInfo.setSetting(iThemedCompetitionSetting);
                C307130Bu8 c307130Bu82 = this.c;
                if (c307130Bu82 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
                    c307130Bu82 = null;
                }
                c307130Bu82.Zk1().setValue(iThemedCompetitionInfo);
            }
            LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
            DataCenter dataCenter4 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter4, "dataCenter");
            Single<C12M5<IPlayModeInfoResponse>> singleFetchPlayModeInfo = linkApi.fetchPlayModeInfo(DataCenterMiddlewareExKt.middlewareRoom(dataCenter4).getId(), true);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(singleFetchPlayModeInfo.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 413), 196), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 414), 196)), this.b);
        }
        InterfaceC1162704Zy<ArrayList<Integer>> interfaceC1162704ZyLIZIZ2 = C309360Bxj.LJI(this).LIZIZ();
        if (interfaceC1162704ZyLIZIZ2 != null && (value = interfaceC1162704ZyLIZIZ2.getValue()) != null && value.contains(22)) {
            k9("theme_convenient");
            InterfaceC1702306eo<LiveMode> liveMode = C309360Bxj.LJIIJJI(this).getLiveMode();
            if (liveMode != null) {
                value4 = liveMode.getValue();
            }
            if (value4 == LiveMode.AUDIO && (interfaceC1162704ZyLIZIZ = C309360Bxj.LJI(this).LIZIZ()) != null && (value2 = interfaceC1162704ZyLIZIZ.getValue()) != null) {
                value2.remove((Object) 22);
            }
        }
    }

    @Override // X.InterfaceC311130C1k
    public final void W8(InterfaceC307200BuF interfaceC307200BuF) {
        ThemedCompetitionViewManager themedCompetitionViewManager;
        if (interfaceC307200BuF == null) {
            this.d = null;
        } else if ((interfaceC307200BuF instanceof ThemedCompetitionViewManager) && (themedCompetitionViewManager = (ThemedCompetitionViewManager) interfaceC307200BuF) != null) {
            this.d = themedCompetitionViewManager;
        }
    }

    @Override // X.InterfaceC311130C1k
    public final void k9(String source) {
        InterfaceC267380ATd adventureService;
        Intrinsics.checkNotNullParameter(source, "source");
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (adventureService = iInteractService.getAdventureService()) != null && ((C300370BjE) adventureService).LIZJ()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b143);
            return;
        }
        C307110Bu6 c307110Bu6 = C307100Bu5.LIZ;
        c307110Bu6.getClass();
        c307110Bu6.LIZJ = source;
        String strLIZ = null;
        C307180BuD c307180BuDLIZIZ = ((C307160BuB) C0Q6W.q3.getValue(null, C0Q6W.LIZ[455])).LIZIZ();
        if (c307180BuDLIZIZ != null) {
            strLIZ = c307180BuDLIZIZ.LIZ();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("source", source);
        linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
        linkedHashMap.put("disable_open_track", "true");
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(this.context, C1472005il.LIZIZ(strLIZ, linkedHashMap));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        String strRelease;
        C310440BzT value;
        IThemedCompetitionInfo info;
        int value2;
        C310440BzT value3;
        InterfaceC1162704Zy<IThemedCompetitionInfo> interfaceC1162704ZyZk1;
        InterfaceC1162204Zt<ThemedCompetitionStatus> interfaceC1162204ZtAl1;
        C310440BzT value4;
        IThemedCompetitionInfo info2;
        int value5;
        InterfaceC1162704Zy<IThemedCompetitionInfo> interfaceC1162704ZyZk12;
        Long lValueOf;
        Map<String, IScore> userIdStrToScore;
        IScore iScore;
        IThemedCompetitionInfo info3;
        InterfaceC1162704Zy<IThemedCompetitionInfo> interfaceC1162704ZyZk13;
        if (iMessage instanceof ILinkmicThemedCompetitionMessage) {
            ILinkmicThemedCompetitionMessage message = (ILinkmicThemedCompetitionMessage) iMessage;
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("msg_id", message.getMessageId());
            int msgType = message.getMsgType();
            if (msgType != 1) {
                if (msgType != 2) {
                    if (msgType != 3) {
                        if (msgType != 4) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("unknown: ");
                            sb.append(message.getMsgType());
                            strRelease = StringBuilderCache.release(sb);
                        } else {
                            strRelease = "once_more";
                        }
                    } else {
                        strRelease = "score_change";
                    }
                } else {
                    strRelease = "close";
                }
            } else {
                strRelease = "start";
            }
            jSONObject.put("msg_type", strRelease);
            Long lValueOf2 = null;
            C0CKT.LJIJJ(LinkMonitorData.ReceiveThemedCompetitionMsgMonitorData, jSONObject, 0, null, false, 28);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ILinkmicThemedCompetitionMessage, msg_id=");
            sb2.append(message.getMessageId());
            sb2.append(", msg_type=");
            sb2.append(message.getMsgType());
            C307150BuA.LIZ("ThemedCompetitionWidget", StringBuilderCache.release(sb2));
            C307130Bu8 c307130Bu8 = null;
            Map<String, IScore> userIdStrToScore2 = null;
            C307130Bu8 c307130Bu82 = null;
            C307130Bu8 c307130Bu83 = null;
            switch (message.getMsgType()) {
                case 1:
                    ThemedCompetitionViewManager themedCompetitionViewManager = this.d;
                    if (themedCompetitionViewManager != null) {
                        themedCompetitionViewManager.LIZIZ();
                    }
                    ILinkmicThemedCompetitionStartContent startContent = message.getStartContent();
                    if (startContent != null && (info2 = startContent.getInfo()) != null) {
                        C307130Bu8.e.getClass();
                        C307120Bu7.LJI(info2);
                        C307110Bu6 c307110Bu6 = C307100Bu5.LIZ;
                        IThemedCompetitionSetting setting = info2.getSetting();
                        if (setting != null) {
                            value5 = setting.getSelectionType();
                        } else {
                            value5 = SelectionType.UNKNOWN.getValue();
                        }
                        c307110Bu6.LIZIZ = value5;
                    }
                    InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ = C309360Bxj.LJI(this).LJIJ();
                    if (interfaceC1702406epLJIJ != null && (value4 = interfaceC1702406epLJIJ.getValue()) != null) {
                        value4.Zk1(22);
                    }
                    Ig();
                    C307100Bu5.LIZ.LIZ = System.currentTimeMillis();
                    if (isAnchor()) {
                        C307100Bu5.LIZJ();
                        break;
                    } else {
                        C307100Bu5.LJ();
                        break;
                    }
                    break;
                case 2:
                    ThemedCompetitionViewManager themedCompetitionViewManager2 = this.d;
                    if (themedCompetitionViewManager2 != null) {
                        HSImageView hSImageView = themedCompetitionViewManager2.LIZJ;
                        if (hSImageView != null) {
                            UtilityKotlinExtentionsKt.LJIL(hSImageView);
                        }
                        themedCompetitionViewManager2.LIZLLL = true;
                        HSImageView hSImageView2 = themedCompetitionViewManager2.LIZJ;
                        if (hSImageView2 != null) {
                            C1384805Nj.LIZ(hSImageView2, C1812906we.LIZ(C309750ByM.LIZJ), new ALambdaS837S0100000_6(themedCompetitionViewManager2, 126));
                        }
                    }
                    if (isAnchor()) {
                        C307100Bu5.LIZLLL();
                    } else {
                        C307100Bu5.LJFF();
                    }
                    C307130Bu8 c307130Bu84 = this.c;
                    if (c307130Bu84 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
                    } else {
                        c307130Bu83 = c307130Bu84;
                    }
                    c307130Bu83.al1().setValue(ThemedCompetitionStatus.FINISH);
                    C307130Bu8.e.getClass();
                    C307130Bu8 c307130Bu8LIZ = C307120Bu7.LIZ();
                    if (c307130Bu8LIZ != null && (interfaceC1162204ZtAl1 = c307130Bu8LIZ.al1()) != null) {
                        interfaceC1162204ZtAl1.setValue(ThemedCompetitionStatus.UNKNOWN);
                    }
                    C307130Bu8 c307130Bu8LIZ2 = C307120Bu7.LIZ();
                    if (c307130Bu8LIZ2 != null && (interfaceC1162704ZyZk1 = c307130Bu8LIZ2.Zk1()) != null) {
                        interfaceC1162704ZyZk1.setValue(C21248617yr.LIZLLL(IThemedCompetitionInfo.class));
                    }
                    InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ2 = C309360Bxj.LJI(this).LJIJ();
                    if (interfaceC1702406epLJIJ2 != null && (value3 = interfaceC1702406epLJIJ2.getValue()) != null) {
                        value3.cl1(22);
                    }
                    Ig();
                    break;
                case 3:
                    ILinkmicThemedCompetitionScoreChangeContent scoreChangeContent = message.getScoreChangeContent();
                    if (scoreChangeContent != null) {
                        IThemedCompetitionInfo info4 = scoreChangeContent.getInfo();
                        if (info4 != null) {
                            lValueOf = Long.valueOf(info4.getCompetitionId());
                        } else {
                            lValueOf = null;
                        }
                        C307130Bu8 c307130Bu85 = this.c;
                        if (c307130Bu85 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
                            c307130Bu85 = null;
                        }
                        IThemedCompetitionInfo value6 = c307130Bu85.Zk1().getValue();
                        if (value6 != null) {
                            lValueOf2 = Long.valueOf(value6.getCompetitionId());
                        }
                        if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
                            IThemedCompetitionInfo info5 = scoreChangeContent.getInfo();
                            if (info5 != null) {
                                C307130Bu8.e.getClass();
                                C307130Bu8 c307130Bu8LIZ3 = C307120Bu7.LIZ();
                                if (c307130Bu8LIZ3 != null && (interfaceC1162704ZyZk13 = c307130Bu8LIZ3.Zk1()) != null) {
                                    interfaceC1162704ZyZk13.setValue(info5);
                                }
                            }
                            C0CAV c0cavJg = Jg();
                            if (c0cavJg != null) {
                                c0cavJg.L();
                            }
                            C307230BuI c307230BuI = this.e;
                            if (c307230BuI != null && c307230BuI.b) {
                                C307120Bu7 c307120Bu7 = C307130Bu8.e;
                                ILinkmicThemedCompetitionScoreChangeContent iLinkmicThemedCompetitionScoreChangeContent = c307230BuI.d;
                                c307120Bu7.getClass();
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                if (iLinkmicThemedCompetitionScoreChangeContent != null && (info3 = iLinkmicThemedCompetitionScoreChangeContent.getInfo()) != null) {
                                    userIdStrToScore = info3.getUserIdStrToScore();
                                } else {
                                    userIdStrToScore = null;
                                }
                                IThemedCompetitionInfo info6 = scoreChangeContent.getInfo();
                                if (info6 != null) {
                                    userIdStrToScore2 = info6.getUserIdStrToScore();
                                }
                                if (iLinkmicThemedCompetitionScoreChangeContent == null) {
                                    if (userIdStrToScore2 != null) {
                                        ArrayList arrayList = new ArrayList(userIdStrToScore2.size());
                                        for (Map.Entry<String, IScore> entry : userIdStrToScore2.entrySet()) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                            arrayList.add(Unit.INSTANCE);
                                        }
                                    }
                                } else if (userIdStrToScore != null && userIdStrToScore2 != null) {
                                    ArrayList arrayList2 = new ArrayList(userIdStrToScore2.size());
                                    for (Map.Entry<String, IScore> entry2 : userIdStrToScore2.entrySet()) {
                                        if (!userIdStrToScore.containsKey(entry2.getKey())) {
                                            linkedHashMap.put(entry2.getKey(), entry2.getValue());
                                        } else {
                                            IScore iScore2 = userIdStrToScore.get(entry2.getKey());
                                            if (iScore2 == null || iScore2.getWinType() != entry2.getValue().getWinType() || (iScore = userIdStrToScore.get(entry2.getKey())) == null || iScore.getShowFaceEffect() != entry2.getValue().getShowFaceEffect()) {
                                                linkedHashMap.put(entry2.getKey(), entry2.getValue());
                                            }
                                        }
                                        arrayList2.add(Unit.INSTANCE);
                                    }
                                }
                                c307230BuI.e = linkedHashMap;
                                c307230BuI.d = scoreChangeContent;
                                c307230BuI.LJ();
                                break;
                            }
                        }
                    }
                    break;
                case 4:
                    if (isAnchor()) {
                        C307100Bu5.LIZLLL();
                    }
                    ThemedCompetitionViewManager themedCompetitionViewManager3 = this.d;
                    if (themedCompetitionViewManager3 != null) {
                        themedCompetitionViewManager3.LIZIZ();
                    }
                    ILinkmicThemedCompetitionOnceMoreContent onceMoreContent = message.getOnceMoreContent();
                    if (onceMoreContent != null && (info = onceMoreContent.getInfo()) != null) {
                        C307130Bu8.e.getClass();
                        C307120Bu7.LJI(info);
                        C307110Bu6 c307110Bu62 = C307100Bu5.LIZ;
                        IThemedCompetitionSetting setting2 = info.getSetting();
                        if (setting2 != null) {
                            value2 = setting2.getSelectionType();
                        } else {
                            value2 = SelectionType.UNKNOWN.getValue();
                        }
                        c307110Bu62.LIZIZ = value2;
                    }
                    InterfaceC1702406ep<C310440BzT> interfaceC1702406epLJIJ3 = C309360Bxj.LJI(this).LJIJ();
                    if (interfaceC1702406epLJIJ3 != null && (value = interfaceC1702406epLJIJ3.getValue()) != null) {
                        value.Zk1(22);
                    }
                    Ig();
                    C307100Bu5.LIZ.LIZ = System.currentTimeMillis();
                    if (isAnchor()) {
                        C307100Bu5.LIZJ();
                        break;
                    } else {
                        C307100Bu5.LJ();
                        break;
                    }
                case 5:
                    ILinkmicThemedCompetitionShowTimeStartContent showTimeStartContent = message.getShowTimeStartContent();
                    if (showTimeStartContent != null) {
                        C307130Bu8 c307130Bu86 = this.c;
                        if (c307130Bu86 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
                        } else {
                            c307130Bu82 = c307130Bu86;
                        }
                        c307130Bu82.al1().setValue(ThemedCompetitionStatus.SHOW_RESULT);
                        IThemedCompetitionInfo info7 = showTimeStartContent.getInfo();
                        if (info7 != null) {
                            C307130Bu8.e.getClass();
                            C307130Bu8 c307130Bu8LIZ4 = C307120Bu7.LIZ();
                            if (c307130Bu8LIZ4 != null && (interfaceC1162704ZyZk12 = c307130Bu8LIZ4.Zk1()) != null) {
                                interfaceC1162704ZyZk12.setValue(info7);
                            }
                            ThemedCompetitionViewManager themedCompetitionViewManager4 = this.d;
                            if (themedCompetitionViewManager4 != null) {
                                ArrayList arrayList3 = new ArrayList();
                                for (Map.Entry<String, IScore> entry3 : info7.getUserIdStrToScore().entrySet()) {
                                    String key = entry3.getKey();
                                    if (entry3.getValue().getWinType() == ThemedCompetitionWinType.WIN.getValue()) {
                                        arrayList3.add(key);
                                    }
                                }
                                themedCompetitionViewManager4.LIZ(arrayList3);
                            }
                        }
                        Ig();
                        break;
                    }
                    break;
                case 6:
                    if (message.getShowTimeFinishContent() != null) {
                        C307130Bu8 c307130Bu87 = this.c;
                        if (c307130Bu87 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mDataContext");
                        } else {
                            c307130Bu8 = c307130Bu87;
                        }
                        c307130Bu8.al1().setValue(ThemedCompetitionStatus.FINISH);
                    }
                    Ig();
                    break;
            }
        }
    }

    @Override // X.InterfaceC311130C1k
    public final void g7(String uid, String nickName) {
        int i;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        String strLIZ = null;
        C307170BuC c307170BuCLIZ = ((C307160BuB) C0Q6W.q3.getValue(null, C0Q6W.LIZ[455])).LIZ();
        if (c307170BuCLIZ != null) {
            strLIZ = c307170BuCLIZ.LIZ();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C307130Bu8.e.getClass();
        int iLIZJ = C307120Bu7.LIZJ();
        if (iLIZJ == SelectionType.NORMAL.getValue()) {
            i = 1;
        } else if (iLIZJ == SelectionType.SCORING.getValue()) {
            i = 2;
        } else {
            i = 0;
        }
        linkedHashMap.put("listtype", String.valueOf(i));
        uid.toString();
        linkedHashMap.put("currentid", uid);
        linkedHashMap.put("currentname", nickName);
        linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(this.context, C1472005il.LIZIZ(strLIZ, linkedHashMap));
    }

    @Override // X.InterfaceC311130C1k
    public final void U7(long j, String performerUserId, boolean z) {
        ThemedCompetitionPerformerUpdateType themedCompetitionPerformerUpdateType;
        Intrinsics.checkNotNullParameter(performerUserId, "performerUserId");
        if (z) {
            C307110Bu6 c307110Bu6 = C307100Bu5.LIZ;
            C307100Bu5.LIZ(null, performerUserId, isAnchor(), z);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkAudienceApi linkAudienceApi = (LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class);
        long j2 = KtExtFunsKt.parseLong(performerUserId);
        if (z) {
            themedCompetitionPerformerUpdateType = ThemedCompetitionPerformerUpdateType.SET;
        } else {
            themedCompetitionPerformerUpdateType = ThemedCompetitionPerformerUpdateType.UNSET;
        }
        Single<C12M5<IUpdatePerformerResponse>> singleUpdatePerformer = linkAudienceApi.updatePerformer(j, j2, performerUserId, themedCompetitionPerformerUpdateType.getValue());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(singleUpdatePerformer.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS2S1110100_6(z, this, performerUserId, jCurrentTimeMillis, 1), 196), new AConsumerS94S0100000_6((Function1) new ALambdaS3S0110100_6(z, jCurrentTimeMillis, this, 4), 196)), this.b);
    }
}
