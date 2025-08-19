package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0WJV, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WJV {
    public static final Activity LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        do {
            ContextWrapper contextWrapper = (ContextWrapper) context;
            if (!(contextWrapper instanceof Activity)) {
                context = contextWrapper.getBaseContext();
            } else {
                return (Activity) contextWrapper;
            }
        } while (context instanceof ContextWrapper);
        return null;
    }

    public static final Point LJI(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), rect);
        return new Point(rect.width(), rect.height());
    }

    public static final int LJII(Activity activity) {
        if (activity == null) {
            return 0;
        }
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rotation current ");
        sb.append(rotation);
        StringBuilderCache.release(sb);
        if (rotation == 0) {
            return 2;
        }
        if (rotation != 1) {
            if (rotation == 2) {
                return 2;
            }
            if (rotation != 3) {
                return 0;
            }
        }
        return 1;
    }

    public static final String LJIIIZ(Activity activity) {
        if (activity == null) {
            return null;
        }
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('*');
        sb.append(i2);
        return StringBuilderCache.release(sb);
    }

    public static final StringBuilder LJ(JSONObject params) {
        String string;
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = params.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                string = JSONObjectProtectorUtils.getString(params, next);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.ut.UtilsKt", "convertJson2Form", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                string = null;
            }
            arrayList.add(new Pair(next, string));
        }
        sb.append(NetworkUtils.format(arrayList, "UTF-8"));
        return sb;
    }

    public static final float LJIIIIZZ(Context context) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Method declaredMethod = DisplayMetrics.class.getDeclaredMethod("getDeviceDensity", new Class[0]);
            declaredMethod.setAccessible(true);
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]) != null) {
                return ((Integer) r0).intValue() / 160.0f;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.ut.UtilsKt", "gden", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return context.getApplicationContext().getResources().getDisplayMetrics().density;
        }
    }

    public static final void LIZ(StringBuilder sb, String str) {
        Intrinsics.checkNotNullParameter(sb, "<this>");
        if (str == null) {
            return;
        }
        try {
            sb.append("verify_host");
            sb.append("=");
            sb.append(URLEncoder.encode(str, "utf-8"));
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.ut.UtilsKt", "appendFirstParam", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static final StringBuilder LIZLLL(String url, JSONObject params) {
        String string;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = new StringBuilder(url);
        if (StringsKt__StringsKt.indexOf$default((CharSequence) url, '?', 0, false, 6, (Object) null) < 0) {
            sb.append("?");
        } else {
            sb.append("&");
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = params.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                string = JSONObjectProtectorUtils.getString(params, next);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.ut.UtilsKt", "apurp", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                string = null;
            }
            arrayList.add(new Pair(next, string));
        }
        sb.append(NetworkUtils.format(arrayList, "UTF-8"));
        return sb;
    }

    public static final void LIZIZ(StringBuilder sb, int i, String key) {
        Intrinsics.checkNotNullParameter(sb, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        LIZJ(sb, key, String.valueOf(i));
    }

    public static final void LIZJ(StringBuilder sb, String key, String str) {
        Intrinsics.checkNotNullParameter(sb, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str == null) {
            return;
        }
        try {
            sb.append("&");
            sb.append(key);
            sb.append("=");
            sb.append(URLEncoder.encode(str, "utf-8"));
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.ut.UtilsKt", "app", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }
}
