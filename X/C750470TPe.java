package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.FilterModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750470TPe implements InterfaceC749250TKm<FilterModel> {
    public final VideoPublishEditModel LIZ;

    public C750470TPe(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(FilterModel filterModel) {
        FilterModel filterModel2 = filterModel;
        if (filterModel2 != null) {
            this.LIZ.setFilterModel(filterModel2);
        }
    }
}
