package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iW7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249720iW7 {
    public static final C1249730iW8 LIZ(Uri uri, List<C1249730iW8> ruleList) {
        Object obj;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(ruleList, "ruleList");
        for (C1249730iW8 c1249730iW8 : ruleList) {
            if (c1249730iW8.LIZLLL() == null || c1249730iW8.LIZLLL().LIZ(uri.getScheme())) {
                if (c1249730iW8.LIZ() == null || c1249730iW8.LIZ().LIZ(uri.getHost())) {
                    if (c1249730iW8.LIZIZ() == null || c1249730iW8.LIZIZ().LIZ(uri.getPath())) {
                        if (c1249730iW8.LIZJ() != null) {
                            List<C1249760iWB> listLIZJ = c1249730iW8.LIZJ();
                            if (!(listLIZJ instanceof Collection) || !listLIZJ.isEmpty()) {
                                for (C1249760iWB c1249760iWB : listLIZJ) {
                                    try {
                                        HashMap map = new HashMap();
                                        Set<String> queryParameterNames = uri.getQueryParameterNames();
                                        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                                        for (String str : queryParameterNames) {
                                            String queryParameter = uri.getQueryParameter(str);
                                            if (queryParameter != null) {
                                                map.put(str, queryParameter);
                                            }
                                        }
                                        Result.m1866constructorimpl(map);
                                        obj = map;
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.dee.DeeplinkUtilsKt", "gqma", "java/lang/Throwable", ProfileManager.VERSION);
                                        Object objCreateFailure = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objCreateFailure);
                                        obj = objCreateFailure;
                                    }
                                    boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
                                    Object obj2 = obj;
                                    if (zM1872isFailureimpl) {
                                        obj2 = null;
                                    }
                                    HashMap map2 = (HashMap) obj2;
                                    if (map2 == null) {
                                        map2 = new HashMap();
                                    }
                                    if (!c1249760iWB.LIZ(map2)) {
                                        break;
                                    }
                                }
                            }
                        }
                        return c1249730iW8;
                    }
                }
            }
        }
        return null;
    }
}
