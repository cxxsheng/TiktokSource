package X;

import android.text.TextUtils;
import com.byted.cast.common.Logger;
import com.byted.cast.common.PreferenceUtils;
import com.byted.cast.common.api.IBindSdkInfoListener;
import com.byted.cast.common.api.ICastSink;
import com.byted.cast.common.auth.AuthUtils;
import com.byted.cast.common.auth.IAuthListener;
import com.byted.cast.common.config.IInitListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.cast.sink.api.ByteCastSink;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1BbA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2212091BbA implements IAuthListener {
    public final /* synthetic */ IInitListener LIZ;
    public final /* synthetic */ C2212041Bb5 LIZIZ;

    @Override // com.byted.cast.common.auth.IAuthListener
    public final void onSuccess() {
        C2212041Bb5 c2212041Bb5 = this.LIZIZ;
        c2212041Bb5.LJJIJ = true;
        List<String> protocols = AuthUtils.getProtocols(c2212041Bb5.LJIJI.getServiceContentList("protocols_link"), "sink");
        List<String> protocols2 = AuthUtils.getProtocols(this.LIZIZ.LJIJI.getServiceContentList("protocols_mirror"), "sink");
        if (PreferenceUtils.isByteUserToB()) {
            C2212041Bb5 c2212041Bb52 = this.LIZIZ;
            c2212041Bb52.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("filterByLicenseProtocols: protocols: ");
            sb.append(c2212041Bb52.LJIJJ);
            sb.append(", licenseLinks: ");
            sb.append(protocols);
            sb.append(", licenseMirrors: ");
            sb.append(protocols2);
            Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb));
            List<String> list = c2212041Bb52.LJIJJ;
            if (list != null && ((CopyOnWriteArrayList) list).size() > 0) {
                Iterator it = ((CopyOnWriteArrayList) c2212041Bb52.LJIJJ).iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!TextUtils.isEmpty(str) && (protocols == null || protocols.size() == 0 || !protocols.contains(str))) {
                        if (protocols2 == null || protocols2.size() == 0 || !protocols2.contains(str)) {
                            it.remove();
                        }
                    }
                }
            }
        }
        this.LIZIZ.LIZIZ();
        this.LIZIZ.LJI();
        this.LIZIZ.LJIILL.execute(new Runnable() { // from class: X.1BbU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IInitListener iInitListener = this.a.LIZ;
                if (iInitListener != null) {
                    iInitListener.onSuccess();
                }
                Iterator it2 = ((ArrayList) this.a.LIZIZ.LJJIII).iterator();
                while (it2.hasNext()) {
                    ((IBindSdkInfoListener) it2.next()).onByteCastSuccess();
                }
            }
        });
    }

    public C2212091BbA(C2212041Bb5 c2212041Bb5, ByteCastSink.AnonymousClass1 anonymousClass1) {
        this.LIZIZ = c2212041Bb5;
        this.LIZ = anonymousClass1;
    }

    @Override // com.byted.cast.common.auth.IAuthListener
    public final void onFailed(int i, String str, Exception exc) {
        C2212041Bb5 c2212041Bb5 = this.LIZIZ;
        c2212041Bb5.LJJIJ = false;
        if (i == 17010016) {
            List<String> list = c2212041Bb5.LJIJJ;
            if (list != null) {
                ((CopyOnWriteArrayList) list).clear();
            }
            Map<String, ICastSink> map = c2212041Bb5.LJIIJJI;
            if (map != null) {
                ((ConcurrentHashMap) map).clear();
            }
        }
        IInitListener iInitListener = this.LIZ;
        if (iInitListener != null) {
            iInitListener.onError(i, str);
        }
    }
}
