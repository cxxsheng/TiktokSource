package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.user_export_impl.IZlinkRequestApi;
import com.ss.android.ugc.aweme.user_export_impl.UserExportService;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Wq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19811712Wq {
    @JvmStatic
    public static IZlinkRequestApi LIZ(String zlink) {
        Intrinsics.checkNotNullParameter(zlink, "zlink");
        if (UserExportService.LIZIZ == null) {
            synchronized (IZlinkRequestApi.class) {
                if (UserExportService.LIZIZ == null) {
                    ExecutorService executorService = UserExportService.LIZ;
                    UserExportService.LIZIZ = (IZlinkRequestApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(zlink).create(IZlinkRequestApi.class);
                }
            }
        }
        IZlinkRequestApi iZlinkRequestApi = UserExportService.LIZIZ;
        Intrinsics.checkNotNull(iZlinkRequestApi);
        return iZlinkRequestApi;
    }
}
