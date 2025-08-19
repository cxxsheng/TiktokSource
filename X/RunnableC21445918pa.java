package X;

import Y.AContinuationS688S0100000_44;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadManager;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18pa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class RunnableC21445918pa implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final List<InterfaceC21446318pe> f;
    public int g;
    public C558620Lon h;
    public String i;
    public UrlModel j;
    public String k;
    public EncryptedVideoContent l;

    /* renamed from: m, reason: collision with root package name */
    public EncryptUrlModel f4477m;
    public Boolean n;

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this) {
            UploadManager.LIZJ().LJI(this.a, 0, 1, new C21445818pZ(this), "", false, true);
        }
    }

    public final synchronized void LIZJ() {
        InterfaceC1745180vPF interfaceC1745180vPF;
        Iterator it = ((ArrayList) this.f).iterator();
        while (it.hasNext()) {
            InterfaceC21446318pe interfaceC21446318pe = (InterfaceC21446318pe) it.next();
            if ((interfaceC21446318pe instanceof InterfaceC1745180vPF) && (interfaceC1745180vPF = (InterfaceC1745180vPF) interfaceC21446318pe) != null) {
                interfaceC1745180vPF.LIZ();
            }
        }
    }

    public final synchronized void LIZ(InterfaceC21446318pe callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        UrlModel urlModel = this.j;
        if (urlModel != null) {
            IMLog.LIZIZ("VideoUploadProcess-im-media", "addCallback had picurl");
            callback.LJIIL(urlModel, this.i);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addCallback current status:");
        sb.append(this.g);
        IMLog.i("VideoUploadProcess-im-media", StringBuilderCache.release(sb));
        int i = this.g;
        if (i != 0) {
            if (i != 1) {
                ((ArrayList) this.f).add(callback);
            } else {
                callback.LIZJ(this.h);
            }
        } else {
            if (this.n == null) {
                C559630LqQ.LJI(new NullPointerException("realUpload null"), false, false, 14);
            }
            String str = this.k;
            callback.LJIIJ(this.f4477m, this.l, str, Intrinsics.areEqual(this.n, Boolean.TRUE));
        }
    }

    public final synchronized void LIZIZ(C558620Lon c558620Lon) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError:");
        sb.append(c558620Lon);
        IMLog.e("VideoUploadProcess-im-media", StringBuilderCache.release(sb));
        Task.delay(0L).continueWith(new AContinuationS688S0100000_44(this, 4), ImThreadManager.LIZ());
        Iterator it = ((ArrayList) this.f).iterator();
        while (it.hasNext()) {
            ((InterfaceC21446318pe) it.next()).LIZJ(c558620Lon);
        }
        this.g = 1;
        this.h = c558620Lon;
        ((ArrayList) this.f).clear();
    }

    public RunnableC21445918pa(String key, String imageLocalPath, String originVideoLocalPath, boolean z, String uploadVideoLocalPath, boolean z2) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(imageLocalPath, "imageLocalPath");
        Intrinsics.checkNotNullParameter(originVideoLocalPath, "originVideoLocalPath");
        Intrinsics.checkNotNullParameter(uploadVideoLocalPath, "uploadVideoLocalPath");
        this.a = imageLocalPath;
        this.b = originVideoLocalPath;
        this.c = uploadVideoLocalPath;
        this.d = z;
        this.e = z2;
        this.f = new ArrayList();
        this.g = -1;
    }
}
