package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.locallife.aweme.groupon.basic.session.NearbyAppSessionManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceApi;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceResponse;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bPr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976760bPr {
    public static CommonResourceApi.ICommonResourceRetrofitApi LIZ(C976760bPr c976760bPr) {
        ArrayList arrayList = new ArrayList();
        c976760bPr.getClass();
        arrayList.addAll(CommonResourceApi.LIZIZ);
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).addInterceptors(arrayList).build().create(CommonResourceApi.ICommonResourceRetrofitApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (CommonResourceApi.ICommonResourceRetrofitApi) objCreate;
    }

    public final C09I5<CommonResourceResponse> LIZIZ(C976770bPs model) {
        String str;
        Intrinsics.checkNotNullParameter(model, "model");
        try {
            boolean zLIZ = C990220blZ.LIZ();
            CommonResourceApi.ICommonResourceRetrofitApi iCommonResourceRetrofitApiLIZ = LIZ(this);
            String str2 = model.LIZ;
            int i = model.LIZIZ;
            String str3 = model.LIZJ;
            String str4 = model.LIZLLL;
            int i2 = model.LJ;
            boolean z = model.LJIIJ;
            boolean zLIZIZ = NearbyUtils.LIZIZ();
            int i3 = model.LJFF;
            int i4 = model.LJII;
            String strLIZ = NearbyAppSessionManager.LIZ();
            int i5 = model.LJIIIIZZ;
            String str5 = model.LJI;
            String str6 = model.LJIIJJI;
            String str7 = model.LJIIL;
            String str8 = model.LJIILIIL;
            String str9 = model.LJIILJJIL;
            String str10 = model.LJIILL;
            C993790brK c993790brKLJIIL = C989900bl3.LJIIL(C979750bUg.LIZJ(Integer.valueOf(i5)));
            if (c993790brKLJIIL == null || (str = c993790brKLJIIL.LIZLLL) == null) {
                str = null;
            }
            String str11 = model.LJIILLIIL;
            String str12 = model.LJIIZILJ;
            C975690bO8.LIZ.getClass();
            return ResultKt.LIZIZ(iCommonResourceRetrofitApiLIZ.requestCommonResource(str2, zLIZ, i, str3, str4, i2, z, zLIZIZ, i3, i4, strLIZ, i5, str5, str6, str7, str8, str9, str10, str, str11, str12, C975690bO8.LIZ()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.com.com16.com382", "recomres2", "java/lang/Exception", ProfileManager.VERSION);
            return new C09IA(e);
        }
    }
}
