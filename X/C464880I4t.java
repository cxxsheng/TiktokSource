package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0I4t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464880I4t {
    public final C464770I4i LIZ;
    public final C464860I4r LIZIZ;
    public final C464910I4w LIZJ;
    public final C464890I4u LIZLLL;
    public final boolean LJ;
    public long LJFF;
    public int LJI;
    public long LJII;
    public long LJIIIIZZ;
    public final Map<Integer, C0I5C> LJIIIZ;
    public long LJIIJ;

    public C464880I4t() {
        this.LJFF = 60000L;
        this.LJI = 3;
        this.LJII = 60000L;
        this.LJIIIIZZ = 30L;
        this.LJIIIZ = new HashMap();
        this.LJIIJ = 2000L;
        this.LIZ = new C464770I4i();
        this.LIZIZ = new C464860I4r();
        this.LIZJ = new C464910I4w();
        this.LIZLLL = new C464890I4u();
        LIZ();
    }

    public final void LIZ() {
        this.LJIIIZ.put(Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL), this.LIZ);
        this.LJIIIZ.put(2001, this.LIZIZ);
        this.LJIIIZ.put(2002, this.LIZLLL);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SettingsConfig{loaderWorkerConfig=");
        sb.append(this.LIZ);
        sb.append(", uaidWorkerConfig=");
        sb.append(this.LIZIZ);
        sb.append(", eventConfig=");
        sb.append(this.LIZJ);
        sb.append(", pseudoCodeWorkerConfig=");
        sb.append(this.LIZLLL);
        sb.append(", enableKiteSDK=");
        sb.append(this.LJ);
        sb.append(", networkConnectRetryInterval=");
        sb.append(this.LJFF);
        sb.append(", retryCount=");
        sb.append(this.LJI);
        sb.append(", retryInterval=");
        sb.append(this.LJII);
        sb.append(", forceSwitchMaxWaitTime=");
        sb.append(this.LJIIIIZZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C464880I4t(C464900I4v c464900I4v) {
        this.LJFF = 60000L;
        this.LJI = 3;
        this.LJII = 60000L;
        this.LJIIIIZZ = 30L;
        this.LJIIIZ = new HashMap();
        this.LJIIJ = 2000L;
        C464770I4i c464770I4i = c464900I4v.LIZ;
        this.LIZ = c464770I4i == null ? new C464770I4i() : c464770I4i;
        C464860I4r c464860I4r = c464900I4v.LIZIZ;
        this.LIZIZ = c464860I4r == null ? new C464860I4r() : c464860I4r;
        C464910I4w c464910I4w = c464900I4v.LIZLLL;
        this.LIZJ = c464910I4w == null ? new C464910I4w() : c464910I4w;
        this.LJ = c464900I4v.LJ;
        this.LJFF = c464900I4v.LJFF;
        this.LJI = c464900I4v.LJI;
        this.LJII = c464900I4v.LJII;
        this.LIZLLL = c464900I4v.LIZJ;
        this.LJIIIIZZ = c464900I4v.LJIIIIZZ;
        this.LJIIJ = c464900I4v.LJIIIZ;
        LIZ();
    }
}
