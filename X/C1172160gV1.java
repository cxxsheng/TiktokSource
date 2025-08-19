package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gV1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1172160gV1 {
    public static final JSONObject LIZ;

    static {
        String str;
        JSONObject jSONObject = new JSONObject();
        LIZ = jSONObject;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (PadCommonServiceImpl.LIZJ().isPad()) {
            str = "android_pad";
        } else {
            str = "android";
        }
        jSONObject.put("devicePlatform", str);
        jSONObject.put("screenWidth", UIUtils.px2dip(applicationContext, UIUtils.getScreenWidth(applicationContext)));
        jSONObject.put("screenHeight", UIUtils.px2dip(applicationContext, UIUtils.getScreenHeight(applicationContext)));
    }

    public static String LIZ(int i, int i2, int i3, boolean z) throws JSONException {
        JSONObject jSONObject = LIZ;
        jSONObject.put("fontScale", Float.valueOf(LargeFontModeService.LIZ().getCurrentFontScale()));
        if (z) {
            jSONObject.put("sidebarWidth", i);
        } else {
            jSONObject.put("sidebarWidth", 0);
        }
        if (i2 > 0) {
            jSONObject.put("cardPaddingHybrid", i2);
        }
        if (i3 > 0) {
            jSONObject.put("cardPadding", i3);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
