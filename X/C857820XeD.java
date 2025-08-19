package X;

import android.content.Context;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XeD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857820XeD {
    public static final /* synthetic */ int LIZ = 0;

    public static Long LIZ(File file) {
        long length;
        try {
            File[] fileList = file.listFiles();
            Intrinsics.checkNotNullExpressionValue(fileList, "fileList");
            long j = 0;
            for (File file2 : fileList) {
                if (file2.isDirectory()) {
                    Long lLIZ = LIZ(file2);
                    if (lLIZ != null) {
                        length = lLIZ.longValue();
                    } else {
                        length = 0;
                    }
                } else {
                    length = file2.length();
                }
                j += length;
            }
            return Long.valueOf(j);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.sto1.ut.use31", "gfol2si", "java/lang/Exception", ProfileManager.VERSION);
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UserDomainLocalStorageMonitor-getFolderSize, error happen:");
            sb.append(e);
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
            return null;
        }
    }

    public static void LIZIZ(final long j, final long j2, final Context context, final String storageName, final String url, final String methodName, final String platForm, final String status) {
        Intrinsics.checkNotNullParameter(storageName, "storageName");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(platForm, "platForm");
        Intrinsics.checkNotNullParameter(status, "status");
        Task.callInBackground(new Callable() { // from class: X.0gDq
            /* JADX WARN: Removed duplicated region for block: B:24:0x016b  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0171 A[RETURN] */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object call() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 371
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.CallableC1161510gDq.call():java.lang.Object");
            }
        });
    }
}
