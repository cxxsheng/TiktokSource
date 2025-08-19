package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.bridge.method.abs.AppInfoResultModel;
import com.bytedance.android.monitorV2.AnnieXMonitorConstants;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0oba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1483750oba extends AbstractC1410640mhf<JSONObject, AppInfoResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext callContext) {
        String str;
        AppInfoResultModel appInfoResultModel = new AppInfoResultModel();
        C1482800oa3.LIZIZ.getClass();
        appInfoResultModel.LIZ(String.valueOf(C1482780oa1.LIZ.LIZ));
        appInfoResultModel.LIZLLL(String.valueOf(AnnieXMonitorConstants.LIZ()));
        try {
            str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(callContext.getContext().getPackageManager(), callContext.getContext().getPackageName(), 0).versionName;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.br.met.AppInfoMethod", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            C1482800oa3.LIZIZ.getClass();
            str = C1482780oa1.LIZ.LIZJ;
        }
        appInfoResultModel.LIZIZ(str);
        C1482800oa3.LIZIZ.getClass();
        appInfoResultModel.LJII(C1482780oa1.LIZ.LIZJ);
        appInfoResultModel.LJIIIIZZ(str);
        String strLJLJLJ = ((InterfaceC1483760obb) Annie.LJIIIIZZ(InterfaceC1483760obb.class)).LJLJLJ();
        if (strLJLJLJ != null) {
            appInfoResultModel.LJIIIZ(strLJLJLJ);
        }
        appInfoResultModel.LIZJ(AppInfoResultModel.Code.Success);
        appInfoResultModel.LJ(NetworkUtils.getNetworkAccessType(callContext.getContext().getApplicationContext()));
        appInfoResultModel.LJFF(Integer.valueOf(C1539540q3Z.LJFF()));
        appInfoResultModel.LJI(Integer.valueOf(C1539540q3Z.LJI()));
        finishWithResult(appInfoResultModel);
    }
}
