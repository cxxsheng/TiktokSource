package X;

import Y.AConsumerS109S0100000_22;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.utils.FeedExposureReporter;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aZi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944430aZi {
    public final Room LIZ;
    public final VHPreviewContext LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public long LJFF;
    public long LJI;
    public Disposable LJII;
    public boolean LJIIIIZZ;
    public final String LJIIIZ;
    public final long LJIIJ;
    public final long LJIIJJI;
    public final long LJIIL;
    public boolean LJIILIIL;

    public final void LIZ() {
        Disposable disposable;
        this.LJIILIIL = false;
        if (C944440aZj.LIZ().LIZ() && (disposable = this.LJII) != null) {
            disposable.dispose();
            this.LJII = null;
            if (this.LJI >= this.LJ && this.LJIIIIZZ) {
                Lazy lazy = FeedExposureReporter.LIZ;
                FeedExposureReporter.LIZ(this.LIZ.getRoomId(), this.LJIIL, this.LIZJ, this.LJI, false);
                LIZIZ("end");
            }
            this.LJIIIIZZ = false;
            this.LJI = 0L;
        }
    }

    public final void LIZJ() {
        VHPreviewContext vHPreviewContext = this.LIZIZ;
        if (vHPreviewContext.c && vHPreviewContext.U > 0 && vHPreviewContext.T > 0 && C944440aZj.LIZ().LIZ() && !this.LJIILIIL) {
            this.LJIILIIL = true;
            Lazy lazy = FeedExposureReporter.LIZ;
            FeedExposureReporter.LIZIZ(this.LIZ.getRoomId(), this.LIZJ);
            LIZIZ("enter");
            Disposable disposable = this.LJII;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LJFF = this.LIZLLL;
            this.LJII = Observable.interval(0L, 1L, TimeUnit.SECONDS).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 355), 137));
        }
    }

    public final void LIZIZ(String time) {
        Intrinsics.checkNotNullParameter(time, "time");
        String str = this.LJIIIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomId = ");
        sb.append(this.LIZ.getRoomId());
        sb.append("      duration = ");
        sb.append(this.LJI);
        sb.append("    splitTime = ");
        sb.append(this.LIZLLL);
        sb.append("   startTime = ");
        sb.append(this.LJ);
        sb.append("    ");
        sb.append(time);
        C1EWD.LIZJ(3, str, StringBuilderCache.release(sb));
    }

    public C944430aZi(Room room, VHPreviewContext previewContext) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(previewContext, "previewContext");
        this.LIZ = room;
        this.LIZIZ = previewContext;
        this.LIZJ = previewContext.j;
        this.LIZLLL = C944440aZj.LIZ().LIZIZ();
        this.LJ = C944440aZj.LIZ().LIZJ();
        this.LJIIIZ = "PreviewExposureReptor";
        this.LJIIJ = 1L;
        this.LJIIJJI = 2L;
        this.LJIIL = 3L;
    }
}
