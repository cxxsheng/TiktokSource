package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l25, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346420l25 {
    public static UrlModel LIZ;
    public static UrlModel LIZIZ;

    public static UrlModel LIZ() {
        boolean zIsNightMode = TiktokSkinHelper.isNightMode();
        Integer numValueOf = Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W);
        if (zIsNightMode) {
            if (LIZ == null) {
                UrlModel urlModel = new UrlModel();
                LIZ = urlModel;
                Intrinsics.checkNotNull(urlModel);
                urlModel.setHeight(numValueOf);
                UrlModel urlModel2 = LIZ;
                Intrinsics.checkNotNull(urlModel2);
                urlModel2.setWidth(numValueOf);
                ArrayList arrayList = new ArrayList(2);
                UrlModel urlModel3 = LIZ;
                Intrinsics.checkNotNull(urlModel3);
                urlModel3.setUri("aweme-client-static-resource/profile_default_cover.png");
                arrayList.add("https://p3.douyinpic.com/aweme-client-static-resource/profile_default_cover.png~tplv-obj.image");
                arrayList.add("https://p6.douyinpic.com/aweme-client-static-resource/profile_default_cover.png~tplv-obj.image");
                arrayList.add("https://p9.douyinpic.com/aweme-client-static-resource/profile_default_cover.png~tplv-obj.image");
                UrlModel urlModel4 = LIZ;
                Intrinsics.checkNotNull(urlModel4);
                urlModel4.setUrlList(arrayList);
            }
            return LIZ;
        }
        if (LIZIZ == null) {
            UrlModel urlModel5 = new UrlModel();
            LIZIZ = urlModel5;
            Intrinsics.checkNotNull(urlModel5);
            urlModel5.setHeight(numValueOf);
            UrlModel urlModel6 = LIZIZ;
            Intrinsics.checkNotNull(urlModel6);
            urlModel6.setWidth(numValueOf);
            ArrayList arrayList2 = new ArrayList(2);
            UrlModel urlModel7 = LIZIZ;
            Intrinsics.checkNotNull(urlModel7);
            urlModel7.setUri("aweme-client-static-resource/profile_white_cover.jpeg");
            arrayList2.add("https://p3.douyinpic.com/aweme-client-static-resource/profile_white_cover.jpeg~tplv-obj.image");
            arrayList2.add("https://p6.douyinpic.com/aweme-client-static-resource/profile_white_cover.jpeg~tplv-obj.image");
            arrayList2.add("https://p9.douyinpic.com/aweme-client-static-resource/profile_white_cover.jpeg~tplv-obj.image");
            UrlModel urlModel8 = LIZIZ;
            Intrinsics.checkNotNull(urlModel8);
            urlModel8.setUrlList(arrayList2);
        }
        return LIZIZ;
    }
}
