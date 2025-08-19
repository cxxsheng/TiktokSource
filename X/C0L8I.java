package X;

import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.familiar.canvas.StorySourceType;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleInputParam;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Pair;

/* renamed from: X.0L8I, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L8I {
    public String LIZ;
    public String LIZIZ;
    public Pair<Float, Float> LIZJ;
    public Pair<Integer, Integer> LIZLLL;
    public String LJ;
    public int LJFF;
    public Integer LJI;
    public float LJII;
    public CanvasNewStyleConfig LJIIIIZZ;
    public String LJIIIZ;
    public int LJIIJ;
    public Pair<Float, Float> LJIIJJI;
    public boolean LJIIL;

    public C0L8I() {
        Float fValueOf = Float.valueOf(0.5f);
        this.LIZJ = new Pair<>(fValueOf, fValueOf);
        this.LIZLLL = new Pair<>(Integer.valueOf(ViewCompat.MEASURED_STATE_MASK), null);
        this.LJ = "";
        StorySourceType.Companion.getClass();
        this.LJFF = StorySourceType.SHARE_OTHERS_VIDEO.getType();
        this.LJI = -1;
        this.LJII = 0.85f;
        this.LJIIIIZZ = new CanvasNewStyleConfig("", "", false, null, new CanvasNewStyleInputParam("", ""), 1.0f, 0.0f, 0, 0, UserPublishActiveness.INVALID_VALUE, 0, 0);
        this.LJIIJ = 21;
        this.LJIIJJI = new Pair<>(fValueOf, fValueOf);
    }
}
