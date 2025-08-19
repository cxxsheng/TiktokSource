package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qdl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561980qdl {
    public static final String LIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        String queryParameter = uri.getQueryParameter("hunter_plugin_id");
        if (queryParameter == null) {
            return "default";
        }
        return queryParameter;
    }

    public static final Lifecycle LIZIZ(HunterContext hunterContext) {
        Activity activity;
        ComponentActivity componentActivity;
        Intrinsics.checkNotNullParameter(hunterContext, "<this>");
        HunterConfig hunterConfig = hunterContext.LIZLLL;
        if (hunterConfig != null && hunterConfig.LJIIL != null) {
            return hunterConfig.LJIIL;
        }
        for (Context baseContext = hunterContext.LIZ; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof Activity) {
                activity = (Activity) baseContext;
                break;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        activity = null;
        if (!(activity instanceof FragmentActivity) || (componentActivity = (ComponentActivity) activity) == null) {
            return null;
        }
        return componentActivity.getLifecycle();
    }

    public static final Uri LIZJ(String str) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            objCreateFailure = Uri.parse(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.hu.dat.HunterExtendKt", "toUri", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (Uri) objCreateFailure;
    }
}
