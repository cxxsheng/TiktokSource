package Y;

import X.C1443070nXy;
import X.C1780510wKE;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.live.browser.jsbridge.base.OpenMultiSelectPhotoLibraryResultModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.closefriends.colorring.MomentColorRingStatusManager;
import com.ss.android.vesdk.VEListener;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class AContinuationS680S0100000_35 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            default:
                return null;
        }
    }

    public AContinuationS680S0100000_35(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$2(AContinuationS680S0100000_35 aContinuationS680S0100000_35, Task task) {
        MomentColorRingStatusManager momentColorRingStatusManager = (MomentColorRingStatusManager) aContinuationS680S0100000_35.l0;
        momentColorRingStatusManager.LJ++;
        momentColorRingStatusManager.LJIILJJIL();
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS680S0100000_35 aContinuationS680S0100000_35, Task task) {
        VEListener.VECallListener vECallListener = (VEListener.VECallListener) aContinuationS680S0100000_35.l0;
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        vECallListener.onDone(((Number) result).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0wKF] */
    public static final Object then$0(AContinuationS680S0100000_35 aContinuationS680S0100000_35, Task task) {
        Integer numValueOf;
        for (C1780510wKE c1780510wKE : (List) task.getResult()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("length = ");
            String strLIZ = c1780510wKE.LIZ();
            if (strLIZ != null) {
                numValueOf = Integer.valueOf(strLIZ.length());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", ");
            StringBuilderCache.release(sb);
        }
        C1443070nXy c1443070nXy = (C1443070nXy) aContinuationS680S0100000_35.l0;
        OpenMultiSelectPhotoLibraryResultModel openMultiSelectPhotoLibraryResultModel = new OpenMultiSelectPhotoLibraryResultModel();
        ?? r1 = new Object() { // from class: X.0wKF

            @SerializedName("selectedPhotoArray")
            public List<C1780510wKE> LIZ;

            public final void LIZ(List<C1780510wKE> list) {
                this.LIZ = list;
            }
        };
        r1.LIZ((List) task.getResult());
        openMultiSelectPhotoLibraryResultModel.LIZ(r1);
        c1443070nXy.finishWithResult(openMultiSelectPhotoLibraryResultModel);
        return Unit.INSTANCE;
    }
}
