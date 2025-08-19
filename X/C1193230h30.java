package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.crossplatform.SearchCrossPlatformServiceImpl;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import java.io.InputStream;
import kotlin.Lazy;

/* renamed from: X.0h30, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193230h30 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(DynamicPatch dynamicPatch) {
        boolean z = false;
        if (dynamicPatch == null) {
            return false;
        }
        try {
            z = !TextUtils.isEmpty(Uri.parse(dynamicPatch.getSchema()).getQueryParameter("surl"));
            return z;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ly.PackageStatusHelper", "chcdn", "java/lang/Throwable", ProfileManager.VERSION);
            return z;
        }
    }

    public static int LIZIZ(DynamicPatch dynamicPatch, boolean z) {
        String schema;
        int i;
        String str;
        String str2;
        InputStream inputStreamOpen;
        if (dynamicPatch == null || (schema = dynamicPatch.getSchema()) == null || schema.length() == 0) {
            return 5;
        }
        String rawData = dynamicPatch.getRawData();
        if (rawData != null && rawData.length() != 0) {
            Uri uri = Uri.parse(dynamicPatch.getSchema());
            String queryParameter = uri.getQueryParameter("channel");
            String queryParameter2 = uri.getQueryParameter("bundle");
            if (queryParameter != null && queryParameter2 != null) {
                if (SearchCrossPlatformServiceImpl.LIZ().LIZLLL(queryParameter)) {
                    i = 0;
                } else {
                    if (C895490Yxs.LIZ) {
                        Lazy lazy = SearchTools.LIZ;
                        C1540640q5L c1540640q5L = new C1540640q5L(SearchTools.LIZIZ(), C1532150pre.LJ.LIZ());
                        try {
                            try {
                                c1540640q5L.LIZIZ(queryParameter + '/' + queryParameter2);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ly.PackageStatusHelper", "updateGeckoBlackList", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        } finally {
                            c1540640q5L.LIZJ();
                        }
                    }
                    try {
                        Lazy lazy2 = SearchTools.LIZ;
                        inputStreamOpen = SearchTools.LIZIZ().getAssets().open("offline/" + queryParameter + '/' + queryParameter2);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.ly.PackageStatusHelper", "chgecsta", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                        i = 4;
                    } else {
                        i = 1;
                    }
                }
            } else {
                i = 2;
            }
            if (z) {
                if ((i == 1 || i == 4) && (str2 = dynamicPatch.geckoTemplateSource) != null && str2.length() != 0) {
                    return 10;
                }
                if ((i == 1 || i == 4) && LIZ(dynamicPatch)) {
                    return 6;
                }
            }
            if ((i == 1 || i == 4) && (str = dynamicPatch.geckoTemplateSource) != null && str.length() != 0) {
                return 10;
            }
            return i;
        }
        return 3;
    }
}
