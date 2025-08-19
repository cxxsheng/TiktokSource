package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.mediakit.fetcher.AVMDLNewFetcherMakerInterface;
import com.ss.mediakit.fetcher.AVMDLURLFetcherInterface;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0IMk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C469470IMk implements AVMDLNewFetcherMakerInterface {
    public static C469470IMk LIZ;
    public static final List<WeakReference<InterfaceC469610IMy>> LIZIZ = new ArrayList();

    public static C469470IMk LIZ() {
        if (LIZ == null) {
            synchronized (C469470IMk.class) {
                if (LIZ == null) {
                    LIZ = new C469470IMk();
                }
            }
        }
        return LIZ;
    }

    public static synchronized void LIZJ(InterfaceC469610IMy interfaceC469610IMy) {
        if (interfaceC469610IMy == null) {
            TTVideoEngineLog.i("FetcherMakerNew", "storeListener fetcherListener is null");
            return;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("storeListener ");
            sb.append(interfaceC469610IMy);
            TTVideoEngineLog.i("FetcherMakerNew", StringBuilderCache.release(sb));
        }
        ((ArrayList) LIZIZ).add(new WeakReference(interfaceC469610IMy));
    }

    public static synchronized void LIZIZ(InterfaceC469610IMy interfaceC469610IMy) {
        if (interfaceC469610IMy == null) {
            TTVideoEngineLog.i("FetcherMakerNew", "removeListener fetcherListener is null");
            return;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeListener ");
            sb.append(interfaceC469610IMy);
            TTVideoEngineLog.i("FetcherMakerNew", StringBuilderCache.release(sb));
        }
        Iterator it = ((ArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference != null && weakReference.get() != null) {
                if (((InterfaceC469610IMy) weakReference.get()) == interfaceC469610IMy) {
                    it.remove();
                }
            } else {
                it.remove();
            }
        }
    }

    @Override // com.ss.mediakit.fetcher.AVMDLNewFetcherMakerInterface
    public final AVMDLURLFetcherInterface getFetcher(String str, String str2, String str3, String str4) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getFetcher rawKey ");
            sb.append(str);
            sb.append(", fileKey ");
            sb.append(str2);
            sb.append(", engineId ");
            sb.append(str4);
            TTVideoEngineLog.i("FetcherMakerNew", StringBuilderCache.release(sb));
        }
        synchronized (C469470IMk.class) {
            Iterator it = ((ArrayList) LIZIZ).iterator();
            while (it.hasNext()) {
                InterfaceC469610IMy interfaceC469610IMy = (InterfaceC469610IMy) ((WeakReference) it.next()).get();
                if (interfaceC469610IMy != null && TextUtils.equals(str4, interfaceC469610IMy.getId())) {
                    C469580IMv c469580IMv = new C469580IMv(interfaceC469610IMy);
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("return fetcher to mdl ");
                        sb2.append(c469580IMv);
                        TTVideoEngineLog.i("FetcherMakerNew", StringBuilderCache.release(sb2));
                    }
                    return c469580IMv;
                }
            }
            TTVideoEngineLog.e("FetcherMakerNew", "getFetcher MDLFetcherListener is null");
            return null;
        }
    }
}
