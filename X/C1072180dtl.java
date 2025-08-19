package X;

import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.ShareExtServiceImpl;
import com.ss.android.ugc.aweme.share.improve.action.DownloadAction;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dtl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072180dtl {
    public static final void LIZ(Context context, Aweme aweme, int i, String str, String downloadMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(downloadMethod, "downloadMethod");
        if ((context instanceof Activity) && str != null && aweme != null) {
            DownloadAction downloadActionLJIJJ = ShareExtServiceImpl.LJJIJL().LJIJJ((Activity) context, aweme, str, downloadMethod, null);
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.itemType("aweme");
            builder.getClass();
            SharePackage sharePackage = new SharePackage(builder);
            sharePackage.getExtras().putIntegerArrayList("index_list", CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(i)));
            if (downloadActionLJIJJ != null) {
                downloadActionLJIJJ.execute(context, sharePackage);
            }
        }
    }
}
