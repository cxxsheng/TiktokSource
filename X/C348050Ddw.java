package X;

import android.net.Uri;
import com.bytedance.android.shopping.sku.common.monitor.error.SkuErrorMonitorType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ddw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348050Ddw {
    public static final void LIZ(Function1 validCallback, String str, Function0 invalidCallback) {
        Object objCreateFailure;
        Object obj;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(validCallback, "validCallback");
        Intrinsics.checkNotNullParameter(invalidCallback, "invalidCallback");
        try {
            objCreateFailure = Uri.parse(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sk.com.ut.sku28", "skuchurival", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            obj = null;
        } else {
            obj = objCreateFailure;
        }
        if (Result.m1873isSuccessimpl(objCreateFailure) && obj != null) {
            validCallback.invoke(obj);
        } else {
            invalidCallback.invoke();
        }
    }

    public static final <T> T LIZIZ(C349910Dgw c349910Dgw, String tag, T t2, T t3) {
        CharSequence charSequence;
        CharSequence charSequence2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if ((t2 == null || (t2 instanceof String)) && (t3 == null || (t3 instanceof String)) ? !((((charSequence = (CharSequence) t2) == null || charSequence.length() == 0) && ((charSequence2 = (CharSequence) t3) == null || charSequence2.length() == 0)) || Intrinsics.areEqual(t2, t3)) : !Intrinsics.areEqual(t2, t3)) {
            if (c349910Dgw != null) {
                SkuErrorMonitorType skuErrorMonitorType = SkuErrorMonitorType.SERVER_BUSINESS_ERROR;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(tag);
                sb.append(" 值不等  input:");
                sb.append(t2);
                sb.append("  fallback:");
                sb.append(t3);
                c349910Dgw.LIZ(skuErrorMonitorType, StringBuilderCache.release(sb), null);
            }
        }
        if (t2 == null) {
            return t3;
        }
        return t2;
    }
}
