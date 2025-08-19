package X;

import android.net.Uri;
import android.text.TextUtils;
import bytedance.io.BdFileSystem;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KeR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C526720KeR {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        if (LIZJ(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("file://");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    @JvmStatic
    public static final UrlModel LIZIZ(String str) {
        UrlModel urlModel = new UrlModel();
        if (urlModel.getUrlList() == null) {
            urlModel.setUrlList(new ArrayList(1));
        }
        if (LIZJ(str)) {
            List<String> urlList = urlModel.getUrlList();
            Intrinsics.checkNotNull(urlList);
            urlList.add(0, str);
        }
        List<String> urlList2 = urlModel.getUrlList();
        Intrinsics.checkNotNull(urlList2);
        if (urlList2.isEmpty()) {
            List<String> urlList3 = urlModel.getUrlList();
            Intrinsics.checkNotNull(urlList3);
            urlList3.add("error_picture_path");
        }
        return urlModel;
    }

    @JvmStatic
    public static final boolean LIZJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (new File(str).exists() || BdFileSystem.isUriExists(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(str))) {
                return true;
            }
            return false;
        }
        return false;
    }
}
