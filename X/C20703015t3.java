package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15t3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20703015t3 {
    public static final ShareInfo LIZIZ(ShareInfo shareInfo) {
        if (shareInfo == null) {
            ShareInfo shareInfo2 = new ShareInfo();
            shareInfo2.setShareTitle("");
            shareInfo2.setBoolPersist(0);
            shareInfo2.setShareDesc("");
            shareInfo2.setShareSignatureDesc("");
            shareInfo2.setShareSignatureUrl("");
            shareInfo2.setShareUrl("");
            shareInfo2.setShareQuote("");
            return shareInfo2;
        }
        return shareInfo;
    }

    public static final String LIZJ(UrlModel urlModel) {
        List<String> urlList;
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null) {
            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        }
        return null;
    }

    public static final String LIZ(String str, InterfaceC1094210eTI channel) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(channel, "channel");
        return ShareUtilImpl.LJJJLIIL().LJIJ(str, channel.key(), true);
    }
}
