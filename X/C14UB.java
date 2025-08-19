package X;

import android.net.Uri;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14UB, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14UB extends C14UD {
    public static final C14UB LIZLLL = new C14UB();
    public static final ArrayList<String> LJ = CollectionsKt__CollectionsKt.arrayListOf("bd_hybrid_monitor_bid", "bdhm_bid");

    public C14UB() {
        super("regex_param_bid");
    }

    @Override // X.C14UD
    public final C14UG LIZ(String str, String str2) {
        String queryParameter;
        Object objCreateFailure;
        String str3;
        String str4;
        if (str != null && str.length() > 0 && (str4 = C14UD.LIZJ.get(str)) != null) {
            return LIZLLL.LIZIZ(str4);
        }
        if (str2 != null && str2.length() > 0 && (str3 = C14UD.LIZJ.get(str2)) != null) {
            return LIZLLL.LIZIZ(str3);
        }
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(str, str2);
        if (arrayListArrayListOf != null && !arrayListArrayListOf.isEmpty()) {
            Iterator it = arrayListArrayListOf.iterator();
            loop0: while (it.hasNext()) {
                String str5 = (String) it.next();
                Iterator<String> it2 = LJ.iterator();
                while (it2.hasNext()) {
                    try {
                        queryParameter = Uri.parse(str5).getQueryParameter(it2.next());
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.uri2", "gbid", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (queryParameter != null) {
                        C14UD.LIZJ.put(str5, queryParameter);
                        break loop0;
                    }
                    Result.m1866constructorimpl(null);
                    objCreateFailure = null;
                    Result.m1869exceptionOrNullimpl(objCreateFailure);
                }
            }
            queryParameter = "";
        } else {
            queryParameter = "";
        }
        if (queryParameter.length() != 0 && !Intrinsics.areEqual(queryParameter, BidInfo.DEFAULT)) {
            return LIZIZ(queryParameter);
        }
        return this.LIZIZ;
    }
}
