package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.datamerge.handler.RtcHandler;
import com.bytedance.android.live.liveinteract.plantform.datamerge.handler.SeiHandlerV1;
import com.bytedance.android.live.liveinteract.plantform.datamerge.handler.SeiHandlerV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.link.model.ILinkerResumeAudienceContent;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CHZ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CHZ implements C0CHS {
    public final LifecycleOwner LIZ;
    public final ILinkUserInfoCenter<ILinkPlayerInfoBridge> LIZIZ;
    public final InterfaceC315240CHf LIZJ;
    public final InterfaceC315330CHo LIZLLL;
    public final int LJ;
    public final C0C8C LJFF;
    public final BehaviorSubject<List<C0CI6>> LJI;
    public final BehaviorSubject<List<ILinkPlayerInfoBridge>> LJII;
    public final BehaviorSubject<C0CHQ> LJIIIIZZ;
    public final BehaviorSubject<List<LinkmicPositionItem>> LJIIIZ;
    public final BehaviorSubject<C315220CHd> LJIIJ;
    public final BehaviorSubject<C0CJ3> LJIIJJI;
    public final BehaviorSubject<C662760PsN> LJIIL;
    public final BehaviorSubject<IVoiceLiveTheme> LJIILIIL;
    public final BehaviorSubject<Boolean> LJIILJJIL;
    public final BehaviorSubject<List<ILinkPlayerInfoBridge>> LJIILL;
    public final BehaviorSubject<C312500C6r> LJIILLIIL;
    public final BehaviorSubject<Boolean> LJIIZILJ;
    public final BehaviorSubject<Boolean> LJIJ;
    public final BehaviorSubject<Boolean> LJIJI;
    public final BehaviorSubject<C664600PvL> LJIJJ;
    public final BehaviorSubject<C666160Pxr> LJIJJLI;
    public final BehaviorSubject<C315660CIv> LJIL;
    public final BehaviorSubject<C664610PvM> LJJ;
    public final BehaviorSubject<C315250CHg> LJJI;
    public final CopyOnWriteArrayList<C0CHV> LJJIFFI;
    public final CopyOnWriteArrayList<C0CHV> LJJII;
    public AbstractC315700CIz LJJIII;
    public RtcHandler LJJIIJ;

    @Override // X.C0CHS
    public final BehaviorSubject<C315220CHd> LJI() {
        return this.LJIIJ;
    }

    @Override // X.C0CHS
    public LifecycleOwner getLifeCycleOwner() {
        return this.LIZ;
    }

    @Override // X.C0CHS
    public final C315220CHd LJIJI() {
        C315220CHd value = this.LJIIJ.getValue();
        if (value != null) {
            return value;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public final C662760PsN LJJ() {
        C662760PsN value = this.LJIIL.getValue();
        if (value != null) {
            return value;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public final boolean LJJIFFI() {
        Boolean value = this.LJIILJJIL.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public final boolean LJJII() {
        Boolean value = this.LJIJ.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // X.C0CHS
    public final C664610PvM LJJLIIJ() {
        C664610PvM value = this.LJJ.getValue();
        if (value != null) {
            return value;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // X.C0CHS
    public final List<C0CI6> LJJLJ() {
        List<C0CI6> value = this.LJI.getValue();
        if (value != null) {
            return value;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public final void LJIL() {
        Iterator<C0CHV> it = this.LJJIFFI.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().detach();
        }
        this.LJJIFFI.clear();
        this.LJJII.clear();
    }

    @Override // X.C0CHS
    public final C0CI6 LJIIIIZZ() {
        String ownerUserIdString;
        String idString;
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room == null || (value = room.getValue()) == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        List<C0CI6> value2 = this.LJI.getValue();
        Object obj = null;
        if (value2 == null) {
            return null;
        }
        Iterator<T> it = value2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            IBaseUser user = ((C0CI6) next).LIZ.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, ownerUserIdString)) {
                obj = next;
                break;
            }
        }
        return (C0CI6) obj;
    }

    public final void LJJI() {
        AbstractC315700CIz seiHandlerV1;
        List<IAnchorLinkUserBridge> mLinkUsers;
        String currentUserIdStr;
        boolean z;
        String idString;
        List<C0CI3> list;
        int i;
        int i2;
        int i3;
        int i4;
        List<C0CI3> list2;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        RtcHandler rtcHandler;
        List<C0CI3> list3;
        C315290CHk c315290CHkLIZ;
        List<C0CI3> list4;
        if (C0C3B.LIZ.getValue().LIZJ()) {
            seiHandlerV1 = new SeiHandlerV2(this.LIZLLL);
        } else {
            seiHandlerV1 = new SeiHandlerV1(this.LIZLLL);
        }
        this.LJJIII = seiHandlerV1;
        CopyOnWriteArrayList<C0CHV> copyOnWriteArrayList = this.LJJII;
        seiHandlerV1.LIZLLL(this);
        copyOnWriteArrayList.add(seiHandlerV1);
        RtcHandler rtcHandler2 = this.LJJIIJ;
        if (rtcHandler2 != null) {
            InterfaceC315330CHo rtcManagerForDataMerge = this.LIZLLL;
            Intrinsics.checkNotNullParameter(rtcManagerForDataMerge, "rtcManagerForDataMerge");
            rtcHandler2.b = rtcManagerForDataMerge;
        } else {
            this.LJJIIJ = new RtcHandler(this.LIZLLL);
        }
        if (this.LIZJ.LIZJ()) {
            List<C0CI3> listLIZ = this.LIZJ.LIZ();
            RtcHandler rtcHandler3 = this.LJJIIJ;
            if (rtcHandler3 != null && (list4 = rtcHandler3.c) != null) {
                ((CopyOnWriteArrayList) list4).clear();
            }
            RtcHandler rtcHandler4 = this.LJJIIJ;
            if (rtcHandler4 != null) {
                C315290CHk c315290CHkLIZLLL = this.LIZJ.LIZLLL();
                if (c315290CHkLIZLLL != null) {
                    c315290CHkLIZ = C315290CHk.LIZ(c315290CHkLIZLLL);
                } else {
                    c315290CHkLIZ = null;
                }
                rtcHandler4.d = c315290CHkLIZ;
            }
            for (C0CI3 c0ci3 : listLIZ) {
                if (c0ci3 != null && (rtcHandler = this.LJJIIJ) != null && (list3 = rtcHandler.c) != null) {
                    ((CopyOnWriteArrayList) list3).add(C0CI3.LIZ(c0ci3, null, false, false, false, 0, NitaOptAB.OPEN_ALL));
                }
            }
            this.LIZJ.LIZIZ();
        }
        ILinkerResumeAudienceContent iLinkerResumeAudienceContent = C0C58.LJIIL().LJJJ;
        if (iLinkerResumeAudienceContent != null && (mLinkUsers = iLinkerResumeAudienceContent.getMLinkUsers()) != null) {
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
            } else {
                currentUserIdStr = null;
            }
            RtcHandler rtcHandler5 = this.LJJIIJ;
            if (rtcHandler5 != null && (list2 = rtcHandler5.c) != null) {
                ((CopyOnWriteArrayList) list2).clear();
            }
            for (IAnchorLinkUserBridge iAnchorLinkUserBridge : mLinkUsers) {
                boolean z2 = false;
                if (iAnchorLinkUserBridge.getLinkType() != 1 && iAnchorLinkUserBridge.getLinkType() != 3) {
                    z = true;
                } else {
                    z = false;
                }
                if (iAnchorLinkUserBridge.getSilenceStatus() != 0) {
                    z2 = true;
                }
                IBaseUser user = iAnchorLinkUserBridge.getUser();
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                String str = "";
                if (Intrinsics.areEqual(idString, currentUserIdStr)) {
                    if (z) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    if (z2) {
                        i2 = 3;
                    } else {
                        i2 = 2;
                    }
                    if (z) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    if (z2) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    String linkMicIdStr = iAnchorLinkUserBridge.getLinkMicIdStr();
                    if (linkMicIdStr == null) {
                        linkMicIdStr = "";
                    }
                    C315290CHk c315290CHk = new C315290CHk(linkMicIdStr, i, i2, i3, i4);
                    RtcHandler rtcHandler6 = this.LJJIIJ;
                    if (rtcHandler6 != null) {
                        rtcHandler6.d = c315290CHk;
                    }
                }
                String linkMicIdStr2 = iAnchorLinkUserBridge.getLinkMicIdStr();
                if (linkMicIdStr2 != null) {
                    str = linkMicIdStr2;
                }
                C0CI3 c0ci32 = new C0CI3(str, z, z2, 1);
                RtcHandler rtcHandler7 = this.LJJIIJ;
                if (rtcHandler7 != null && (list = rtcHandler7.c) != null) {
                    ((CopyOnWriteArrayList) list).add(c0ci32);
                }
            }
        }
        ILinkerResumeAudienceContent iLinkerResumeAudienceContent2 = C0C58.LJIIL().LJJJ;
        if (iLinkerResumeAudienceContent2 != null) {
            LJJIII(iLinkerResumeAudienceContent2);
        }
        CopyOnWriteArrayList<C0CHV> copyOnWriteArrayList2 = this.LJJII;
        RtcHandler rtcHandler8 = this.LJJIIJ;
        Intrinsics.checkNotNull(rtcHandler8);
        rtcHandler8.LIZLLL(this);
        copyOnWriteArrayList2.add(rtcHandler8);
        this.LJJIFFI.addAllAbsent(this.LJJII);
        CopyOnWriteArrayList<C0CHV> copyOnWriteArrayList3 = this.LJJIFFI;
        C0CHP c0chp = new C0CHP(this.LJJII, this.LIZIZ);
        c0chp.LIZLLL(this);
        copyOnWriteArrayList3.add(c0chp);
        Iterator<C0CHV> it = this.LJJIFFI.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    @Override // X.C0CHS
    public final void LIZ(boolean z) {
        this.LJIILJJIL.onNext(Boolean.valueOf(z));
    }

    @Override // X.C0CHS
    public final void LIZIZ(C315660CIv seiBaseInfo) {
        Intrinsics.checkNotNullParameter(seiBaseInfo, "seiBaseInfo");
        this.LJIL.onNext(seiBaseInfo);
    }

    @Override // X.C0CHS
    public final void LIZLLL(boolean z) {
        this.LJIJI.onNext(Boolean.valueOf(z));
    }

    @Override // X.C0CHS
    public final void LJIIJ(boolean z) {
        this.LJIJ.onNext(Boolean.valueOf(z));
    }

    @Override // X.C0CHS
    public final void LJIIL(C312500C6r endEvent) {
        Intrinsics.checkNotNullParameter(endEvent, "endEvent");
        this.LJIILLIIL.onNext(endEvent);
    }

    @Override // X.C0CHS
    public final void LJIILJJIL(C666160Pxr seatDynamicData) {
        Intrinsics.checkNotNullParameter(seatDynamicData, "seatDynamicData");
        this.LJIJJLI.onNext(seatDynamicData);
    }

    @Override // X.C0CHS
    public final void LJIILL(List<ILinkPlayerInfoBridge> leavedPaidUserList) {
        Intrinsics.checkNotNullParameter(leavedPaidUserList, "leavedPaidUserList");
        this.LJIILL.onNext(leavedPaidUserList);
    }

    @Override // X.C0CHS
    public final void LJIILLIIL(boolean z) {
        this.LJIIZILJ.onNext(Boolean.valueOf(z));
    }

    @Override // X.C0CHS
    public final void LJIJ(C315250CHg ktvBusinessMergeData) {
        Intrinsics.checkNotNullParameter(ktvBusinessMergeData, "ktvBusinessMergeData");
        this.LJJI.onNext(ktvBusinessMergeData);
    }

    public final void LJIJJ(C0CHR handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        LJIJJLI(handler);
        this.LJJII.add(handler);
    }

    public final void LJJIIJ(C0CHR handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LJJIFFI.remove(handler);
        handler.detach();
    }

    @Override // X.C0CHS
    public final void LIZJ(C0CHQ waitingListMergeData) {
        Intrinsics.checkNotNullParameter(waitingListMergeData, "waitingListMergeData");
        C307660Buz.LIZ(null, "notifyUpdateWaitingList", false);
        this.LJIIIIZZ.onNext(waitingListMergeData);
    }

    @Override // X.C0CHS
    public final void LJ(C315220CHd currentUser) {
        Intrinsics.checkNotNullParameter(currentUser, "currentUser");
        C307660Buz.LIZ(null, "notifyUpdateLocalUser", false);
        this.LJIIJ.onNext(currentUser);
    }

    @Override // X.C0CHS
    public final void LJFF(IVoiceLiveTheme theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        C307660Buz.LIZ(null, "notifyUpdateTheme", false);
        this.LJIILIIL.onNext(theme);
    }

    @Override // X.C0CHS
    public final void LJII(C664600PvL voiceAnchorGuideInfo) {
        Intrinsics.checkNotNullParameter(voiceAnchorGuideInfo, "voiceAnchorGuideInfo");
        C666540PyT.LIZ("AudioAnchorGuide", "notifyVoiceAnchorGuideInfo", false);
        this.LJIJJ.onNext(voiceAnchorGuideInfo);
    }

    @Override // X.C0CHS
    public final void LJIIJJI(C0CJ3 dynamicEmojiEvent) {
        Intrinsics.checkNotNullParameter(dynamicEmojiEvent, "dynamicEmojiEvent");
        C307660Buz.LIZ(null, "notityUpdateDynamicEmoji", false);
        this.LJIIJJI.onNext(dynamicEmojiEvent);
    }

    @Override // X.C0CHS
    public final void LJIILIIL(C662760PsN friendOnlineInfo) {
        Intrinsics.checkNotNullParameter(friendOnlineInfo, "friendOnlineInfo");
        C307660Buz.LIZ(null, "notifyUpdateFriendOnline", false);
        this.LJIIL.onNext(friendOnlineInfo);
    }

    public final void LJIJJLI(C0CHR handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        handler.LIZLLL(this);
        this.LJJIFFI.add(handler);
        handler.LIZIZ();
    }

    @Override // X.C0CHS
    public final void LJJLIIIJLLLLLLLZ(List<? extends ILinkPlayerInfoBridge> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        C307660Buz.LIZ(null, "notifyUpdateServerOnlineUserList", false);
        this.LJII.onNext(list);
    }

    @Override // X.C0CHS
    public final void LJJLIL(List<? extends LinkmicPositionItem> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        C307660Buz.LIZ("LinkUserCenterHandler", "notityUpdateSpecialStubList", false);
        this.LJIIIZ.onNext(list);
    }

    @Override // X.C0CHS
    public final void LJJLL(C664610PvM playModeStateItem) {
        Intrinsics.checkNotNullParameter(playModeStateItem, "playModeStateItem");
        C307660Buz.LIZ(null, "notifyUpdatePlayModeState", false);
        this.LJJ.onNext(playModeStateItem);
    }

    public final ILinkPlayerInfoBridge LJJIIJZLJL(String userId) {
        Object next;
        String idString;
        Intrinsics.checkNotNullParameter(userId, "userId");
        List<C0CI6> value = this.LJI.getValue();
        if (value != null) {
            Iterator<T> it = value.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    IBaseUser user = ((C0CI6) next).LIZ.getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    if (Intrinsics.areEqual(idString, userId)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0CI6 c0ci6 = (C0CI6) next;
            if (c0ci6 != null) {
                return c0ci6.LIZ;
            }
        }
        return null;
    }

    @Override // X.C0CHS
    public final void LJIIIZ(C315210CHc updateResult) {
        C315220CHd value;
        C315220CHd c315220CHdLIZ;
        Intrinsics.checkNotNullParameter(updateResult, "updateResult");
        C307660Buz.LIZ(null, "notifyUpdateResult", false);
        if (updateResult.LIZ) {
            this.LJI.onNext(updateResult.LIZIZ);
        }
        C0CI6 c0ci6 = updateResult.LIZJ;
        if (c0ci6 != null && (value = this.LJIIJ.getValue()) != null && (c315220CHdLIZ = C315220CHd.LIZ(value, c0ci6.LIZ.getLinkStatus(), c0ci6.LIZ.getSilenceStatus(), null, 9)) != null) {
            C315220CHd value2 = this.LJIIJ.getValue();
            if (value2 != c315220CHdLIZ && (value2 == null || value2.LIZIZ != c315220CHdLIZ.LIZIZ || value2.LIZJ != c315220CHdLIZ.LIZJ)) {
                return;
            }
            this.LJIIJ.onNext(c315220CHdLIZ);
        }
    }

    public final void LJJIII(ILinkerResumeAudienceContent resumeAudienceContent) {
        String currentUserIdStr;
        boolean z;
        String idString;
        List<C0CI3> list;
        int i;
        int i2;
        int i3;
        int i4;
        List<C0CI3> list2;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Intrinsics.checkNotNullParameter(resumeAudienceContent, "resumeAudienceContent");
        List<IAnchorLinkUserBridge> mLinkUsers = resumeAudienceContent.getMLinkUsers();
        if (mLinkUsers != null) {
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
            } else {
                currentUserIdStr = null;
            }
            RtcHandler rtcHandler = this.LJJIIJ;
            if (rtcHandler != null && (list2 = rtcHandler.c) != null) {
                ((CopyOnWriteArrayList) list2).clear();
            }
            for (IAnchorLinkUserBridge iAnchorLinkUserBridge : mLinkUsers) {
                boolean z2 = false;
                if (iAnchorLinkUserBridge.getLinkType() != 1 && iAnchorLinkUserBridge.getLinkType() != 3) {
                    z = true;
                } else {
                    z = false;
                }
                if (iAnchorLinkUserBridge.getSilenceStatus() != 0) {
                    z2 = true;
                }
                IBaseUser user = iAnchorLinkUserBridge.getUser();
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                String str = "";
                if (Intrinsics.areEqual(idString, currentUserIdStr)) {
                    if (z) {
                        i = 4;
                    } else {
                        i = 2;
                    }
                    if (z2) {
                        i2 = 3;
                    } else {
                        i2 = 2;
                    }
                    if (z) {
                        i3 = 2;
                    } else {
                        i3 = 1;
                    }
                    if (z2) {
                        i4 = 2;
                    } else {
                        i4 = 1;
                    }
                    String linkMicIdStr = iAnchorLinkUserBridge.getLinkMicIdStr();
                    if (linkMicIdStr == null) {
                        linkMicIdStr = "";
                    }
                    C315290CHk c315290CHk = new C315290CHk(linkMicIdStr, i, i2, i3, i4);
                    RtcHandler rtcHandler2 = this.LJJIIJ;
                    if (rtcHandler2 != null) {
                        rtcHandler2.d = c315290CHk;
                    }
                }
                String linkMicIdStr2 = iAnchorLinkUserBridge.getLinkMicIdStr();
                if (linkMicIdStr2 != null) {
                    str = linkMicIdStr2;
                }
                C0CI3 c0ci3 = new C0CI3(str, z, z2, 1);
                RtcHandler rtcHandler3 = this.LJJIIJ;
                if (rtcHandler3 != null && (list = rtcHandler3.c) != null) {
                    ((CopyOnWriteArrayList) list).add(c0ci3);
                }
            }
        }
    }

    public C0CHZ(LifecycleOwner lifeCycleOwner, ILinkUserInfoCenter linkUserCenter, C0CAJ linkFloatWindowListener, InterfaceC315330CHo rtcManagerForDataMerge, DataCenter dataCenter, C0C8C outerScopeProvider) {
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(linkUserCenter, "linkUserCenter");
        Intrinsics.checkNotNullParameter(linkFloatWindowListener, "linkFloatWindowListener");
        Intrinsics.checkNotNullParameter(rtcManagerForDataMerge, "rtcManagerForDataMerge");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(outerScopeProvider, "outerScopeProvider");
        this.LIZ = lifeCycleOwner;
        this.LIZIZ = linkUserCenter;
        this.LIZJ = linkFloatWindowListener;
        this.LIZLLL = rtcManagerForDataMerge;
        this.LJ = 0;
        this.LJFF = outerScopeProvider;
        BehaviorSubject<List<C0CI6>> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.LJI = behaviorSubjectCreateDefault;
        BehaviorSubject<List<ILinkPlayerInfoBridge>> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(...)");
        this.LJII = behaviorSubjectCreateDefault2;
        BehaviorSubject<C0CHQ> behaviorSubjectCreateDefault3 = BehaviorSubject.createDefault(new C0CHQ(new ArrayList(), 0L, null));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault3, "createDefault(...)");
        this.LJIIIIZZ = behaviorSubjectCreateDefault3;
        BehaviorSubject<List<LinkmicPositionItem>> behaviorSubjectCreateDefault4 = BehaviorSubject.createDefault(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault4, "createDefault(...)");
        this.LJIIIZ = behaviorSubjectCreateDefault4;
        IBaseUser currentUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        IBaseUser iBaseUserCloneFrom = currentUser.cloneFrom();
        Intrinsics.checkNotNullExpressionValue(iBaseUserCloneFrom, "cloneFrom(...)");
        BehaviorSubject<C315220CHd> behaviorSubjectCreateDefault5 = BehaviorSubject.createDefault(new C315220CHd(iBaseUserCloneFrom, 0, 0, new C315290CHk("", 0, 0, 0, 0)));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault5, "createDefault(...)");
        this.LJIIJ = behaviorSubjectCreateDefault5;
        BehaviorSubject<C0CJ3> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.LJIIJJI = behaviorSubjectCreate;
        BehaviorSubject<C662760PsN> behaviorSubjectCreateDefault6 = BehaviorSubject.createDefault(new C662760PsN(null, false));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault6, "createDefault(...)");
        this.LJIIL = behaviorSubjectCreateDefault6;
        BehaviorSubject<IVoiceLiveTheme> behaviorSubjectCreateDefault7 = BehaviorSubject.createDefault(C21248617yr.LIZLLL(IVoiceLiveTheme.class));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault7, "createDefault(...)");
        this.LJIILIIL = behaviorSubjectCreateDefault7;
        Boolean bool = Boolean.FALSE;
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault8 = BehaviorSubject.createDefault(bool);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault8, "createDefault(...)");
        this.LJIILJJIL = behaviorSubjectCreateDefault8;
        BehaviorSubject<List<ILinkPlayerInfoBridge>> behaviorSubjectCreateDefault9 = BehaviorSubject.createDefault(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault9, "createDefault(...)");
        this.LJIILL = behaviorSubjectCreateDefault9;
        BehaviorSubject<C312500C6r> behaviorSubjectCreateDefault10 = BehaviorSubject.createDefault(new C312500C6r(null, false));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault10, "createDefault(...)");
        this.LJIILLIIL = behaviorSubjectCreateDefault10;
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault11 = BehaviorSubject.createDefault(bool);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault11, "createDefault(...)");
        this.LJIIZILJ = behaviorSubjectCreateDefault11;
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault12 = BehaviorSubject.createDefault(bool);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault12, "createDefault(...)");
        this.LJIJ = behaviorSubjectCreateDefault12;
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault13 = BehaviorSubject.createDefault(bool);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault13, "createDefault(...)");
        this.LJIJI = behaviorSubjectCreateDefault13;
        BehaviorSubject<C664600PvL> behaviorSubjectCreateDefault14 = BehaviorSubject.createDefault(new C664600PvL(0, null));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault14, "createDefault(...)");
        this.LJIJJ = behaviorSubjectCreateDefault14;
        BehaviorSubject<C666160Pxr> behaviorSubjectCreateDefault15 = BehaviorSubject.createDefault(new C666160Pxr("", new ArrayList(), new ArrayList(), new ArrayList()));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault15, "createDefault(...)");
        this.LJIJJLI = behaviorSubjectCreateDefault15;
        BehaviorSubject<C315660CIv> behaviorSubjectCreateDefault16 = BehaviorSubject.createDefault(new C315660CIv(0, 0, 0, 0));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault16, "createDefault(...)");
        this.LJIL = behaviorSubjectCreateDefault16;
        BehaviorSubject<C664610PvM> behaviorSubjectCreateDefault17 = BehaviorSubject.createDefault(new C664610PvM(0));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault17, "createDefault(...)");
        this.LJJ = behaviorSubjectCreateDefault17;
        BehaviorSubject<C315250CHg> behaviorSubjectCreateDefault18 = BehaviorSubject.createDefault(new C315250CHg());
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault18, "createDefault(...)");
        this.LJJI = behaviorSubjectCreateDefault18;
        this.LJJIFFI = new CopyOnWriteArrayList<>();
        this.LJJII = new CopyOnWriteArrayList<>();
    }
}
