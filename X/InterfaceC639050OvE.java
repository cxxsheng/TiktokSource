package X;

import android.view.SurfaceView;
import android.view.ViewGroup;
import com.bytedance.android.live.broadcast.live.newstream.proxy.EffectForPreview;
import io.reactivex.disposables.Disposable;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0OvE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC639050OvE {
    C637700Ot3 LIZ();

    void LIZIZ(String str);

    void LIZJ(SurfaceView surfaceView);

    C637880OtL LIZLLL();

    void LJ();

    SurfaceView LJFF(ViewGroup viewGroup);

    Disposable LJI(Function1<? super InterfaceC639050OvE, Unit> function1);

    void LJII(C638960Ov5 c638960Ov5, boolean z);

    EffectForPreview LJIIIIZZ();

    void LJIIIZ(C672510QJi c672510QJi);

    void LJIIJ(InterfaceC631080OiN interfaceC631080OiN);

    void destroy();

    @Deprecated(message = "not use")
    InterfaceC639450Ovs getLiveStream();

    void pause(String str);

    void resume(String str);

    void startCapture();

    void stop();
}
