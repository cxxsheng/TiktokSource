package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0287, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0287 {
    public static final String LIZ(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("life_mall_sub_page");
            if (queryParameter != null && queryParameter.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                String string = uri.buildUpon().appendQueryParameter("life_mall_sub_page", ProfileManager.VERSION).build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.un.ha.sub1.poi197", "apsubpagpar", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return str;
        }
    }
}
