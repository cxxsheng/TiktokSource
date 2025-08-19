package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.shortvideo.model.ImageExtraBizModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JfX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501920JfX {
    public static final void LIZ(JSONObject json, ImageAlbumData imageAlbumData) throws JSONException {
        int i;
        List<String> mentionUser;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(imageAlbumData, "imageAlbumData");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = imageAlbumData.getImageAlbumItems().iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            ImageExtraBizModel imageExtraBizModel = ((ImageEditBean) it.next()).getImageExtraBizModel();
            if (imageExtraBizModel != null && (mentionUser = imageExtraBizModel.getMentionUser()) != null && (!mentionUser.isEmpty())) {
                arrayList.addAll(mentionUser);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            String strRelease = "";
            while (it2.hasNext()) {
                Object next = it2.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append((String) next);
                strRelease = StringBuilderCache.release(sb);
                if (i != arrayList.size() - 1) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(',');
                    strRelease = StringBuilderCache.release(sb2);
                }
                i = i2;
            }
            json.put("ny23_mentions", strRelease);
        }
    }
}
