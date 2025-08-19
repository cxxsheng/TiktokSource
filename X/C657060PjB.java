package X;

import android.net.Uri;
import com.bytedance.android.livesdk.chatroom.VideoPlayDataContext;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PjB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C657060PjB {
    public static VideoPlayDataContext LIZJ() {
        VideoPlayDataContext videoPlayDataContext;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("VideoPlay");
        if (!(c1627510sLSLJFF instanceof VideoPlayDataContext) || (videoPlayDataContext = (VideoPlayDataContext) c1627510sLSLJFF) == null) {
            return null;
        }
        return videoPlayDataContext;
    }

    public static C636800Orb LIZIZ() {
        VideoPlayDataContext videoPlayDataContextLIZJ = LIZJ();
        if (videoPlayDataContextLIZJ == null) {
            return null;
        }
        C636800Orb value = videoPlayDataContextLIZJ.bl1().getValue();
        List<C636800Orb> value2 = videoPlayDataContextLIZJ.Zk1().getValue();
        return (C636800Orb) CollectionsKt___CollectionsKt.getOrNull(value2, CollectionsKt___CollectionsKt.indexOf((List<? extends C636800Orb>) value2, value) + 1);
    }

    public static String LIZ(String str, String str2, String str3) {
        UrlBuilder urlBuilder = new UrlBuilder(str);
        urlBuilder.addParam("current_video_id", str2);
        urlBuilder.addParam("video_ids", str3);
        String strEncode = Uri.encode(urlBuilder.build());
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return strEncode;
    }
}
