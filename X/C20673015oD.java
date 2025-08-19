package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.action.BaseCopyAction;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15oD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20673015oD extends BaseCopyAction {
    public final String c;
    public final String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20673015oD(String currentUrl, String str) {
        super(11, "", true);
        Intrinsics.checkNotNullParameter(currentUrl, "currentUrl");
        this.c = currentUrl;
        this.d = str;
    }

    @Override // com.ss.android.ugc.aweme.share.action.BaseCopyAction, com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        String strRelease;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String url = sharePackage.getUrl();
        if (url != null && url.length() != 0) {
            strRelease = sharePackage.getUrl();
        } else {
            strRelease = this.c;
        }
        if (!TextUtils.isEmpty(this.d)) {
            Uri.Builder builderBuildUpon = Uri.parse(strRelease).buildUpon();
            builderBuildUpon.appendQueryParameter("schema_type", "11");
            String strLJJIJIIJI = ShareProxyService.extService().LJJIJIIJI(builderBuildUpon.toString(), null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJJIJIIJI);
            sb.append(' ');
            sb.append(this.d);
            strRelease = StringBuilderCache.release(sb);
        }
        LIZ(context, strRelease);
    }
}
