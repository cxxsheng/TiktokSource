package X;

import android.content.Context;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.browser.jsbridge.base.OpenAnchorInputDialogResultModel;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mfS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1409270mfS extends AbstractC1409350mfa<C1409850mgO, OpenAnchorInputDialogResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, final CallContext context) {
        final C1409850mgO params = (C1409850mgO) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        LivePluginSPIManager.LJFF.getClass();
        C2320471Fla c2320471Fla = (C2320471Fla) LivePluginSPIManager.LIZLLL(IBroadcastService.class);
        c2320471Fla.LJ(new C04QC<IBroadcastService>() { // from class: X.0mfT
            @Override // X.C04QC
            public final void onSuccess(IBroadcastService service, String track) {
                int iIntValue;
                Intrinsics.checkNotNullParameter(service, "service");
                Intrinsics.checkNotNullParameter(track, "track");
                IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
                Context context2 = context.getContext();
                Integer numLIZ = params.LIZ();
                if (numLIZ != null) {
                    iIntValue = numLIZ.intValue();
                } else {
                    iIntValue = 0;
                }
                String strLIZIZ = params.LIZIZ();
                final C1409270mfS c1409270mfS = this;
                iBroadcastService.showAnchorManagerInputDialog(context2, iIntValue, strLIZIZ, new InterfaceC1447990nfu() { // from class: X.0mpL
                    @Override // X.InterfaceC1447990nfu
                    public final void onCancel() {
                        c1409270mfS.finishWithFailure(new Throwable("user action cancel"));
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0mpM] */
                    @Override // X.InterfaceC1447990nfu
                    public final void onComplete(String blockWord) {
                        Intrinsics.checkNotNullParameter(blockWord, "blockWord");
                        C1409270mfS c1409270mfS2 = c1409270mfS;
                        OpenAnchorInputDialogResultModel openAnchorInputDialogResultModel = new OpenAnchorInputDialogResultModel();
                        openAnchorInputDialogResultModel.LIZ(OpenAnchorInputDialogResultModel.Code.Success);
                        ?? r0 = new Object() { // from class: X.0mpM

                            @SerializedName("inputText")
                            public String LIZ;

                            public final void LIZ(String str) {
                                this.LIZ = str;
                            }
                        };
                        r0.LIZ(blockWord);
                        openAnchorInputDialogResultModel.LIZIZ(r0);
                        c1409270mfS2.finishWithResult(openAnchorInputDialogResultModel);
                    }
                });
            }
        });
        c2320471Fla.LJI();
        c2320471Fla.LIZ.LIZ();
        c2320471Fla.requireByUser("OpenAnchorInputDialogMethod");
    }
}
