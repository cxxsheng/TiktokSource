package X;

import O.O;
import com.bytedance.android.live.browser.jsbridge.base.GetAssetsPathResultModel;
import com.bytedance.android.live.browser.jsbridge.newmethods.Code;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PFs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C646090PFs extends AbstractC667650Q0q<C646020PFl, GetAssetsPathResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0PFr] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        IAssetsManager iAssetsManagerMo306getAssetsManager;
        C646020PFl params = (C646020PFl) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            try {
                ((IGiftService) ServiceManager.LJIIJ(IGiftService.class)).initGiftResourceManager(C1621630sBy.LJI());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.get27", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            JsonObject jsonObject = new JsonObject();
            List<Long> listLIZ = params.LIZ();
            if (listLIZ != null) {
                IGiftService iGiftService = (IGiftService) ServiceManager.getService(IGiftService.class);
                if (iGiftService != null && (iAssetsManagerMo306getAssetsManager = iGiftService.mo306getAssetsManager()) != null) {
                    Iterator<T> it = listLIZ.iterator();
                    while (it.hasNext()) {
                        long jLongValue = ((Number) it.next()).longValue();
                        JsonObject jsonObject2 = new JsonObject();
                        String strAY0 = iAssetsManagerMo306getAssetsManager.AY0(jLongValue);
                        if (strAY0 == null) {
                            strAY0 = "";
                        }
                        Code code = Code.Downloaded;
                        if (strAY0.length() == 0) {
                            if (iAssetsManagerMo306getAssetsManager.Wa(jLongValue) != null) {
                                code = Code.NotReady;
                            } else {
                                code = Code.None;
                            }
                        }
                        new StringBuilder();
                        jsonObject2.addProperty(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, O.C("file://", strAY0));
                        jsonObject2.addProperty("code", Short.valueOf(code.getValue()));
                        jsonObject.add(String.valueOf(jLongValue), jsonObject2);
                    }
                } else {
                    finishWithFailure(new IllegalStateException("assetManager is null"));
                }
                GetAssetsPathResultModel getAssetsPathResultModel = new GetAssetsPathResultModel();
                ?? r0 = new Object() { // from class: X.0PFr

                    @SerializedName("assetsPath")
                    public JsonObject LIZ;

                    public final void LIZ(JsonObject jsonObject3) {
                        this.LIZ = jsonObject3;
                    }
                };
                r0.LIZ(jsonObject);
                getAssetsPathResultModel.LIZIZ(r0);
                getAssetsPathResultModel.LIZ(GetAssetsPathResultModel.Code.Success);
                finishWithResult(getAssetsPathResultModel);
                return;
            }
            finishWithFailure(new IllegalArgumentException("asset ids is empty"));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro1.j.new.get27", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            finishWithFailure(e2);
        }
    }
}
