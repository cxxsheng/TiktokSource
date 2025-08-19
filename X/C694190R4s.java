package X;

import Y.AObjectS188S0200000_16;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent;
import java.io.File;
import kotlin.Unit;

/* renamed from: X.0R4s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694190R4s {
    public final AppCompatActivity LIZ;
    public final ICaptureSessionProtoService LIZIZ;
    public final RecordControlCoreComponent<?> LIZJ;
    public final CameraComponentModel LIZLLL;
    public final C0R5U LJ;
    public final C689040Qtf<Boolean> LJFF;

    public final void LIZ(C0R56 c0r56) {
        if (this.LJ.LJIIL && Boolean.FALSE.equals(this.LJFF.getValue())) {
            this.LIZJ.u0(new C694110R4k(c0r56));
        } else {
            C694260R4z.LIZ(this.LIZLLL, this.LIZIZ, c0r56, new AObjectS188S0200000_16(this, c0r56, 3));
        }
    }

    public void onEvent(C0R56 c0r56) {
        String musicPath;
        if (this.LIZLLL.LIZJ() >= this.LIZLLL.LIZLLL()) {
            this.LIZJ.f91(new C0R5P("record_full"));
            return;
        }
        if (!this.LIZLLL.j.cv().exists()) {
            this.LIZLLL.j.cv().mkdirs();
        }
        CameraComponentModel cameraComponentModel = this.LIZLLL;
        if (cameraComponentModel.y == 0) {
            if (cameraComponentModel.LJII()) {
                musicPath = this.LIZLLL.s.d;
                if (musicPath != null) {
                    if (!new File(musicPath).exists()) {
                        musicPath = "";
                    }
                }
            } else {
                musicPath = this.LIZLLL.getMusicPath();
            }
            if (musicPath != null) {
                this.LIZLLL.getClass();
                this.LIZIZ.getMediaController().LJJLIIIJLJLI(this.LIZLLL.LJ(), this.LIZLLL.LIZJ(), musicPath, this.LIZLLL.E);
            }
        }
        this.LIZJ.C.LJFF(Boolean.FALSE);
        this.LIZJ.X0(false);
        this.LIZJ.h.LJI(Unit.INSTANCE);
        this.LJ.LJFF.run();
        LIZ(c0r56);
    }

    public C694190R4s(AppCompatActivity appCompatActivity, InterfaceC687550QrG interfaceC687550QrG, RecordControlCoreComponent recordControlCoreComponent, C0R5U c0r5u) {
        this.LIZ = appCompatActivity;
        this.LIZIZ = interfaceC687550QrG.l0();
        this.LIZJ = recordControlCoreComponent;
        this.LIZLLL = interfaceC687550QrG.vD0();
        this.LJ = c0r5u;
        this.LJFF = interfaceC687550QrG.oS0();
    }
}
