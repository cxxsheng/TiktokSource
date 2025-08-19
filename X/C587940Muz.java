package X;

import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.shopping.api.mall.model.BffBizInfo;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Muz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587940Muz {
    public static C588000Mv5 LIZ(String result, String str) {
        ECHybridListDTO feed;
        String ecSceneId;
        BffBizInfo bizInfo;
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            HomePageDTO homePageDTO = (HomePageDTO) C591350N1e.LIZIZ(result, HomePageDTO.class);
            if (homePageDTO != null) {
                if (str != null && str.length() != 0) {
                    C587910Muw.LIZ(homePageDTO, str);
                }
                HomePageBffDTO bff = homePageDTO.getBff();
                if (bff != null && (feed = bff.getFeed()) != null) {
                    ECHybridListDTO.Companion companion = ECHybridListDTO.Companion;
                    HomePageBffDTO bff2 = homePageDTO.getBff();
                    if (bff2 != null && (bizInfo = bff2.getBizInfo()) != null) {
                        ecSceneId = bizInfo.getEcSceneId();
                    } else {
                        ecSceneId = null;
                    }
                    C589820My1 c589820My1 = new C589820My1(1, ecSceneId, 62);
                    companion.getClass();
                    return new C588000Mv5(result, homePageDTO, feed, ECHybridListDTO.Companion.LIZLLL(feed, false, c589820My1));
                }
            }
            Result.m1866constructorimpl(null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.f.hel.mal40", "vaoforires4", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return new C588000Mv5(result, null, null, null);
    }
}
