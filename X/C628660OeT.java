package X;

import com.ss.avframework.livestreamv2.control.IVideoCapturerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;

/* renamed from: X.0OeT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C628660OeT implements InterfaceC637670Ot0 {
    public final InterfaceC629280OfT LIZ;
    public final LiveCore LIZIZ;

    @Override // X.InterfaceC637670Ot0
    public final C629190OfK LIZ() {
        IVideoCapturerControl videoCapturerControl;
        IVideoCapturerControl.Range exposureCompensationRange;
        InterfaceC629280OfT interfaceC629280OfT = this.LIZ;
        if (interfaceC629280OfT != null) {
            C628520OeF c628520OeFLIZ = interfaceC629280OfT.LIZ();
            if (c628520OeFLIZ != null) {
                return c628520OeFLIZ.LIZ();
            }
            return null;
        }
        LiveCore liveCore = this.LIZIZ;
        if (liveCore != null && (videoCapturerControl = liveCore.getVideoCapturerControl()) != null && (exposureCompensationRange = videoCapturerControl.getExposureCompensationRange()) != null) {
            C629190OfK c629190OfK = new C629190OfK();
            c629190OfK.LIZ = (int) exposureCompensationRange.max;
            c629190OfK.LIZJ = (int) exposureCompensationRange.min;
            return c629190OfK;
        }
        return null;
    }

    public final void LIZIZ(int i) {
        C628520OeF c628520OeFLIZ;
        InterfaceC629280OfT interfaceC629280OfT = this.LIZ;
        if (interfaceC629280OfT != null && (c628520OeFLIZ = interfaceC629280OfT.LIZ()) != null) {
            c628520OeFLIZ.LLF(i);
        }
    }

    @Override // X.InterfaceC637670Ot0
    public final int setExposureCompensation(float f) {
        IVideoCapturerControl videoCapturerControl;
        Integer numValueOf;
        InterfaceC629280OfT interfaceC629280OfT = this.LIZ;
        if (interfaceC629280OfT != null) {
            C628520OeF c628520OeFLIZ = interfaceC629280OfT.LIZ();
            if (c628520OeFLIZ != null) {
                numValueOf = Integer.valueOf(c628520OeFLIZ.setExposureCompensation(f));
            } else {
                return -1;
            }
        } else {
            LiveCore liveCore = this.LIZIZ;
            if (liveCore != null && (videoCapturerControl = liveCore.getVideoCapturerControl()) != null) {
                numValueOf = Integer.valueOf(videoCapturerControl.setExposureCompensation(f));
            } else {
                return -1;
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return -1;
    }

    public C628660OeT(InterfaceC629280OfT interfaceC629280OfT, LiveCore liveCore) {
        this.LIZ = interfaceC629280OfT;
        this.LIZIZ = liveCore;
    }

    @Override // X.InterfaceC637670Ot0
    public final int setFocusAreas(int i, int i2, int i3, int i4) {
        IVideoCapturerControl videoCapturerControl;
        Integer numValueOf;
        InterfaceC629280OfT interfaceC629280OfT = this.LIZ;
        if (interfaceC629280OfT != null) {
            C628520OeF c628520OeFLIZ = interfaceC629280OfT.LIZ();
            if (c628520OeFLIZ != null) {
                numValueOf = Integer.valueOf(c628520OeFLIZ.setFocusAreas(i, i2, i3, i4));
            } else {
                return -1;
            }
        } else {
            LiveCore liveCore = this.LIZIZ;
            if (liveCore != null && (videoCapturerControl = liveCore.getVideoCapturerControl()) != null) {
                numValueOf = Integer.valueOf(videoCapturerControl.setFocusAreas(i, i2, i3, i4));
            } else {
                return -1;
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return -1;
    }
}
