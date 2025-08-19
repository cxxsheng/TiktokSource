package X;

import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.filter.FilterBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RcH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703740RcH implements InterfaceC713140RrR {
    public final /* synthetic */ IEffectController LIZ;

    public C703740RcH(IEffectController iEffectController) {
        this.LIZ = iEffectController;
    }

    @Override // X.InterfaceC713140RrR
    public final float LIZ(FilterBean filterBean) {
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        float fLIZLLL = C1369560ldP.LIZLLL(filterBean);
        if (fLIZLLL == 0.0f) {
            IEffectController iEffectController = this.LIZ;
            String filterFolder = filterBean.getFilterFolder();
            Intrinsics.checkNotNullExpressionValue(filterFolder, "getFilterFolder(...)");
            return iEffectController.getFilterIntensity(filterFolder);
        }
        return fLIZLLL;
    }
}
