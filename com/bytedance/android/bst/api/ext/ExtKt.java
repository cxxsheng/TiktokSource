package com.bytedance.android.bst.api.ext;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.bst.IBstInnerService;
import com.bytedance.android.btm.api.claymore.ClaymoreServiceLoaderKt;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS137S1000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes47.dex */
public final class ExtKt {
    public static final IBstInnerService LJFF() {
        Object objLoad = ClaymoreServiceLoaderKt.load(IBstInnerService.class);
        if (objLoad == null) {
            Intrinsics.throwNpe();
        }
        return (IBstInnerService) objLoad;
    }

    public static final String LIZLLL(Throwable th) {
        String stackTraceString = Log.getStackTraceString(th);
        Intrinsics.checkExpressionValueIsNotNull(stackTraceString, "Log.getStackTraceString(this)");
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(stackTraceString.length(), 1000);
        if (iCoerceAtMost > 0) {
            String strSubstring = stackTraceString.substring(0, iCoerceAtMost);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }
        return "";
    }

    public static final String LJ(int i) {
        Object objCreateFailure;
        Resources resources;
        Object obj = null;
        try {
            Application app2 = BtmHostDependManager.INSTANCE.getApp();
            if (app2 != null && (resources = app2.getResources()) != null) {
                objCreateFailure = resources.getResourceEntryName(i);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bst.api.ext2.ExtKt", "gres2ent1na", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final Activity getActivity(View view) {
        if (Intrinsics.areEqual(view.getClass().getName(), "com.android.internal.policy.DecorView")) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content);
            Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById<View>(android.R.id.content)");
            return getActivity(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        for (Context context = view.getContext(); context != null; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (!(context instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    public static void LIZJ(String str, Function0 function0) {
        ALogger.INSTANCE.bst(str, false, function0);
    }

    public static final void bstLog(String str, String str2) {
        ALogger.INSTANCE.bst(str, false, new ALambdaS137S1000000_50(str2, 1));
    }

    public static final void LIZ(String str, Function0<Boolean> function0) {
        if (!function0.invoke().booleanValue()) {
            ALogger.INSTANCE.bst("BstAssert", false, new ALambdaS137S1000000_50(str, 0));
        }
    }

    public static final void LIZIZ(String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(' ');
        sb.append(str3);
        bstLog(str, StringBuilderCache.release(sb));
    }
}
