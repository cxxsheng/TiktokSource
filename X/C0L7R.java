package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleInputParam;
import com.ss.ugc.aweme.canvas.Canvas;
import kotlin.Pair;
import kotlin.TuplesKt;

/* renamed from: X.0L7R, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L7R {

    @SerializedName("canvas")
    public Canvas LIZ;
    public Pair<Float, Float> LIZIZ;
    public Pair<Float, Float> LIZJ;
    public int LIZLLL;
    public C541940L7d LJ;
    public Pair<Integer, Integer> LJFF;
    public CanvasNewStyleConfig LJI;
    public CanvasNewStyleInputParam LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;

    public final Canvas LIZ() {
        return this.LIZ;
    }

    public C0L7R() {
        Float fValueOf = Float.valueOf(-2.0f);
        this.LIZIZ = TuplesKt.to(fValueOf, fValueOf);
        this.LIZJ = TuplesKt.to(fValueOf, fValueOf);
        this.LJIIIZ = 1;
    }

    public final void LIZIZ(Canvas canvas) {
        this.LIZ = canvas;
    }
}
