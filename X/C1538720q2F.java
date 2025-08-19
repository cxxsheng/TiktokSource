package X;

import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0q2F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1538720q2F {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LJ(String str) {
        String strReplace$default;
        if (str == null || (strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "\"", "", false, 4, (Object) null)) == null) {
            return "";
        }
        return strReplace$default;
    }

    public static String LIZIZ(String str, boolean z) {
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            if (z) {
                return "black";
            }
            return "white";
        }
        return str;
    }

    @JvmStatic
    public static final void LJFF(IHybridComponent iHybridComponent, boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("visible", z);
            if (iHybridComponent != null) {
                iHybridComponent.sendJsEvent("H5_visibilityChange", jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.con.fra.ann20", "senvischae", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static final void LJI(FragmentActivity fragmentActivity, String str) {
        if (fragmentActivity != null && !StringUtils.isEmpty(str)) {
            C0HJM.LIZIZ(fragmentActivity.getWindow());
            C0HJM.LIZ(fragmentActivity);
            try {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                Window window = fragmentActivity.getWindow();
                if (window != null && window.getStatusBarColor() != iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor) {
                    window.setStatusBarColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.con.fra.ann20", "sestabarbgcol", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @JvmStatic
    public static final void LJII(FragmentActivity fragmentActivity, String str) {
        if (fragmentActivity != null) {
            Window window = fragmentActivity.getWindow();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), OpenOptimizeTakePhotoMaxH.OPTION_H);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        if (Intrinsics.areEqual("white", str)) {
            C0HJM.LJFF(fragmentActivity);
        } else {
            if (!Intrinsics.areEqual("black", str)) {
                return;
            }
            C0HJM.LJII(fragmentActivity.getWindow(), Boolean.TRUE);
        }
    }

    @Deprecated(message = "")
    public static boolean LIZLLL(Boolean bool, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        List<String> listLIZ = AnnieConfigSettingKeys.LIVE_THEME_LIGHT_ALLOW_LIST.LIZ();
        Intrinsics.checkNotNullExpressionValue(listLIZ, "LIVE_THEME_LIGHT_ALLOW_LIST.value");
        for (String strRelease : listLIZ) {
            if (!StringsKt__StringsJVMKt.startsWith$default(strRelease, "http", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("http://");
                sb.append(strRelease);
                strRelease = StringBuilderCache.release(sb);
            }
            Uri uri = Uri.parse(strRelease);
            if (uri != null) {
                if (!TextUtils.isEmpty(uri.getPath())) {
                    String path = uri.getPath();
                    Intrinsics.checkNotNull(path);
                    if (!StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) path, false, 2, (Object) null)) {
                        continue;
                    }
                }
                if (!TextUtils.isEmpty(uri.getHost())) {
                    String host = uri.getHost();
                    Intrinsics.checkNotNull(host);
                    if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) host, false, 2, (Object) null)) {
                    }
                }
                return true;
            }
        }
        if (bool != null && bool.booleanValue()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final int LIZ(int i, int i2, String str) {
        if (i == -1) {
            i = i2;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                if (str != null && !StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null) && !Intrinsics.areEqual("white", str) && !Intrinsics.areEqual("black", str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('#');
                    sb.append(str);
                    str = StringBuilderCache.release(sb);
                }
                i2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                return i2;
            }
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.con.fra.ann20", "com25colpar", "java/lang/Exception", ProfileManager.VERSION);
            return i2;
        }
    }

    public static ShapeDrawable LIZJ(Integer num, int i, int[] gradientBgColorList) {
        float f;
        float[] fArr;
        Intrinsics.checkNotNullParameter(gradientBgColorList, "gradientBgColorList");
        if (i > 0) {
            f = i / 100.0f;
        } else if (gradientBgColorList.length == 2) {
            f = 0.5f;
        } else {
            f = 0.34f;
        }
        float fIntValue = 0.0f;
        if (gradientBgColorList.length == 2) {
            fArr = new float[]{0.0f, f};
        } else {
            fArr = new float[]{0.0f, f, 1.0f};
        }
        if (num != null) {
            fIntValue = num.intValue();
        }
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, fIntValue, gradientBgColorList, fArr, Shader.TileMode.CLAMP);
        Paint paint = new Paint();
        paint.setShader(linearGradient);
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.getPaint().set(paint);
        return shapeDrawable;
    }
}
