package X;

import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Qj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1647406Qj implements InterfaceC1960407fL {
    public final WeakReference<InterfaceC639450Ovs> LIZ;

    @Override // X.InterfaceC1960407fL
    public final void startAudioCapture() {
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ.get();
        if (interfaceC639450Ovs != null) {
            if (!HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs)) {
                Object[] objArr = {"vslive start record"};
                if (!HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                    extraInfo.setHashTokenValue(-1678078917);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200012, "com/bytedance/android/live/pushstream/ILiveStream", "startAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450Ovs.LJJJJL("vslive start record");
        }
    }

    @Override // X.InterfaceC1960407fL
    public final void stopAudioCapture() {
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ.get();
        if (interfaceC639450Ovs != null) {
            if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs)) {
                Object[] objArr = {"vslive stop record"};
                if (!HeliosOptimize.shouldSkip(9200013, interfaceC639450Ovs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                    extraInfo.setHashTokenValue(-910336037);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200013, "com/bytedance/android/live/pushstream/ILiveStream", "stopAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450Ovs.LJJJJLI("vslive stop record");
        }
    }

    public C1647406Qj(WeakReference<InterfaceC639450Ovs> liveStream) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        this.LIZ = liveStream;
    }
}
