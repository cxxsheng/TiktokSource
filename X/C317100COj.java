package X;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0COj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C317100COj implements InterfaceC20905216kZ, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC20905216kZ
    public final C317130COm UQ0() {
        return new C317130COm();
    }

    @Override // X.InterfaceC20905216kZ
    public final void hideInteractDialog() {
        LIZ().hideInteractDialog();
    }

    @Override // X.InterfaceC20905216kZ
    public final void resetLinkData() {
        LIZ().resetLinkData();
    }

    @Override // X.InterfaceC20905216kZ
    public final void tryLoadPkAudienceWidget() {
        LIZ().tryLoadPkAudienceWidget();
    }

    @Override // X.InterfaceC20905216kZ
    public final void tryUnLoadPkAudienceWidget() {
        LIZ().tryUnLoadPkAudienceWidget();
    }

    public static IPkAudienceLinkOutService LIZ() {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IPkAudienceLinkOutService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        return (IPkAudienceLinkOutService) iServiceLJIIJ;
    }

    @Override // X.InterfaceC20905216kZ
    public final String getGuestAnchorLinkMicId() {
        return LIZ().getGuestAnchorLinkMicId();
    }

    @Override // X.InterfaceC20905216kZ
    public final String getSelfAnchorLinkMicId() {
        return LIZ().getSelfAnchorLinkMicId();
    }

    @Override // X.InterfaceC20905216kZ
    public final boolean isInSelfAnchorLink() {
        return LIZ().isInSelfAnchorLink();
    }

    @Override // X.InterfaceC20905216kZ
    public final void leaveChannel() {
        LIZ().disconnect("force");
    }

    @Override // X.InterfaceC20905216kZ
    public final int LLILLIZIL() {
        InterfaceC317180COr pkLinkUserInfoCenter = LIZ().getPkLinkUserInfoCenter();
        if (pkLinkUserInfoCenter != null) {
            return pkLinkUserInfoCenter.LIZJ();
        }
        return 0;
    }

    @Override // X.InterfaceC20905216kZ
    public final C14R4 getPkAudienceLogData() {
        C317110COk pkAudienceLogData = LIZ().getPkAudienceLogData();
        if (pkAudienceLogData != null) {
            boolean z = pkAudienceLogData.LIZ;
            return new C14R4(pkAudienceLogData.LIZIZ, pkAudienceLogData.LIZJ, z, pkAudienceLogData.LJ, pkAudienceLogData.LIZLLL);
        }
        return null;
    }

    @Override // X.InterfaceC20905216kZ
    public final List<ILinkPlayerInfoBridge> G30(boolean z) {
        return LIZ().getSelfOnlineUserList(z);
    }

    @Override // X.InterfaceC20905216kZ
    public final void markSwitchToMulti(boolean z) {
        LIZ().markSwitchToMulti(true);
    }

    @Override // X.InterfaceC20905216kZ
    public final Disposable registerOnlineListChange(Function1<? super List<? extends ILinkPlayerInfoBridge>, Unit> onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        return LIZ().registerOnlineListChange(onChange);
    }

    @Override // X.InterfaceC20905216kZ
    public final void registerPkGuestLynxDataObserver(Observer<String> newObserver) {
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        LIZ().registerPkGuestLynxDataObserver(newObserver);
    }

    @Override // X.InterfaceC20905216kZ
    public final boolean sd0(String str) {
        return LIZ().isNotSelfGuestByIId(str);
    }

    @Override // X.InterfaceC20905216kZ
    public final void unRegisterPkGuestLynxDataObserver(Observer<String> newObserver) {
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        LIZ().unRegisterPkGuestLynxDataObserver(newObserver);
    }

    @Override // X.InterfaceC20905216kZ
    public final C20938216pt DD0(String interactId) {
        ILinkPlayerInfoBridge guestInfo;
        int i;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        InterfaceC317180COr pkLinkUserInfoCenter = LIZ().getPkLinkUserInfoCenter();
        if (pkLinkUserInfoCenter != null && (guestInfo = pkLinkUserInfoCenter.getGuestInfo("0", interactId)) != null) {
            boolean zIsNotSelfGuestByIId = LIZ().isNotSelfGuestByIId(interactId);
            boolean zIsSelfGuestByIId = LIZ().isSelfGuestByIId(interactId);
            if (zIsNotSelfGuestByIId || zIsSelfGuestByIId) {
                int userPositionFlex = guestInfo.getUserPositionFlex();
                if (zIsNotSelfGuestByIId) {
                    i = userPositionFlex + 1;
                } else {
                    i = userPositionFlex - 1;
                }
                boolean zIsBackground = guestInfo.isBackground();
                int linkType = guestInfo.getLinkType();
                int silenceStatus = guestInfo.getSilenceStatus();
                String interactId2 = guestInfo.getInteractId();
                if (interactId2 == null) {
                    interactId2 = "";
                }
                return new C20938216pt(zIsSelfGuestByIId, zIsNotSelfGuestByIId, i, zIsBackground, linkType, silenceStatus, interactId2, guestInfo.getLinkRoomId());
            }
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC20905216kZ
    public final C20938216pt bA(String userId) {
        ILinkPlayerInfoBridge guestInfo;
        int i;
        Intrinsics.checkNotNullParameter(userId, "userId");
        InterfaceC317180COr pkLinkUserInfoCenter = LIZ().getPkLinkUserInfoCenter();
        if (pkLinkUserInfoCenter != null && (guestInfo = pkLinkUserInfoCenter.getGuestInfo(userId, null)) != null) {
            boolean zIsNotSelfGuestByUid = LIZ().isNotSelfGuestByUid(userId);
            boolean zIsSelfGuestByUid = LIZ().isSelfGuestByUid(userId);
            if (zIsNotSelfGuestByUid || zIsSelfGuestByUid) {
                int userPositionFlex = guestInfo.getUserPositionFlex();
                if (zIsNotSelfGuestByUid) {
                    i = userPositionFlex + 1;
                } else {
                    i = userPositionFlex - 1;
                }
                boolean zIsBackground = guestInfo.isBackground();
                int linkType = guestInfo.getLinkType();
                int silenceStatus = guestInfo.getSilenceStatus();
                String interactId = guestInfo.getInteractId();
                if (interactId == null) {
                    interactId = "";
                }
                return new C20938216pt(zIsSelfGuestByUid, zIsNotSelfGuestByUid, i, zIsBackground, linkType, silenceStatus, interactId, guestInfo.getLinkRoomId());
            }
        }
        return null;
    }
}
