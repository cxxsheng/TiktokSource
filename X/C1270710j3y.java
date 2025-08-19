package X;

import android.text.TextUtils;
import com.bytedance.dataplatform.ExperimentManager;
import com.ss.android.sdk.app.ABVidStrategyExp;
import com.ss.android.sdk.app.AbTestSdkInitTask;
import com.ss.android.ugc.aweme.ab.BgTaskOptAB;

/* renamed from: X.0j3y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final /* synthetic */ class C1270710j3y implements InterfaceC1270690j3w {
    public final /* synthetic */ AbTestSdkInitTask LIZ;

    public /* synthetic */ C1270710j3y(AbTestSdkInitTask abTestSdkInitTask) {
        this.LIZ = abTestSdkInitTask;
    }

    public final String LIZ(String str) {
        AbTestSdkInitTask abTestSdkInitTask = this.LIZ;
        abTestSdkInitTask.getClass();
        if (!ABVidStrategyExp.LIZIZ()) {
            return "";
        }
        if (!TextUtils.isEmpty(abTestSdkInitTask.a) && ((Boolean) BgTaskOptAB.LIZJ.getValue()).booleanValue()) {
            return abTestSdkInitTask.a;
        }
        String strLIZLLL = ExperimentManager.LIZLLL(str);
        if (strLIZLLL != null) {
            C02EF.LJIIIIZZ.getClass();
            C02EF.LJFF(strLIZLLL);
        }
        C02EF.LJIIIIZZ.getClass();
        abTestSdkInitTask.a = C02EF.LIZJ();
        return abTestSdkInitTask.a;
    }
}
