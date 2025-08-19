package X;

import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.ss.avframework.livestreamv2.core.LiveCore;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CL3, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CL3 {
    public InterfaceC639450Ovs LIZ;
    public LiveCore LIZIZ;

    public static boolean LIZJ() {
        return ((Boolean) C0Q6W.LJJIIZI.getValue(null, C0Q6W.LIZ[29])).booleanValue();
    }

    public final LiveCore.Builder LIZIZ() {
        if (LIZJ()) {
            InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
            if (interfaceC639450Ovs != null) {
                return interfaceC639450Ovs.L();
            }
            return null;
        }
        LiveCore liveCore = this.LIZIZ;
        if (liveCore != null) {
            return liveCore.getBuilder();
        }
        return null;
    }

    public final void LJ() {
        if (LIZJ()) {
            InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
            if (interfaceC639450Ovs != null) {
                interfaceC639450Ovs.e0();
                return;
            }
            return;
        }
        LiveCore liveCore = this.LIZIZ;
        if (liveCore == null) {
            return;
        }
        liveCore.resetSdkParams();
    }

    public final boolean LIZLLL() {
        Boolean boolValueOf;
        if (LIZJ()) {
            InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
            if (interfaceC639450Ovs == null) {
                return false;
            }
            boolValueOf = Boolean.valueOf(interfaceC639450Ovs.d());
        } else {
            LiveCore liveCore = this.LIZIZ;
            if (liveCore == null) {
                return false;
            }
            boolValueOf = Boolean.valueOf(liveCore.isEnableMixer(false));
        }
        if (boolValueOf == null) {
            return false;
        }
        return boolValueOf.booleanValue();
    }

    public final void LIZ(boolean z) {
        if (LIZJ()) {
            InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
            if (interfaceC639450Ovs != null) {
                interfaceC639450Ovs.e(z);
                return;
            }
            return;
        }
        LiveCore liveCore = this.LIZIZ;
        if (liveCore == null) {
            return;
        }
        liveCore.enableMixer(false, z);
    }

    public final void LJI(boolean z) {
        if (LIZJ()) {
            InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
            if (interfaceC639450Ovs != null) {
                interfaceC639450Ovs.j(z);
                return;
            }
            return;
        }
        LiveCore liveCore = this.LIZIZ;
        if (liveCore == null) {
            return;
        }
        liveCore.setDisplayPlanarRender(z);
    }

    public final void LJFF(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (LIZJ()) {
            InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
            if (interfaceC639450Ovs != null) {
                if (!HeliosOptimize.shouldSkip(9200015, interfaceC639450Ovs)) {
                    Object[] objArr = {Boolean.valueOf(z), reason};
                    if (!HeliosOptimize.shouldSkip(9200015, interfaceC639450Ovs, objArr)) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(ZLjava/lang/String;)V");
                        extraInfo.setHashTokenValue(1595179340);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(9200015, "com/bytedance/android/live/pushstream/ILiveStream", "setAudioMuteRaw", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        }
                    }
                }
                interfaceC639450Ovs.x(reason, z);
                return;
            }
            return;
        }
        LiveCore liveCore = this.LIZIZ;
        if (liveCore == null) {
            return;
        }
        if (!HeliosOptimize.shouldSkip(9200025, liveCore)) {
            Object[] objArr2 = {Boolean.valueOf(z)};
            if (!HeliosOptimize.shouldSkip(9200025, liveCore, objArr2)) {
                HeliosApiHook heliosApiHook2 = new HeliosApiHook();
                ExtraInfo extraInfo2 = new ExtraInfo(false, "(Z)V");
                extraInfo2.setHashTokenValue(1595179340);
                extraInfo2.psm = 0;
                if (heliosApiHook2.preInvoke(9200025, "com/ss/avframework/livestreamv2/core/LiveCore", "setAudioMute", liveCore, objArr2, "void", extraInfo2).isIntercept()) {
                    return;
                }
            }
        }
        liveCore.setAudioMute(z);
    }
}
