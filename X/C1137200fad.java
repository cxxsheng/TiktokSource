package X;

import com.bytedance.ug.sdk.luckybird.atomicservice.ILuckyAtomicService;
import java.util.EnumMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137200fad {
    public final EnumMap<ILuckyAtomicService.ServiceName, ILuckyAtomicService> LIZ;

    public C1137200fad() {
        C1137210fae luckyContext = C1137210fae.LIZ;
        Intrinsics.checkNotNullParameter(luckyContext, "luckyContext");
        this.LIZ = new EnumMap<>(ILuckyAtomicService.ServiceName.class);
    }

    public final InterfaceC1137250fai LIZ() {
        InterfaceC1137250fai interfaceC1137250fai;
        synchronized (this.LIZ) {
            ILuckyAtomicService iLuckyAtomicService = this.LIZ.get(ILuckyAtomicService.ServiceName.PAGE_SCENE);
            if (iLuckyAtomicService instanceof InterfaceC1137250fai) {
                interfaceC1137250fai = (InterfaceC1137250fai) iLuckyAtomicService;
            } else {
                interfaceC1137250fai = null;
            }
        }
        return interfaceC1137250fai;
    }

    public final InterfaceC782870Ugc LIZIZ() {
        InterfaceC782870Ugc interfaceC782870Ugc;
        synchronized (this.LIZ) {
            ILuckyAtomicService iLuckyAtomicService = this.LIZ.get(ILuckyAtomicService.ServiceName.USER_STATE);
            if (iLuckyAtomicService instanceof InterfaceC782870Ugc) {
                interfaceC782870Ugc = (InterfaceC782870Ugc) iLuckyAtomicService;
            } else {
                interfaceC782870Ugc = null;
            }
        }
        return interfaceC782870Ugc;
    }

    public final InterfaceC1136370fZI LIZJ() {
        InterfaceC1136370fZI interfaceC1136370fZI;
        synchronized (this.LIZ) {
            ILuckyAtomicService iLuckyAtomicService = this.LIZ.get(ILuckyAtomicService.ServiceName.VIDEO_PLAY);
            if (iLuckyAtomicService instanceof InterfaceC1136370fZI) {
                interfaceC1136370fZI = (InterfaceC1136370fZI) iLuckyAtomicService;
            } else {
                interfaceC1136370fZI = null;
            }
        }
        return interfaceC1136370fZI;
    }

    public final <T extends ILuckyAtomicService> void LIZLLL(T service) {
        Intrinsics.checkNotNullParameter(service, "service");
        synchronized (this.LIZ) {
            this.LIZ.put((EnumMap<ILuckyAtomicService.ServiceName, ILuckyAtomicService>) service.getName(), (ILuckyAtomicService.ServiceName) service);
        }
    }
}
