package X;

import android.content.Context;
import android.net.Uri;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15oy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20677715oy extends AbstractC1085520eFH {
    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String identifier = sharePackage.getIdentifier();
        String string = sharePackage.getExtras().getString("author_id", "");
        ComplianceServiceProvider.reportService().LIZIZ(C1280360jJX.LIZIZ(context), new Uri.Builder().appendQueryParameter("report_type", "collects").appendQueryParameter("object_id", identifier).appendQueryParameter("owner_id", string).appendQueryParameter("enter_from", "report_collection_folder"));
        ComplianceServiceProvider.reportService().LIZLLL("", "collects", identifier, string, "");
    }
}
