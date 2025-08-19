package Y;

import com.bytedance.android.debug.DebugAssetsManager;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import io.reactivex.functions.Action;

/* loaded from: classes39.dex */
public class AActionS52S0201000_43 implements Action {
    public final int $t;
    public int i2 = 1002;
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
        }
    }

    public static final void run$0(AActionS52S0201000_43 aActionS52S0201000_43) {
        ((DebugAssetsManager) aActionS52S0201000_43.l0).gU((IAssetsModel) aActionS52S0201000_43.l1, aActionS52S0201000_43.i2);
    }

    public static final void run$1(AActionS52S0201000_43 aActionS52S0201000_43) {
        ((AssetsService) aActionS52S0201000_43.l0).gU((IAssetsModel) aActionS52S0201000_43.l1, aActionS52S0201000_43.i2);
    }

    public AActionS52S0201000_43(AssetsService assetsService, IAssetsModel iAssetsModel, int i) {
        this.$t = i;
        this.l0 = assetsService;
        this.l1 = iAssetsModel;
    }

    public AActionS52S0201000_43(DebugAssetsManager debugAssetsManager, IAssetsModel iAssetsModel, int i) {
        this.$t = i;
        this.l0 = debugAssetsManager;
        this.l1 = iAssetsModel;
    }
}
