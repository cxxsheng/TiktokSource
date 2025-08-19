package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.AtomicTaskProvider;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.HalfScreenDialogOpenParams;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bSF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978240bSF extends AbstractC977890bRg {
    public final NearbyBottomDialogStruct LIZLLL;
    public final String LJ;
    public final JSONObject LJFF;

    @Override // X.InterfaceC979120bTf
    public final String getId() {
        return AtomicTaskProvider.halfScreedDialogTask.getTaskId();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C978240bSF(C978740bT3 builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZLLL = builder.LJIIL;
        this.LJ = builder.LJIILIIL;
        this.LJFF = builder.LJIILJJIL;
    }

    @Override // X.AbstractC978980bTR, X.InterfaceC979120bTf
    public final void LJIIJ(C979040bTX context) {
        MutableLiveData<HalfScreenDialogOpenParams> mutableLiveData;
        MutableLiveData<Triple<NearbyBottomDialogStruct, JSONObject, String>> mutableLiveData2;
        Intrinsics.checkNotNullParameter(context, "context");
        Fragment fragment = context.LIZIZ;
        if (fragment != null && fragment.getActivity() != null && this.LIZLLL != null) {
            if (this.LJFF != null) {
                NearbyDiamondVM nearbyDiamondVMLIZ = C976240bP1.LIZ(context.LIZIZ);
                if (nearbyDiamondVMLIZ != null && (mutableLiveData2 = nearbyDiamondVMLIZ.F) != null) {
                    mutableLiveData2.setValue(new Triple<>(this.LIZLLL, this.LJFF, this.LJ));
                    return;
                }
                return;
            }
            C977960bRn c977960bRnLIZ = C976230bP0.LIZ(context.LIZIZ);
            if (c977960bRnLIZ == null || (mutableLiveData = c977960bRnLIZ.f) == null) {
                return;
            }
            mutableLiveData.setValue(new HalfScreenDialogOpenParams(this.LIZLLL, this.LJ, null));
        }
    }
}
