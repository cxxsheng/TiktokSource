package X;

import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.ss.avframework.livestreamv2.core.LiveCore;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OrY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C636770OrY implements InterfaceC20993116yk, InterfaceC636780OrZ {
    public final InterfaceC639450Ovs a;

    @Override // X.InterfaceC20993116yk
    public InterfaceC636780OrZ LLIIIZ() {
        return this;
    }

    @Override // X.InterfaceC20993116yk, X.InterfaceC406280Fpf
    public InterfaceC639450Ovs LIZIZ() {
        return this.a;
    }

    @Override // X.InterfaceC20993116yk
    public void LJIILJJIL() {
        LIZIZ().LJIILJJIL();
    }

    @Override // X.InterfaceC636780OrZ
    public void LJLJL() {
        LIZIZ().LJLJL();
    }

    @Override // X.InterfaceC20993116yk
    public boolean k() {
        return LIZIZ().k();
    }

    @Override // X.InterfaceC20993116yk
    public InterfaceC20989816yD getLiveCore() {
        LiveCore liveCore = LIZIZ().getLiveCore();
        if (liveCore != null) {
            return new C630860Oi1(liveCore);
        }
        return null;
    }

    public C636770OrY(InterfaceC639450Ovs real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }

    @Override // X.InterfaceC20993116yk
    public void LJJJJLI(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        InterfaceC639450Ovs interfaceC639450OvsLIZIZ = LIZIZ();
        if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450OvsLIZIZ)) {
            Object[] objArr = {reason};
            if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450OvsLIZIZ, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                extraInfo.setHashTokenValue(916749402);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(9200013, "com/bytedance/android/live/pushstream/ILiveStream", "stopAudioCapture", interfaceC639450OvsLIZIZ, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        interfaceC639450OvsLIZIZ.LJJJJLI(reason);
    }
}
