package X;

import com.bytedance.lynx.webview.bean.LoadInfo;
import com.bytedance.lynx.webview.bean.LoadType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.19pv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21702819pv extends C21701119pe {
    public static final ConcurrentLinkedQueue<InterfaceC21707719qi> d = new ConcurrentLinkedQueue<>();
    public LoadType c = LoadType.SYSTEMWEBVIEW;

    public final boolean LJIIIIZZ() {
        if (this.c == LoadType.SYSTEMWEBVIEW) {
            return true;
        }
        return false;
    }

    public final boolean LJIIIZ() {
        if (this.c == LoadType.TTWEBVIEW) {
            return true;
        }
        return false;
    }

    public final void LJIIJJI() {
        synchronized (C21702819pv.class) {
            Iterator<InterfaceC21707719qi> it = d.iterator();
            while (it.hasNext()) {
                it.next().onLoadResultChanged(this);
            }
        }
    }

    public final synchronized void LJIILIIL() {
        this.a = "0620010001";
        this.b = "";
        this.c = LoadType.SYSTEMWEBVIEW;
    }

    @Override // X.C21701119pe
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadResult{mLoadType=");
        sb.append(this.c);
        sb.append(", mCoreVersion=");
        sb.append(this.a);
        sb.append(", mCoreMd5='");
        sb.append(this.b);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final synchronized void LJIILL(LoadInfo loadInfo) {
        if (loadInfo.LJII()) {
            this.c = LoadType.SYSTEMWEBVIEW;
        } else {
            this.c = LoadType.TTWEBVIEW;
        }
        this.a = loadInfo.a;
        this.b = loadInfo.b;
    }
}
