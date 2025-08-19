package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.WebSharePackage;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.15nJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20667415nJ extends C1094140eTB {
    public C20667415nJ() {
        super((String) null, 3);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        WebSharePackage webSharePackage;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!TextUtils.isEmpty(sharePackage.getUrl()) && !TextUtils.isEmpty(sharePackage.getExtras().getString("thumb_url")) && !TextUtils.isEmpty(sharePackage.getDescription()) && (sharePackage instanceof WebSharePackage) && (webSharePackage = (WebSharePackage) sharePackage) != null) {
            if (StringsKt__StringsKt.isBlank(webSharePackage.getDescription())) {
                SharePackage.Builder builder = webSharePackage.toBuilder();
                builder.LIZ(webSharePackage.getTitle());
                webSharePackage = new WebSharePackage(builder);
            }
            if (context instanceof Activity) {
                new QrCodeSharePlatformAction(11, webSharePackage, null, null, 12).execute(context, webSharePackage);
            }
        }
    }
}
