package X;

import Y.AObjectS188S0200000_16;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.tools.CukaieManifest;
import java.io.File;

/* renamed from: X.0R8v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C695260R8v {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public IMediaController LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;

    public final void LIZ(C0R91 c0r91, AbstractC1757240vih abstractC1757240vih, boolean z) {
        if (!this.LJFF && !this.LJII) {
            if (this.LJI) {
                CukaieManifest.LJFF().i("CameraVideoRecorder concat return 0");
                c0r91.LIZ(0, this.LIZ, this.LIZIZ, this.LIZJ);
                return;
            }
            if (this.LIZ != null) {
                File file = new File(this.LIZ);
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            }
            if (this.LIZIZ != null) {
                File file2 = new File(this.LIZIZ);
                if (file2.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
            }
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CameraVideoRecorder executeAsync concatasync enableSingleSegmentConcatUseCopy ");
            sb.append(this.LIZLLL);
            interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
            IMediaController iMediaController = this.LJ;
            if (iMediaController != null) {
                iMediaController.concatAsync(this.LIZ, this.LIZIZ, this.LIZLLL, this.LIZJ, "", new AObjectS188S0200000_16(this, c0r91, 10), abstractC1757240vih, z);
                return;
            }
            return;
        }
        if (this.LJI) {
            String str = this.LIZ;
            String str2 = this.LIZIZ;
            IMediaController iMediaController2 = this.LJ;
            if (iMediaController2 != null) {
                iMediaController2.LJJLIIIJILLIZJL(new C695270R8w(this, c0r91, str, str2, 0));
                return;
            }
            return;
        }
        if (this.LIZ != null) {
            File file3 = new File(this.LIZ);
            if (file3.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
            }
        }
        if (this.LIZIZ != null) {
            File file4 = new File(this.LIZIZ);
            if (file4.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file4);
            }
        }
        if (this.LIZ == null || this.LIZIZ == null || this.LJ == null) {
            return;
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CameraVideoRecorder concatWithReleaseGPUResource concatAsync enableSingleSegmentConcatUseCopy ");
        sb2.append(this.LIZLLL);
        interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
        this.LJ.concatAsync(this.LIZ, this.LIZIZ, this.LIZLLL, this.LIZJ, "", new AObjectS188S0200000_16(this, c0r91, 11), abstractC1757240vih, z);
    }
}
