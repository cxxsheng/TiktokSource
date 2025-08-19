package com.bytedance.android.livesdk.gift.platform.business.tray2;

import X.C1638450sd6;
import X.C1638520sdD;
import X.C1638530sdE;
import X.C1638550sdG;
import X.C21248617yr;
import X.InterfaceC1638510sdC;
import X.InterfaceC1638630sdO;
import android.content.res.Resources;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.message.model.IAssetMessage;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class VSGiftMessageManager {
    public static final Lazy<VSGiftMessageManager> LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS330S0000000_32.get$arr$(158));
    public InterfaceC1638510sdC LIZ;
    public InterfaceC1638510sdC LIZIZ;
    public final ArrayList<NormalGiftMessage> LIZJ = new ArrayList<>();
    public final C1638550sdG LIZLLL = new C1638550sdG();

    public final void LIZIZ(NormalGiftMessage normalGiftMessage) {
        normalGiftMessage.h = System.currentTimeMillis();
        if (this.LIZJ.isEmpty()) {
            this.LIZJ.add(normalGiftMessage);
            return;
        }
        int i = 0;
        if (normalGiftMessage.f6520t instanceof IAssetMessage) {
            int size = this.LIZJ.size();
            while (i < size) {
                NormalGiftMessage normalGiftMessage2 = this.LIZJ.get(i);
                Intrinsics.checkNotNullExpressionValue(normalGiftMessage2, "get(...)");
                NormalGiftMessage normalGiftMessage3 = normalGiftMessage2;
                if (!(normalGiftMessage3.f6520t instanceof IAssetMessage) && !(normalGiftMessage3 instanceof C1638520sdD)) {
                    this.LIZJ.add(i, normalGiftMessage);
                    return;
                }
                i++;
            }
            this.LIZJ.add(normalGiftMessage);
            return;
        }
        if (normalGiftMessage.v) {
            int size2 = this.LIZJ.size();
            while (i < size2) {
                NormalGiftMessage normalGiftMessage4 = this.LIZJ.get(i);
                Intrinsics.checkNotNullExpressionValue(normalGiftMessage4, "get(...)");
                NormalGiftMessage normalGiftMessage5 = normalGiftMessage4;
                if (!(normalGiftMessage5.f6520t instanceof IAssetMessage) && !(normalGiftMessage5 instanceof C1638520sdD)) {
                    if (normalGiftMessage5.v) {
                        if (!C1638450sd6.LIZ(normalGiftMessage5, normalGiftMessage) && normalGiftMessage.g > normalGiftMessage5.g) {
                            this.LIZJ.add(i, normalGiftMessage);
                            return;
                        }
                    } else {
                        this.LIZJ.add(i, normalGiftMessage);
                        return;
                    }
                }
                i++;
            }
            this.LIZJ.add(normalGiftMessage);
            return;
        }
        int size3 = this.LIZJ.size();
        while (i < size3) {
            NormalGiftMessage normalGiftMessage6 = this.LIZJ.get(i);
            Intrinsics.checkNotNullExpressionValue(normalGiftMessage6, "get(...)");
            NormalGiftMessage normalGiftMessage7 = normalGiftMessage6;
            if (!(normalGiftMessage7.f6520t instanceof IAssetMessage) && !normalGiftMessage7.v && !(normalGiftMessage7 instanceof C1638520sdD) && normalGiftMessage.g > normalGiftMessage7.g) {
                this.LIZJ.add(i, normalGiftMessage);
                return;
            }
            i++;
        }
        this.LIZJ.add(normalGiftMessage);
    }

    public final void LIZJ(int i) {
        InterfaceC1638510sdC interfaceC1638510sdC;
        if (this.LIZJ.size() > 0) {
            NormalGiftMessage normalGiftMessage = this.LIZJ.get(0);
            Intrinsics.checkNotNull(normalGiftMessage);
            NormalGiftMessage normalGiftMessage2 = null;
            if (normalGiftMessage instanceof C1638520sdD) {
                if (i == 2 && (interfaceC1638510sdC = this.LIZ) != null && interfaceC1638510sdC.Ba(normalGiftMessage)) {
                    if (this.LIZJ.size() > 0 && this.LIZJ.get(0).equals(normalGiftMessage)) {
                        this.LIZJ.remove(0);
                        LIZJ(0);
                        return;
                    }
                } else {
                    return;
                }
            } else if (normalGiftMessage instanceof C1638530sdE) {
                InterfaceC1638510sdC interfaceC1638510sdC2 = this.LIZ;
                if (interfaceC1638510sdC2 != null && interfaceC1638510sdC2.Ba(normalGiftMessage)) {
                    InterfaceC1638510sdC interfaceC1638510sdC3 = this.LIZIZ;
                    if (interfaceC1638510sdC3 != null && interfaceC1638510sdC3.Ba(normalGiftMessage)) {
                        final long j = normalGiftMessage.a;
                        final long j2 = normalGiftMessage.b;
                        normalGiftMessage2 = new NormalGiftMessage(j, j2) { // from class: X.0sdD
                        };
                    } else {
                        if (this.LIZJ.size() <= 0) {
                            return;
                        }
                        this.LIZJ.remove(0);
                        LIZJ(0);
                        return;
                    }
                } else {
                    return;
                }
            } else {
                InterfaceC1638510sdC interfaceC1638510sdC4 = this.LIZ;
                if (interfaceC1638510sdC4 == null || !interfaceC1638510sdC4.Ba(normalGiftMessage)) {
                    return;
                }
            }
            if (this.LIZJ.size() > 0) {
                this.LIZJ.remove(0);
                if (normalGiftMessage2 != null) {
                    this.LIZJ.add(0, normalGiftMessage2);
                }
            }
        }
    }

    public final void LIZ(InterfaceC1638630sdO msg, IBaseUser iBaseUser) throws Resources.NotFoundException {
        boolean z;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg instanceof IGiftMessage) {
            IGiftMessage iGiftMessage = (IGiftMessage) msg;
            if (iGiftMessage.getGift() == null) {
                IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(iGiftMessage.getGiftId(), null);
                if (iGiftLJIIIIZZ == null) {
                    return;
                } else {
                    iGiftMessage.setGift(iGiftLJIIIIZZ);
                }
            }
            if (iGiftMessage.isBannedInTray()) {
                return;
            }
            C1638550sdG c1638550sdG = this.LIZLLL;
            ILiteGiftProtocol gift = iGiftMessage.getGift();
            if (gift == null) {
                gift = (ILiteGiftProtocol) ((FlexModel) C21248617yr.LIZLLL(IGift.class));
            }
            IGift gift2 = iGiftMessage.getGift();
            if (gift2 != null && gift2.getType() == 2) {
                z = true;
            } else {
                z = false;
            }
            NormalGiftMessage normalGiftMessageLIZ = c1638550sdG.LIZ(iGiftMessage, gift, iBaseUser, !z);
            Intrinsics.checkNotNullExpressionValue(normalGiftMessageLIZ, "convert2NormalMessage(...)");
            LIZIZ(normalGiftMessageLIZ);
        } else if (msg instanceof IAssetMessage) {
            this.LIZLLL.getClass();
            C1638530sdE c1638530sdELIZIZ = C1638550sdG.LIZIZ((IAssetMessage) msg, iBaseUser);
            Intrinsics.checkNotNullExpressionValue(c1638530sdELIZIZ, "convert2TrayMessage(...)");
            LIZIZ(c1638530sdELIZIZ);
        }
        LIZJ(0);
    }
}
