package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HR4, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HR4 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(List fileList) {
        Intrinsics.checkNotNullParameter(fileList, "fileList");
        if (!fileList.isEmpty()) {
            AsyncTaskHook.execute(new PthreadAsyncTask<String[], Void, Void>() { // from class: X.0HR3
                @Override // android.os.AsyncTask
                public final Object doInBackground(Object[] objArr) {
                    String[][] strArr = (String[][]) objArr;
                    if (strArr != null && strArr.length >= 1 && strArr[0].length >= 1) {
                        int i = 0;
                        while (true) {
                            String[] strArr2 = strArr[0];
                            if (i < strArr2.length) {
                                if (strArr2[i] != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(strArr[0][i]));
                                }
                                i++;
                            } else {
                                return null;
                            }
                        }
                    } else {
                        return null;
                    }
                }
            }, fileList.toArray(new String[0]));
        }
        ALogger.d("HighlightBacktrackUtil", "delete all temp file");
    }
}
