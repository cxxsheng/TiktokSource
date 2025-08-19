package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uxs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793570Uxs {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(BaseApiResponse baseApiResponse) {
        if (baseApiResponse != null) {
            Integer numValueOf = Integer.valueOf(baseApiResponse.error);
            String str = baseApiResponse.errorMsg;
            if (numValueOf != null && numValueOf.intValue() >= 0 && str != null && str.length() != 0) {
                return str;
            }
        }
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.network_unavailable);
        Intrinsics.checkNotNull(string);
        return string;
    }
}
