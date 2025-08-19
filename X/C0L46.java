package X;

import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.common.VideoImageExtractBean;
import com.ss.android.ugc.aweme.familiar.canvas.StorySourceType;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L46, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L46 {
    public final C0L48 LIZ;
    public boolean LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public int LJ;
    public C0L47 LJFF;
    public String LJI;
    public final Pair<Float, Float> LJII;
    public Pair<Integer, Integer> LJIIIIZZ;
    public int LJIIIZ;
    public C2049807tl LJIIJ;
    public Pair<Float, Float> LJIIJJI;
    public List<VideoImageExtractBean> LJIIL;

    public C0L46(C0L48 canvasInfo) {
        Intrinsics.checkNotNullParameter(canvasInfo, "canvasInfo");
        this.LIZ = canvasInfo;
        this.LIZIZ = true;
        this.LIZJ = "";
        this.LJFF = new C0L47(0);
        this.LJI = "";
        Float fValueOf = Float.valueOf(0.5f);
        new Pair(fValueOf, Float.valueOf(0.15f));
        this.LJII = new Pair<>(fValueOf, fValueOf);
        this.LJIIIIZZ = new Pair<>(Integer.valueOf(ViewCompat.MEASURED_STATE_MASK), null);
        StorySourceType.Companion.getClass();
        this.LJIIIZ = StorySourceType.SHARE_COMMODITY_TYPE.getType();
    }
}
