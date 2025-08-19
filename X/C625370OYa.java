package X;

import com.livecore.base.tinyjson.annotations.Serialized;

/* renamed from: X.0OYa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C625370OYa {

    @Serialized("enable")
    public boolean enablePsnr;

    @Serialized("psnr_lower_limit")
    public double psnrLowerLimit;

    @Serialized("psnr_period_gops")
    public int psnrPeriodGops;

    @Serialized("psnr_use_bytevc0")
    public boolean psnrUseByteVC0;

    @Serialized("psnr_use_bytevc1")
    public boolean psnrUseByteVC1;

    @Serialized("report_frame_spec")
    public boolean reportFrameSpec;

    @Serialized("report_list")
    public boolean reportList;

    @Serialized("psnr_period_seconds")
    public int psnrPeriodSeconds = 30;

    @Serialized("psnr_calc_frames")
    public int psnrCalcFrames = 20;

    public final boolean LIZ() {
        return this.enablePsnr;
    }

    public final int LIZIZ() {
        return this.psnrCalcFrames;
    }

    public final double LIZJ() {
        return this.psnrLowerLimit;
    }

    public final int LIZLLL() {
        return this.psnrPeriodGops;
    }

    public final int LJ() {
        return this.psnrPeriodSeconds;
    }

    public final boolean LJFF() {
        return this.psnrUseByteVC0;
    }

    public final boolean LJI() {
        return this.psnrUseByteVC1;
    }

    public final boolean LJII() {
        return this.reportFrameSpec;
    }

    public final boolean LJIIIIZZ() {
        return this.reportList;
    }

    public final void LJIIIZ(boolean z) {
        this.enablePsnr = z;
    }
}
