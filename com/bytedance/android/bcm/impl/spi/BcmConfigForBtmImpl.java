package com.bytedance.android.bcm.impl.spi;

import X.C2303031EyY;
import X.InterfaceC2303191Eyo;
import com.bytedance.android.bcm.impl.BcmRecorder;
import com.bytedance.android.bcm.impl.BcmServiceImpl;
import com.bytedance.android.bcm.impl.chain.BcmChainEventParamAppender;
import com.bytedance.android.btm.impl.provider.IBtmConfigFromBcm;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes47.dex */
public final class BcmConfigForBtmImpl implements IBtmConfigFromBcm {
    public static final BcmConfigForBtmImpl LIZ = new BcmConfigForBtmImpl();

    public static BcmConfigForBtmImpl LJIIIZ() {
        return new BcmConfigForBtmImpl();
    }

    @Override // com.bytedance.android.btm.impl.provider.IBtmConfigFromBcm
    public final BcmServiceImpl LIZ() {
        return BcmServiceImpl.INSTANCE;
    }

    @Override // com.bytedance.android.btm.impl.provider.IBtmConfigFromBcm
    public final void LIZIZ() {
        boolean z = BcmRecorder.LIZ;
    }

    @Override // com.bytedance.android.btm.impl.provider.IBtmConfigFromBcm
    public final void LIZLLL() {
        boolean z = BcmRecorder.LIZ;
    }

    @Override // com.bytedance.android.btm.impl.provider.IBtmConfigFromBcm
    public final void LJI() {
    }

    @Override // com.bytedance.android.btm.impl.provider.IBtmConfigFromBcm
    public final C2303031EyY LJ() {
        return new C2303031EyY();
    }

    @Override // com.bytedance.android.btm.impl.provider.IBtmConfigFromBcm
    public final BcmConfigForBtmImpl$getChainRecordCallback$1 LJFF() {
        return new BcmConfigForBtmImpl$getChainRecordCallback$1();
    }

    @Override // com.bytedance.android.btm.impl.provider.IBtmConfigFromBcm
    public final BcmConfigForBtmImpl$getEnterPageCallback$1 LJII() {
        return new BcmConfigForBtmImpl$getEnterPageCallback$1();
    }

    @Override // com.bytedance.android.btm.impl.provider.IBtmConfigFromBcm
    public final BcmConfigForBtmImpl$getPageShowCallback$1 LJIIIIZZ() {
        return new BcmConfigForBtmImpl$getPageShowCallback$1();
    }

    @Override // com.bytedance.android.btm.impl.provider.IBtmConfigFromBcm
    public final CopyOnWriteArrayList<InterfaceC2303191Eyo> LIZJ() {
        CopyOnWriteArrayList<InterfaceC2303191Eyo> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList.add(BcmRecorder.LJ);
        copyOnWriteArrayList.add(new BcmChainEventParamAppender());
        return copyOnWriteArrayList;
    }
}
