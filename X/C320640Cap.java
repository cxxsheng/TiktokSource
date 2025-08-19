package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.CombinationVO;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Cap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320640Cap implements C0CWR {
    public final ECUrlModel LIZ;
    public final CombinationVO LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    @Override // X.C0CWR
    public final ECUrlModel LIZ() {
        return this.LIZ;
    }

    @Override // X.C0CWR
    public final String getDescription() {
        return this.LIZJ;
    }

    public C320640Cap() {
        this(null, null, null, true);
    }

    @Override // X.C0CWR
    public final List<ECUrlModel> LIZIZ() {
        return CollectionsKt__CollectionsKt.listOfNotNull(this.LIZ);
    }

    public C320640Cap(ECUrlModel eCUrlModel, CombinationVO combinationVO, String str, boolean z) {
        this.LIZ = eCUrlModel;
        this.LIZIZ = combinationVO;
        this.LIZJ = str;
        this.LIZLLL = z;
    }
}
