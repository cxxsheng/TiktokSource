package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.playable.UrlSectionInfo;
import com.ss.android.ugc.aweme.playable.ad3dvideo.service.IPlayable3dVideoService;
import com.ss.android.ugc.aweme.playable.ad3dvideo.service.Playable3dVideoServiceImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FxW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411150FxW {
    public static final Map<String, Aweme> LIZ = new LinkedHashMap();

    public static void LIZ(List alphaVideoModel, String str, AwemeRawAd awemeRawAd) {
        IPlayable3dVideoService iPlayable3dVideoServiceLIZIZ;
        Intrinsics.checkNotNullParameter(alphaVideoModel, "alphaVideoModel");
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        ArrayList arrayList = new ArrayList();
        Iterator it = alphaVideoModel.iterator();
        while (it.hasNext()) {
            String url = ((UrlSectionInfo) it.next()).getUrl();
            if (url != null) {
                arrayList.add(url);
            }
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlayable3dVideoService.class, false);
        if (serviceFromMap != null) {
            iPlayable3dVideoServiceLIZIZ = (IPlayable3dVideoService) serviceFromMap;
        } else {
            iPlayable3dVideoServiceLIZIZ = Playable3dVideoServiceImpl.LIZIZ();
        }
        iPlayable3dVideoServiceLIZIZ.LIZ(arrayList, str, awemeRawAd);
    }
}
