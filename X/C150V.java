package X;

import android.text.TextUtils;
import com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager;
import com.bytedance.ug.sdk.luckydog.api.util.ResLoadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;

/* renamed from: X.150V, reason: invalid class name */
/* loaded from: classes37.dex */
public class C150V implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ImagePreloadManager.Callback c;
    public final /* synthetic */ ImagePreloadManager d;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        if (this.a) {
            final String geckoResPath = ResLoadManager.getGeckoResPath(this.b);
            if (!TextUtils.isEmpty(geckoResPath)) {
                this.d.a.post(new Runnable() { // from class: X.150X
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ImagePreloadManager.Callback callback = this.b.c;
                        if (callback != null) {
                            callback.onSuccess(geckoResPath);
                        }
                    }
                });
                return;
            }
        }
        this.d.downloadImage(this.b, this.c);
    }

    public C150V(ImagePreloadManager imagePreloadManager, boolean z, String str, ImagePreloadManager.Callback callback) {
        this.d = imagePreloadManager;
        this.a = z;
        this.b = str;
        this.c = callback;
    }
}
