package X;

import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlBuilder;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IIV, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IIV {
    public final void LIZ(C0IIU req, Function2<? super C0IIX, ? super C0IIW, Unit> callback) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0IIT.LIZ.getClass();
        try {
            String strLIZ = C0IIT.LIZ(req.LIZ, req.LIZLLL);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Pair<String, String> url = UrlUtils.parseUrl(new UrlBuilder(strLIZ).build(), linkedHashMap);
            C0IIT.LIZLLL(req, new Triple((String) url.first, (String) url.second, linkedHashMap), C0IIT.LIZJ(req), callback);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sal1.bdfoundation.req8", "re", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            String message = thM1869exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "";
            }
            callback.invoke(new C0IIX(message), null);
            C1F6G c1f6g = C1F6A.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request failed: ");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            c1f6g.LIZ("SLNetwork", StringBuilderCache.release(sb));
        }
    }
}
