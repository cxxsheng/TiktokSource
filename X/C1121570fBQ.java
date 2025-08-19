package X;

import com.bytedance.android.live.browser.jsbridge.base.UgRequestShowDesktopGuideResultModel;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0fBQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121570fBQ extends AbstractC1409370mfc<C1121580fBR, UgRequestShowDesktopGuideResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        String string;
        JSONObject jSONObject;
        boolean zBooleanValue;
        Integer numLJ;
        C1121580fBR model = (C1121580fBR) obj;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLJI = model.LJI();
        String str = "";
        if (strLJI == null) {
            strLJI = "";
        }
        String strLIZ = model.LIZ();
        if (strLIZ != null) {
            str = strLIZ;
        }
        String strLIZJ = model.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "none_guide";
        }
        String strLJFF = model.LJFF();
        if (strLJFF == null) {
            strLJFF = "passAll";
        }
        if (model.LJ() == null || (numLJ = model.LJ()) == null || (string = numLJ.toString()) == null) {
            string = ProfileManager.VERSION;
        }
        JsonObject jsonObjectLIZIZ = model.LIZIZ();
        if (jsonObjectLIZIZ == null || (jSONObject = FormatExtensionKtKt.toJSONObject(jsonObjectLIZIZ)) == null) {
            jSONObject = new JSONObject();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb.append(strTryGetDeviceId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData(strLJI, str, strLIZJ, strLJFF, string, StringBuilderCache.release(sb), jSONObject);
        Boolean boolLIZLLL = model.LIZLLL();
        if (boolLIZLLL != null) {
            zBooleanValue = boolLIZLLL.booleanValue();
        } else {
            zBooleanValue = false;
        }
        DesktopAppServiceImpl.LJIIZILJ().LJIILIIL(desktopRequestData.LIZ, desktopRequestData.getEnterFrom(), new InterfaceC1110430etS() { // from class: X.0fBM
            @Override // X.InterfaceC1110430etS
            public final void LJIILIIL(C1110350etK sceneInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIJI(C1110240et9 desktopAppStatusChangeInfo) {
                Intrinsics.checkNotNullParameter(desktopAppStatusChangeInfo, "desktopAppStatusChangeInfo");
            }

            @Override // X.InterfaceC1110430etS
            public final void LJ(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                C1105450elQ.LJ(c1110350etK, c1110230et8);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJFF(C1110350etK c1110350etK, C1110250etA c1110250etA) {
                C1105450elQ.LIZLLL(c1110350etK, c1110250etA);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIILJJIL(C1110350etK c1110350etK, C1110250etA c1110250etA) {
                C1105450elQ.LIZ(c1110350etK, c1110250etA);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJIILLIIL(C1110350etK c1110350etK, C1110230et8 c1110230et8) {
                C1105450elQ.LIZIZ(c1110350etK, c1110230et8);
            }

            @Override // X.InterfaceC1110430etS
            public final void LJII(C1110350etK sceneInfo, C1110230et8 desktopAppStrategyInfo) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopAppStrategyInfo, "desktopAppStrategyInfo");
                UgRequestShowDesktopGuideResultModel ugRequestShowDesktopGuideResultModel = new UgRequestShowDesktopGuideResultModel();
                ugRequestShowDesktopGuideResultModel.LIZ(UgRequestShowDesktopGuideResultModel.Code.Success);
                ugRequestShowDesktopGuideResultModel.LIZIZ(Boolean.TRUE);
                this.a.finishWithResult(ugRequestShowDesktopGuideResultModel);
            }

            @Override // X.InterfaceC1110430etS
            public final void LIZIZ(C1110350etK sceneInfo, String failType) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(failType, "failType");
                C1105450elQ.LJFF(sceneInfo, failType);
                UgRequestShowDesktopGuideResultModel ugRequestShowDesktopGuideResultModel = new UgRequestShowDesktopGuideResultModel();
                ugRequestShowDesktopGuideResultModel.LIZ(UgRequestShowDesktopGuideResultModel.Code.Failed);
                ugRequestShowDesktopGuideResultModel.LIZIZ(Boolean.FALSE);
                this.a.finishWithResult(ugRequestShowDesktopGuideResultModel);
            }
        });
        DesktopAppManager.INSTANCE.getClass();
        DesktopAppManager.LJIIZILJ(zBooleanValue, desktopRequestData);
    }
}
