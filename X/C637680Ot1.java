package X;

import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ot1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C637680Ot1 implements InterfaceC639670OwE {
    public final InterfaceC638250Otw a;

    @Override // X.InterfaceC639670OwE
    public final void LLZILL(int i, int i2) {
    }

    @Override // X.InterfaceC639670OwE
    public final void ge(boolean z) {
    }

    @Override // X.InterfaceC639670OwE
    public final float getPreviewFps() {
        return 0.0f;
    }

    @Override // X.InterfaceC639670OwE
    public final List<Point> LLD() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC639670OwE
    public final View G() {
        InterfaceC639450Ovs liveStream = this.a.getLiveStream();
        if (liveStream != null) {
            return liveStream.getSurfaceView();
        }
        return null;
    }

    @Override // X.InterfaceC639670OwE
    public final Point LJIILJJIL() {
        InterfaceC639450Ovs liveStream = this.a.getLiveStream();
        if (liveStream != null) {
            return new Point(liveStream.y(), liveStream.d0());
        }
        return null;
    }

    @Override // X.InterfaceC639670OwE
    public final boolean LJJJLL() {
        C15863062w c15863062wP0;
        InterfaceC639450Ovs liveStream = this.a.getLiveStream();
        if (liveStream == null || (c15863062wP0 = liveStream.p0()) == null || c15863062wP0.LIZ != 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC639670OwE
    public final Point LLIILZL() {
        InterfaceC639450Ovs liveStream = this.a.getLiveStream();
        if (liveStream != null) {
            return new Point(liveStream.y(), liveStream.d0());
        }
        return new Point();
    }

    @Override // X.InterfaceC639670OwE
    public final C637690Ot2 getCameraECInfo() {
        InterfaceC637670Ot0 interfaceC637670Ot0LJFF;
        C629190OfK c629190OfKLIZ;
        InterfaceC639450Ovs liveStream = this.a.getLiveStream();
        if (liveStream == null || (interfaceC637670Ot0LJFF = liveStream.LJFF()) == null || (c629190OfKLIZ = interfaceC637670Ot0LJFF.LIZ()) == null) {
            return null;
        }
        C637690Ot2 c637690Ot2 = new C637690Ot2();
        c637690Ot2.LIZ = c629190OfKLIZ.LIZ;
        c637690Ot2.LIZJ = c629190OfKLIZ.LIZJ;
        c637690Ot2.LIZIZ = c629190OfKLIZ.LIZIZ;
        return c637690Ot2;
    }

    @Override // X.InterfaceC639670OwE
    public final void closeCamera() {
        InterfaceC639450Ovs liveStream = this.a.getLiveStream();
        if (liveStream != null) {
            if (!HeliosOptimize.shouldSkip(9200010, liveStream)) {
                Object[] objArr = new Object[0];
                if (!HeliosOptimize.shouldSkip(9200010, liveStream, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                    extraInfo.setHashTokenValue(1574819489);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200010, "com/bytedance/android/live/pushstream/ILiveStream", "stopVideoCapture", liveStream, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            liveStream.stopVideoCapture();
        }
    }

    @Override // X.InterfaceC639670OwE
    public final void openCamera() {
        InterfaceC639450Ovs liveStream = this.a.getLiveStream();
        if (liveStream != null) {
            if (!HeliosOptimize.shouldSkip(9200009, liveStream)) {
                Object[] objArr = new Object[0];
                if (!HeliosOptimize.shouldSkip(9200009, liveStream, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                    extraInfo.setHashTokenValue(1750407539);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200009, "com/bytedance/android/live/pushstream/ILiveStream", "startVideoCapture", liveStream, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            liveStream.startVideoCapture();
        }
    }

    public C637680Ot1(InterfaceC638250Otw broadcastProvider) {
        Intrinsics.checkNotNullParameter(broadcastProvider, "broadcastProvider");
        this.a = broadcastProvider;
    }

    @Override // X.InterfaceC639670OwE
    public final void startZoom(float f) {
        InterfaceC639450Ovs liveStream = this.a.getLiveStream();
        if (liveStream != null) {
            liveStream.startZoom(f);
        }
    }

    @Override // X.InterfaceC639670OwE
    public final void x2(int i) {
        InterfaceC637670Ot0 interfaceC637670Ot0LJFF;
        InterfaceC639450Ovs liveStream = this.a.getLiveStream();
        if (liveStream != null && (interfaceC637670Ot0LJFF = liveStream.LJFF()) != null) {
            interfaceC637670Ot0LJFF.setExposureCompensation(i);
        }
    }

    @Override // X.InterfaceC639670OwE
    public final void setPreviewSize(int i, int i2) {
        InterfaceC639450Ovs liveStream = this.a.getLiveStream();
        if (liveStream != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("videoCaptureWidth", i);
            bundle.putInt("videoCaptureHeight", i2);
            liveStream.updateSdkParams(bundle.toString());
        }
    }

    @Override // X.InterfaceC639670OwE
    public final void nI(float f, float f2, float f3, float f4) {
        InterfaceC637670Ot0 interfaceC637670Ot0LJFF;
        InterfaceC639450Ovs liveStream = this.a.getLiveStream();
        if (liveStream != null && (interfaceC637670Ot0LJFF = liveStream.LJFF()) != null) {
            interfaceC637670Ot0LJFF.setFocusAreas((int) f, (int) f2, (int) f3, (int) f4);
        }
    }
}
