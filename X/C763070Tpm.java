package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.filterparam.VEVideoTransformFilterParam;
import kotlin.Pair;
import kotlin.TuplesKt;

/* renamed from: X.0Tpm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763070Tpm implements InterfaceC1921580zzl {
    public VESize LIZ;
    public Pair<Float, Float> LIZIZ;
    public final VEVideoTransformFilterParam LIZJ;
    public final C731600Sg7 LIZLLL;
    public CanvasFilterParam LJ;
    public final MutableLiveData<C731600Sg7> LJFF;
    public final MutableLiveData<Float> LJI;
    public final MutableLiveData<Pair<Float, Float>> LJII;
    public final MutableLiveData<Pair<Pair<Float, Float>, Pair<Float, Float>>> LJIIIIZZ;

    @Override // X.InterfaceC1921580zzl
    public final MutableLiveData<Pair<Pair<Float, Float>, Pair<Float, Float>>> LIZ() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1921580zzl
    public final MutableLiveData<Float> LIZIZ() {
        return this.LJI;
    }

    @Override // X.InterfaceC1921580zzl
    public final MutableLiveData<Pair<Float, Float>> LIZJ() {
        return this.LJII;
    }

    public C763070Tpm() {
        VEVideoTransformFilterParam vEVideoTransformFilterParam = new VEVideoTransformFilterParam();
        this.LIZJ = vEVideoTransformFilterParam;
        this.LIZLLL = new C731600Sg7(false, vEVideoTransformFilterParam);
        this.LJFF = new MutableLiveData<>();
        this.LJI = new MutableLiveData<>();
        this.LJII = new MutableLiveData<>();
        this.LJIIIIZZ = new MutableLiveData<>();
    }

    public final Pair<Pair<Float, Float>, Pair<Float, Float>> LIZLLL() {
        VESize vESize;
        CanvasFilterParam canvasFilterParam = this.LJ;
        if (canvasFilterParam != null && (vESize = this.LIZ) != null) {
            Pair pair = TuplesKt.to(Float.valueOf(vESize.width / 2.0f), Float.valueOf(vESize.height / 2.0f));
            float transX = canvasFilterParam.getTransX() * vESize.width;
            float transY = canvasFilterParam.getTransY() * vESize.height;
            Pair<Float, Float> pair2 = this.LIZIZ;
            if (pair2 != null) {
                return new Pair<>(new Pair(Float.valueOf((((Number) pair.getFirst()).floatValue() + transX) - ((pair2.getFirst().floatValue() * canvasFilterParam.getScaleFactor()) / 2.0f)), Float.valueOf((((Number) pair.getSecond()).floatValue() + transY) - ((pair2.getSecond().floatValue() * canvasFilterParam.getScaleFactor()) / 2.0f))), new Pair(Float.valueOf(((Number) pair.getFirst()).floatValue() + transX + ((pair2.getFirst().floatValue() * canvasFilterParam.getScaleFactor()) / 2.0f)), Float.valueOf(((Number) pair.getSecond()).floatValue() + transY + ((pair2.getSecond().floatValue() * canvasFilterParam.getScaleFactor()) / 2.0f))));
            }
        }
        return new Pair<>(new Pair(Float.valueOf(0.0f), Float.valueOf(0.0f)), new Pair(Float.valueOf(0.0f), Float.valueOf(0.0f)));
    }
}
