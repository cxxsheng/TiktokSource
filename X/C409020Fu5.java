package X;

import com.bytedance.ies.ugc.aweme.classroom.bean.ImageInfo;
import com.bytedance.ies.ugc.aweme.classroom.bean.ImageUrl;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fu5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409020Fu5 {
    public static final String LIZ(List<ImageInfo> list) {
        List<ImageUrl> urlList;
        ImageUrl imageUrl;
        String url;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ImageInfo imageInfo = (ImageInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        if (imageInfo == null || (urlList = imageInfo.getUrlList()) == null || (imageUrl = (ImageUrl) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null || (url = imageUrl.getUrl()) == null) {
            return "";
        }
        return url;
    }
}
