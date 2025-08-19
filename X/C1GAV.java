package X;

import Y.AContinuationS694S0100000_50;
import android.graphics.Bitmap;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.concurrent.Callable;

/* renamed from: X.1GAV, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1GAV implements InterfaceC2351701Gur<String, String> {
    public final /* synthetic */ C1HO6 LIZ;

    @Override // X.InterfaceC2351701Gur
    public final Object getConfig() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ.a);
        String str = File.separator;
        sb.append(str);
        sb.append("live");
        sb.append(str);
        sb.append("first_frame");
        File file = new File(StringBuilderCache.release(sb));
        if (!file.exists() && !file.mkdirs()) {
            return this.LIZ.a;
        }
        return file.getAbsolutePath();
    }

    public C1GAV(C1HO6 c1ho6) {
        this.LIZ = c1ho6;
    }

    @Override // X.InterfaceC2351701Gur
    public final void onChanged(Object obj) {
        final String str = (String) obj;
        if (!TextUtils.isEmpty(str)) {
            Task.callInBackground(new Callable() { // from class: X.02Qh
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    File file = new File(str);
                    if (file.listFiles() != null && file.listFiles().length > 0 && file.listFiles()[0].isFile()) {
                        File file2 = file.listFiles()[0];
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(file2.getPath());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                    }
                    return null;
                }
            }).continueWith(new AContinuationS694S0100000_50(this, 2), Task.UI_THREAD_EXECUTOR);
        }
    }
}
