package X;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.views.CheckHiddenFrameLayout;
import java.net.URLDecoder;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NEx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C594920NEx {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(String str) {
        Object objCreateFailure;
        Object queryParameter;
        Object queryParameter2;
        Object objCreateFailure2;
        Object objCreateFailure3;
        int iOptInt;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            objCreateFailure = Uri.parse(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.fus.ut.ecm17", "isHitFrequencyControl", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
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
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com2.sd.ma.fus.ut.ecm17", "isHitFrequencyControl", "java/lang/Throwable", ProfileManager.VERSION);
                queryParameter = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(queryParameter);
            }
        }
        Result.m1866constructorimpl(queryParameter);
        if (Result.m1872isFailureimpl(queryParameter)) {
            queryParameter = null;
        }
        String str2 = (String) queryParameter;
        if (uri == null) {
            queryParameter2 = null;
        } else {
            try {
                queryParameter2 = uri.getQueryParameter("delivery_extra_params");
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.com2.sd.ma.fus.ut.ecm17", "isHitFrequencyControl", "java/lang/Throwable", ProfileManager.VERSION);
                queryParameter2 = ResultKt.createFailure(th3);
                Result.m1866constructorimpl(queryParameter2);
            }
        }
        Result.m1866constructorimpl(queryParameter2);
        if (Result.m1872isFailureimpl(queryParameter2)) {
            queryParameter2 = null;
        }
        String str3 = (String) queryParameter2;
        try {
            try {
                objCreateFailure2 = Uri.parse(URLDecoder.decode(str2, "UTF-8"));
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.com2.sd.ma.fus.ut.ecm17", "isHitFrequencyControl", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th4);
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
                } catch (Throwable th5) {
                    CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.com2.sd.ma.fus.ut.ecm17", "isHitFrequencyControl", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure3 = ResultKt.createFailure(th5);
                    Result.m1866constructorimpl(objCreateFailure3);
                }
            }
            Result.m1866constructorimpl(objCreateFailure3);
            if (Result.m1872isFailureimpl(objCreateFailure3)) {
                objCreateFailure3 = null;
            }
            String str4 = (String) objCreateFailure3;
            if (str3 != null) {
                iOptInt = new JSONObject(str3).optInt("photo_animation_type");
            } else {
                iOptInt = 0;
            }
            if (!Intrinsics.areEqual(str4, "2") && iOptInt != 1) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.fus.ut.ecm17", "isHitFrequencyControl", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message != null) {
                ALog.e("ECMallImmerseUtils", message);
            }
            return false;
        }
    }

    public static void LIZ(View view, String str, boolean z, boolean z2) {
        IHybridHostService iHybridHostServiceObtainECHostService;
        CheckHiddenFrameLayout checkHiddenFrameLayout;
        ITopTabAbility topTabAbility;
        if (!TextUtils.isEmpty(str) && (iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService()) != null && iHybridHostServiceObtainECHostService.isSearchNewAbSchema(str)) {
            String queryParameter = Uri.parse(str).getQueryParameter("disable_mall_click");
            if (view instanceof CheckHiddenFrameLayout) {
                checkHiddenFrameLayout = (CheckHiddenFrameLayout) view;
            } else {
                checkHiddenFrameLayout = null;
            }
            if (TextUtils.equals(queryParameter, ProfileManager.VERSION)) {
                if (checkHiddenFrameLayout != null) {
                    checkHiddenFrameLayout.setCanDispatchEvent(z);
                }
                if (z2 && (topTabAbility = EzHomePage.getTopTabAbility()) != null) {
                    topTabAbility.enableViewPagerPaging(z);
                }
            }
        }
    }
}
