package X;

import android.content.Context;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.mannor.api.bridgecontext.MannorContextProviderFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qjr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565760qjr extends AbstractC21494718xS {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "searchAd.openAdRouter";
    }

    @Override // X.AbstractC21494718xS, X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) throws JSONException {
        MannorContextProviderFactory mannorContextProviderFactory;
        Context context;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.LIZIZ(component, params, iReturn);
        MannorContextProviderFactory mannorContextProviderFactory2 = this.LIZ;
        AwemeRawAd awemeRawAdLIZIZ = null;
        if (mannorContextProviderFactory2 != null && mannorContextProviderFactory2.LIZIZ(Context.class) != null && (mannorContextProviderFactory = this.LIZ) != null && mannorContextProviderFactory.LIZIZ(Aweme.class) != null) {
            Gson gson = C345870DaQ.LIZIZ.LIZ;
            MannorContextProviderFactory mannorContextProviderFactory3 = this.LIZ;
            if (mannorContextProviderFactory3 != null && (aweme = (Aweme) mannorContextProviderFactory3.LIZIZ(Aweme.class)) != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            }
            params.put("raw_ad_data", GsonProtectorUtils.toJson(gson, awemeRawAdLIZIZ));
            MannorContextProviderFactory mannorContextProviderFactory4 = this.LIZ;
            if (mannorContextProviderFactory4 != null && (context = (Context) mannorContextProviderFactory4.LIZIZ(Context.class)) != null) {
                C1564810qiK.LIZIZ.LJJIJ(context, params, iReturn);
                return;
            }
            return;
        }
        iReturn.onFailed(-1, "system error");
    }
}
