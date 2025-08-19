package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.music_legacy.DownloadException;
import com.ss.android.ugc.music_legacy.MusicProviderConfig;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import java.io.File;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1DQs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2259911DQs {
    public static final List<String> LIZ(UrlModel urlModel) {
        List<String> mutableList;
        Intrinsics.checkNotNullParameter(urlModel, "<this>");
        List<String> urlList = urlModel.getUrlList();
        if (urlList != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) urlList)) != null) {
            mutableList.remove(LIZJ(urlModel));
            return mutableList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final String LIZJ(UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "<this>");
        List<String> urlList = urlModel.getUrlList();
        if (urlList != null) {
            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        }
        return null;
    }

    public static final boolean LIZLLL(DownloadException downloadException) {
        if (downloadException == null) {
            return false;
        }
        if (downloadException.getErrorCode() != 1006 && downloadException.getErrorCode() != 1007) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(UrlModel urlModel) {
        if (urlModel == null || TextUtils.isEmpty(urlModel.getUri())) {
            return false;
        }
        return !CollectionUtils.isEmpty(urlModel.getUrlList());
    }

    public static final String LJI(UrlModel urlModel) {
        if (urlModel != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UrlModel: ");
            sb.append(urlModel.getUrlList());
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public static final String LJFF(String str, String musicId, String str2) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        InterfaceC2259851DQm interfaceC2259851DQmLJ = IMusicExternalServiceKt.LIZ().LJ();
        if (interfaceC2259851DQmLJ != null && interfaceC2259851DQmLJ.LIZ() && str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            String strLIZ = C20063913Vq.LIZ(str2);
            Intrinsics.checkNotNull(strLIZ);
            return strLIZ;
        }
        if (!IMusicExternalServiceKt.LIZ().LJIIIZ().LJIILIIL() || str == null || str.length() <= 0) {
            return musicId;
        }
        String strLIZ2 = C20063913Vq.LIZ(Uri.parse(str).getPath());
        Intrinsics.checkNotNull(strLIZ2);
        return strLIZ2;
    }

    public static final boolean LIZIZ(String key, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strLIZ = C20063913Vq.LIZ(key);
        MusicProviderConfig.getInstance().getClass();
        File file = new File(MusicProviderConfig.LIZ(), strLIZ);
        if (file.exists() && file.isFile()) {
            C1234190i74.LIZ.LJFF().LJJIL(str, str2, str3, true);
            return true;
        }
        C1234190i74.LIZ.LJFF().LJJIL(str, str2, str3, false);
        return false;
    }
}
