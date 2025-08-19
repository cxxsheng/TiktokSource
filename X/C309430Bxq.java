package X;

import android.util.Base64;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.AvatarType;
import com.bytedance.android.live.liveinteract.model.IListUserExtra;
import com.bytedance.android.live.liveinteract.model.IListUserLinkMicAudienceContent;
import com.bytedance.android.live.liveinteract.model.IListUserLinkMicAudienceContentKt;
import com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkedListUserInfoKt;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUserInfo;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.utility.UtilsKt;
import com.bytedance.android.liveinteract.multianchor.model.IMicDress;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.Linkmic2DAvatar;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.linker.CPositionModeUtil;
import com.bytedance.android.livesdkapi.model.VideoTalkBgDeviceConfig;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0Bxq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309430Bxq {
    public static final String LJFF() {
        return ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getKtvRoomCurrentSingerIdStr();
    }

    public static final boolean LJIIL() {
        return Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE);
    }

    public static final boolean LJIILL() {
        if (LJ() == 5) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIZILJ() {
        if (LJ() == 12) {
            return true;
        }
        return false;
    }

    public static final boolean LJIJI() {
        if (LJ() == 9) {
            return true;
        }
        return false;
    }

    public static final boolean LJJII() {
        return ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isCurrentUserIsSinger();
    }

    public static final boolean LJJIJIL() {
        int iLJ = LJ();
        if (iLJ != 8 && iLJ != 12) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIJL() {
        if (!LJJIJIL() && !LJJIJIIJIL()) {
            return false;
        }
        return true;
    }

    public static final String LIZ() {
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            return value.getOwnerUserIdString();
        }
        return null;
    }

    public static final IRoom LIZLLL() {
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            return room.getValue();
        }
        return null;
    }

    public static final int LJIIJ() {
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).hitStageAB()) {
            return 27;
        }
        return 21;
    }

    public static final boolean LJIIJJI() {
        if (!LJJI()) {
            IVoiceChatGuestService.Companion.getClass();
            IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
            if (iVoiceChatGuestServiceLIZ == null || !iVoiceChatGuestServiceLIZ.isEngineOn()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean LJIJJ() {
        Integer numLJI = LJI();
        if (numLJI == null || numLJI.intValue() != 15) {
            Integer numLJI2 = LJI();
            if (numLJI2 != null && numLJI2.intValue() == 113) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static final boolean LJIJJLI() {
        if (((Boolean) C0Q6W.Y3.getValue(null, C0Q6W.LIZ[489])).booleanValue()) {
            return true;
        }
        return false;
    }

    public static final boolean LJIL() {
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room == null || (value = room.getValue()) == null || !value.isLiveTypeAudio()) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIIZI() {
        Integer numLJI = LJI();
        if (numLJI != null && numLJI.intValue() == 63) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIJLIJ() {
        Integer numLJI = LJI();
        if (numLJI != null && numLJI.intValue() == 29) {
            return true;
        }
        return false;
    }

    public static final int LJJJI() {
        List<T> onlineUserList;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter == null || (onlineUserList = linkUserInfoCenter.getOnlineUserList()) == 0) {
            return 0;
        }
        return onlineUserList.size();
    }

    public static final boolean LJJJJLI() {
        return ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin();
    }

    public static final List<KtvMusic> LJJJJLL() {
        return ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getKtvRoomCurSelfOrderList(LJJJJZI());
    }

    public static final long LJJJJZ() {
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom != null) {
            return currentRoom.getRoomId();
        }
        return 0L;
    }

    public static final String LJJJJZI() {
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        return currentUserIdStr;
    }

    public static final boolean LJJJLIIL() {
        return ((Boolean) C0Q6W.LLLLZLLIL.getValue(null, C0Q6W.LIZ[208])).booleanValue();
    }

    public static final boolean LJIILIIL() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        if (LJ() != 16 || (room = C309360Bxj.LJIIJ().getRoom()) == null || (value = room.getValue()) == null || !value.isLiveTypeAudio()) {
            return false;
        }
        return true;
    }

    public static boolean LJIILLIIL() {
        C0CCE value;
        C0C5M c0c5mLJJIII;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
            return LinkMicPlayMode.haveDynamicLayoutPlayMode(c0c5mLJJIII.LIZIZ);
        }
        return false;
    }

    public static final boolean LJJI() {
        String ownerUserIdString;
        IRoom value;
        String strLJJJJZI = LJJJJZI();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        return Intrinsics.areEqual(strLJJJJZI, ownerUserIdString);
    }

    public static final boolean LJJIFFI() {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        if (LJJI()) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                linkUserInfoCenter = interfaceC309910BycLIZ.getLinkUserInfoCenter();
            } else {
                return false;
            }
        } else {
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ != null) {
                linkUserInfoCenter = interfaceC309940ByfLIZ.getLinkUserInfoCenter();
            } else {
                return false;
            }
        }
        if (linkUserInfoCenter != null) {
            return linkUserInfoCenter.G(LJJJJZI());
        }
        return false;
    }

    public static final boolean LJJIII() {
        IVoiceChatGuestService.Companion.getClass();
        boolean z = false;
        if (C313820CBt.LIZ() != null) {
            IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
            if (iVoiceChatGuestServiceLIZ != null && iVoiceChatGuestServiceLIZ.isEngineOn()) {
                z = true;
            }
            return !z;
        }
        InterfaceC309940Byf.o2.getClass();
        if (C312800C7v.LIZ() != null) {
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ != null && interfaceC309940ByfLIZ.isEngineOn()) {
                z = true;
            }
            return !z;
        }
        return !LJJI();
    }

    public static final boolean LJJIJ() {
        C0CCE value;
        C0C5M c0c5mLJJIII;
        List<Integer> list;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && (list = c0c5mLJJIII.LIZIZ) != null && list.contains(1)) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIJIIJIL() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        if (LJ() != 16 || (room = C309360Bxj.LJIIJ().getRoom()) == null || (value = room.getValue()) == null || value.isLiveTypeAudio()) {
            return false;
        }
        return true;
    }

    public static final int LJJJ() {
        Collection onlineUserList;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter == null || (onlineUserList = linkUserInfoCenter.getOnlineUserList()) == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : onlineUserList) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) obj;
            Intrinsics.checkNotNull(iLinkPlayerInfoBridge);
            if (iLinkPlayerInfoBridge.getRoleType() != 1) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    public static final boolean LJJJJJL() {
        if (!C0Q6W.LJLZ()) {
            ALogger.i("VideoKtv", "roomSupportVideoKtv,live_video_ktv_enable is false");
            return false;
        }
        float score = DeviceScoreHelper.getScore(true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomSupportVideoKtv,score:");
        sb.append(score);
        ALogger.i("VideoKtv", StringBuilderCache.release(sb));
        if (score > 0.0f && score < C0Q6W.LJZ()) {
            return false;
        }
        return true;
    }

    public static final ILinkPlayerInfoBridge LIZIZ() {
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null) {
            return interfaceC309940ByfLIZ.currentCPositionUser();
        }
        InterfaceC309910Byc.n2.getClass();
        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
        if (interfaceC309910BycLIZ != null) {
            return interfaceC309910BycLIZ.currentCPositionUser();
        }
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ != null) {
            return iVoiceChatGuestServiceLIZ.currentCPositionUser();
        }
        InterfaceC309820ByT.LJJJJL.getClass();
        InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
        if (interfaceC309820ByTLIZ != null) {
            return interfaceC309820ByTLIZ.currentCPositionUser();
        }
        return null;
    }

    public static final List<Integer> LIZJ() {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        List<Integer> list;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value2;
        C312290C5w c312290C5wLJJIII;
        List<Integer> list2;
        InterfaceC309910Byc.n2.getClass();
        if (C313420CAf.LIZ() == null) {
            InterfaceC309940Byf.o2.getClass();
            if (C312800C7v.LIZ() == null) {
                InterfaceC309820ByT.LJJJJL.getClass();
                if (C313830CBu.LIZ() == null) {
                    IVoiceChatGuestService.Companion.getClass();
                    if (C313820CBt.LIZ() == null) {
                        return CollectionsKt__CollectionsKt.emptyList();
                    }
                }
                C0C62 c0c62LJFF = C309360Bxj.LJFF();
                if (c0c62LJFF == null || (interfaceC1702406epLJJ = c0c62LJFF.LJJ()) == null || (value2 = interfaceC1702406epLJJ.getValue()) == null || (c312290C5wLJJIII = value2.LJJIII()) == null || (list2 = c312290C5wLJJIII.LIZJ) == null) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                return list2;
            }
        }
        C0C62 c0c62LJFF2 = C309360Bxj.LJFF();
        if (c0c62LJFF2 == null || (interfaceC1702406epLLIIZ = c0c62LJFF2.LLIIZ()) == null || (value = interfaceC1702406epLLIIZ.getValue()) == null || (c0c5mLJJIII = value.LJJIII()) == null || (list = c0c5mLJJIII.LIZIZ) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public static final Integer LJI() {
        C0CCE value;
        C0C5M c0c5mLJJIII;
        InterfaceC312270C5u value2;
        C312290C5w c312290C5wLJJIII;
        InterfaceC309910Byc.n2.getClass();
        if (C313420CAf.LIZ() == null) {
            InterfaceC309940Byf.o2.getClass();
            if (C312800C7v.LIZ() == null) {
                InterfaceC309820ByT.LJJJJL.getClass();
                if (C313830CBu.LIZ() == null) {
                    IVoiceChatGuestService.Companion.getClass();
                    if (C313820CBt.LIZ() == null && !C310600Bzj.LIZ()) {
                        return null;
                    }
                }
                InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJFF().LJJ();
                if (interfaceC1702406epLJJ == null || (value2 = interfaceC1702406epLJJ.getValue()) == null || (c312290C5wLJJIII = value2.LJJIII()) == null) {
                    return null;
                }
                return Integer.valueOf(c312290C5wLJJIII.LIZIZ);
            }
        }
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ == null || (value = interfaceC1702406epLLIIZ.getValue()) == null || (c0c5mLJJIII = value.LJJIII()) == null) {
            return null;
        }
        return Integer.valueOf(c0c5mLJJIII.LIZJ);
    }

    public static final boolean LJJJJIZL() {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        int i;
        ReadOnlyProperty readOnlyProperty = C0Q6W.X1;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        if (!((Boolean) readOnlyProperty.getValue(null, kPropertyArr[385])).booleanValue()) {
            return false;
        }
        if ((!((Boolean) C0Q6W.a2.getValue(null, kPropertyArr[388])).booleanValue() && C0C58.LJIIL().LJJII != null) || (interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ()) == null || (value = interfaceC1702406epLLIIZ.getValue()) == null || (c0c5mLJJIII = value.LJJIII()) == null || ((i = c0c5mLJJIII.LIZ) != 8 && i != 12 && i != 16)) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJJJ() {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        if (((Boolean) C0Q6W.d2.getValue(null, C0Q6W.LIZ[391])).booleanValue() && (interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
            int i = c0c5mLJJIII.LIZ;
            if (i != 8) {
                if (i == 12 || i == 16) {
                    return true;
                }
            } else {
                List<Integer> list = c0c5mLJJIII.LIZIZ;
                if (list != null) {
                    return list.contains(2);
                }
            }
        }
        return false;
    }

    public static final int LJ() {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        int linkMode;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value2;
        C312290C5w c312290C5wLJJIII;
        InterfaceC309820ByT.LJJJJL.getClass();
        if (C313830CBu.LIZ() != null) {
            InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
            if (interfaceC309820ByTLIZ == null) {
                return 0;
            }
            return interfaceC309820ByTLIZ.getCurrentScene();
        }
        IVoiceChatGuestService.Companion.getClass();
        if (C313820CBt.LIZ() != null) {
            IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
            if (iVoiceChatGuestServiceLIZ == null) {
                return 0;
            }
            return iVoiceChatGuestServiceLIZ.getCurrentScene();
        }
        InterfaceC295540BbR.S3.getClass();
        if (C297010Bdo.LIZ() == null) {
            InterfaceC307050Bu0.T3.getClass();
            if (C307650Buy.LIZ() == null) {
                InterfaceC309910Byc.n2.getClass();
                if (C313420CAf.LIZ() == null) {
                    InterfaceC309940Byf.o2.getClass();
                    if (C312800C7v.LIZ() == null) {
                        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                        if (iInteractService != null) {
                            linkMode = iInteractService.getLinkMode();
                        } else {
                            linkMode = 0;
                        }
                        if (C270180Abd.LIZ(linkMode, 4)) {
                            return 1;
                        }
                        if (C270180Abd.LIZ(linkMode, 64)) {
                            return 7;
                        }
                        C0C62 c0c62LJFF = C309360Bxj.LJFF();
                        if (c0c62LJFF == null || (interfaceC1702406epLJJ = c0c62LJFF.LJJ()) == null || (value2 = interfaceC1702406epLJJ.getValue()) == null || (c312290C5wLJJIII = value2.LJJIII()) == null) {
                            return 0;
                        }
                        return c312290C5wLJJIII.LIZ;
                    }
                }
                C0C62 c0c62LJFF2 = C309360Bxj.LJFF();
                if (c0c62LJFF2 == null || (interfaceC1702406epLLIIZ = c0c62LJFF2.LLIIZ()) == null || (value = interfaceC1702406epLLIIZ.getValue()) == null || (c0c5mLJJIII = value.LJJIII()) == null) {
                    return 0;
                }
                return c0c5mLJJIII.LIZ;
            }
        }
        return 4;
    }

    public static final boolean LJIILJJIL(Integer num) {
        return !((List) C668970Q5s.w1.getValue(null, C668970Q5s.LIZ[359])).contains(String.valueOf(num));
    }

    public static final boolean LJIJ(Integer num) {
        if (num != null) {
            if (num.intValue() == 1 || num.intValue() == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJJ(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        String idString;
        Intrinsics.checkNotNullParameter(iLinkPlayerInfoBridge, "<this>");
        IBaseUser user = iLinkPlayerInfoBridge.getUser();
        if (user != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        return Intrinsics.areEqual(idString, LJJJJZI());
    }

    public static final boolean LJJIIJ(Integer num) {
        if (num != null) {
            if (num.intValue() == 2 || num.intValue() == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final List<KtvMusic> LJJLIIIJJI(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getKtvRoomCurSelfOrderList(userId);
    }

    public static final boolean LJJIJIIJI(ILinkMicMessageBridge linkMicMessage) {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Intrinsics.checkNotNullParameter(linkMicMessage, "linkMicMessage");
        int validScene = linkMicMessage.getValidScene();
        if (validScene == 8 || validScene == 12) {
            return true;
        }
        if ((validScene == 16 && (room = C309360Bxj.LJIIJ().getRoom()) != null && (value = room.getValue()) != null && !value.isLiveTypeAudio()) || linkMicMessage.getLayout() == 16) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIL(ILinkMicMessageBridge linkMicMessage) {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Intrinsics.checkNotNullParameter(linkMicMessage, "linkMicMessage");
        int validScene = linkMicMessage.getValidScene();
        if (validScene == 5 || validScene == 9 || validScene == 10) {
            return true;
        }
        if ((validScene == 16 && (room = C309360Bxj.LJIIJ().getRoom()) != null && (value = room.getValue()) != null && value.isLiveTypeAudio()) || linkMicMessage.getLayout() == 8) {
            return true;
        }
        return false;
    }

    public static final int LJIIIIZZ(ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenter) {
        String idString;
        Intrinsics.checkNotNullParameter(iLinkUserInfoCenter, "<this>");
        Collection onlineUserList = iLinkUserInfoCenter.getOnlineUserList();
        if (onlineUserList == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : onlineUserList) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) obj;
            IBaseUser user = iLinkPlayerInfoBridge.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (!Intrinsics.areEqual(idString, LJJJJZI()) && iLinkPlayerInfoBridge.getRoleType() != 1) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    public static final IListUserExtraBridge LJJJIL(IAnchorLinkUserBridge iAnchorLinkUserBridge) {
        boolean z;
        Intrinsics.checkNotNullParameter(iAnchorLinkUserBridge, "<this>");
        if (iAnchorLinkUserBridge.getListUserExtra() != null) {
            return iAnchorLinkUserBridge.getListUserExtra();
        }
        String extra = iAnchorLinkUserBridge.getExtra();
        if (extra != null && extra.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            IProtoDecoder protoDecoder = ((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).getProtoDecoder(IListUserExtraBridge.class);
            Intrinsics.checkNotNullExpressionValue(protoDecoder, "getProtoDecoder(...)");
            byte[] bArrDecode = Base64.decode(iAnchorLinkUserBridge.getExtra(), 0);
            ProtoReader protoReader = new ProtoReader();
            protoReader.setup(new C12XH(bArrDecode));
            iAnchorLinkUserBridge.setListUserExtra((IListUserExtraBridge) protoDecoder.decode(protoReader));
            return iAnchorLinkUserBridge.getListUserExtra();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ch.ch.int3.ut.lin8", "paliusex", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("ttlive_msg", e.toString());
            return null;
        }
    }

    public static final boolean LJJLIIIJILLIZJL(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (uid.length() == 0) {
            return false;
        }
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null) {
            return interfaceC309940ByfLIZ.userIsCPosition(uid);
        }
        InterfaceC309910Byc.n2.getClass();
        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
        if (interfaceC309910BycLIZ != null) {
            return interfaceC309910BycLIZ.userIsCPosition(uid);
        }
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ != null) {
            return iVoiceChatGuestServiceLIZ.userIsCPosition(uid);
        }
        InterfaceC309820ByT.LJJJJL.getClass();
        InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
        if (interfaceC309820ByTLIZ != null) {
            return interfaceC309820ByTLIZ.userIsCPosition(uid);
        }
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ2 = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ2 != null) {
            return iVoiceChatGuestServiceLIZ2.userIsCPosition(uid);
        }
        InterfaceC309820ByT interfaceC309820ByTLIZ2 = C313830CBu.LIZ();
        if (interfaceC309820ByTLIZ2 == null) {
            return false;
        }
        return interfaceC309820ByTLIZ2.userIsCPosition(uid);
    }

    public static final String LJJLI(List<? extends IAnchorLinkUserBridge> list) {
        int size;
        StringBuilder sb = new StringBuilder("ListUsers{size=");
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        sb.append(size);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        if (list != null) {
            for (IAnchorLinkUserBridge iAnchorLinkUserBridge : list) {
                sb.append("[");
                if (iAnchorLinkUserBridge.getUser() != null) {
                    sb.append("id=");
                    IBaseUser user = iAnchorLinkUserBridge.getUser();
                    Intrinsics.checkNotNull(user);
                    sb.append(user.getIdString());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append("pos=");
                sb.append(iAnchorLinkUserBridge.getUserPosition());
                sb.append(",silence=");
                sb.append(iAnchorLinkUserBridge.getSilenceStatus());
                sb.append(",linkId=");
                sb.append(iAnchorLinkUserBridge.getLinkMicIdStr());
                sb.append(",linkType=");
                sb.append(iAnchorLinkUserBridge.getLinkType());
                sb.append(",isBg=");
                sb.append(iAnchorLinkUserBridge.isBackground());
                sb.append(",mc=");
                sb.append(iAnchorLinkUserBridge.getMcStatus());
                sb.append(",isCPos=");
                sb.append(CPositionModeUtil.isCPositionUser(iAnchorLinkUserBridge));
                sb.append("]");
            }
        }
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final ArrayList<ILinkPlayerInfoBridge> LJJJZ(List<? extends IWaitingListUser> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList<ILinkPlayerInfoBridge> arrayList = new ArrayList<>();
        for (IWaitingListUser iWaitingListUser : list) {
            Intrinsics.checkNotNullParameter(iWaitingListUser, "<this>");
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) C21248617yr.LIZLLL(ILinkPlayerInfoBridge.class);
            iLinkPlayerInfoBridge.setHasApplied(iWaitingListUser.isHasApplied());
            iLinkPlayerInfoBridge.setUser(iWaitingListUser.getUserFlex());
            iLinkPlayerInfoBridge.setModifyTime(iWaitingListUser.getModifyTime());
            iLinkPlayerInfoBridge.setLinkStatus(iWaitingListUser.getMLinkStatus());
            iLinkPlayerInfoBridge.setLinkType(iWaitingListUser.getMLinkType());
            iLinkPlayerInfoBridge.setRoleType(iWaitingListUser.getMRoleType());
            iLinkPlayerInfoBridge.setUserPositionFlex(iWaitingListUser.getUserPosition());
            iLinkPlayerInfoBridge.setSilenceStatus(iWaitingListUser.getSilenceStatus());
            iLinkPlayerInfoBridge.setInteractId(iWaitingListUser.getLinkmicIdStr());
            iLinkPlayerInfoBridge.setSongList(iWaitingListUser.getSongListFlex());
            iLinkPlayerInfoBridge.setOrderedSongCount(iWaitingListUser.getOrderedSongCount());
            iLinkPlayerInfoBridge.setClientVersion(iWaitingListUser.getClientVersion());
            iLinkPlayerInfoBridge.setAppId(iWaitingListUser.getAppId());
            iLinkPlayerInfoBridge.setDevicePlatform(iWaitingListUser.getDevicePlatform());
            iLinkPlayerInfoBridge.setListUserType(iWaitingListUser.getListUserType());
            iLinkPlayerInfoBridge.setListUserFromType(iWaitingListUser.getListUserFromType());
            iLinkPlayerInfoBridge.setWaitingListUserInfo((IWaitingListUserInfo) C21248617yr.LIZLLL(IWaitingListUserInfo.class));
            IWaitingListUserInfo waitingListUserInfo = iLinkPlayerInfoBridge.getWaitingListUserInfo();
            if (waitingListUserInfo != null) {
                waitingListUserInfo.setHasExpired(iWaitingListUser.getHasExpired());
            }
            IWaitingListUserInfo waitingListUserInfo2 = iLinkPlayerInfoBridge.getWaitingListUserInfo();
            if (waitingListUserInfo2 != null) {
                waitingListUserInfo2.setMutualFollow(iWaitingListUser.isMutualFollow());
            }
            IWaitingListUserInfo waitingListUserInfo3 = iLinkPlayerInfoBridge.getWaitingListUserInfo();
            if (waitingListUserInfo3 != null) {
                waitingListUserInfo3.setApplyReason(iWaitingListUser.getApplyReason());
            }
            IWaitingListUserInfo waitingListUserInfo4 = iLinkPlayerInfoBridge.getWaitingListUserInfo();
            if (waitingListUserInfo4 != null) {
                waitingListUserInfo4.setLast7DaysGiftCountTxt(iWaitingListUser.getLast7DaysGiftCountTxt());
            }
            iLinkPlayerInfoBridge.setFuzzyFanTicket(iWaitingListUser.getFanTicket());
            iLinkPlayerInfoBridge.setRank(iWaitingListUser.getRank());
            iLinkPlayerInfoBridge.setAlreadyInvited(iWaitingListUser.getAlreadyInvited());
            iLinkPlayerInfoBridge.setAddPrice(iWaitingListUser.isAddPrice());
            iLinkPlayerInfoBridge.setAddPriceTime(iWaitingListUser.getAddPriceTime());
            iLinkPlayerInfoBridge.setAnonymous(iWaitingListUser.isAnonymous());
            iLinkPlayerInfoBridge.setMicPosTagInfo(iWaitingListUser.getMicPosTagFlex());
            iLinkPlayerInfoBridge.setApplyType(iWaitingListUser.getApplyType());
            iLinkPlayerInfoBridge.setInvitor(iWaitingListUser.getInvitorFlex());
            iLinkPlayerInfoBridge.setPaidAmount(iWaitingListUser.getPaidAmount());
            iLinkPlayerInfoBridge.setJoinTeamFightInfo(iWaitingListUser.getJoinTeamFightInfoFlex());
            iLinkPlayerInfoBridge.setInvitor(iWaitingListUser.getInvitorFlex());
            iLinkPlayerInfoBridge.setApplyTypeNew(iWaitingListUser.getApplyType());
            iLinkPlayerInfoBridge.setUserHighScoreSongTag(iWaitingListUser.getUserHighScoreSongTagFlex());
            iLinkPlayerInfoBridge.setTags(iWaitingListUser.getTags());
            iLinkPlayerInfoBridge.setEventInfo(iWaitingListUser.getEventInfoFlex());
            iLinkPlayerInfoBridge.setButtonText(iWaitingListUser.getButtonText());
            iLinkPlayerInfoBridge.setTag(iWaitingListUser.getTag());
            arrayList.add(iLinkPlayerInfoBridge);
        }
        return arrayList;
    }

    public static final boolean LJJJJI(IRoom iRoom, boolean z) {
        if (LJJJJ(1, iRoom, z) || LJJJJ(2, iRoom, z)) {
            return true;
        }
        return false;
    }

    public static final void LJJIZ(String tag, Throwable th) {
        StackTraceElement[] stackTrace;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (th != null) {
            stackTrace = th.getStackTrace();
        } else {
            stackTrace = null;
        }
        ALogger.stacktrace(6, tag, stackTrace);
    }

    public static final ILinkPlayerInfoBridge LJII(ILinkUserInfoCenter<ILinkPlayerInfoBridge> iLinkUserInfoCenter, String uid) {
        String idString;
        Intrinsics.checkNotNullParameter(iLinkUserInfoCenter, "<this>");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Collection onlineUserList = iLinkUserInfoCenter.getOnlineUserList();
        Object obj = null;
        if (onlineUserList == null) {
            return null;
        }
        Iterator it = onlineUserList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            IBaseUser user = ((ILinkPlayerInfoBridge) next).getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, uid)) {
                obj = next;
                break;
            }
        }
        return (ILinkPlayerInfoBridge) obj;
    }

    public static final boolean LJJIIZ(boolean z, boolean z2) {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        if (!((Boolean) C0Q6W.LLLLZ.getValue(null, C0Q6W.LIZ[204])).booleanValue()) {
            return false;
        }
        if ((!z && !z2) || (room = C309360Bxj.LJIIJ().getRoom()) == null || (value = room.getValue()) == null) {
            return false;
        }
        return Intrinsics.areEqual(C292530BRw.LIZ(value, "live_audio_enable_c_position", ""), "2");
    }

    public static final ArrayList<ILinkPlayerInfoBridge> LJJL(List<? extends IAnchorLinkUserBridge> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList<ILinkPlayerInfoBridge> arrayList = new ArrayList<>();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance((FlexModel) it.next());
            Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge");
            arrayList.add(LJJJLZIJ((IAnchorLinkUserBridge) flexOriginInstance, z));
        }
        return arrayList;
    }

    public static final boolean LJJIIJZLJL(boolean z, boolean z2) {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        ReadOnlyProperty readOnlyProperty = C0Q6W.LLLLLZL;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        if (!((Boolean) readOnlyProperty.getValue(null, kPropertyArr[203])).booleanValue()) {
            return false;
        }
        if (z) {
            return ((Boolean) C0Q6W.B2.getValue(null, kPropertyArr[415])).booleanValue();
        }
        if (!z2 || (room = C309360Bxj.LJIIJ().getRoom()) == null || (value = room.getValue()) == null) {
            return false;
        }
        String strLIZ = C292530BRw.LIZ(value, "live_video_enable_c_position", "");
        if (strLIZ.length() != 0 && !Intrinsics.areEqual(strLIZ, "2")) {
            return false;
        }
        return true;
    }

    public static final boolean LJJLIIIJ(boolean z, boolean z2) {
        float f;
        LJ();
        ReadOnlyProperty readOnlyProperty = C0Q6W.LLLZIIL;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        VideoTalkBgDeviceConfig videoTalkBgDeviceConfig = (VideoTalkBgDeviceConfig) readOnlyProperty.getValue(null, kPropertyArr[212]);
        if (z) {
            f = videoTalkBgDeviceConfig.LIZ;
        } else {
            f = videoTalkBgDeviceConfig.LIZIZ;
        }
        float score = DeviceScoreHelper.getScore(z);
        if (z2) {
            return false;
        }
        boolean z3 = C286620B5d.LIZ;
        if (!C286620B5d.LIZ || score <= 0.0f || score >= f || !((Boolean) C0Q6W.W1.getValue(null, kPropertyArr[384])).booleanValue()) {
            return false;
        }
        return true;
    }

    public static final IImageModel LJIIIZ(int i, IBaseUser iBaseUser) {
        Intrinsics.checkNotNullParameter(iBaseUser, "<this>");
        if (i == AvatarType.AVATAR_THUMB.getValue()) {
            if (iBaseUser.getAvatarThumb() != null && (!UtilityKotlinExtentionsKt.LJIILJJIL(r0))) {
                return iBaseUser.getAvatarThumb();
            }
            if (iBaseUser.getAvatarMedium() != null && (!UtilityKotlinExtentionsKt.LJIILJJIL(r0))) {
                return iBaseUser.getAvatarMedium();
            }
            if (iBaseUser.getAvatarLarge() != null && (!UtilityKotlinExtentionsKt.LJIILJJIL(r0))) {
                return iBaseUser.getAvatarLarge();
            }
            return iBaseUser.getAvatarLarge();
        }
        if (i == AvatarType.AVATAR_MEDIUM.getValue()) {
            if (iBaseUser.getAvatarMedium() != null && (!UtilityKotlinExtentionsKt.LJIILJJIL(r0))) {
                return iBaseUser.getAvatarMedium();
            }
            if (iBaseUser.getAvatarThumb() != null && (!UtilityKotlinExtentionsKt.LJIILJJIL(r0))) {
                return iBaseUser.getAvatarThumb();
            }
            if (iBaseUser.getAvatarLarge() != null && (!UtilityKotlinExtentionsKt.LJIILJJIL(r0))) {
                return iBaseUser.getAvatarLarge();
            }
            return iBaseUser.getAvatarLarge();
        }
        if (iBaseUser.getAvatarLarge() != null && (!UtilityKotlinExtentionsKt.LJIILJJIL(r0))) {
            return iBaseUser.getAvatarLarge();
        }
        if (iBaseUser.getAvatarMedium() != null && (!UtilityKotlinExtentionsKt.LJIILJJIL(r0))) {
            return iBaseUser.getAvatarMedium();
        }
        if (iBaseUser.getAvatarThumb() != null && (!UtilityKotlinExtentionsKt.LJIILJJIL(r0))) {
            return iBaseUser.getAvatarThumb();
        }
        return iBaseUser.getAvatarThumb();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x01df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJLIIIIJ(com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r9, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge r10) {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C309430Bxq.LJJLIIIIJ(com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge):void");
    }

    public static final ILinkPlayerInfoBridge LJJJLZIJ(IAnchorLinkUserBridge iAnchorLinkUserBridge, boolean z) {
        boolean z2;
        IMicDress micDress;
        Linkmic2DAvatar linkmic2DAvatar;
        IListUserLinkMicAudienceContent iListUserLinkMicAudienceContent;
        IListUserExtra iListUserExtra;
        String idString;
        IListUserLinkMicAudienceContentBridge linkMicAudienceContent;
        IListUserLinkMicAudienceContentBridge linkMicAudienceContent2;
        IListUserLinkMicAudienceContentBridge linkMicAudienceContent3;
        IListUserLinkMicAudienceContentBridge linkMicAudienceContent4;
        Intrinsics.checkNotNullParameter(iAnchorLinkUserBridge, "<this>");
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) C21248617yr.LIZLLL(ILinkPlayerInfoBridge.class);
        iLinkPlayerInfoBridge.setUser(iAnchorLinkUserBridge.getUser());
        long kSongUid = iAnchorLinkUserBridge.getKSongUid();
        if (kSongUid == null) {
            kSongUid = 0L;
        }
        iLinkPlayerInfoBridge.setKSongUid(kSongUid);
        iLinkPlayerInfoBridge.setInteractId(iAnchorLinkUserBridge.getLinkMicIdStr());
        iLinkPlayerInfoBridge.setLinkMicUniqueIdStr(iAnchorLinkUserBridge.getLinkMicUniqueIdStr());
        iLinkPlayerInfoBridge.setLinkStatus(iAnchorLinkUserBridge.getStatus());
        iLinkPlayerInfoBridge.setLinkType(iAnchorLinkUserBridge.getLinkType());
        iLinkPlayerInfoBridge.setUserPositionFlex(iAnchorLinkUserBridge.getUserPosition());
        iLinkPlayerInfoBridge.setSilenceStatus(iAnchorLinkUserBridge.getSilenceStatus());
        iLinkPlayerInfoBridge.setMediaType(iAnchorLinkUserBridge.getLinkType());
        iLinkPlayerInfoBridge.setModifyTime(iAnchorLinkUserBridge.getModifyTime());
        iLinkPlayerInfoBridge.setRoleType(iAnchorLinkUserBridge.getRoleType());
        iLinkPlayerInfoBridge.setApplyType(iAnchorLinkUserBridge.getApplyType());
        iLinkPlayerInfoBridge.setMatchEffect(iAnchorLinkUserBridge.getMatchEffect());
        iLinkPlayerInfoBridge.setCityEffect(iAnchorLinkUserBridge.getCityEffect());
        iLinkPlayerInfoBridge.setShowCityEffect(iAnchorLinkUserBridge.getShowCityEffect());
        iLinkPlayerInfoBridge.setMIsJoinUser(iAnchorLinkUserBridge.isJoinUser());
        iLinkPlayerInfoBridge.setMcStatus(iAnchorLinkUserBridge.getMcStatus());
        boolean z3 = false;
        if (((int) iAnchorLinkUserBridge.isBackground()) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        iLinkPlayerInfoBridge.setBackground(z2);
        IListUserContentBridge content = iAnchorLinkUserBridge.getContent();
        String idString2 = null;
        List<String> listTransformToString = null;
        if (content != null && (linkMicAudienceContent4 = content.getLinkMicAudienceContent()) != null) {
            micDress = linkMicAudienceContent4.getMicDress();
        } else {
            micDress = null;
        }
        iLinkPlayerInfoBridge.setMicDress(micDress);
        IListUserContentBridge content2 = iAnchorLinkUserBridge.getContent();
        if (content2 != null && (linkMicAudienceContent3 = content2.getLinkMicAudienceContent()) != null && linkMicAudienceContent3.isEnlarged()) {
            z3 = true;
        }
        iLinkPlayerInfoBridge.setEnlarged(z3);
        IListUserContentBridge content3 = iAnchorLinkUserBridge.getContent();
        if (content3 != null && (linkMicAudienceContent2 = content3.getLinkMicAudienceContent()) != null) {
            linkmic2DAvatar = linkMicAudienceContent2.getLinkmic2DAvatar();
        } else {
            linkmic2DAvatar = null;
        }
        iLinkPlayerInfoBridge.setLinkmic2DAvatar(linkmic2DAvatar);
        iLinkPlayerInfoBridge.setMicPosTagInfo(iAnchorLinkUserBridge.getMicPosTagInfo());
        IListUserContentBridge content4 = iAnchorLinkUserBridge.getContent();
        if (content4 != null && (linkMicAudienceContent = content4.getLinkMicAudienceContent()) != null) {
            iListUserLinkMicAudienceContent = (IListUserLinkMicAudienceContent) linkMicAudienceContent.castTo(IListUserLinkMicAudienceContent.class);
        } else {
            iListUserLinkMicAudienceContent = null;
        }
        if ((C0Q6W.LJJLIL() || z) && iListUserLinkMicAudienceContent != null) {
            iLinkPlayerInfoBridge.setFanTicket(iListUserLinkMicAudienceContent.getFanTicket());
            IBaseUser user = iAnchorLinkUserBridge.getUser();
            if (user != null) {
                idString2 = user.getIdString();
            }
            iLinkPlayerInfoBridge.setFanTicketDisplayStr(C303090Bnc.LIZ(idString2, iListUserLinkMicAudienceContent.getFanTicketRealStr(), iListUserLinkMicAudienceContent.getFanTicketFuzzyStr(), IListUserLinkMicAudienceContentKt.getRankUidList(iListUserLinkMicAudienceContent)));
            iLinkPlayerInfoBridge.setHost(iListUserLinkMicAudienceContent.isHost());
            iLinkPlayerInfoBridge.setAppId(iListUserLinkMicAudienceContent.getAppId());
            iLinkPlayerInfoBridge.setClientVersion(iListUserLinkMicAudienceContent.getClientVersion());
            iLinkPlayerInfoBridge.setDevicePlatform(iListUserLinkMicAudienceContent.getDevicePlatform());
            iLinkPlayerInfoBridge.setLinkedListUserInfo(ILinkedListUserInfoKt.copyLinkedListUserInfo(iListUserLinkMicAudienceContent.getJoinChannelTime(), iListUserLinkMicAudienceContent.getExpectLeaveTime(), iListUserLinkMicAudienceContent.getCurrentTime()));
            iLinkPlayerInfoBridge.setListUserRole(iListUserLinkMicAudienceContent.getListUserRole());
            iLinkPlayerInfoBridge.setPaidCount(iListUserLinkMicAudienceContent.getPaidCount());
            iLinkPlayerInfoBridge.setAnonymous(iListUserLinkMicAudienceContent.isAnonymous());
            iLinkPlayerInfoBridge.setSelfDisciplineDuration(iListUserLinkMicAudienceContent.getSelfDisciplineDurationTime());
            iLinkPlayerInfoBridge.setSelfDisciplineTargetDuration(iListUserLinkMicAudienceContent.getSelfDisciplineTargetDuration());
            iLinkPlayerInfoBridge.setThemedCompetitionRole(iListUserLinkMicAudienceContent.getThemedCompetitionRole());
            iLinkPlayerInfoBridge.setChorusGuestStatus(iListUserLinkMicAudienceContent.getChorusGuestStatus());
            iLinkPlayerInfoBridge.setOriginLinkType(iListUserLinkMicAudienceContent.getOriginLinkType());
            iLinkPlayerInfoBridge.setAiGuestType(iListUserLinkMicAudienceContent.getAiGuestType());
        } else {
            IListUserExtraBridge iListUserExtraBridgeLJJJIL = LJJJIL(iAnchorLinkUserBridge);
            if (iListUserExtraBridgeLJJJIL != null && (iListUserExtra = (IListUserExtra) iListUserExtraBridgeLJJJIL.castTo(IListUserExtra.class)) != null) {
                iLinkPlayerInfoBridge.setFanTicket(iListUserExtra.getFanTicket());
                IBaseUser user2 = iAnchorLinkUserBridge.getUser();
                if (user2 != null) {
                    idString = user2.getIdString();
                } else {
                    idString = null;
                }
                List<Long> rankUserIds = iListUserExtra.getRankUserIds();
                if (rankUserIds != null) {
                    listTransformToString = UtilsKt.transformToString(rankUserIds);
                }
                iLinkPlayerInfoBridge.setFanTicketDisplayStr(C303090Bnc.LIZ(idString, iListUserExtra.getFanTicketRealStr(), iListUserExtra.getFanTicketFuzzyStr(), listTransformToString));
                iLinkPlayerInfoBridge.setHost(iListUserExtra.isHost());
                iLinkPlayerInfoBridge.setAppId(iListUserExtra.getAppId());
                iLinkPlayerInfoBridge.setClientVersion(iListUserExtra.getClientVersion());
                iLinkPlayerInfoBridge.setDevicePlatform(iListUserExtra.getDevicePlatform());
                iLinkPlayerInfoBridge.setLinkedListUserInfo(ILinkedListUserInfoKt.copyLinkedListUserInfo(iListUserExtra.getJoinChannelTime(), iListUserExtra.getExpectLeaveTime(), iListUserExtra.getCurrentTime()));
                iLinkPlayerInfoBridge.setListUserRole(iListUserExtra.getListUserRole());
                return iLinkPlayerInfoBridge;
            }
        }
        return iLinkPlayerInfoBridge;
    }

    public static final boolean LJJJLL(int i, IRoom iRoom, boolean z) {
        if (i == 2) {
            return true;
        }
        boolean zLJJJJ = LJJJJ(i, iRoom, z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomSupport");
        sb.append(zLJJJJ);
        sb.append("KTV_ALLOW_SINGER_OPEN_CAMERA: ");
        PluginProperty<Boolean> pluginProperty = C0C07.LLIIIILZ;
        sb.append(pluginProperty.LIZ());
        ALogger.w("supportKtvCamera", StringBuilderCache.release(sb));
        if (zLJJJJ && pluginProperty.LIZ().booleanValue()) {
            return true;
        }
        return false;
    }

    public static final boolean LJJJJ(int i, IRoom iRoom, boolean z) {
        IRoom value;
        String strLIZ;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        boolean zAreEqual;
        if (i == 2) {
            return true;
        }
        ReadOnlyProperty readOnlyProperty = C0Q6W.LJLLI;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        if (!((Boolean) readOnlyProperty.getValue(null, kPropertyArr[87])).booleanValue()) {
            ALogger.w("supportKtvCamera", "LIVE_KTV_CAMERA_CLIENT_ENABLE:false");
            return false;
        }
        if (iRoom != null) {
            strLIZ = C292530BRw.LIZ(iRoom, "ktv_enable_open_camera", "");
        } else {
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(C183P.LJFF(InterfaceC1591810rPs.class))) != null && (room = roomDataContext.getRoom()) != null) {
                value = room.getValue();
            } else {
                value = null;
            }
            strLIZ = C292530BRw.LIZ(value, "ktv_enable_open_camera", "");
        }
        if (z) {
            zAreEqual = ((Boolean) C0Q6W.LLILZLL.getValue(null, kPropertyArr[127])).booleanValue();
        } else {
            zAreEqual = Intrinsics.areEqual(strLIZ, "2");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomSupportKtv:");
        sb.append(zAreEqual);
        ALogger.w("supportKtvCamera", StringBuilderCache.release(sb));
        if (zAreEqual) {
            return true;
        }
        float score = DeviceScoreHelper.getScore(true);
        if (score <= 0.0f || score >= ((Number) C0Q6W.LJLLLL.getValue(null, kPropertyArr[91])).floatValue() || ((Boolean) C0Q6W.LJLLILLLL.getValue(null, kPropertyArr[88])).booleanValue()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJJJJL(com.bytedance.android.livesdkapi.depend.model.live.IRoom r8, boolean r9, boolean r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C309430Bxq.LJJJJL(com.bytedance.android.livesdkapi.depend.model.live.IRoom, boolean, boolean):boolean");
    }
}
