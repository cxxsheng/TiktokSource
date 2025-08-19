package X;

import com.bytedance.ies.argus.bean.ArgusVerifyAction;
import com.bytedance.ies.argus.util.CommonUtils;
import com.bytedance.pia.core.utils.GsonUtils;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pdx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523660pdx extends AbstractC1523670pdy {
    public final String LIZIZ;
    public String LIZJ;

    public C1523660pdx(String ssrUrl) {
        Intrinsics.checkNotNullParameter(ssrUrl, "ssrUrl");
        this.LIZIZ = ssrUrl;
        this.LIZJ = "";
    }

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZJ(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return LIZLLL(action);
    }

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZLLL(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        JSONObject jSONObject = new JSONObject();
        Lazy lazy = GsonUtils.LIZ;
        CommonUtils commonUtils = CommonUtils.LIZ;
        String str = this.LIZIZ;
        commonUtils.getClass();
        GsonUtils.LJ("ssr_url", CommonUtils.LJFF(str), jSONObject);
        String strSubstring = this.LIZIZ.substring(0, 150);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        GsonUtils.LJ("origin_ssr_url", strSubstring, jSONObject);
        GsonUtils.LJ("host", this.LIZJ, jSONObject);
        return jSONObject;
    }
}
