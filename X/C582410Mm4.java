package X;

import android.content.Context;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.shopping.api.mall.model.BffBizInfo;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;

/* renamed from: X.0Mm4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C582410Mm4 {
    public static final ECHybridListVO LIZ(Context context, String str) {
        HomePageDTO homePageDTO;
        HomePageBffDTO bff;
        ECHybridListDTO feed;
        BffBizInfo bizInfo;
        String ecSceneId = null;
        if (context == null) {
            return null;
        }
        int i = 1;
        if (str == null || str.length() == 0) {
            str = "homepage_cache";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('{');
        sb.append(str);
        sb.append("}_lasted");
        String strLJ = C583750MoE.LJ(context, StringBuilderCache.release(sb));
        if (strLJ == null) {
            strLJ = "";
        }
        if (!LoaderUtils.INSTANCE.isNotNullOrEmpty(strLJ) || (homePageDTO = (HomePageDTO) GsonProtectorUtils.fromJson(new Gson(), strLJ, HomePageDTO.class)) == null || (bff = homePageDTO.getBff()) == null || (feed = bff.getFeed()) == null) {
            return null;
        }
        ECHybridListDTO.Companion companion = ECHybridListDTO.Companion;
        HomePageBffDTO bff2 = homePageDTO.getBff();
        if (bff2 != null && (bizInfo = bff2.getBizInfo()) != null) {
            ecSceneId = bizInfo.getEcSceneId();
        }
        C589820My1 c589820My1 = new C589820My1(i, ecSceneId, 62);
        companion.getClass();
        return ECHybridListDTO.Companion.LIZLLL(feed, true, c589820My1);
    }
}
