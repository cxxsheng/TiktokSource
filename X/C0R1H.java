package X;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.ScaleGestureDetector;
import android.view.Surface;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.record.PhotoSessionCompanions;
import com.ss.android.ugc.aweme.sticker.SavePhotoStickerInfo;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VESize;
import kotlin.Pair;

/* renamed from: X.0R1H, reason: invalid class name */
/* loaded from: classes9.dex */
public interface C0R1H extends InterfaceC383470Ety {
    int A31();

    boolean AQ0();

    void Ah1(boolean z);

    C694510R5y BC0();

    void BJ0(boolean z, TECameraSettings.ARConfig aRConfig, TokenCert tokenCert);

    void Bd1();

    C694510R5y C71();

    C692300Qyv CN();

    C694510R5y Ch0();

    void D40();

    void DM0(VEListener.VECallListener vECallListener);

    int Db1(C685620Qo9 c685620Qo9, Cert cert, String str);

    C694510R5y Dx();

    C694510R5y Eb1();

    C692300Qyv Ek1();

    InterfaceC691920QyJ Ep();

    C694510R5y F71();

    void FU0(C0R31 c0r31, C0R31 c0r312, float f);

    C694510R5y FX0();

    void Fn0(boolean z);

    View G();

    C694510R5y Go();

    C694510R5y Gu0();

    C694510R5y HY();

    void Hi();

    C692300Qyv IW();

    int JQ();

    C692300Qyv K21();

    int K5();

    void Kn(boolean z, Rect[] rectArr);

    void Kt0(boolean z);

    C694510R5y LB();

    void NM0(int i);

    PhotoSessionCompanions Ne0();

    C694510R5y Nl0();

    void O20(C694510R5y c694510R5y, boolean z);

    C694510R5y O21();

    void O31(int i);

    boolean O5();

    boolean Ob(boolean z);

    C703930Rca Of1();

    void Ot0(Cert cert, boolean z);

    MutableLiveData PY0();

    C694510R5y RB0();

    boolean Rc();

    void SP0(int i);

    void UA0(boolean z);

    boolean UT0();

    C694510R5y VX0();

    C694510R5y Vd1();

    boolean WU0();

    void Xi1(int i);

    void YR();

    void Yv0(float f, Pair pair, Pair pair2);

    C694510R5y aP();

    void b6(float f, String str);

    C694510R5y c70();

    void cameraScaleEnd();

    void clearZoom();

    void dp0(float f, float f2);

    void eU();

    boolean f11(ScaleGestureDetector scaleGestureDetector);

    C703910RcY f8();

    void fY0();

    void gR(C704130Rcu c704130Rcu);

    int getCameraFacing();

    RecordingSpeed getSpeed();

    Surface getSurface();

    C694510R5y gh1();

    int gi();

    void hideExposureSeekBar();

    int i0();

    MutableLiveData i41();

    String i9();

    long iZ();

    boolean isCameraFacingFront();

    MutableLiveData jX0();

    SavePhotoStickerInfo jc0();

    ICaptureSessionProtoService l0();

    Point lg();

    void n8();

    void nM0();

    void nw(RecordingSpeed recordingSpeed);

    C703820RcP oN();

    C692300Qyv oS0();

    View od();

    C694510R5y od1();

    C694510R5y rK0();

    C694510R5y sX();

    void setExposureSeekBarProgress(float f);

    void setFilter(String str);

    C694510R5y sz0();

    C694510R5y ty0();

    boolean uK();

    CameraComponentModel vD0();

    C694510R5y vJ();

    void wR0(float f, float f2);

    boolean wb();

    void xk0();

    boolean yM();

    boolean yi(VESize vESize);

    void z91(int i);

    void zE(String str);

    void zW0(C0R5H c0r5h);

    void zm(boolean z);

    void zn(String str, String str2, boolean z);

    boolean zs();

    void zw0(boolean z);
}
