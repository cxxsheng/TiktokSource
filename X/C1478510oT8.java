package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0oT8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1478510oT8 extends C1449260nhx<IInteractService> implements InterfaceC956550atG {
    public C1478510oT8() {
        super(ServiceManager.LJIIJ(IInteractService.class));
    }

    @Override // X.InterfaceC956550atG
    public final Boolean chatRoomIsOpen() {
        return Boolean.valueOf(((IInteractService) this.LIZ).chatRoomIsOpen());
    }

    @Override // X.InterfaceC956550atG
    public final String getCurrentFunctionType() {
        String currentFunctionType = ((IInteractService) this.LIZ).getCurrentFunctionType();
        Intrinsics.checkNotNullExpressionValue(currentFunctionType, "withProxy(...)");
        return currentFunctionType;
    }

    @Override // X.InterfaceC956550atG
    public final int getCurrentScene() {
        return ((IInteractService) this.LIZ).getCurrentScene();
    }

    @Override // X.InterfaceC956550atG
    public final String getFunctionType2() {
        String functionType2 = ((IInteractService) this.LIZ).getFunctionType2();
        Intrinsics.checkNotNullExpressionValue(functionType2, "withProxy(...)");
        return functionType2;
    }

    @Override // X.InterfaceC956550atG
    public final String getLinkConnectionType() {
        String linkConnectionType = ((IInteractService) this.LIZ).getLinkConnectionType();
        Intrinsics.checkNotNullExpressionValue(linkConnectionType, "withProxy(...)");
        return linkConnectionType;
    }

    @Override // X.InterfaceC956550atG
    public final boolean isInLinkMicGameAnchorLinkMode() {
        return ((IInteractService) this.LIZ).isInLinkMicGameAnchorLinkMode();
    }

    @Override // X.InterfaceC956550atG
    public final C1478530oTA getAudioTalkService() {
        C0C3I audioTalkService = ((IInteractService) this.LIZ).getAudioTalkService();
        Intrinsics.checkNotNullExpressionValue(audioTalkService, "getAudioTalkService(...)");
        return new C1478530oTA(audioTalkService);
    }

    @Override // X.InterfaceC956550atG
    public final C1458150nwI getLinkUserInfoCenter() {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) this.LIZ).getLinkUserInfoCenter();
        if (linkUserInfoCenter != null) {
            return new C1458150nwI(linkUserInfoCenter);
        }
        return null;
    }

    @Override // X.InterfaceC956550atG
    public final C1478520oT9 getVideoTalkService() {
        C0C3F videoTalkService = ((IInteractService) this.LIZ).getVideoTalkService();
        Intrinsics.checkNotNullExpressionValue(videoTalkService, "getVideoTalkService(...)");
        return new C1478520oT9(videoTalkService);
    }

    @Override // X.InterfaceC956550atG
    public final C1478540oTB linkRoomFightService() {
        InterfaceC308310Bw2 interfaceC308310Bw2LinkRoomFightService = ((IInteractService) this.LIZ).linkRoomFightService();
        if (interfaceC308310Bw2LinkRoomFightService != null) {
            return new C1478540oTB(interfaceC308310Bw2LinkRoomFightService);
        }
        return null;
    }

    @Override // X.InterfaceC956550atG
    public final String changeMode2String(int i) {
        String strChangeMode2String = ((IInteractService) this.LIZ).changeMode2String(i);
        Intrinsics.checkNotNullExpressionValue(strChangeMode2String, "withProxy(...)");
        return strChangeMode2String;
    }

    @Override // X.InterfaceC956550atG
    public final boolean isMicRoomHost(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return ((IInteractService) this.LIZ).isMicRoomHost(uid);
    }

    @Override // X.InterfaceC956550atG
    public final boolean isAnonymousUser(String str) {
        long jLongValue;
        IInteractService iInteractService = (IInteractService) this.LIZ;
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        return iInteractService.isAnonymousUser(Long.valueOf(jLongValue));
    }

    @Override // X.InterfaceC956550atG
    public final void LJFF(long j, IBaseUser iBaseUser) {
        IInteractService iInteractService = (IInteractService) this.LIZ;
        if ((iBaseUser instanceof User) && iBaseUser != null) {
            iInteractService.prepareInvite(j, iBaseUser, "card");
        }
    }
}
