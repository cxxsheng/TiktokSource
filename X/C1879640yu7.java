package X;

import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "")
/* renamed from: X.0yu7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879640yu7 extends C1879630yu6 {
    public final C1879630yu6 LJIIJJI;
    public final LivePhotoMode LJIIL;

    @Override // X.C1879630yu6
    public final String LIZ() {
        return this.LJIIJJI.LIZ();
    }

    @Override // X.C1879630yu6
    public final MaterialFeatureBean LIZIZ() {
        return this.LJIIJJI.LIZIZ();
    }

    @Override // X.C1879630yu6
    public final List<C1880060yun> LIZJ() {
        return this.LJIIJJI.LIZJ();
    }

    @Override // X.C1879630yu6
    public final C760930TmK LIZLLL() {
        return this.LJIIJJI.LIZLLL();
    }

    @Override // X.C1879630yu6
    public final LinkedBlockingQueue<C1879820yuP> LJ() {
        return this.LJIIJJI.LJ();
    }

    @Override // X.C1879630yu6
    public final Pair<Integer, Integer> LJFF() {
        return this.LJIIJJI.LJFF();
    }

    @Override // X.C1879630yu6
    public final C1879620yu5 LJI() {
        return this.LJIIJJI.LJI();
    }

    @Override // X.C1879630yu6
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePhotoTarotModel(rawResource=");
        sb.append(this.LIZ);
        sb.append(", metaInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1879630yu6
    public final void LJII(String str) {
        this.LJIIJJI.LJII(str);
    }

    @Override // X.C1879630yu6
    public final void LJIIIIZZ(MaterialFeatureBean materialFeatureBean) {
        this.LJIIJJI.LJIIIIZZ(materialFeatureBean);
    }

    @Override // X.C1879630yu6
    public final void LJIIIZ(Pair<Integer, Integer> pair) {
        this.LJIIJJI.LJIIIZ(pair);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1879640yu7(C1879630yu6 tarotModel, LivePhotoMode livePhotoState) {
        super(tarotModel.LIZ, tarotModel.LIZIZ, 2044);
        Intrinsics.checkNotNullParameter(tarotModel, "tarotModel");
        Intrinsics.checkNotNullParameter(livePhotoState, "livePhotoState");
        this.LJIIJJI = tarotModel;
        this.LJIIL = livePhotoState;
    }
}
