package X;

import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.FilterModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TOY, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TOY implements InterfaceC749240TKl<FilterModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final FilterModel LIZJ() {
        boolean z;
        FilterModelSessionReference filterModel = this.LIZ.getFilterModel();
        if (this.LIZ.getFilterModel().getEditFilterId() != null) {
            z = true;
        } else {
            z = false;
        }
        filterModel.setEditedWithLightingFilter(Boolean.valueOf(z));
        this.LIZ.getFilterModel().setFilterLocalPath(AVServiceImpl.LIZ().getFilterService().getFilter(this.LIZ.getFilterIndex()).getFilterFolder());
        FilterModel filterModelDataSnapshot = this.LIZ.getFilterModel().dataSnapshot();
        Intrinsics.checkNotNullExpressionValue(filterModelDataSnapshot, "dataSnapshot(...)");
        return filterModelDataSnapshot;
    }

    public C0TOY(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
