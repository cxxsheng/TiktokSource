package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.crossplatform.SearchCrossPlatformServiceImpl;
import com.ss.android.ugc.aweme.search.absettings.SearchBulletSurlConf;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gqd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class CallableC1185560gqd<V> implements Callable {
    public static final CallableC1185560gqd<V> a = new CallableC1185560gqd<>();

    @Override // java.util.concurrent.Callable
    public final Object call() throws IOException {
        int i;
        InputStream inputStreamOpen;
        List<String> listLIZIZ = ((C1218920hiR) SearchBulletSurlConf.LIZIZ.getValue()).LIZIZ();
        if (listLIZIZ == null) {
            return null;
        }
        for (String channel : listLIZIZ) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            if (SearchCrossPlatformServiceImpl.LIZ().LIZLLL(channel)) {
                i = 0;
            } else {
                try {
                    Lazy lazy = SearchTools.LIZ;
                    inputStreamOpen = SearchTools.LIZIZ().getAssets().open(O.C("offline/", channel));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ly.PackageStatusHelper", "checkChannelStatus", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                    i = 4;
                } else {
                    i = 1;
                }
            }
            SearchDynamicTools.LIZIZ.put(channel, Integer.valueOf(i));
        }
        return Unit.INSTANCE;
    }
}
