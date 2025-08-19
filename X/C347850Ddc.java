package X;

import android.content.Context;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.0Ddc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347850Ddc {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ() {
        return TTCJPayUtils.Companion.getInstance().getBioType();
    }

    @JvmStatic
    public static final String LIZJ() {
        return TTCJPayUtils.Companion.getInstance().getJailBreak();
    }

    public static String LIZLLL() {
        return TTCJPayUtils.Companion.getInstance().getSDKVersion();
    }

    @JvmStatic
    public static final boolean LJ() {
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        if (applicationContext != null) {
            return TTCJPayUtils.Companion.getInstance().isCloudUnionPayInstalled(applicationContext);
        }
        return false;
    }

    @JvmStatic
    public static final JSONObject LIZIZ(Map map) {
        return TTCJPayUtils.Companion.getInstance().getFinanceRiskWithScene("ec", "enter_buy_now", map);
    }
}
