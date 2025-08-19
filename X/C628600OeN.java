package X;

import android.content.Intent;
import android.os.Handler;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0OeN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C628600OeN extends C628520OeF {
    public final int I;

    /* renamed from: J, reason: collision with root package name */
    public final InterfaceC628910Oes f1939J;
    public final InterfaceC628800Oeh K;
    public volatile boolean L;

    @Override // X.C628520OeF, X.InterfaceC628850Oem
    public final void LIZIZ(Map<String, String> map) {
    }

    @Override // X.C628520OeF, X.InterfaceC628850Oem
    public final void LIZLLL(Map<String, String> map) {
    }

    @Override // X.C628520OeF, X.InterfaceC629010Of2
    public final void LJFF(JSONObject jSONObject) {
    }

    @Override // X.C628520OeF, X.InterfaceC629010Of2
    public final void LJI(C628860Oen c628860Oen) {
    }

    @Override // X.C628520OeF
    public final void LJIIIIZZ(int i, int i2, int i3) {
    }

    @Override // X.C628520OeF
    public final void LJIIIZ(InterfaceC629420Ofh interfaceC629420Ofh, String str) {
    }

    @Override // X.C628520OeF
    public final void LJIIJ() {
    }

    @Override // X.C628520OeF
    public final void LJIIJJI(boolean z) {
    }

    @Override // X.C628520OeF
    public final void LJIIL(boolean z, boolean z2) {
    }

    @Override // X.C628520OeF
    public final int LJIILL() {
        return 0;
    }

    @Override // X.C628520OeF
    public final int LJIILLIIL() {
        return 30;
    }

    @Override // X.C628520OeF
    public final boolean LJIIZILJ(boolean z) {
        return false;
    }

    @Override // X.C628520OeF
    public final void LJIJI() {
    }

    @Override // X.C628520OeF
    public final void LJIJJ(InterfaceC629110OfC interfaceC629110OfC) {
    }

    @Override // X.C628520OeF
    public final void LJIJJLI() {
        this.f1937m = 2;
    }

    @Override // X.C628520OeF
    public final void LJJI() {
    }

    @Override // X.C628520OeF
    public final void LJJIII(int i, int i2, int i3) {
    }

    @Override // X.C628520OeF
    public final void LJJIIZ(int i, Intent intent) {
    }

    @Override // X.C628520OeF
    public final void LJJIIZI(int i, int i2) {
    }

    @Override // X.C628520OeF, X.InterfaceC629010Of2
    public final void LLF(int i) {
    }

    @Override // X.C628520OeF, X.InterfaceC629010Of2
    public final long getAverageExposureTime() {
        return 0L;
    }

    @Override // X.C628520OeF, X.InterfaceC629010Of2
    public final long getAvgFps() {
        return 0L;
    }

    @Override // X.C628520OeF, X.InterfaceC629010Of2
    public final long getISOInfo() {
        return 0L;
    }

    @Override // X.C628520OeF, X.InterfaceC629010Of2
    public final float getInCaptureRealFps() {
        return 0.0f;
    }

    @Override // X.C628520OeF, X.InterfaceC628850Oem
    public final void onVideoCaptureError(int i, Exception exc) {
    }

    @Override // X.C628520OeF, X.InterfaceC628850Oem
    public final void onVideoCaptureInfo(int i, int i2, int i3, String str) {
    }

    @Override // X.C628520OeF, X.InterfaceC629010Of2
    public final int setExposureCompensation(float f) {
        return 0;
    }

    @Override // X.C628520OeF, X.InterfaceC629010Of2
    public final int setFocusAreas(int i, int i2, int i3, int i4) {
        return 0;
    }

    @Override // X.C628520OeF, X.InterfaceC629010Of2
    public final void startLiveOneKeyProcess() {
    }

    @Override // X.C628520OeF, X.InterfaceC629010Of2
    public final int startZoom(boolean z, float f) {
        return 0;
    }

    @Override // X.C628520OeF, X.InterfaceC629010Of2
    public final void stopCameraRhythmAlgorithm() {
    }

    @Override // X.C628520OeF, X.InterfaceC629010Of2
    public final void stopLiveOneKeyProcess() {
    }

    @Override // X.C628520OeF
    public final int LJIILJJIL() {
        return this.I;
    }

    @Override // X.C628520OeF
    public final int LJJIIJ() {
        return this.f1937m;
    }

    @Override // X.C628520OeF, X.InterfaceC629010Of2
    public final C629190OfK LIZ() {
        return new C629190OfK();
    }

    @Override // X.C628520OeF, X.InterfaceC629010Of2
    public final JSONObject getRealCameraStatus() {
        return new JSONObject();
    }

    @Override // X.C628520OeF
    public final void LJJIIJZLJL() {
        this.f1937m = 2;
        this.L = true;
        this.f1939J.LIZIZ(MapsKt__MapsKt.emptyMap());
    }

    @Override // X.C628520OeF
    public final void LJJII(int i, int i2, int i3) {
        this.f1937m = 1;
        this.L = false;
        this.f1939J.LIZLLL(MapsKt__MapsKt.emptyMap());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C628600OeN(int i, Handler handler, C628610OeO observer, C628630OeQ builder, InterfaceC628800Oeh iLiveVideoFrameCallBack) {
        super(i, handler, observer, builder, iLiveVideoFrameCallBack);
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(iLiveVideoFrameCallBack, "iLiveVideoFrameCallBack");
        this.I = i;
        this.f1939J = observer;
        this.K = iLiveVideoFrameCallBack;
        this.L = true;
    }
}
