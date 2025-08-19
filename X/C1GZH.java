package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1GZH, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GZH {
    public boolean LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public long LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MonitorData{isBlank=");
        sb.append(this.LIZ);
        sb.append(", detectDuration=");
        sb.append(this.LIZIZ);
        sb.append(", isFirstCreated=");
        sb.append(false);
        sb.append(", isPreCreated=");
        sb.append(false);
        sb.append(", attachedToWindowTime=");
        sb.append(this.LIZJ);
        sb.append(", detachFromWindowTime=");
        sb.append(this.LIZLLL);
        sb.append(", webViewType='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", originalUrl='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append(", pageUrl='");
        sb.append(this.LJI);
        sb.append('\'');
        sb.append(", progress=");
        sb.append(0);
        sb.append(", loadUrlTime=");
        sb.append(this.LJII);
        sb.append(", pageStartTime=");
        sb.append(0L);
        sb.append(", pageFinishedTime=");
        sb.append(0L);
        sb.append(", receivedTitleTime=");
        sb.append(0L);
        sb.append(", isPreload=");
        sb.append(false);
        sb.append(", mainFrameError=");
        sb.append(this.LJIIIIZZ);
        sb.append(", pageFinish=");
        sb.append(this.LJIIIZ);
        sb.append(", loadResCount=");
        sb.append(0);
        sb.append(", requestResCount=");
        sb.append(0);
        sb.append(", loadResErrorCount=");
        sb.append(0);
        sb.append(", ttNetResCount=");
        sb.append(0);
        sb.append(", offlineResCount=");
        sb.append(0);
        sb.append(", preloadedResCount=");
        sb.append(0);
        sb.append(", customerResCount=");
        sb.append(0);
        sb.append(", errType=");
        sb.append(this.LJIIJ);
        sb.append(", errCode=");
        sb.append((Object) null);
        sb.append(", errMsg='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", errUrl='");
        sb.append((String) null);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
