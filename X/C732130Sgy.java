package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference;
import com.ss.ugc.aweme.creative.FilterModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sgy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732130Sgy {
    public static final void LIZ(FilterModel filterModel, String sessionId) {
        Intrinsics.checkNotNullParameter(filterModel, "<this>");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (TextUtils.isEmpty(sessionId)) {
            return;
        }
        FilterModelSessionReference filterModelSessionReference = (FilterModelSessionReference) C02ZG.LIZ(sessionId, FilterModelSessionReference.class);
        filterModelSessionReference.setFilter(filterModel.getFilter());
        filterModelSessionReference.setFilterIntensity(filterModel.getFilterIntensity());
        filterModelSessionReference.setEditFilterId(filterModel.getEditFilterId());
        filterModelSessionReference.setEditFilterLabel(filterModel.getEditFilterLabel());
        filterModelSessionReference.setFilterLocalPath(filterModel.getFilterLocalPath());
        filterModelSessionReference.setSelectedFilterResId(filterModel.getSelectedFilterResId());
        filterModelSessionReference.setEditedWithLightingFilter(filterModel.getEditedWithLightingFilter());
    }
}
