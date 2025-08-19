package X;

import O.O;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Stack;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NFx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595180NFx {
    public static final C595180NFx LIZ = new C595180NFx();
    public static final Stack<String> LIZIZ = new Stack<>();

    public static String LIZ(String str) throws UnsupportedEncodingException {
        Object objCreateFailure;
        Object objCreateFailure2;
        JSONObject jSONObject;
        String queryParameter;
        Uri uri;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strOptString = null;
        if (str == null) {
            objCreateFailure = null;
        } else {
            try {
                objCreateFailure = Uri.parse(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ab.new13.ecs8", "getEnterFromSecond", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        Result.m1866constructorimpl(objCreateFailure);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Uri uri2 = (Uri) objCreateFailure;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ab.new13.ecs8", "getEnterFromSecond", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        if (LIZIZ(str)) {
            if (uri2 == null) {
                queryParameter = null;
            } else {
                queryParameter = uri2.getQueryParameter("delivery_value");
            }
            String strDecode = URLDecoder.decode(queryParameter, "UTF-8");
            if (strDecode != null) {
                uri = Uri.parse(strDecode);
            } else {
                uri = null;
            }
            if (uri != null) {
                strOptString = uri.getQueryParameter("enter_from_second");
            }
            return String.valueOf(strOptString);
        }
        if (LIZJ(str)) {
            if (uri2 == null) {
                objCreateFailure2 = null;
            } else {
                try {
                    objCreateFailure2 = uri2.getQueryParameter("delivery_extra_params");
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.com.ab.new13.ecs8", "getEnterFromSecond", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
            }
            Result.m1866constructorimpl(objCreateFailure2);
            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                objCreateFailure2 = null;
            }
            String str2 = (String) objCreateFailure2;
            if (str2 != null) {
                jSONObject = new JSONObject(str2);
            } else {
                jSONObject = null;
            }
            if (jSONObject != null) {
                strOptString = jSONObject.optString("enter_from_second");
            }
            return String.valueOf(strOptString);
        }
        return "";
    }

    public static boolean LIZIZ(String str) throws UnsupportedEncodingException {
        Object objCreateFailure;
        Object queryParameter;
        Object objCreateFailure2;
        Object objCreateFailure3;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Object obj = null;
        if (str == null) {
            objCreateFailure = null;
        } else {
            try {
                objCreateFailure = Uri.parse(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ab.new13.ecs8", "isHitFrequencyControl", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        Result.m1866constructorimpl(objCreateFailure);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Uri uri = (Uri) objCreateFailure;
        if (uri == null) {
            queryParameter = null;
        } else {
            try {
                queryParameter = uri.getQueryParameter("delivery_value");
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.com.ab.new13.ecs8", "isHitFrequencyControl", "java/lang/Throwable", ProfileManager.VERSION);
                queryParameter = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(queryParameter);
            }
        }
        Result.m1866constructorimpl(queryParameter);
        if (Result.m1872isFailureimpl(queryParameter)) {
            queryParameter = null;
        }
        try {
            String strDecode = URLDecoder.decode((String) queryParameter, "UTF-8");
            try {
                Intrinsics.checkNotNull(strDecode);
                objCreateFailure2 = Uri.parse(strDecode);
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.sea.com.ab.new13.ecs8", "isHitFrequencyControl", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th3);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                objCreateFailure2 = null;
            }
            Uri uri2 = (Uri) objCreateFailure2;
            if (uri2 == null) {
                objCreateFailure3 = null;
            } else {
                try {
                    objCreateFailure3 = uri2.getQueryParameter("page_type");
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.sea.com.ab.new13.ecs8", "isHitFrequencyControl", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure3 = ResultKt.createFailure(th4);
                    Result.m1866constructorimpl(objCreateFailure3);
                }
            }
            Result.m1866constructorimpl(objCreateFailure3);
            if (!Result.m1872isFailureimpl(objCreateFailure3)) {
                obj = objCreateFailure3;
            }
            return Intrinsics.areEqual((String) obj, "2");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ab.new13.ecs8", "isHitFrequencyControl", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message != null) {
                ALog.e("ECMallImmerseUtils", message);
            }
            return false;
        }
    }

    public static boolean LIZJ(String str) {
        Object objCreateFailure;
        Object queryParameter;
        int iOptInt;
        String host;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String path = null;
        if (str == null) {
            objCreateFailure = null;
        } else {
            try {
                objCreateFailure = Uri.parse(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ab.new13.ecs8", "isseaneabsc", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        Result.m1866constructorimpl(objCreateFailure);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Uri uri = (Uri) objCreateFailure;
        if (uri == null) {
            queryParameter = null;
        } else {
            try {
                queryParameter = uri.getQueryParameter("delivery_extra_params");
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.com.ab.new13.ecs8", "isseaneabsc", "java/lang/Throwable", ProfileManager.VERSION);
                queryParameter = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(queryParameter);
            }
        }
        Result.m1866constructorimpl(queryParameter);
        if (Result.m1872isFailureimpl(queryParameter)) {
            queryParameter = null;
        }
        String str2 = (String) queryParameter;
        if (str2 != null) {
            try {
                iOptInt = new JSONObject(str2).optInt("page_type");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ab.new13.ecs8", "isseaneabsc", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            iOptInt = 0;
        }
        new StringBuilder();
        if (uri != null) {
            host = uri.getHost();
            path = uri.getPath();
        } else {
            host = null;
        }
        if (!TextUtils.equals(O.C(host, path), "mall/xtab") || iOptInt != 2) {
            return false;
        }
        return true;
    }
}
