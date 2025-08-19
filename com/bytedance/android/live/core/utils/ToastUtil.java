package com.bytedance.android.live.core.utils;

import O.O;
import X.C1621630sBy;
import X.C21248617yr;
import X.C442650HHg;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livesdk.utils.LiveLoggerUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes16.dex */
public class ToastUtil {
    public static String LIZ = "";
    public static long LIZIZ;

    public static void showDebugToast(String str) {
        C442650HHg.LIZ();
    }

    public static void centerToast(int i) {
        centerToast(i, 0);
    }

    public static void centerToast(String str) {
        centerToast(str, 0);
    }

    public static void customSystemToast(String str) {
        Context contextLJI = C1621630sBy.LJI();
        if (contextLJI == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(contextLJI, str, 0));
        LiveLoggerUtil.LIZ.getClass();
        LiveLoggerUtil.LIZ(str);
    }

    public static void systemToast(Context context, String str) {
        systemToast(context, str, 0);
    }

    public static void centerToastBySdk(int i, int i2) {
        Context contextLJI = C1621630sBy.LJI();
        if (contextLJI == null) {
            return;
        }
        centerToastBySdk(contextLJI.getString(i), i2);
    }

    public static void systemToast(Context context, int i) {
        systemToast(context, i, 0);
    }

    public static void centerToast(int i, int i2) {
        Context contextLJI = C1621630sBy.LJI();
        if (contextLJI == null) {
            return;
        }
        centerToast(contextLJI.getString(i), i2);
    }

    public static void bottomToastBySdk(String str, int i) {
        TextView textView;
        Context contextLJI = C1621630sBy.LJI();
        if (contextLJI == null || TextUtils.isEmpty(str) || (textView = (TextView) ((LayoutInflater) contextLJI.getSystemService("layout_inflater")).inflate(R.layout.__res_0x7f0d428f, (ViewGroup) null)) == null) {
            return;
        }
        Toast toast = new Toast(contextLJI);
        toast.setView(textView);
        toast.setDuration(i);
        textView.setText(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
        LiveLoggerUtil.LIZ.getClass();
        LiveLoggerUtil.LIZ(str);
    }

    public static void centerToast(final String str, final int i) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper()) {
            Function0 function0 = new Function0() { // from class: X.0aO4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ToastUtil.centerToast(str, i);
                    return Unit.INSTANCE;
                }
            };
            TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, function0);
            return;
        }
        Context contextLJI = C1621630sBy.LJI();
        if (contextLJI != null && !TextUtils.isEmpty(str)) {
            if (ServiceManager.getService(IMiddlewareHostApp.class) != null) {
                ((IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class)).centerToast(contextLJI, str, i);
                return;
            }
            Toast toastMakeText = Toast.makeText(contextLJI, str, i);
            toastMakeText.setGravity(17, 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText);
            LiveLoggerUtil.LIZ.getClass();
            LiveLoggerUtil.LIZ(str);
        }
    }

    public static void centerToastBySdk(String str, int i) {
        TextView textView;
        Context contextLJI = C1621630sBy.LJI();
        if (contextLJI != null && !TextUtils.isEmpty(str) && (textView = (TextView) ((LayoutInflater) contextLJI.getSystemService("layout_inflater")).inflate(R.layout.__res_0x7f0d428f, (ViewGroup) null)) != null) {
            Toast toast = new Toast(contextLJI);
            toast.setGravity(17, 0, 0);
            toast.setView(textView);
            toast.setDuration(i);
            textView.setText(str);
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
                LiveLoggerUtil liveLoggerUtil = LiveLoggerUtil.LIZ;
                LiveLoggerUtil.LIZ(str);
            } catch (NullPointerException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.toa5", "toabsd", "java/lang/NullPointerException", ProfileManager.VERSION);
                ALogger.e("ToastUtil", O.C("toastBySdk", e.getMessage()));
            }
        }
    }

    public static void systemToast(String str, int i) {
        Toast toastMakeText;
        Context contextLJI = C1621630sBy.LJI();
        if (contextLJI != null && !TextUtils.isEmpty(str) && (toastMakeText = Toast.makeText(contextLJI, str, 0)) != null) {
            toastMakeText.setGravity(i, 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText);
            LiveLoggerUtil.LIZ.getClass();
            LiveLoggerUtil.LIZ(str);
        }
    }

    public static void showOnlyTwoRowsTextToast(Context context, String str, String str2) {
        if (context != null) {
            LIZ(context, null, str, str2);
        }
    }

    public static void systemToast(Context context, int i, int i2) {
        if (context == null) {
            context = C1621630sBy.LJI();
        }
        systemToast(context, context.getString(i), i2);
    }

    public static void customToast(int i, int i2, int i3) {
        View viewInflate;
        Context contextLJI = C1621630sBy.LJI();
        if (contextLJI == null || i == 0 || (viewInflate = ((LayoutInflater) contextLJI.getSystemService("layout_inflater")).inflate(i, (ViewGroup) null)) == null) {
            return;
        }
        Toast toast = new Toast(contextLJI);
        toast.setGravity(i3, 0, 0);
        toast.setView(viewInflate);
        toast.setDuration(i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
    }

    public static void systemToast(Context context, String str, int i) {
        if (context != null && !TextUtils.isEmpty(str)) {
            if (ServiceManager.getService(IMiddlewareHostApp.class) != null) {
                ((IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class)).systemToast(context, str, i);
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, str, i));
            LiveLoggerUtil.LIZ.getClass();
            LiveLoggerUtil.LIZ(str);
        }
    }

    public static void showImageWithTwoRowsTextToast(Context context, String str, String str2, String str3) {
        if (context != null) {
            LIZ(context, str, str2, str3);
        }
    }

    public static void LIZ(Context context, String str, String str2, String str3) {
        View viewInflate;
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(str3);
            String strRelease = StringBuilderCache.release(sb);
            if (!strRelease.equals(LIZ) || System.currentTimeMillis() - LIZIZ > 2500) {
                LIZ = strRelease;
                LIZIZ = System.currentTimeMillis();
                if (TextUtils.isEmpty(str)) {
                    viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d41c5, (ViewGroup) null);
                } else {
                    viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d41c4, (ViewGroup) null);
                    if (viewInflate != null) {
                        HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0sa_res_0x7f0aae58);
                        IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
                        iImageModel.setUrls(Arrays.asList(str));
                        ImageLoader.LJFF(hSImageView, iImageModel);
                    } else {
                        return;
                    }
                }
                if (viewInflate != null) {
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.v1b);
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.v0q);
                    textView.setText(str2);
                    textView2.setText(str3);
                    Toast toast = new Toast(context);
                    toast.setView(viewInflate);
                    toast.setGravity(17, 0, 0);
                    toast.setDuration(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
                    LiveLoggerUtil.LIZ.getClass();
                    LiveLoggerUtil.LIZ(strRelease);
                }
            }
        }
    }
}
