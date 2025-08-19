package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.poi.model.PoiExtension;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.15qx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20690015qx {
    public static UrlModel LIZ(PoiExtension poiExtension) {
        List<PoiPhoto> list;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = null;
        if (poiExtension == null || (list = poiExtension.photos) == null) {
            return null;
        }
        if (!CollectionUtils.isEmpty(list)) {
            UrlModel urlModel = new UrlModel();
            PoiImageUrlModel poiImageUrlModel = list.get(0).picMedium;
            if (poiImageUrlModel != null) {
                urlModel.setUri(poiImageUrlModel.getUri());
                urlModel.setUrlList(poiImageUrlModel.getUrlList());
            }
            return urlModel;
        }
        StringBuilder sb = StringBuilderCache.get();
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (applicationContext != null) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext);
        }
        sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getPath());
        sb.append("/poi/poi_detail/share_cover");
        sb.append("/sharefallbackimg");
        sb.append(".jpg");
        String strRelease = StringBuilderCache.release(sb);
        UrlModel urlModel2 = new UrlModel();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("file://");
        sb2.append(strRelease);
        arrayList.add(StringBuilderCache.release(sb2));
        urlModel2.setUrlList(arrayList);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("file://");
        sb3.append(strRelease);
        urlModel2.setUri(StringBuilderCache.release(sb3));
        return urlModel2;
    }
}
