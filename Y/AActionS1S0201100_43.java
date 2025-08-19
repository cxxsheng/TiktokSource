package Y;

import X.C21213817tF;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetDownloadPriority;
import io.reactivex.functions.Action;

/* loaded from: classes39.dex */
public class AActionS1S0201100_43 implements Action {
    public final int $t;
    public int i2;
    public long j3;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public static final void run$0(AActionS1S0201100_43 aActionS1S0201100_43) {
        C21213817tF c21213817tF = (C21213817tF) aActionS1S0201100_43.l0;
        IAssetsModel iAssetsModel = (IAssetsModel) aActionS1S0201100_43.l1;
        int i = aActionS1S0201100_43.i2;
        long j = aActionS1S0201100_43.j3;
        boolean zU60 = c21213817tF.a.u60(iAssetsModel, null, i, AssetDownloadPriority.NORMAL);
        c21213817tF.b.put(Long.valueOf(iAssetsModel.getId()), Long.valueOf(j));
        c21213817tF.LIZIZ(iAssetsModel, zU60);
    }

    public static final void run$1(AActionS1S0201100_43 aActionS1S0201100_43) {
        C21213817tF c21213817tF = (C21213817tF) aActionS1S0201100_43.l0;
        IAssetsModel iAssetsModel = (IAssetsModel) aActionS1S0201100_43.l1;
        int i = aActionS1S0201100_43.i2;
        long j = aActionS1S0201100_43.j3;
        boolean zU60 = c21213817tF.a.u60(iAssetsModel, null, i, AssetDownloadPriority.NORMAL);
        c21213817tF.b.put(Long.valueOf(iAssetsModel.getId()), Long.valueOf(j));
        c21213817tF.LIZIZ(iAssetsModel, zU60);
    }

    public static final void run$2(AActionS1S0201100_43 aActionS1S0201100_43) {
        C21213817tF c21213817tF = (C21213817tF) aActionS1S0201100_43.l0;
        IAssetsModel iAssetsModel = (IAssetsModel) aActionS1S0201100_43.l1;
        int i = aActionS1S0201100_43.i2;
        long j = aActionS1S0201100_43.j3;
        boolean zGU = c21213817tF.a.gU(iAssetsModel, i);
        c21213817tF.b.put(Long.valueOf(iAssetsModel.getId()), Long.valueOf(j));
        c21213817tF.LIZIZ(iAssetsModel, zGU);
    }

    public AActionS1S0201100_43(C21213817tF c21213817tF, IAssetsModel iAssetsModel, int i, long j, int i2) {
        this.$t = i2;
        this.l0 = c21213817tF;
        this.l1 = iAssetsModel;
        this.i2 = i;
        this.j3 = j;
    }
}
