package X;

import android.os.FileObserver;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pnp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529780pnp {
    public static final C1529800pnr LJ = new C1529800pnr();
    public C1529720pnj LIZ;
    public C1529710pni LIZIZ;
    public final ConcurrentHashMap<String, ResourceInfo> LIZJ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, FileObserver> LIZLLL = new ConcurrentHashMap<>();

    public final void LIZ(ResourceInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        String cacheKey = info.getCacheKey();
        if (cacheKey == null) {
            cacheKey = "";
        }
        if (cacheKey.length() == 0) {
            return;
        }
        this.LIZJ.remove(cacheKey);
        C1529710pni c1529710pni = this.LIZIZ;
        if (c1529710pni != null) {
            c1529710pni.remove(cacheKey);
        }
        C1529720pnj c1529720pnj = this.LIZ;
        if (c1529720pnj != null) {
            c1529720pnj.remove(cacheKey);
        }
        this.LIZLLL.remove(cacheKey);
    }

    public final byte[] LIZIZ(ResourceInfo info) {
        boolean z;
        byte[] bArr;
        Intrinsics.checkNotNullParameter(info, "info");
        String cacheKey = info.getCacheKey();
        if (cacheKey != null && cacheKey.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        C1529720pnj c1529720pnj = this.LIZ;
        if (c1529720pnj != null && (bArr = c1529720pnj.get(cacheKey)) != null) {
            return bArr;
        }
        C1529710pni c1529710pni = this.LIZIZ;
        if (c1529710pni == null) {
            return null;
        }
        return c1529710pni.get(cacheKey);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0pni] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0pnj] */
    public final void LIZJ(final int i) {
        if (i < 1) {
            return;
        }
        C1529710pni c1529710pni = this.LIZIZ;
        if (c1529710pni == null || c1529710pni.maxSize() > i) {
            this.LIZJ.clear();
            C1529710pni c1529710pni2 = this.LIZIZ;
            if (c1529710pni2 != null) {
                c1529710pni2.evictAll();
            }
            C1529720pnj c1529720pnj = this.LIZ;
            if (c1529720pnj != null) {
                c1529720pnj.evictAll();
            }
            this.LIZLLL.clear();
            this.LIZIZ = new LruCache<String, byte[]>(i) { // from class: X.0pni
                @Override // android.util.LruCache
                public final int sizeOf(String str, byte[] bArr) {
                    byte[] bArr2 = bArr;
                    if (bArr2 != null) {
                        return bArr2.length;
                    }
                    return 0;
                }
            };
            this.LIZ = new LruCache<String, byte[]>(i) { // from class: X.0pnj
                @Override // android.util.LruCache
                public final int sizeOf(String str, byte[] bArr) {
                    byte[] bArr2 = bArr;
                    if (bArr2 != null) {
                        return bArr2.length;
                    }
                    return 0;
                }
            };
        }
    }

    public final void LIZLLL(String cacheKey, final ResourceInfo resInfo) {
        String filePath;
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(resInfo, "resInfo");
        if (cacheKey.length() != 0 && (filePath = resInfo.getFilePath()) != null && filePath.length() != 0) {
            try {
                final String filePath2 = resInfo.getFilePath();
                FileObserver fileObserver = new FileObserver(filePath2) { // from class: X.0pnq
                    @Override // android.os.FileObserver
                    public void onEvent(int i, String str) {
                        if (i != 512 && i != 1024) {
                            return;
                        }
                        this.LIZ.LIZ(resInfo);
                    }
                };
                this.LIZJ.put(cacheKey, resInfo);
                FileObserver fileObserver2 = this.LIZLLL.get(cacheKey);
                if (fileObserver2 != null) {
                    fileObserver2.stopWatching();
                }
                fileObserver.startWatching();
                this.LIZLLL.put(cacheKey, fileObserver);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.res1.mem.mem19", "ures2i", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }
}
