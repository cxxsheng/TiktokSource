package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.jsbridge.base.IResultModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mlo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413210mlo extends AbstractC1412610mkq<C1413230mlq, C1413220mlp> {
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0mlr] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0mlp, java.lang.Object] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        boolean z;
        int i;
        C1413230mlq params = (C1413230mlq) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getContext() instanceof FragmentActivity) {
            String strLIZ = params.LIZ();
            if (strLIZ != null && strLIZ.length() != 0) {
                HashMap<String, String> map = (HashMap) GsonProtectorUtils.fromJson(GsonHelper.get(), params.LIZIZ(), new TypeToken<HashMap<String, String>>() { // from class: X.089K
                }.getType());
                if (map == null) {
                    map = new HashMap<>();
                }
                IHostLiveLocalLife iHostLiveLocalLife = (IHostLiveLocalLife) ServiceManager.getService(IHostLiveLocalLife.class);
                if (iHostLiveLocalLife != null && iHostLiveLocalLife.updateSessionInfo(strLIZ, map)) {
                    z = true;
                } else {
                    z = false;
                }
                ?? r2 = new IResultModel() { // from class: X.0mlp

                    @SerializedName("code")
                    public Number LIZ;

                    @SerializedName("data")
                    public C1413240mlr LIZIZ;

                    @Override // com.bytedance.android.live.browser.jsbridge.base.IResultModel
                    public final String empty() {
                        return IResultModel.DefaultImpls.empty(this);
                    }

                    public final void LIZ(Number number) {
                        this.LIZ = number;
                    }

                    public final void LIZIZ(C1413240mlr c1413240mlr) {
                        this.LIZIZ = c1413240mlr;
                    }
                };
                r2.LIZ(1);
                ?? r1 = new Object() { // from class: X.0mlr

                    @SerializedName("id_existed")
                    public Number LIZ;

                    public final void LIZ(Number number) {
                        this.LIZ = number;
                    }
                };
                if (z) {
                    i = 1;
                } else {
                    i = 0;
                }
                r1.LIZ(i);
                r2.LIZIZ(r1);
                finishWithResult(r2);
                return;
            }
            finishWithFailure(new Throwable("no input key"));
        }
    }
}
