package X;

import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.ugc.aweme.creative.FilterModel;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S4q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719650S4q implements InterfaceC718640S0t {
    public final CreationData a;
    public final InfiniPackData b;

    @Override // X.InterfaceC718640S0t
    public final boolean enableSinglePhotoWYSWYG() {
        return true;
    }

    @Override // X.InterfaceC718640S0t
    public final int getPresenterVideoEditorType() {
        return 0;
    }

    @Override // X.InterfaceC718640S0t
    public final boolean isCanvasMode() {
        return true;
    }

    @Override // X.InterfaceC718640S0t
    public final MainBusinessContext getPresenterMainBusinessContext() {
        return this.a.getMainBusinessContext();
    }

    @Override // X.InterfaceC718640S0t
    public final boolean isEnableOptimizedRatioMask() {
        if (this.a.getEditContextModel().getEnableOptimizedRatioMask() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC718640S0t
    public final FilterModel getPresenterFilterModel() {
        FilterModel filterModel = this.b.getFilterModel();
        if (filterModel == null) {
            return new FilterModel(null, null, null, null, 0, null, null, null, null);
        }
        return filterModel;
    }

    @Override // X.InterfaceC718640S0t
    public final Pair<Integer, Integer> getOriginSize() {
        return TuplesKt.to(Integer.valueOf(this.b.getSyntheticData().getOriginalWidthOnSurface()), Integer.valueOf(this.b.getSyntheticData().getOriginalHeightOnSurface()));
    }

    @Override // X.InterfaceC718640S0t
    public final Pair<Integer, Integer> getOutputSize() {
        return TuplesKt.to(Integer.valueOf(this.b.getSyntheticData().getPreviewDrawWidth()), Integer.valueOf(this.b.getSyntheticData().getPreviewDrawHeight()));
    }

    @Override // X.InterfaceC718640S0t
    public final Pair<Integer, Integer> getSingleImageSize() {
        return TuplesKt.to(Integer.valueOf(this.b.getSyntheticData().getPreviewDrawWidth()), Integer.valueOf(this.b.getSyntheticData().getPreviewDrawHeight()));
    }

    public C719650S4q(CreationData creationData, int i) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.a = creationData;
        this.b = creationData.getEditorData().getPackData().get(i == -1 ? 0 : i);
    }
}
