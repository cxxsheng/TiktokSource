package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0YwH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C894500YwH {
    public static final C894500YwH LIZ = new C894500YwH();

    public static String LIZIZ(DynamicPatch dynamicPatch) throws Exception {
        Intrinsics.checkNotNullParameter(dynamicPatch, "dynamicPatch");
        SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
        SearchDynamicTools.LJIIJJI("LynxHydrateHelper.getHydrateUrl");
        String strReplace$default = dynamicPatch.hydrateUrl;
        String schema = dynamicPatch.getSchema();
        if (strReplace$default != null && strReplace$default.length() != 0) {
            if (schema != null && schema.length() != 0) {
                if (LIZ(dynamicPatch)) {
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(schema, "disable_gecko=1", "disable_gecko=0", false, 4, (Object) null);
                }
                SearchDynamicTools.LJIIL("LynxHydrateHelper.getHydrateUrl");
                return strReplace$default;
            }
            throw new Exception("dynamic_patch.schema is null");
        }
        throw new Exception("dynamic_patch.hydrate_url is null");
    }

    public static boolean LIZ(DynamicPatch dynamicPatch) throws NumberFormatException {
        Object objCreateFailure;
        String string;
        Intrinsics.checkNotNullParameter(dynamicPatch, "dynamicPatch");
        String str = dynamicPatch.geckoVersion;
        Long l = dynamicPatch.minGeckoVersion;
        Long l2 = dynamicPatch.maxGeckoVersion;
        if (str == null && l == null && l2 == null) {
            return false;
        }
        try {
            objCreateFailure = Uri.parse(dynamicPatch.getSchema()).getQueryParameter("channel");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ly.lyn126", "glocgecve", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str2 = (String) objCreateFailure;
        if (str2 != null) {
            C1532150pre c1532150pre = C1532150pre.LJ;
            c1532150pre.getClass();
            Long latestChannelVersion = GeckoUtils.getLatestChannelVersion("offlineX", c1532150pre.LIZ(), str2);
            if (latestChannelVersion != null && (string = latestChannelVersion.toString()) != null) {
                if (str != null) {
                    if (str.length() <= 0 || !Intrinsics.areEqual(str, string)) {
                        return false;
                    }
                    return true;
                }
                if (l == null || l2 == null) {
                    return false;
                }
                long j = Long.parseLong(string);
                if (l.longValue() > j || j > l2.longValue()) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }
}
