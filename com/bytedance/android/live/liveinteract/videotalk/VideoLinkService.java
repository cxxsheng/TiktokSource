package com.bytedance.android.live.liveinteract.videotalk;

import X.C0C3F;
import Y.AFunctionS231S0000000_6;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService;
import com.bytedance.android.live.browser.jsbridge.base.PaidLinkMicApplyParamModel;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.core.LinkRoomFightContext;
import com.bytedance.android.live.liveinteract.videolink.IVideoLinkService;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomAnchorWidget;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomGuestWidget;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IAudienceLinkmicEntranceInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class VideoLinkService implements IVideoLinkService {
    public C0C3F outService;

    @Override // com.bytedance.android.live.liveinteract.videolink.IVideoLinkService
    public C0C3F getVideoTalkService() {
        if (this.outService == null) {
            this.outService = new C0C3F() { // from class: X.0Bye
                @Override // X.C0C3F
                public final void LJJIIJ() {
                }

                @Override // X.C0C3F
                public final C666360PyB LJJIJ() {
                    return C0C3F.LIZ;
                }

                @Override // X.C0C3F
                public final C294900BaP LJII() {
                    return C294920BaR.LJIIJ();
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [X.06A1] */
                @Override // X.C0C3F
                public final C06A1 LJIJ() {
                    return new C067E<MiddlewareBaseLayerContext>() { // from class: X.06A1
                        @Override // X.C06LK
                        public final boolean loadAsync() {
                            return true;
                        }

                        @Override // X.C06LK
                        public final Class<? extends Widget> LIZIZ() {
                            return C15956066l.class;
                        }

                        @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                        public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                            Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                            return LayerIndex.INDEX_2;
                        }

                        @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                        public final ElementType LJIILLIIL(LayerContext layerContext) {
                            MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                            Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                            return layerContext2.getElementList().getAnchorSilenceStatus();
                        }

                        @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
                        public final ElementConstraint LJIJI(LayerContext layerContext) {
                            MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                            Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                            return LJIJ(new ALambdaS887S0100000_3(layerContext2, 91));
                        }

                        @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
                        public final boolean LJIILL(LayerContext layerContext) {
                            InterfaceC1591810rPs roomDataContext;
                            Boolean boolIsAnchor;
                            Object liveMode;
                            InterfaceC1591810rPs roomDataContext2;
                            MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                            Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                            IRoomContextService iRoomContextService = layerContext2.LJIIIIZZ;
                            if (iRoomContextService == null || (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) == null || (boolIsAnchor = roomDataContext.isAnchor()) == null || !boolIsAnchor.booleanValue()) {
                                return false;
                            }
                            IRoomContextService iRoomContextService2 = layerContext2.LJIIIIZZ;
                            if (iRoomContextService2 == null || (roomDataContext2 = iRoomContextService2.getRoomDataContext(null, 0L)) == null || (liveMode = roomDataContext2.getLiveMode()) == null) {
                                liveMode = LiveMode.UNDEFINED;
                            }
                            if (liveMode != LiveMode.VIDEO || ((Boolean) C0Q6W.p2.getValue(null, C0Q6W.LIZ[403])).booleanValue()) {
                                return false;
                            }
                            return true;
                        }
                    };
                }

                @Override // X.C0C3F
                public final void LLLF() {
                    InterfaceC309910Byc.n2.getClass();
                    InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                    if (interfaceC309910BycLIZ == null) {
                        return;
                    }
                    interfaceC309910BycLIZ.LLLF();
                }

                @Override // X.C0C3F
                public final void LJIILIIL() {
                    InterfaceC309940Byf.o2.getClass();
                    if (C312800C7v.LIZ() != null) {
                        C312800C7v.LIZ().G4(9, "song_guide");
                    }
                }

                @Override // X.C0C3F
                public final Observable<Boolean> LJIIZILJ() {
                    return Observable.defer(new Callable() { // from class: X.0Byg
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            C0C3E c0c3eLIZ = C292570BSa.LIZ();
                            if (c0c3eLIZ != null) {
                                return Observable.just(c0c3eLIZ);
                            }
                            return C0C3E.LJJJJIZL.take(1L);
                        }
                    }).flatMap(new AFunctionS231S0000000_6(2));
                }

                @Override // X.C0C3F
                public final void LJJZZIII() {
                    InterfaceC309910Byc.n2.getClass();
                    if (C313420CAf.LIZ() != null) {
                        C313420CAf.LIZ().LJJZZIII();
                    }
                }

                @Override // X.C0C3F
                public final BehaviorSubject<Boolean> Ng() {
                    if (C292570BSa.LIZ() != null) {
                        return C292570BSa.LIZ().Ng();
                    }
                    return null;
                }

                @Override // X.C0C3F
                public final boolean isRtcEngineOn() {
                    InterfaceC309910Byc.n2.getClass();
                    if (C313420CAf.LIZ() != null) {
                        return C313420CAf.LIZ().isEngineOn();
                    }
                    return false;
                }

                @Override // X.C0C3F
                public final C0CAV LIZLLL() {
                    InterfaceC309940Byf.o2.getClass();
                    if (C312800C7v.LIZ() != null) {
                        return C312800C7v.LIZ().LJJIJIIJI();
                    }
                    InterfaceC309910Byc.n2.getClass();
                    if (C313420CAf.LIZ() != null) {
                        return C313420CAf.LIZ().LJJIJIIJI();
                    }
                    return null;
                }

                @Override // X.C0C3F
                public final int LJIIIIZZ() {
                    if (!C270180Abd.LIZ(((IInteractService) ServiceManager.getService(IInteractService.class)).getLinkMode(), 32) || ((IInteractService) ServiceManager.getService(IInteractService.class)).getCurrentScene() == 12) {
                        return 0;
                    }
                    return ((int) ((C1621630sBy.LJJIJ(C1621630sBy.LJIL()) - 200.0f) / 6.0f)) / 2;
                }

                @Override // X.C0C3F
                public final String LJJIIJZLJL() {
                    String text;
                    String str = C267340ASz.LIZ;
                    if (((Boolean) C0Q6W.LJFF.getValue(null, C0Q6W.LIZ[4])).booleanValue() && C267340ASz.LIZ() != null) {
                        IAudienceLinkmicEntranceInfo iAudienceLinkmicEntranceInfoLIZ = C267340ASz.LIZ();
                        if (iAudienceLinkmicEntranceInfoLIZ == null || (text = iAudienceLinkmicEntranceInfoLIZ.getText()) == null || text.length() == 0 || text == null) {
                            text = C267340ASz.LIZ;
                        }
                        Intrinsics.checkNotNull(text);
                        return text;
                    }
                    String DEFAULT_VIDEO_BUTTON_TEXT = C267340ASz.LIZ;
                    Intrinsics.checkNotNullExpressionValue(DEFAULT_VIDEO_BUTTON_TEXT, "DEFAULT_VIDEO_BUTTON_TEXT");
                    return DEFAULT_VIDEO_BUTTON_TEXT;
                }

                @Override // X.C0C3F
                public final int LJJIJIIJI() {
                    InterfaceC309910Byc.n2.getClass();
                    if (C313420CAf.LIZ() != null && C313420CAf.LIZ().getOnlineList() != null) {
                        return C313420CAf.LIZ().getOnlineList().size() - 1;
                    }
                    return 0;
                }

                @Override // X.C0C3F
                public final void forceReverseCamera() {
                    InterfaceC309940Byf.o2.getClass();
                    if (C312800C7v.LIZ() != null) {
                        C312800C7v.LIZ().forceReverseCamera();
                    }
                    InterfaceC309910Byc.n2.getClass();
                    if (C313420CAf.LIZ() != null) {
                        C313420CAf.LIZ().forceReverseCamera();
                    }
                }

                @Override // X.C0C3F
                public final JsonObject getLinkmicAreaFrameInfo() {
                    InterfaceC309910Byc.n2.getClass();
                    if (C313420CAf.LIZ() != null) {
                        return C313420CAf.LIZ().getLinkmicAreaFrameInfo();
                    }
                    InterfaceC309940Byf.o2.getClass();
                    if (C312800C7v.LIZ() != null) {
                        return C312800C7v.LIZ().getLinkmicAreaFrameInfo();
                    }
                    return null;
                }

                @Override // X.C0C3F
                public final JsonObject getLinkmicSeatListInfo() {
                    InterfaceC309910Byc.n2.getClass();
                    if (C313420CAf.LIZ() != null) {
                        return C313420CAf.LIZ().getLinkmicSeatListInfo();
                    }
                    InterfaceC309940Byf.o2.getClass();
                    if (C312800C7v.LIZ() != null) {
                        return C312800C7v.LIZ().getLinkmicSeatListInfo();
                    }
                    return null;
                }

                @Override // X.InterfaceC271200AdH
                public final InterfaceC639450Ovs getLiveStream() {
                    InterfaceC309910Byc.n2.getClass();
                    InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                    if (interfaceC309910BycLIZ != null) {
                        return interfaceC309910BycLIZ.getLiveStream();
                    }
                    InterfaceC309940Byf.o2.getClass();
                    InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                    if (interfaceC309940ByfLIZ != null) {
                        return interfaceC309940ByfLIZ.getLiveStream();
                    }
                    return null;
                }

                @Override // X.C0C3F
                public final boolean LJIILLIIL() {
                    List<Integer> list;
                    C0C62 c0c62LJFF = C309360Bxj.LJFF();
                    if (c0c62LJFF != null && c0c62LJFF.LLIIZ() != null && c0c62LJFF.LLIIZ().getValue() != null && (list = c0c62LJFF.LLIIZ().getValue().LJJIII().LIZIZ) != null) {
                        Iterator<Integer> it = list.iterator();
                        while (it.hasNext()) {
                            if (it.next().intValue() == 1) {
                                return true;
                            }
                        }
                        return false;
                    }
                    return false;
                }

                @Override // X.C0C3F
                public final int LJJIIZ() {
                    InterfaceC309910Byc.n2.getClass();
                    if (C313420CAf.LIZ() != null && C313420CAf.LIZ().getOnlineList() != null && ((IInteractService) ServiceManager.getService(IInteractService.class)).getCurrentScene() == 8) {
                        if (((IInteractService) ServiceManager.getService(IInteractService.class)).getCurrentUiLayout() == 7 || ((IInteractService) ServiceManager.getService(IInteractService.class)).getCurrentUiLayout() == 52) {
                            return C313420CAf.LIZ().getOnlineList().size() - 1;
                        }
                        return 0;
                    }
                    return 0;
                }

                @Override // X.C0C3F
                public final boolean LJIJI() {
                    int iLIZJ;
                    String currentUserIdStr;
                    ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridgeS;
                    IMiddlewareUserCenter iMiddlewareUserCenterUser;
                    InterfaceC314510CEk interfaceC314510CEkDynamicService;
                    DataCenter value;
                    C0C3E c0c3eLIZ = C292570BSa.LIZ();
                    if (c0c3eLIZ != null) {
                        iLIZJ = c0c3eLIZ.LIZJ();
                    } else {
                        iLIZJ = 0;
                    }
                    if (C270180Abd.LIZ(iLIZJ, 32)) {
                        if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
                            InterfaceC1702406ep<DataCenter> interfaceC1702406epKb = C309360Bxj.LJIIJ().Kb();
                            if (interfaceC1702406epKb != null) {
                                value = interfaceC1702406epKb.getValue();
                            } else {
                                value = null;
                            }
                            if (!C302690Bmy.LJII(value)) {
                                ToastUtil.centerToast(R.string.__res_0x7f11b012);
                                return false;
                            }
                        }
                        int iLJ = C309430Bxq.LJ();
                        Integer numLJI = C309430Bxq.LJI();
                        if (iLJ == 8 && numLJI != null && numLJI.intValue() == 6) {
                            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aab1, C1621630sBy.LJJIII(R.string.__res_0x7f119f60)));
                            return false;
                        }
                        LinkRoomFightContext.i.getClass();
                        if (C308710Bwg.LIZLLL()) {
                            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aab1, C1621630sBy.LJJIII(R.string.__res_0x7f119f9d)));
                            return false;
                        }
                        TeamFightContext.j.getClass();
                        if (C306630BtK.LJIIIIZZ()) {
                            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aab1, C1621630sBy.LJJIII(R.string.__res_0x7f11b0f1)));
                            return false;
                        }
                        SelfDisciplineContext.i.getClass();
                        if (C311330C2e.LJI()) {
                            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aab1, C1621630sBy.LJJIII(R.string.__res_0x7f11aef6)));
                            return false;
                        }
                        C306580BtF.k.getClass();
                        if (C306570BtE.LJ()) {
                            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aab1, C1621630sBy.LJJIII(R.string.__res_0x7f1199ad)));
                            return false;
                        }
                        if (C294890BaO.LJIIJ()) {
                            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aab1, C1621630sBy.LJJIII(R.string.__res_0x7f11a97a)));
                            return false;
                        }
                        if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).inMultipleKtvOld()) {
                            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aab1, C1621630sBy.LJJIII(R.string.__res_0x7f119f0a)));
                            return false;
                        }
                        C307130Bu8.e.getClass();
                        if (C307120Bu7.LJII()) {
                            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aab1, C1621630sBy.LJJIII(R.string.__res_0x7f11b148)));
                            return false;
                        }
                        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                        if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null && interfaceC314510CEkDynamicService.n5("star_wish")) {
                            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aab1, C1621630sBy.LJJIII(R.string.__res_0x7f11afcc)));
                            return false;
                        }
                        IGameDataService iGameDataService = (IGameDataService) ServiceManager.getService(IGameDataService.class);
                        if (iGameDataService != null && iGameDataService.isRunningPlugin()) {
                            String strIsRunningPluginName = iGameDataService.isRunningPluginName();
                            if (strIsRunningPluginName == null) {
                                strIsRunningPluginName = C1621630sBy.LJJIII(R.string.__res_0x7f1197f4);
                            }
                            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aab1, strIsRunningPluginName));
                            return false;
                        }
                        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
                            currentUserIdStr = "";
                        }
                        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                        if (iInteractService2 != null && (linkUserInfoCenter = iInteractService2.getLinkUserInfoCenter()) != null && (iLinkPlayerInfoBridgeS = linkUserInfoCenter.S(currentUserIdStr, "")) != null && iLinkPlayerInfoBridgeS.getLinkType() == 3) {
                            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11aab0));
                            return false;
                        }
                        return true;
                    }
                    return true;
                }

                @Override // X.C0C3F
                public final MultiLinkVideoTalkRoomGuestWidget LJI(InterfaceC314220CDh interfaceC314220CDh) {
                    return new MultiLinkVideoTalkRoomGuestWidget(interfaceC314220CDh);
                }

                @Override // X.C0C3F
                public final void LJFF(String str) {
                    LJJII(str, 103, LinkApplyType.NORMAL, null);
                }

                @Override // X.C0C3F
                public final void LIZIZ(C07ED c07ed) {
                    InterfaceC309940Byf.o2.getClass();
                    if (C312800C7v.LIZ() != null) {
                        C312800C7v.LIZ().showFollowGuideDialog(true, c07ed);
                    }
                }

                @Override // X.C0C3F
                public final void LJIILL(AnonymousClass1750 anonymousClass1750) {
                    InterfaceC309910Byc.n2.getClass();
                    if (C313420CAf.LIZ() != null) {
                        C313420CAf.LIZ().LLLZZIL(anonymousClass1750);
                    }
                }

                @Override // X.C0C3F
                public final void LJIJJLI(C04YE c04ye) {
                    InterfaceC309940Byf.o2.getClass();
                    InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                    if (interfaceC309940ByfLIZ == null) {
                        return;
                    }
                    interfaceC309940ByfLIZ.cancelApply(c04ye, false, null);
                }

                @Override // X.C0C3F
                public final Pair<Boolean, Long> LJIL(String str) {
                    Map.Entry<Long, ? extends IRoomLinkerContentBridge> entryLJIIJJI = C0C58.LJIIL().LJIIJJI(str);
                    if (entryLJIIJJI != null) {
                        return new Pair<>(Boolean.TRUE, entryLJIIJJI.getKey());
                    }
                    return new Pair<>(Boolean.FALSE, null);
                }

                @Override // X.C0C3F
                public final void R(View view) {
                    InterfaceC309910Byc.n2.getClass();
                    if (C313420CAf.LIZ() != null) {
                        C313420CAf.LIZ().R(view);
                    }
                }

                @Override // X.C0C3F
                public final boolean finishVideoTalk(String str) {
                    InterfaceC309910Byc.n2.getClass();
                    if (C313420CAf.LIZ() != null) {
                        C313420CAf.LIZ().finishVideoTalk(str);
                        return true;
                    }
                    return false;
                }

                public static List<ILinkPlayerInfoBridge> LJJIJIIJIL(boolean z) {
                    ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
                    if (z) {
                        InterfaceC309910Byc.n2.getClass();
                        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                        if (interfaceC309910BycLIZ != null) {
                            linkUserInfoCenter = interfaceC309910BycLIZ.getLinkUserInfoCenter();
                            if (linkUserInfoCenter != null && !Lists.isEmpty(linkUserInfoCenter.getOnlineUserList())) {
                                return linkUserInfoCenter.getOnlineUserList();
                            }
                        }
                    } else {
                        InterfaceC297550Beg.U3.getClass();
                        InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
                        if (interfaceC297550BegLIZ != null) {
                            linkUserInfoCenter = interfaceC297550BegLIZ.getLinkUserInfoCenter();
                            if (linkUserInfoCenter != null) {
                                return linkUserInfoCenter.getOnlineUserList();
                            }
                        }
                    }
                    return null;
                }

                @Override // X.C0C3F
                public final int LJIJJ(boolean z) {
                    C0CBI c0cbiLLZ;
                    if (z) {
                        InterfaceC304490Bps.O3.getClass();
                        InterfaceC304490Bps interfaceC304490BpsLIZ = C0C8L.LIZ();
                        if (interfaceC304490BpsLIZ == null) {
                            return -1;
                        }
                        c0cbiLLZ = interfaceC304490BpsLIZ.getAnchorRtcManager();
                    } else {
                        C0C3Q.Q3.getClass();
                        C0C3Q c0c3qLIZ = C0C8M.LIZ();
                        if (c0c3qLIZ == null) {
                            return -1;
                        }
                        c0cbiLLZ = c0c3qLIZ.LLZ();
                    }
                    if (c0cbiLLZ == null) {
                        return -1;
                    }
                    return c0cbiLLZ.LJIIJJI();
                }

                @Override // X.C0C3F
                public final void LJJIFFI(String guestId) {
                    if (C309430Bxq.LJ() != 16) {
                        return;
                    }
                    Intrinsics.checkNotNullParameter(guestId, "guestId");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    guestId.toString();
                    linkedHashMap.put("guest_id", guestId);
                    TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
                    TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
                    TalkRoomLogUtils.LJJZZI(linkedHashMap);
                    MiddlewareLiveLogger.inst().sendLog("livesdk_room_grouppk_others_live_icon_click", linkedHashMap, IRoom.class);
                }

                @Override // X.C0C3F
                public final MultiLinkVideoTalkRoomAnchorWidget LJJ(InterfaceC316240CLb interfaceC316240CLb, InterfaceC639450Ovs interfaceC639450Ovs) {
                    return new MultiLinkVideoTalkRoomAnchorWidget(interfaceC316240CLb, interfaceC639450Ovs, C0C58.LJIIL());
                }

                @Override // X.C0C3F
                public final void LIZ(Context context, String source) {
                    if (C0BSG.LIZ()) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(source, "source");
                        C297320BeJ.LIZIZ(context, source);
                    }
                }

                @Override // X.C0C3F
                public final void LJIIJ(LinkApplyType linkApplyType, String str) {
                    TalkRoomLogUtils.LIZIZ.getClass();
                    TalkRoomLogUtils.LIZIZ = new C310430BzS(str, 114, linkApplyType);
                }

                @Override // X.C0C3F
                public final boolean LJ(String str, boolean z) {
                    List<ILinkPlayerInfoBridge> listLJJIJIIJIL = LJJIJIIJIL(z);
                    if (Lists.isEmpty(listLJJIJIIJIL)) {
                        return false;
                    }
                    for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : listLJJIJIIJIL) {
                        if (iLinkPlayerInfoBridge != null && iLinkPlayerInfoBridge.getUser() != null && iLinkPlayerInfoBridge.getUser().getIdString().equals(str)) {
                            if (iLinkPlayerInfoBridge.getSilenceStatus() != 0) {
                                return false;
                            }
                            return true;
                        }
                    }
                    return false;
                }

                @Override // X.C0C3F
                public final boolean LJIIIZ(String str, boolean z) {
                    List<ILinkPlayerInfoBridge> listLJJIJIIJIL = LJJIJIIJIL(z);
                    if (Lists.isEmpty(listLJJIJIIJIL)) {
                        return false;
                    }
                    for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : listLJJIJIIJIL) {
                        if (iLinkPlayerInfoBridge != null && iLinkPlayerInfoBridge.getUser() != null && iLinkPlayerInfoBridge.getUser().getIdString().equals(str)) {
                            return true;
                        }
                    }
                    return false;
                }

                @Override // X.C0C3F
                public final boolean LJJIII(String str, boolean z) {
                    C0CBI c0cbiLLZ;
                    if (!LJIIIZ(str, z)) {
                        return false;
                    }
                    if (z) {
                        return true;
                    }
                    C0C3Q.Q3.getClass();
                    C0C3Q c0c3qLIZ = C0C8M.LIZ();
                    if (c0c3qLIZ == null || (c0cbiLLZ = c0c3qLIZ.LLZ()) == null) {
                        return false;
                    }
                    return c0cbiLLZ.LJJ();
                }

                @Override // X.C0C3F
                public final void openEmojiDialog(String str, String str2) {
                    boolean zBooleanValue;
                    if (C309360Bxj.LJIIJ() != null) {
                        zBooleanValue = C309360Bxj.LJIIJ().isAnchor().booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    if (LJIIIZ(str, zBooleanValue)) {
                        if (zBooleanValue) {
                            InterfaceC309910Byc.n2.getClass();
                            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                            if (interfaceC309910BycLIZ != null) {
                                interfaceC309910BycLIZ.Xd(str, str2);
                                return;
                            }
                            return;
                        }
                        InterfaceC309940Byf.o2.getClass();
                        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                        if (interfaceC309940ByfLIZ == null) {
                            return;
                        }
                        interfaceC309940ByfLIZ.N5(str, str2);
                    }
                }

                @Override // X.C0C3F
                public final boolean LJIILJJIL(User user, boolean z) {
                    ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
                    if (z) {
                        InterfaceC309910Byc.n2.getClass();
                        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                        if (interfaceC309910BycLIZ != null) {
                            linkUserInfoCenter = interfaceC309910BycLIZ.getLinkUserInfoCenter();
                        } else {
                            return false;
                        }
                    } else {
                        InterfaceC297550Beg.U3.getClass();
                        InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
                        if (interfaceC297550BegLIZ != null) {
                            linkUserInfoCenter = interfaceC297550BegLIZ.getLinkUserInfoCenter();
                        } else {
                            return false;
                        }
                    }
                    if (linkUserInfoCenter != null && !Lists.isEmpty(linkUserInfoCenter.LIZ())) {
                        for (T t2 : linkUserInfoCenter.LIZ()) {
                            if (t2 != null && t2.getUser() != null && TextUtils.equals(t2.getUser().getIdString(), user.getIdString())) {
                                return true;
                            }
                        }
                        return false;
                    }
                    return false;
                }

                @Override // X.C0C3F
                public final boolean LIZJ(String str, boolean z) {
                    List<T> listLIZ;
                    ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.getService(IInteractService.class)).getLinkUserInfoCenter();
                    if (linkUserInfoCenter == null || (listLIZ = linkUserInfoCenter.LIZ()) == 0 || listLIZ.isEmpty()) {
                        return false;
                    }
                    for (T t2 : listLIZ) {
                        IBaseUser user = t2.getUser();
                        if (user != null && TextUtils.equals(str, user.getIdString())) {
                            if (z) {
                                InterfaceC309910Byc.n2.getClass();
                                InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                                if (interfaceC309910BycLIZ == null) {
                                    return false;
                                }
                                interfaceC309910BycLIZ.permit(t2);
                                TalkRoomLogUtils.LIZ.LJJLJLI(user.getIdString(), "anchor", t2.getSongList(), "up_link", t2.getWaitingListUserInfo() != null ? !TextUtils.isEmpty(t2.getWaitingListUserInfo().getApplyReason()) : false, user.isSubscriber(), Long.valueOf(t2.getLinkMicPosTagType()));
                            } else {
                                InterfaceC297550Beg.U3.getClass();
                                InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
                                if (interfaceC297550BegLIZ == null) {
                                    return false;
                                }
                                interfaceC297550BegLIZ.permit(t2);
                                TalkRoomLogUtils.LIZ.LJJLJLI(user.getIdString(), "administrator", t2.getSongList(), "up_link", t2.getWaitingListUserInfo() != null ? !TextUtils.isEmpty(t2.getWaitingListUserInfo().getApplyReason()) : false, user.isSubscriber(), Long.valueOf(t2.getLinkMicPosTagType()));
                            }
                            return true;
                        }
                    }
                    return false;
                }

                @Override // X.C0C3F
                public final void LJJIIZI(Context context, IRoom iRoom, final InterfaceC270610AcK interfaceC270610AcK) {
                    InterfaceC309940Byf.o2.getClass();
                    InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                    if (interfaceC309940ByfLIZ == null) {
                        OperateType operateType = OperateType.APPLY;
                        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = new InterfaceC315710CJa<LinkCheckResult>() { // from class: X.0Acx
                            @Override // X.InterfaceC315710CJa
                            public final void LIZ(BaseCheckException baseCheckException) {
                                interfaceC270610AcK.onFailed(baseCheckException);
                            }

                            @Override // X.InterfaceC315710CJa
                            public final void onResult(LinkCheckResult linkCheckResult) {
                                interfaceC270610AcK.onSuccess();
                            }
                        };
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(operateType, "operateType");
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(C0CP9.LIZ(operateType, 2));
                        arrayList.add(new C1GK9(context, operateType, 2));
                        arrayList.add(new C1I66(context, operateType, 2));
                        arrayList.add(new C1GKM(context));
                        arrayList.add(new C1GK3(context, operateType, 2));
                        arrayList.add(new C1I65(context, operateType, 2));
                        arrayList.add(new C0CP7(context, operateType));
                        C0CJY.LIZ(arrayList).LIZIZ(interfaceC315710CJa);
                        return;
                    }
                    interfaceC309940ByfLIZ.LL(context, iRoom, 2, interfaceC270610AcK);
                }

                @Override // X.C0C3F
                public final void LJJII(String str, int i, LinkApplyType linkApplyType, InterfaceC270600AcJ interfaceC270600AcJ) {
                    InterfaceC309940Byf.o2.getClass();
                    InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                    if (interfaceC309940ByfLIZ == null) {
                        return;
                    }
                    C312970C8m c312970C8m = new C312970C8m();
                    c312970C8m.LIZIZ = i;
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    c312970C8m.LJII = str;
                    c312970C8m.LIZJ = linkApplyType.getValue();
                    c312970C8m.LJIILJJIL = interfaceC270600AcJ;
                    interfaceC309940ByfLIZ.apply(c312970C8m);
                }

                @Override // X.C0C3F
                public final void LJJI(int i, int i2, boolean z, boolean z2, int i3, PaidLinkMicApplyParamModel.PaidLinkMicApplyPaidLinkmicDiscountInfo paidLinkMicApplyPaidLinkmicDiscountInfo) {
                    InterfaceC309940Byf.o2.getClass();
                    InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                    if (interfaceC309940ByfLIZ == null) {
                        return;
                    }
                    C312970C8m c312970C8m = new C312970C8m();
                    c312970C8m.LJII = "paid_link";
                    c312970C8m.LJIIIZ = i;
                    c312970C8m.LJIIJ = i2;
                    c312970C8m.LJIIJJI = z;
                    c312970C8m.LJIIL = z2;
                    c312970C8m.LJIILIIL = i3;
                    c312970C8m.LJIILL = paidLinkMicApplyPaidLinkmicDiscountInfo;
                    interfaceC309940ByfLIZ.apply(c312970C8m);
                }
            };
        }
        return this.outService;
    }
}
