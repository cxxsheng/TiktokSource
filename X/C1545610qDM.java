package X;

import O.O;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qDM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1545610qDM {
    @JvmStatic
    public static final Bundle LIZ(Bundle bundle) {
        Object objCreateFailure;
        bundle.putString("rifle_id", bundle.getString("aweme_id"));
        Object obj = bundle.get("creative_id");
        String string = bundle.getString("aweme_creative_id", "");
        if ((obj == null || Intrinsics.areEqual(obj, "0")) && !TextUtils.isEmpty(string)) {
            bundle.putString("creative_id", string);
        }
        String string2 = bundle.getString(Constants.PACKAGE_NAME);
        String string3 = bundle.getString("aweme_package_name");
        if (TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3)) {
            bundle.putString(Constants.PACKAGE_NAME, string3);
        }
        String string4 = bundle.getString("aweme_group_id");
        try {
            objCreateFailure = bundle.getString("group_id");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.par2.adh7", "tra2adp", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String strLIZLLL = null;
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            EnsureManager.ensureNotReachHere(O.C("AdHybridParamsHelper: groupId = ", string4, ", cid = ", string));
            objCreateFailure = null;
        }
        if (TextUtils.isEmpty((String) objCreateFailure) && !TextUtils.isEmpty(string4)) {
            bundle.putString("group_id", string4);
        }
        int i = bundle.getInt("bundle_app_ad_from");
        IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
        if (iAdHybridServiceLIZ != null && iAdHybridServiceLIZ.getDepend() != null) {
            strLIZLLL = new C1545620qDN().LIZLLL(i);
        }
        bundle.putString("bundle_app_ad_event", strLIZLLL);
        return bundle;
    }
}
