package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import java.io.File;

/* renamed from: X.0HR2, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HR2 extends PthreadAsyncTask<String[], Void, Void> {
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
}
