package X;

import androidx.core.util.Consumer;
import com.bytedance.android.live.browser.jsbridge.base.ShareItemResultModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.ICommentService;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n6a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1426090n6a extends AbstractC1411970mjo<C1426100n6b, ShareItemResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1426100n6b params = (C1426100n6b) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZIZ = params.LIZIZ();
        String str = "";
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        String strLIZJ = params.LIZJ();
        if (strLIZJ != null) {
            str = strLIZJ;
        }
        C1428380nAH c1428380nAH = new C1428380nAH(strLIZIZ, str, params.LIZ(), params.LIZLLL(), null, 16);
        ICommentService iCommentService = (ICommentService) ServiceManager.getService(ICommentService.class);
        if (iCommentService != null) {
            iCommentService.startInteractivityShare(c1428380nAH, new Consumer() { // from class: X.0Blc
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v0, types: [X.0Blb] */
                /* JADX WARN: Type inference failed for: r1v1, types: [X.0Blb] */
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj2) {
                    if (((Boolean) obj2).booleanValue()) {
                        C1426090n6a c1426090n6a = this.LIZ;
                        ShareItemResultModel shareItemResultModel = new ShareItemResultModel();
                        ?? r1 = new Object() { // from class: X.0Blb

                            @SerializedName("success")
                            public Boolean LIZ;

                            public final void LIZ(Boolean bool) {
                                this.LIZ = bool;
                            }
                        };
                        r1.LIZ(Boolean.TRUE);
                        shareItemResultModel.LIZ(r1);
                        c1426090n6a.finishWithResult(shareItemResultModel);
                        return;
                    }
                    C1426090n6a c1426090n6a2 = this.LIZ;
                    ShareItemResultModel shareItemResultModel2 = new ShareItemResultModel();
                    ?? r12 = new Object() { // from class: X.0Blb

                        @SerializedName("success")
                        public Boolean LIZ;

                        public final void LIZ(Boolean bool) {
                            this.LIZ = bool;
                        }
                    };
                    r12.LIZ(Boolean.FALSE);
                    shareItemResultModel2.LIZ(r12);
                    c1426090n6a2.finishWithResult(shareItemResultModel2);
                }
            });
        }
    }
}
