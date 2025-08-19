package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.update.UpdateCheckApi;
import com.ss.android.ugc.aweme.update.UpdateInfoModel;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import io.reactivex.Observable;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Gw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19770712Gw {
    public static final Observable<UpdateInfoModel> LIZ(UpdateCheckApi updateCheckApi, String str, IBDNetworkTagContextProvider provider, int i) {
        String strLIZ;
        C12I9 c12i9;
        Intrinsics.checkNotNullParameter(updateCheckApi, "<this>");
        Intrinsics.checkNotNullParameter(provider, "provider");
        String str2 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(provider).second;
        String str3 = AppContextManager.INSTANCE.getApplicationContext().getApplicationInfo().sourceDir;
        System.currentTimeMillis();
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.upd11", "guibnet", "java/lang/Exception", ProfileManager.VERSION);
            strLIZ = "";
        }
        try {
            c12i9 = new C12I9(new File(str3));
            try {
                byte[] bArrLIZLLL = c12i9.LIZLLL(C12I9.LIZIZ(c12i9.a));
                C439700H5x.LIZ(c12i9);
                strLIZ = C0HGB.LIZ(bArrLIZLLL);
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getMd5ByClearedSignature(...)");
                System.currentTimeMillis();
                Intrinsics.checkNotNull(str2);
                return updateCheckApi.getUpdateInfoV7(str2, str, strLIZ, String.valueOf(1), i);
            } catch (Throwable th) {
                th = th;
                C439700H5x.LIZ(c12i9);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            c12i9 = null;
        }
    }
}
