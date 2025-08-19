package X;

import android.hardware.HardwareBuffer;
import com.bytedance.android.livesdkapi.view.IRenderView;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZY7, reason: invalid class name */
/* loaded from: classes16.dex */
public class C0ZY7 implements InterfaceC905580ZXt {
    @Override // X.InterfaceC905580ZXt
    public void LIZ() {
    }

    @Override // X.InterfaceC905580ZXt
    public void LIZIZ(Pair<Integer, Integer> size) {
        Intrinsics.checkNotNullParameter(size, "size");
    }

    @Override // X.InterfaceC905580ZXt
    public void LIZJ(HardwareBuffer hardwareBuffer, int[] roi, int i) {
        Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
        Intrinsics.checkNotNullParameter(roi, "roi");
    }

    @Override // X.InterfaceC905580ZXt
    public void LJ() {
    }

    @Override // X.InterfaceC905580ZXt
    public void LJFF() {
    }

    @Override // X.InterfaceC905580ZXt
    public void LJII() {
    }

    @Override // X.InterfaceC905580ZXt
    public void LJIIJ(IRenderView iRenderView) {
    }

    @Override // X.InterfaceC905580ZXt
    public void onFirstFrame() {
    }

    @Override // X.InterfaceC905580ZXt
    public String onMuteIssueWarning() {
        return null;
    }

    @Override // X.InterfaceC905580ZXt
    public void onPlaying() {
    }

    @Override // X.InterfaceC905580ZXt
    public void onPrepare() {
    }

    @Override // X.InterfaceC905580ZXt
    public void onRelease() {
    }

    @Override // X.InterfaceC905580ZXt
    public void onSei(String str) {
    }

    @Override // X.InterfaceC905580ZXt
    public void onStop() {
    }

    @Override // X.InterfaceC905580ZXt
    public void onStallEvent(int i) {
        C0ZYZ.onStallEvent(this, i);
    }
}
