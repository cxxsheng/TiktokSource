package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdDataManagerSelector;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18T7, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18T7 implements C18T0 {
    @Override // X.C18T0
    public final C21330518Su LIZ(C21330618Sv interceptorContext) {
        Intrinsics.checkNotNullParameter(interceptorContext, "interceptorContext");
        String str = interceptorContext.LIZJ;
        if (str != null && str.length() != 0) {
            C18NF.LIZ(str, new C19893412ll("meta_cost"));
            SplashAdDataManagerSelector splashAdDataManagerSelector = SplashAdDataManagerSelector.LIZ;
            C18TA c18taLJFF = splashAdDataManagerSelector.LJFF(str);
            C18NF.LIZ(str, new C19893412ll("meta_cost"));
            if (c18taLJFF == null) {
                return new C21330518Su(LivePhotoEditExperiments.DEFAULT, 2, "opt filter aweme null");
            }
            if (c18taLJFF.LIZLLL < System.currentTimeMillis() / 1000) {
                return new C21330518Su(502, 4, "opt filter aweme 过期");
            }
            if (c18taLJFF.LJ) {
                return new C21330518Su(501, 3, "opt filter isDataInvalid");
            }
            if (!splashAdDataManagerSelector.LIZ(str)) {
                return new C21330518Su(503, 9, "opt filter 数据加载失败");
            }
            if (interceptorContext.LJI) {
                splashAdDataManagerSelector.LJII(str);
            }
            return new C21330518Su();
        }
        return new C21330518Su(20503, 10008, "opt splashAdId null");
    }
}
