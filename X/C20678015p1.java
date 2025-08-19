package X;

import android.content.Context;
import android.net.Uri;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15p1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20678015p1 extends AbstractC1085520eFH {
    public final SeriesStructV2 b;

    public C20678015p1(SeriesStructV2 series) {
        Intrinsics.checkNotNullParameter(series, "series");
        this.b = series;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        String uid;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().appendQueryParameter("report_type", "playlet").appendQueryParameter("object_id", this.b.seriesId);
        User user = this.b.author;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        ComplianceServiceProvider.reportService().LIZIZ(C1280360jJX.LIZIZ(context), builderAppendQueryParameter.appendQueryParameter("owner_id", uid));
    }
}
