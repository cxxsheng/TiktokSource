package X;

import android.os.Handler;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0OxG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C640310OxG {
    public final String LIZ;
    public final C640670Oxq LIZIZ;
    public final InterfaceC639900Owb LIZJ;
    public final boolean LIZLLL;
    public final C640610Oxk LJ;
    public final C626850ObY LJFF;
    public final Config.ViewType LJI;
    public final int LJII;
    public final Handler LJIIIIZZ;
    public final InterfaceC640380OxN LJIIIZ;
    public final InterfaceC640370OxM LJIIJ;
    public InterfaceC640360OxL LJIIJJI;
    public final C641020OyP LJIIL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoRenderConfig{mInteractId='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", mInteractEngine=");
        sb.append(this.LIZIZ);
        sb.append(", mVideoSinkFactory=");
        sb.append(this.LIZJ);
        sb.append(", mSingleViewMode=");
        sb.append(this.LIZLLL);
        sb.append(", mInteractLogService=");
        sb.append(this.LJ);
        sb.append(", mColorRangeReporter=");
        sb.append(this.LJFF);
        sb.append(", mViewType=");
        sb.append(this.LJI);
        sb.append(", mRtcDeliverType=");
        sb.append(this.LJII);
        sb.append(", mWorkHandler=");
        sb.append(this.LJIIIIZZ);
        sb.append(", mInteractStatics=");
        sb.append(this.LJIIIZ);
        sb.append(", mRemoteRenderEventHandler=");
        sb.append(this.LJIIJ);
        sb.append(", mVideoFrameCallback=");
        sb.append(this.LJIIJJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C640310OxG(C640320OxH c640320OxH) {
        this.LIZ = c640320OxH.LIZ;
        this.LIZIZ = c640320OxH.LIZIZ;
        this.LIZJ = c640320OxH.LIZJ;
        this.LIZLLL = c640320OxH.LIZLLL;
        this.LJ = c640320OxH.LJ;
        this.LJFF = c640320OxH.LJFF;
        this.LJI = c640320OxH.LJI;
        this.LJII = c640320OxH.LJII;
        this.LJIIIIZZ = c640320OxH.LJIIIIZZ;
        this.LJIIIZ = c640320OxH.LJIIIZ;
        this.LJIIJ = c640320OxH.LJIIJ;
        this.LJIIJJI = c640320OxH.LJIIJJI;
        this.LJIIL = c640320OxH.LJIIL;
    }
}
