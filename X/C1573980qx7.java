package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0qx7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1573980qx7 {
    public static String[] LIZIZ(String str) {
        Object objCreateFailure;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.lok.pre1.pre51", "papat5bur", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (str != null) {
            Uri uri = Uri.parse(str);
            return LIZ(uri.getQueryParameter("preload_prefix"), uri.getQueryParameter("preload_channel"), uri.getQueryParameter("preload_modules"));
        }
        Result.m1866constructorimpl(null);
        objCreateFailure = null;
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        return null;
    }

    public static String[] LIZ(String str, String str2, String str3) {
        if (str == null || str3 == null) {
            return null;
        }
        String strLIZ = C1565550qjW.LIZ();
        try {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            int size = listSplit$default.size();
            for (int i = 0; i < size; i++) {
                if (GeckoUtils.checkExist(strLIZ, str2)) {
                    String channelPath = GeckoUtils.getChannelPath(strLIZ, str2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("file://");
                    sb.append(channelPath);
                    sb.append('/');
                    sb.append((String) listSplit$default.get(i));
                    arrayList.add(StringBuilderCache.release(sb));
                }
            }
            return (String[]) arrayList.toArray(new String[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.lok.pre1.pre51", "gprejspat5", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
