package com.bytedance.android.livesdk.gift.platform.core.utils;

import X.C1486800ogV;
import X.C15979067i;
import X.C1640490sgO;
import X.C1640800sgt;
import X.C1640910sh4;
import X.C1640920sh5;
import X.C1640940sh7;
import X.C1640950sh8;
import X.C1641000shD;
import X.C1641900sif;
import X.C1641980sin;
import X.C1646440spz;
import X.C1649250suW;
import X.C17AI;
import X.C21161517ko;
import X.C21248617yr;
import X.C658270Pl8;
import X.InterfaceC1458510nws;
import X.InterfaceC1486810ogW;
import X.InterfaceC15980067j;
import X.InterfaceC1605870rmY;
import X.InterfaceC1634720sX5;
import X.InterfaceC1640640sgd;
import X.InterfaceC1640900sh3;
import X.InterfaceC1640960sh9;
import X.InterfaceC1642330sjM;
import X.InterfaceC1643320skx;
import X.InterfaceC20938116ps;
import com.bytedance.android.format.revenue.scope.FormatRevenueInstanceScope;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.gift.effect.model.EffectMessage;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.scope.ScopeManager;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS157S1100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftUtilsKt {
    public static final boolean LJIILJJIL() {
        return ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin();
    }

    public static final float LJII() {
        if (((InterfaceC1640900sh3) C658270Pl8.LIZ(InterfaceC1640900sh3.class)).getMaxMusicVolume() > 0) {
            return r2.getCurrentMusicVolume() / r2.getMaxMusicVolume();
        }
        return -1.0f;
    }

    public static final InterfaceC1642330sjM LJIIIZ() {
        InterfaceC15980067j.LJJLIL.getClass();
        return (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
    }

    public static final boolean LJIILL() {
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
        if (interfaceC1640640sgd != null && interfaceC1640640sgd.Cs()) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIZILJ() {
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
        if (interfaceC1640640sgd != null && interfaceC1640640sgd.Hj()) {
            return true;
        }
        return false;
    }

    public static final boolean LJIL() {
        if (!LJIJJ()) {
            return false;
        }
        return !((Boolean) C1640800sgt.LJIILIIL.getValue(null, C1640800sgt.LIZ[12])).booleanValue();
    }

    public static final IBaseUser LIZIZ() {
        InterfaceC1458510nws interfaceC1458510nws;
        FormatRevenueInstanceScope scope;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM == null) {
            ScopeManager scopeManager = ScopeManager.LIZ;
            InterfaceC1634720sX5 interfaceC1634720sX5 = C1640940sh7.LIZ;
            if (interfaceC1634720sX5 != null && (scope = interfaceC1634720sX5.getScope()) != null) {
                scopeManager.getClass();
                interfaceC1458510nws = (InterfaceC1458510nws) ScopeManager.LJFF(scope, InterfaceC1642330sjM.class);
            } else {
                interfaceC1458510nws = null;
            }
            interfaceC1642330sjM = (InterfaceC1642330sjM) interfaceC1458510nws;
            if (interfaceC1642330sjM == null) {
                return null;
            }
        }
        IRoom room = interfaceC1642330sjM.k6();
        if (room == null) {
            return null;
        }
        return room.getOwner();
    }

    public static final IRoom LJIIIIZZ() {
        InterfaceC1458510nws interfaceC1458510nws;
        FormatRevenueInstanceScope scope;
        IRoom room;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM == null || (room = interfaceC1642330sjM.k6()) == null) {
            ScopeManager scopeManager = ScopeManager.LIZ;
            InterfaceC1634720sX5 interfaceC1634720sX5 = C1640940sh7.LIZ;
            if (interfaceC1634720sX5 != null && (scope = interfaceC1634720sX5.getScope()) != null) {
                scopeManager.getClass();
                interfaceC1458510nws = (InterfaceC1458510nws) ScopeManager.LJFF(scope, InterfaceC1642330sjM.class);
            } else {
                interfaceC1458510nws = null;
            }
            InterfaceC1642330sjM interfaceC1642330sjM2 = (InterfaceC1642330sjM) interfaceC1458510nws;
            if (interfaceC1642330sjM2 == null) {
                return null;
            }
            return interfaceC1642330sjM2.k6();
        }
        return room;
    }

    public static final boolean LJIIJJI() {
        int currentScene = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getCurrentScene();
        if (((Boolean) C1646440spz.LJIIJJI.getValue(null, C1646440spz.LIZ[10])).booleanValue()) {
            if (currentScene == 5 || currentScene == 8 || currentScene == 12) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIILLIIL() {
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
        if (interfaceC1640640sgd != null) {
            if (interfaceC1640640sgd.Cs() || interfaceC1640640sgd.ar0()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIJ() {
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
        if (interfaceC1640640sgd != null) {
            if (interfaceC1640640sgd.R70() || interfaceC1640640sgd.AE()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIJI() {
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
        if (interfaceC1640640sgd != null) {
            if (interfaceC1640640sgd.te0() || interfaceC1640640sgd.r91()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIJJ() {
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
        if (interfaceC1640640sgd != null) {
            if (interfaceC1640640sgd.QR0() || interfaceC1640640sgd.LLJJIJIIJIL()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIJJLI() {
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
        if (interfaceC1640640sgd != null) {
            if (interfaceC1640640sgd.Cs() || interfaceC1640640sgd.ar0()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJJ() {
        InterfaceC1640640sgd interfaceC1640640sgd;
        Episode episodeMa0;
        IRoomAuthStatus roomAuthStatus;
        if (!LJIILLIIL()) {
            return true;
        }
        InterfaceC1605870rmY interfaceC1605870rmYLIZ = C1640490sgO.LIZ();
        if (interfaceC1605870rmYLIZ == null || (interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LIZLLL(interfaceC1605870rmYLIZ, InterfaceC1640640sgd.class)) == null || (episodeMa0 = interfaceC1640640sgd.ma0()) == null || (roomAuthStatus = episodeMa0.getRoomAuthStatus()) == null || !roomAuthStatus.isEnableGift()) {
            return false;
        }
        C1640910sh4 c1640910sh4 = (C1640910sh4) C1646440spz.LJIJJLI.getValue(null, C1646440spz.LIZ[20]);
        if ((LJIJI() && c1640910sh4.LIZJ()) || ((LJIJ() && c1640910sh4.LIZIZ()) || (LJIIZILJ() && c1640910sh4.LIZ()))) {
            return true;
        }
        return false;
    }

    public static final IGift LJ(long j) {
        return ((InterfaceC1643320skx) C1486800ogV.LIZ(InterfaceC1643320skx.class)).h1(j, null);
    }

    public static final boolean LJIIJ(IGiftPage iGiftPage) {
        IImageModel backgroundImage;
        if (iGiftPage == null || (backgroundImage = iGiftPage.getBackgroundImage()) == null || !backgroundImage.isValid()) {
            return false;
        }
        return true;
    }

    public static final int LJIIL(boolean z) {
        if (!z || !C21161517ko.LIZ()) {
            return 0;
        }
        if (!C1641000shD.LIZIZ() && !C1641000shD.LIZJ()) {
            return 0;
        }
        return 2;
    }

    public static final IGift LJFF(EffectMessage effectMessage) {
        IGift iGiftLJ;
        if (effectMessage == null) {
            return null;
        }
        if (effectMessage.D != 1 || (iGiftLJ = effectMessage.C) == null) {
            IBaseUser iBaseUser = effectMessage.h;
            if (iBaseUser != null) {
                C1641980sin.LJ(iBaseUser);
            }
            iGiftLJ = LJ(effectMessage.l);
            if (iGiftLJ == null) {
                return GiftManagerKt.LJIIIIZZ(effectMessage.l, null);
            }
        }
        return iGiftLJ;
    }

    public static final IGift LJI(IGiftMessage iGiftMessage) {
        if (iGiftMessage == null) {
            return null;
        }
        if (iGiftMessage.getClientGiftSource() == 1 && iGiftMessage.getGift() != null) {
            return iGiftMessage.getGift();
        }
        IBaseUser toUser = iGiftMessage.getToUser();
        if (toUser != null) {
            C1641980sin.LJ(toUser);
        }
        IGift iGiftLJ = LJ(iGiftMessage.getGiftId());
        if (iGiftLJ != null) {
            return iGiftLJ;
        }
        return GiftManagerKt.LJIIIIZZ(iGiftMessage.getGiftId(), null);
    }

    public static final IGift LIZJ(IGiftMessage iGiftMessage) {
        if (iGiftMessage == null) {
            return null;
        }
        if (iGiftMessage.getClientGiftSource() == 1 && iGiftMessage.getGift() != null) {
            if (C1640950sh8.LIZ) {
                return iGiftMessage.getGift();
            }
            IBaseUser toUser = iGiftMessage.getToUser();
            if (toUser != null) {
                C1641980sin.LJ(toUser);
            }
            if (LJ(iGiftMessage.getGiftId()) != null || GiftManagerKt.LJIIIIZZ(iGiftMessage.getGiftId(), null) != null) {
                iGiftMessage.getGift();
            }
            return iGiftMessage.getGift();
        }
        IBaseUser toUser2 = iGiftMessage.getToUser();
        if (toUser2 != null) {
            C1641980sin.LJ(toUser2);
        }
        IGift iGiftLJ = LJ(iGiftMessage.getGiftId());
        if (iGiftLJ != null) {
            return iGiftLJ;
        }
        return GiftManagerKt.LJIIIIZZ(iGiftMessage.getGiftId(), null);
    }

    public static final int LIZLLL(ReceiverType currentReceiverType) {
        IBaseUser iBaseUser;
        Intrinsics.checkNotNullParameter(currentReceiverType, "currentReceiverType");
        C1649250suW c1649250suWLIZJ = C1641900sif.LIZJ();
        if (c1649250suWLIZJ == null || (iBaseUser = c1649250suWLIZJ.h) == null) {
            iBaseUser = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
        }
        if (C1641980sin.LJIIL(iBaseUser)) {
            return 4;
        }
        if (LJIJI()) {
            return 16;
        }
        if (LJIJ()) {
            return 32;
        }
        if (LJIIZILJ()) {
            return 64;
        }
        if (currentReceiverType == ReceiverType.AllMic) {
            return 512;
        }
        if (currentReceiverType == ReceiverType.Audience) {
            return 1024;
        }
        if (currentReceiverType == ReceiverType.GroupLive) {
            return 128;
        }
        return 1;
    }

    public static final boolean LJIILIIL(boolean z, C1640920sh5 c1640920sh5) {
        if (LJIIL(z) == 2 && LJIILJJIL()) {
            if (c1640920sh5 != null) {
                if (c1640920sh5.LIZIZ != null && c1640920sh5.LIZ) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static final Disposable LIZ(String eventName, Function1<? super InterfaceC1640960sh9, Unit> executable) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(executable, "executable");
        Disposable disposableLJII = RxUtilKt.LJII(RxUtilKt.LJ(((C17AI) C1486800ogV.LIZ(C17AI.class)).JP0(eventName)), new ALambdaS157S1100000_32(eventName, (String) executable, (Function1<? super InterfaceC1640960sh9, Unit>) 7));
        Intrinsics.checkNotNullExpressionValue(disposableLJII, "subscribeOnErrorNoOp(...)");
        return disposableLJII;
    }
}
