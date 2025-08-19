package com.bytedance.android.live.liveinteract.linkpanel.util;

import X.C07Y1;
import X.C0BSO;
import X.C0BTK;
import X.C0BYR;
import X.C0C07;
import X.C0C5M;
import X.C0C6Q;
import X.C0C7H;
import X.C0CCE;
import X.C0Q6W;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C21248617yr;
import X.C289910BHu;
import X.C294920BaR;
import X.C295180Bar;
import X.C295710Bbi;
import X.C295830Bbu;
import X.C306470Bt4;
import X.C306480Bt5;
import X.C307660Buz;
import X.C309360Bxj;
import X.C312290C5w;
import X.C668970Q5s;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC294680Ba3;
import X.InterfaceC294910BaQ;
import X.InterfaceC303700Bob;
import X.InterfaceC308780Bwn;
import X.InterfaceC312270C5u;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUserInfo;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.config.link.InteractFrequencyConfig;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS17S0010000_6;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class LinkPanelUtilKt {
    public static final SimpleDateFormat LIZ = new SimpleDateFormat("yyyy-MM-dd");
    public static final C0BTK LIZIZ = new C0BTK((InteractFrequencyConfig) C0Q6W.LJLJJI.getValue(null, C0Q6W.LIZ[80]));

    public static final int LIZJ() {
        return ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
    }

    public static final int LIZLLL() {
        return ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentUiLayout();
    }

    public static final boolean LJIIL() {
        if (LIZJ() == 5 || LJIIJ()) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIIJZLJL() {
        int iLIZJ = LIZJ();
        if (iLIZJ != 8 && iLIZJ != 12) {
            return false;
        }
        return true;
    }

    public static final IRoom LIZIZ() {
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            return room.getValue();
        }
        return null;
    }

    public static final boolean LJIJI() {
        if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isKtvComponentOpen() || LIZJ() == 9) {
            return true;
        }
        return false;
    }

    public static final boolean LJIJJLI() {
        if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkService().isKtvOn() && !LJIJJ()) {
            return false;
        }
        return true;
    }

    public static final boolean LJIL() {
        Integer numLIZ = C0C07.LLILZ.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static final boolean LJJI() {
        InterfaceC294910BaQ widget;
        InterfaceC294680Ba3 interfaceC294680Ba3PaidLinkMicContext = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).paidLinkMicContext();
        if (interfaceC294680Ba3PaidLinkMicContext == null || (widget = interfaceC294680Ba3PaidLinkMicContext.getWidget()) == null || !widget.He()) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIII() {
        C0C6Q c0c6qLLJZIJLIL;
        InterfaceC308780Bwn interfaceC308780BwnTeamFightService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).teamFightService();
        if (interfaceC308780BwnTeamFightService == null || (c0c6qLLJZIJLIL = interfaceC308780BwnTeamFightService.LLJZIJLIL()) == null || !c0c6qLLJZIJLIL.LLLLIL()) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIJ() {
        if (LJIIL() && C309360Bxj.LJ() && C307660Buz.LIZLLL() && LIZLLL() != 29) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIJIIJIL() {
        return ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin();
    }

    public static final String LJJIJIL() {
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        return currentUserIdStr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String LJII() {
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            return "anchor";
        }
        if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
            return "admin";
        }
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && num.intValue() == 2) {
            return "guest";
        }
        return "audience";
    }

    public static final boolean LJIIIZ() {
        String anchorAbValue;
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            anchorAbValue = value.getAnchorAbValue("link_efficiency");
        } else {
            anchorAbValue = null;
        }
        if (!Intrinsics.areEqual(anchorAbValue, ProfileManager.VERSION) && !Intrinsics.areEqual(anchorAbValue, "2")) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIJ() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        if (LIZJ() != 16 || (room = C309360Bxj.LJIIJ().getRoom()) == null || (value = room.getValue()) == null || !value.isLiveTypeAudio()) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIJJI() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        if (LIZJ() == 5 || LIZJ() == 9 || ((room = C309360Bxj.LJIIJ().getRoom()) != null && (value = room.getValue()) != null && value.isLiveTypeAudio())) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIZILJ() {
        if (((Boolean) C668970Q5s.U0.getValue(null, C668970Q5s.LIZ[331])).booleanValue()) {
            Integer numLIZ = C0C07.LLILZ.LIZ();
            if (numLIZ == null || numLIZ.intValue() != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIJJ() {
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJFF().LJJ();
        if (interfaceC1702406epLJJ == null || (value = interfaceC1702406epLJJ.getValue()) == null || (c312290C5wLJJIII = value.LJJIII()) == null || c312290C5wLJJIII.LIZ != 9) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIFFI() {
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService() == null) {
            return false;
        }
        C306480Bt5.h.getClass();
        InterfaceC303700Bob interfaceC303700BobLIZLLL = C306470Bt4.LIZLLL();
        if (interfaceC303700BobLIZLLL == null || !interfaceC303700BobLIZLLL.Cf()) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIIJ() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        if (LIZJ() != 16 || (room = C309360Bxj.LJIIJ().getRoom()) == null || (value = room.getValue()) == null || value.isLiveTypeAudio()) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIJIIJI() {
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

    public static final boolean LJJIL() {
        IRoom value;
        Map<String, String> anchorABMap;
        String str;
        Integer intOrNull;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room == null || (value = room.getValue()) == null || (anchorABMap = value.getAnchorABMap()) == null || (str = anchorABMap.get("support_multiple_add_price")) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null || intOrNull.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static final String LJIIIIZZ() {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        int iLJI = C294920BaR.LJI();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(iLJI);
        sb2.append("抖币");
        sb.append(StringBuilderCache.release(sb2));
        sb.append(' ');
        int iLJFF = C294920BaR.LJFF();
        if (iLJFF < 120) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(iLJFF);
            sb3.append((char) 31186);
            strRelease = StringBuilderCache.release(sb3);
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(iLJFF / 60);
            sb4.append("分钟");
            strRelease = StringBuilderCache.release(sb4);
        }
        sb.append(strRelease);
        return StringBuilderCache.release(sb);
    }

    public static final boolean LJIILLIIL(IRoom iRoom) {
        Map<String, String> anchorABMap;
        String str;
        if (iRoom == null || (anchorABMap = iRoom.getAnchorABMap()) == null || (str = anchorABMap.get("ktv_kick_when_linker_full")) == null || Integer.parseInt(str) != 1) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIIZI(int i) {
        if (!((Boolean) C0Q6W.G2.getValue(null, C0Q6W.LIZ[420])).booleanValue() && i == 28) {
            return false;
        }
        return true;
    }

    public static final boolean LJIILIIL(Integer num) {
        Integer numValueOf;
        if (num != null) {
            if (num.intValue() != 62 && num.intValue() != 63) {
                return false;
            }
            return true;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService == null || (numValueOf = Integer.valueOf(iInteractService.getCurrentUiLayout())) == null) {
            return false;
        }
        if (numValueOf.intValue() != 62 && numValueOf.intValue() != 63) {
            return false;
        }
        return true;
    }

    public static final boolean LJIILJJIL(DataCenter dataCenter) {
        IRoom iRoom;
        if (dataCenter == null || (iRoom = (IRoom) dataCenter.get("data_room")) == null || !Intrinsics.areEqual(dataCenter.get("data_is_anchor"), Boolean.TRUE) || iRoom.isLiveTypeAudio() || !C0Q6W.LJLJJL() || !((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
            return false;
        }
        return true;
    }

    public static final boolean LJIILL(DataCenter dataCenter) {
        IRoom iRoom;
        if (dataCenter == null || (iRoom = (IRoom) dataCenter.get("data_room")) == null || !Intrinsics.areEqual(dataCenter.get("data_is_anchor"), Boolean.TRUE) || iRoom.isLiveTypeAudio() || !C0Q6W.LJLJJL() || ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
            return false;
        }
        return true;
    }

    public static final boolean LJJ(IRoom iRoom) {
        Map<String, String> anchorABMap;
        String str;
        Integer intOrNull;
        if (iRoom == null || (anchorABMap = iRoom.getAnchorABMap()) == null || (str = anchorABMap.get("optran_paid_linkmic")) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null || intOrNull.intValue() != 2) {
            return false;
        }
        return true;
    }

    public static final boolean LJJII(IRoom iRoom) {
        String str;
        Map<String, String> anchorABMap;
        if (iRoom != null && (anchorABMap = iRoom.getAnchorABMap()) != null) {
            str = anchorABMap.get("bigevent_disable_lynx_panel");
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "2") && C295710Bbi.LIZ.getValue().LIZ) {
            if (C0BSO.LIZ.getValue().LJ || LJIILIIL(null)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJJIJLIJ(ILinkPlayerInfoBridge linkPlayerInfo) {
        Intrinsics.checkNotNullParameter(linkPlayerInfo, "linkPlayerInfo");
        if (!LJJIFFI() || !LJJIL() || linkPlayerInfo.getPaidAmount() <= 0) {
            if (!LJJIFFI() && linkPlayerInfo.getPaidAmount() > 0) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static final ArrayList<ILinkPlayerInfoBridge> LJJJ(List<? extends IWaitingListUser> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList<ILinkPlayerInfoBridge> arrayList = new ArrayList<>();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(LJJIZ((IWaitingListUser) it.next()));
        }
        return arrayList;
    }

    public static final boolean LJIJ(boolean z) {
        boolean z2;
        if (LIZJ() == 10) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (z) {
                if (((Number) C0Q6W.LJLJL.getValue(null, C0Q6W.LIZ[83])).intValue() != 1) {
                    return false;
                }
            } else if (((Number) C0Q6W.LJLJLJ.getValue(null, C0Q6W.LIZ[84])).intValue() != 1) {
                return false;
            }
            return true;
        }
        if (LIZJ() == 4) {
            int i = C295830Bbu.LIZIZ;
            if (i != 2 && i != 3) {
                return false;
            }
            return true;
        }
        if (z) {
            return C0Q6W.LJJIIZ();
        }
        return ((Boolean) C0Q6W.LJLL.getValue(null, C0Q6W.LIZ[86])).booleanValue();
    }

    public static final ILinkPlayerInfoBridge LJJIZ(IWaitingListUser iWaitingListUser) {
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
        iLinkPlayerInfoBridge.setEventInfo(iWaitingListUser.getEventInfo());
        iLinkPlayerInfoBridge.setButtonText(iWaitingListUser.getButtonText());
        iLinkPlayerInfoBridge.setTag(iWaitingListUser.getTag());
        return iLinkPlayerInfoBridge;
    }

    public static final void LIZ(final TextView textView, IMicPosTagInfo iMicPosTagInfo) {
        if (textView != null) {
            int paddingStart = textView.getPaddingStart() + textView.getPaddingEnd();
            textView.measure(0, 0);
            int measuredWidth = textView.getMeasuredWidth() + paddingStart;
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = measuredWidth;
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
            if (iMicPosTagInfo.getBgColorImg() != null) {
                final IImageModel bgColorImg = iMicPosTagInfo.getBgColorImg();
                if (bgColorImg != null) {
                    TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt$loadBackground$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(bgColorImg);
                            C1637570sbg c1637570sbg = RxUtil.LIZ;
                            ((InterfaceC918970Zue) observableLJIIJ.compose(new C945080aal()).as(C1634230sWI.LIZJ(textView))).LIZJ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(textView, 85), 38), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(textView, 86), 38));
                        }
                    });
                    return;
                }
                return;
            }
            textView.setBackgroundResource(R.drawable.__res_0x7f08609d);
        }
    }

    public static final void LJJIIZ(C1627510sLS c1627510sLS, String selection) {
        C0CCE value;
        C0C5M c0c5mLJJIII;
        Intrinsics.checkNotNullParameter(selection, "selection");
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJII(c1627510sLS).LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
            C295180Bar.LJJIII(Integer.valueOf(c0c5mLJJIII.LIZ), null, map);
        }
        C295180Bar.LJJIJIL(map);
        map.put("selection", selection);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_layout_change_popup_click", map, IRoom.class);
    }

    public static final IImageModel LJI(int i, IBaseUser iBaseUser) {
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

    public static final String LJ(Context context, long j, long j2) {
        Intrinsics.checkNotNullParameter(context, "context");
        long j3 = j2 - j;
        if (j3 <= 60000) {
            return context.getString(R.string.__res_0x7f11a979);
        }
        if (j3 <= 3600000) {
            return C1621630sBy.LJJIIJ(R.string.__res_0x7f11a99a, Integer.valueOf((int) (j3 / 60000)));
        }
        if (j3 <= 86400000) {
            return C1621630sBy.LJJIIJ(R.string.__res_0x7f11a975, Integer.valueOf((int) (j3 / 3600000)));
        }
        return LIZ.format(new Date(j));
    }

    public static final String LJFF(Context context, long j, long j2) {
        Intrinsics.checkNotNullParameter(context, "context");
        long j3 = j2 - j;
        if (j3 <= 60000) {
            return context.getString(R.string.__res_0x7f11a978);
        }
        if (j3 <= 3600000) {
            return C1621630sBy.LJJIIJ(R.string.__res_0x7f11a977, Integer.valueOf((int) (j3 / 60000)));
        }
        if (j3 <= 86400000) {
            return C1621630sBy.LJJIIJ(R.string.__res_0x7f11a976, Integer.valueOf((int) (j3 / 3600000)));
        }
        return LIZ.format(new Date(j));
    }

    public static final void LJJJI(IRoom room, boolean z, CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        Single<C941030aUE<C0BYR>> singleUpdatePaidQueueSettings = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).updatePaidQueueSettings(room.getId(), z);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(singleUpdatePaidQueueSettings.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS17S0010000_6(z, 4), 38), new AConsumerS91S0100000_3((Function1) AFLambdaS358S0000000_6.get$arr$(68), 38)));
        PluginProperty<Boolean> pluginProperty = C0C07.LLIZLLLIL;
        if (pluginProperty.LIZ().booleanValue()) {
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        }
    }

    public static final void LJJIJL(Context context, IRoom iRoom, String enterPageType, long j, Integer num) {
        Long lValueOf;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterPageType, "enterPageType");
        String ownerUserIdString = null;
        C07Y1 c07y1 = new C07Y1((String) C0Q6W.LJLLL.getValue(null, C0Q6W.LIZ[90]));
        if (num != null) {
            c07y1.LIZIZ("height", String.valueOf(num.intValue()));
        }
        C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
        if (iRoom != null) {
            lValueOf = Long.valueOf(iRoom.getId());
        } else {
            lValueOf = null;
        }
        c07y1LIZLLL.LIZIZ("room_id", String.valueOf(lValueOf));
        if (iRoom != null) {
            ownerUserIdString = iRoom.getOwnerUserIdString();
        }
        c07y1LIZLLL.LIZIZ("anchor_id", ownerUserIdString);
        c07y1LIZLLL.LIZIZ("function_type", C295180Bar.LIZIZ());
        if (iRoom != null && iRoom.isLiveTypeAudio()) {
            str = "voice_live";
        } else {
            str = "video_live";
        }
        c07y1LIZLLL.LIZIZ("live_type", str);
        c07y1LIZLLL.LIZIZ("user_type", LJII());
        c07y1LIZLLL.LIZIZ("play_mode", C295180Bar.LIZLLL());
        c07y1LIZLLL.LIZIZ("enter_page", enterPageType);
        c07y1LIZLLL.LIZIZ("tag_type", String.valueOf(j));
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, c07y1.LIZJ());
    }
}
