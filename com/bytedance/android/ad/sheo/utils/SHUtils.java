package com.bytedance.android.ad.sheo.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SHUtils {
    public static final SHUtils INSTANCE = new SHUtils();
    public static int cacheScreenHeight;
    public static int cacheScreenWidth;
    public static DisplayMetrics metrics;
    public static final Handler sUIHandler;

    public final int parseAlignment(int i) {
        if (i == 0) {
            return 2;
        }
        if (i != 1) {
            return i != 2 ? 0 : 3;
        }
        return 4;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SHUtils_<clinit>_sUIHandler");
        sUIHandler = transmitHandler;
    }

    public final void executeInIOThread(Runnable block) {
        Intrinsics.checkNotNullParameter(block, "block");
        TTExecutors.getIOThreadPool().execute(block);
    }

    private final String rgba2argb(String str) {
        if (str.length() == 9) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            String strSubstring = str.substring(7);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            sb.append(strSubstring);
            String strSubstring2 = str.substring(1, 7);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            sb.append(strSubstring2);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public final Bitmap decodeBase64Image(String base64Str) {
        Intrinsics.checkNotNullParameter(base64Str, "base64Str");
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^data:image/[^;]+;base64,").matcher(base64Str);
        if (matcher.find()) {
            base64Str = base64Str.substring(matcher.end());
            Intrinsics.checkNotNullExpressionValue(base64Str, "this as java.lang.String).substring(startIndex)");
        }
        byte[] bArrDecode = Base64.decode(base64Str, 0);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrDecode, 0, bArrDecode.length);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray, "decodeByteArray(decodedB…es, 0, decodedBytes.size)");
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
    }

    public final GradientDrawable.Orientation getGradientOrientation(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 6) {
                            if (i != 12) {
                                if (i != 8) {
                                    if (i != 9) {
                                        return GradientDrawable.Orientation.LEFT_RIGHT;
                                    }
                                    return GradientDrawable.Orientation.BR_TL;
                                }
                                return GradientDrawable.Orientation.RIGHT_LEFT;
                            }
                            return GradientDrawable.Orientation.TR_BL;
                        }
                        return GradientDrawable.Orientation.TL_BR;
                    }
                    return GradientDrawable.Orientation.TOP_BOTTOM;
                }
                return GradientDrawable.Orientation.BL_TR;
            }
            return GradientDrawable.Orientation.LEFT_RIGHT;
        }
        return GradientDrawable.Orientation.BOTTOM_TOP;
    }

    public final void runOnUIThread(Runnable block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            block.run();
        } else {
            sUIHandler.post(block);
        }
    }

    public final int getScreenHeight(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = cacheScreenHeight;
        if (i != 0) {
            return i;
        }
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            if (Build.VERSION.SDK_INT >= 30) {
                Display display = context.getDisplay();
                if (display != null) {
                    display.getRealMetrics(displayMetrics);
                }
            } else {
                Object systemService = context.getSystemService("window");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
            }
            int i2 = displayMetrics.heightPixels;
            cacheScreenHeight = i2;
            return i2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.sheo.ut.SHUtils", "gscrhe", "java/lang/Exception", ProfileManager.VERSION);
            return cacheScreenHeight;
        }
    }

    public final int getScreenWidth(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = cacheScreenWidth;
        if (i != 0) {
            return i;
        }
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            if (Build.VERSION.SDK_INT >= 30) {
                Display display = context.getDisplay();
                if (display != null) {
                    display.getRealMetrics(displayMetrics);
                }
            } else {
                Object systemService = context.getSystemService("window");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
            }
            int i2 = displayMetrics.widthPixels;
            cacheScreenWidth = i2;
            return i2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.sheo.ut.SHUtils", "gscrwid1", "java/lang/Exception", ProfileManager.VERSION);
            return cacheScreenWidth;
        }
    }

    @JvmStatic
    public static final float dp2Px(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (metrics == null) {
            metrics = context.getResources().getDisplayMetrics();
        }
        DisplayMetrics displayMetrics = metrics;
        Intrinsics.checkNotNull(displayMetrics);
        return (f * displayMetrics.density) + 0.5f;
    }

    @JvmStatic
    public static final float sp2Px(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (metrics == null) {
            metrics = context.getResources().getDisplayMetrics();
        }
        DisplayMetrics displayMetrics = metrics;
        Intrinsics.checkNotNull(displayMetrics);
        return (f * displayMetrics.scaledDensity) + 0.5f;
    }

    @JvmStatic
    public static final float dp2Px(Context context, String dipValue) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dipValue, "dipValue");
        try {
            return dp2Px(context, Float.parseFloat(dipValue));
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.sheo.ut.SHUtils", "dp2Px", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return 0.0f;
        }
    }

    public final float px2dp(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (metrics == null) {
            metrics = context.getResources().getDisplayMetrics();
        }
        Intrinsics.checkNotNull(metrics);
        return (int) ((f / r0.density) + 0.5f);
    }

    public final Object getValueByJsonPath(JSONObject jSONObject, Object[] jsonPath) {
        Object objOpt;
        Intrinsics.checkNotNullParameter(jsonPath, "jsonPath");
        if (jSONObject == null) {
            return null;
        }
        int length = jsonPath.length;
        int i = 0;
        Object obj = jSONObject;
        while (i < length) {
            Object obj2 = jsonPath[i];
            if ((obj instanceof JSONObject) && (obj2 instanceof String)) {
                JSONObject jSONObject2 = (JSONObject) obj;
                String str = (String) obj2;
                if (!jSONObject2.has(str)) {
                    return null;
                }
                objOpt = jSONObject2.opt(str);
            } else {
                if ((obj instanceof JSONArray) && (obj2 instanceof Integer)) {
                    Number number = (Number) obj2;
                    if (number.intValue() >= 0) {
                        JSONArray jSONArray = (JSONArray) obj;
                        if (number.intValue() < jSONArray.length()) {
                            objOpt = jSONArray.opt(number.intValue());
                        }
                    }
                }
                return null;
            }
            i++;
            obj = objOpt;
        }
        return obj;
    }

    public final int parseColor(String str, int i) {
        if (str != null && str.length() != 0) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
                if (str.length() == 7) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(rgba2argb(str));
            }
            if (StringsKt__StringsJVMKt.startsWith$default(str, "rgba", false, 2, null)) {
                List listSplit$default = StringsKt__StringsKt.split$default(str.subSequence(StringsKt__StringsKt.indexOf$default((CharSequence) str, "(", 0, false, 6, (Object) null) + 1, StringsKt__StringsKt.indexOf$default((CharSequence) str, ")", 0, false, 6, (Object) null)), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                if (listSplit$default.size() == 4) {
                    return Color.argb((int) (Float.parseFloat(StringsKt__StringsKt.trim((CharSequence) listSplit$default.get(3)).toString()) * 255), Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) listSplit$default.get(0)).toString()), Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) listSplit$default.get(1)).toString()), Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) listSplit$default.get(2)).toString()));
                }
            }
            return i;
        }
        return i;
    }
}
