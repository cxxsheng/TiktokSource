package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kVO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1326150kVO {
    public static final UrlModel LIZ(Aweme aweme) {
        ImageInfo imageInfo;
        List<ImageInfo> imageInfos = aweme.getImageInfos();
        if (imageInfos != null && (imageInfo = imageInfos.get(0)) != null) {
            return imageInfo.getLabelThumb();
        }
        return null;
    }

    public static void LIZJ(Bundle bundle, String key, List list) {
        UrlModel cover;
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        int i = 0;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                if (aweme.getAwemeType() == 2) {
                    UrlModel urlModelLIZ = LIZ(aweme);
                    if (urlModelLIZ != null) {
                        arrayList.add(urlModelLIZ);
                    }
                } else {
                    Video video = aweme.getVideo();
                    if (video != null && (cover = video.getCover()) != null) {
                        arrayList.add(cover);
                    }
                }
                i++;
                if (i >= 3) {
                    break;
                }
            }
            if (arrayList.size() >= 3) {
                bundle.putString(key, JsonParseUtils.LIZLLL(arrayList));
            }
        }
    }

    public static final void LIZIZ(Bundle bundle, List list, int i) {
        UrlModel cover;
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        int i2 = 0;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList<String> arrayList2 = new ArrayList<>();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                String str = "";
                if (aweme.getAwemeType() == 2) {
                    UrlModel urlModelLIZ = LIZ(aweme);
                    if (urlModelLIZ != null && !TextUtils.isEmpty(aweme.getAid())) {
                        arrayList.add(urlModelLIZ);
                        String aid = aweme.getAid();
                        if (aid != null) {
                            str = aid;
                        }
                        arrayList2.add(str);
                    }
                } else {
                    Video video = aweme.getVideo();
                    if (video != null && (cover = video.getCover()) != null && !TextUtils.isEmpty(aweme.getAid())) {
                        arrayList.add(cover);
                        String aid2 = aweme.getAid();
                        if (aid2 != null) {
                            str = aid2;
                        }
                        arrayList2.add(str);
                    }
                }
                i2++;
                if (i2 >= i) {
                    break;
                }
            }
            if (arrayList.size() >= i) {
                bundle.putString("aweme_cover_list", JsonParseUtils.LIZLLL(arrayList));
                bundle.putStringArrayList("aweme_id_list", arrayList2);
            }
        }
    }
}
