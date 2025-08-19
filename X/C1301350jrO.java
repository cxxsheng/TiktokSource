package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.alligator.tools.now.camera.api.INowMomentScrollViewModel;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jrO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1301350jrO extends ViewModel implements INowMomentScrollViewModel {
    public static final /* synthetic */ int b = 0;
    public final MutableLiveData<Pair<INowMomentScrollViewModel.FloorType, INowMomentScrollViewModel.FloorType>> a = new MutableLiveData<>(TuplesKt.to(null, INowMomentScrollViewModel.FloorType.CAMERA));

    public final void Yk1(INowMomentScrollViewModel.FloorType floorType, INowMomentScrollViewModel.FloorType to) {
        Intrinsics.checkNotNullParameter(to, "to");
        this.a.setValue(new Pair<>(floorType, to));
    }
}
