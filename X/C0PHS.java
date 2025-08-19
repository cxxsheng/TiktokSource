package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame;
import com.ss.avframework.livestreamv2.core.LiveCore;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PHS, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PHS {
    public final C0PHR LIZ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0PHR, X.0PMj] */
    public C0PHS() {
        ?? r1 = new AbstractC647820PMj<InterfaceC644720PAl>() { // from class: X.0PHR
            @Override // X.AbstractC647820PMj
            public final InterfaceC644720PAl LIZIZ(InterfaceC644720PAl frame) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                return frame;
            }
        };
        this.LIZ = r1;
        r1.LIZ = new AbstractC647820PMj<InterfaceC644720PAl>() { // from class: X.0PBZ
            public final String LIZIZ = "kColorSpaceYCbCrBT601LimitedRange";
            public final String LIZJ = "kColorSpaceYCbCrBT601FullRange";
            public final String LIZLLL = "kColorSpaceYCbCrBT709LimitedRange";
            public final String LJ = "kColorSpaceYCbCrBT709FullRange";

            @Override // X.AbstractC647820PMj
            public final void LIZJ() {
            }

            @Override // X.AbstractC647820PMj
            public final InterfaceC644720PAl LIZIZ(InterfaceC644720PAl interfaceC644720PAl) {
                InterfaceC271200AdH commonService;
                InterfaceC639450Ovs liveStream;
                boolean zBooleanValue;
                LiveCore liveCore;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1;
                InterfaceC644720PAl frame = interfaceC644720PAl;
                Intrinsics.checkNotNullParameter(frame, "frame");
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService != null && (commonService = iInteractService.getCommonService()) != null && (liveStream = commonService.getLiveStream()) != null) {
                    C0PN5.G.getClass();
                    C0PN5 c0pn5LIZ = C645310PCs.LIZ();
                    int i = 0;
                    if (c0pn5LIZ != null && (interfaceC1162204ZtLl1 = c0pn5LIZ.ll1()) != null) {
                        zBooleanValue = interfaceC1162204ZtLl1.getValue().booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    if (C307660Buz.LIZLLL() && zBooleanValue) {
                        IByteRtcVideoFrame iByteRtcVideoFrameLIZ = frame.LIZ();
                        if (C644700PAj.LIZIZ(iByteRtcVideoFrameLIZ)) {
                            if (iByteRtcVideoFrameLIZ.getTextureId() > 0 && (liveCore = liveStream.getLiveCore()) != null) {
                                liveCore.pushVideoFrame(iByteRtcVideoFrameLIZ.getTextureId(), C644700PAj.LIZJ(iByteRtcVideoFrameLIZ), iByteRtcVideoFrameLIZ.getWidth(), iByteRtcVideoFrameLIZ.getHeight(), iByteRtcVideoFrameLIZ.getRotation(), iByteRtcVideoFrameLIZ.getTextureMatrix(), iByteRtcVideoFrameLIZ.getTimestampUs());
                            }
                        } else {
                            String colorSpace = frame.LIZ().getColorSpace();
                            if (!Intrinsics.areEqual(colorSpace, this.LIZIZ) && !Intrinsics.areEqual(colorSpace, this.LIZLLL)) {
                                if (!Intrinsics.areEqual(colorSpace, this.LIZJ)) {
                                    Intrinsics.areEqual(colorSpace, this.LJ);
                                }
                            } else {
                                i = 1;
                            }
                            LiveCore liveCore2 = liveStream.getLiveCore();
                            if (liveCore2 != null) {
                                liveCore2.pushVideoFrame(frame.LIZIZ(), iByteRtcVideoFrameLIZ.getWidth(), iByteRtcVideoFrameLIZ.getHeight(), i, iByteRtcVideoFrameLIZ.getTimestampUs());
                                return frame;
                            }
                        }
                    }
                }
                return frame;
            }
        };
    }
}
