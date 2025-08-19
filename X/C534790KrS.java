package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.c2page.common.c2_image.store.util.StoreFileHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KrS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534790KrS {
    public static final String LIZIZ(Aweme aweme) {
        if (aweme != null && aweme.getAid() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("avatar_");
            sb.append(aweme.getAid());
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public static final String LIZJ(Aweme aweme) {
        if (aweme != null && aweme.getAid() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cover_");
            sb.append(aweme.getAid());
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public static final void LIZ(UrlModel urlModel, String str) {
        List<String> arrayList;
        if (StringExtKt.isNotNullOrEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file://");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            List<String> urlList = urlModel.getUrlList();
            if (urlList == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) urlList)) == null) {
                arrayList = new ArrayList<>();
            }
            if (!arrayList.contains(strRelease)) {
                arrayList.add(0, strRelease);
            }
            urlModel.setUrlList(arrayList);
        }
    }

    public static final String LIZLLL(String str, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (str == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".0");
        File file = new File(StoreFileHelper.LIZ(scene), StringBuilderCache.release(sb));
        if (!file.exists()) {
            return null;
        }
        return file.getAbsolutePath();
    }
}
