package X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.KryptonCamera;
import com.lynx.canvas.KryptonLLog;
import com.ss.android.vesdk.IVERecorderBusiness;
import com.ss.android.vesdk.VEAudioCapture;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.entities.VEPreviewSettings;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import com.ss.android.vesdk.listener.VERetCallback;
import java.io.File;

/* renamed from: X.0vv0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764870vv0 implements KryptonCamera {
    public final Context LIZ;
    public int LIZIZ;
    public int LIZJ;
    public VECameraCapture LIZLLL;
    public IVERecorderBusiness LJ;
    public InterfaceC1764980vvB LJFF;
    public final File LJI;
    public final String LJII;
    public final VECameraSettings.CAMERA_TYPE LJIIIIZZ;
    public Surface LJIIIZ;
    public VEEffectFilterParam LJIIJ;
    public VEAudioCapture LJIIJJI;
    public VECameraSettings LJIIL;

    @Override // com.lynx.canvas.KryptonCamera
    public final void focus() {
    }

    @Override // com.lynx.canvas.KryptonCamera
    public final int getHeight() {
        return this.LIZJ;
    }

    @Override // com.lynx.canvas.KryptonCamera
    public final int getWidth() {
        return this.LIZIZ;
    }

    public final boolean LIZ() {
        if (this.LIZLLL != null && this.LJ != null) {
            return true;
        }
        KryptonLLog.e("KryptonVECamera", "status error, not init");
        return false;
    }

    @Override // com.lynx.canvas.KryptonCamera
    public final void release() {
        pause();
        this.LJFF = null;
        VECameraCapture vECameraCapture = this.LIZLLL;
        if (vECameraCapture != null) {
            vECameraCapture.destroy();
            this.LIZLLL = null;
        }
        VEAudioCapture vEAudioCapture = this.LJIIJJI;
        if (vEAudioCapture != null) {
            vEAudioCapture.release();
            this.LJIIJJI = null;
        }
        IVERecorderBusiness iVERecorderBusiness = this.LJ;
        if (iVERecorderBusiness != null) {
            if (iVERecorderBusiness.uninit() != 0) {
                KryptonLLog.e("KryptonVECamera", "recorder uninit error");
            }
            this.LJ = null;
        }
    }

    @Override // com.lynx.canvas.KryptonCamera
    public final void pause() {
        if (!LIZ()) {
            return;
        }
        int iClose = this.LIZLLL.close();
        if (iClose != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("camera capture close error: ");
            sb.append(iClose);
            KryptonLLog.e("KryptonVECamera", StringBuilderCache.release(sb));
            return;
        }
        int iStop = this.LJIIJJI.stop();
        if (iStop != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("audio capture stop error: ");
            sb2.append(iStop);
            KryptonLLog.e("KryptonVECamera", StringBuilderCache.release(sb2));
            return;
        }
        int iStop2 = this.LJ.stop();
        if (iStop2 != 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("recorder stop error: ");
            sb3.append(iStop2);
            KryptonLLog.e("KryptonVECamera", StringBuilderCache.release(sb3));
            return;
        }
        if (this.LJ.getEffectControl() != null) {
            VEEffectFilterParam vEEffectFilterParam = new VEEffectFilterParam();
            vEEffectFilterParam.stickerTag = "";
            vEEffectFilterParam.effectPath = "";
            this.LJ.getEffectControl().LJIJJLI(vEEffectFilterParam);
        }
        KryptonLLog.e("KryptonVECamera", "ve-camera pause success");
    }

    @Override // com.lynx.canvas.KryptonCamera
    public final void play() {
        int iLJIJJLI;
        if (!LIZ()) {
            return;
        }
        if (this.LJIIIZ == null) {
            KryptonLLog.e("KryptonVECamera", "status error, surface is null");
            return;
        }
        int iOpen = this.LIZLLL.open();
        if (iOpen != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("camera capture open error: ");
            sb.append(iOpen);
            KryptonLLog.e("KryptonVECamera", StringBuilderCache.release(sb));
            return;
        }
        int iStart = this.LJIIJJI.start();
        if (iStart != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("audio capture start error: ");
            sb2.append(iStart);
            KryptonLLog.e("KryptonVECamera", StringBuilderCache.release(sb2));
            return;
        }
        InterfaceC1762380vqz previewControl = this.LJ.getPreviewControl();
        if (previewControl == null) {
            KryptonLLog.e("KryptonVECamera", "camera capture no preview control");
            return;
        }
        int iLJJJJZI = previewControl.LJJJJZI(this.LIZLLL, true);
        if (iLJJJJZI != 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("start camera capture error: ");
            sb3.append(iLJJJJZI);
            KryptonLLog.e("KryptonVECamera", StringBuilderCache.release(sb3));
            return;
        }
        int iLJJJJLL = previewControl.LJJJJLL(new C1761780vq1(this.LJIIIZ), new VERetCallback() { // from class: X.0vv9
            @Override // com.ss.android.vesdk.listener.RetCallback
            public final void onDone(int i) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("ve-callback ret = ");
                sb4.append(i);
                KryptonLLog.i("KryptonVECamera", StringBuilderCache.release(sb4));
            }
        });
        if (iLJJJJLL != 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("start preview surface sync error: ");
            sb4.append(iLJJJJLL);
            KryptonLLog.e("KryptonVECamera", StringBuilderCache.release(sb4));
            return;
        }
        VEPreviewSettings.Builder builder = new VEPreviewSettings.Builder();
        builder.setFitMode(VEPreviewSettings.VEPreviewFitMode.SCALE_MODE_CENTER_CROP);
        int iLJJJI = previewControl.LJJJI(builder.build());
        if (iLJJJI != 0) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("set preview settings error: ");
            sb5.append(iLJJJI);
            KryptonLLog.e("KryptonVECamera", StringBuilderCache.release(sb5));
            return;
        }
        int iStart2 = this.LJ.start();
        if (iStart2 != 0) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("ve-recorder start error: ");
            sb6.append(iStart2);
            KryptonLLog.e("KryptonVECamera", StringBuilderCache.release(sb6));
            return;
        }
        if (this.LJIIJ != null && this.LJ.getEffectControl() != null && (iLJIJJLI = this.LJ.getEffectControl().LJIJJLI(this.LJIIJ)) != 0) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("switch effect error: ");
            sb7.append(iLJIJJLI);
            KryptonLLog.e("KryptonVECamera", StringBuilderCache.release(sb7));
            return;
        }
        KryptonLLog.i("KryptonVECamera", "start ve-camera success");
    }

    @Override // com.lynx.canvas.KryptonCamera
    public final void setupPreviewTexture(SurfaceTexture surfaceTexture) {
        if (surfaceTexture != null) {
            KryptonLLog.i("KryptonVECamera", "set preview texture");
            surfaceTexture.setDefaultBufferSize(this.LIZIZ, this.LIZJ);
            this.LJIIIZ = new Surface(surfaceTexture);
            return;
        }
        KryptonLLog.i("KryptonVECamera", "set preview texture null");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x011a  */
    @Override // com.lynx.canvas.KryptonCamera
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean requestWithConfig(com.lynx.canvas.KryptonCamera.Config r8) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1764870vv0.requestWithConfig(com.lynx.canvas.KryptonCamera$Config):boolean");
    }

    public C1764870vv0(Context context, boolean z) {
        VECameraSettings.CAMERA_TYPE camera_type;
        this.LIZ = context;
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "/vesdk");
        this.LJI = file;
        this.LJII = file.toString();
        if (z) {
            camera_type = VECameraSettings.CAMERA_TYPE.TYPE1;
        } else {
            camera_type = VECameraSettings.CAMERA_TYPE.TYPE2;
        }
        this.LJIIIIZZ = camera_type;
    }
}
