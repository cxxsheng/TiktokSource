package X;

import android.os.Process;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.common.jato.view.InflateInfo;
import com.bytedance.common.jato.view.ViewInfo;
import com.bytedance.common.jato.view.ViewInfoListener;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.view.DraweeView;
import com.lynx.tasm.behavior.ui.text.AndroidText;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1Hmw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2372271Hmw implements ViewInfoListener<ViewInfo> {
    public static final ConcurrentHashMap<String, C2372271Hmw> LJFF = new ConcurrentHashMap<>();
    public final AtomicInteger LIZ = new AtomicInteger(0);
    public final AtomicInteger LIZIZ = new AtomicInteger(0);
    public final AtomicInteger LIZJ = new AtomicInteger(0);
    public final AtomicInteger LIZLLL = new AtomicInteger(0);
    public final AtomicInteger LJ = new AtomicInteger(0);

    @Override // com.bytedance.common.jato.view.ViewInfoListener
    public final void onViewDestroy(ViewInfo viewInfo) {
        this.LIZLLL.incrementAndGet();
    }

    public static C2372271Hmw LIZIZ(String str) {
        ConcurrentHashMap<String, C2372271Hmw> concurrentHashMap = LJFF;
        C2372271Hmw c2372271Hmw = concurrentHashMap.get(str);
        if (c2372271Hmw == null) {
            C2372271Hmw c2372271Hmw2 = new C2372271Hmw();
            concurrentHashMap.put(str, c2372271Hmw2);
            return c2372271Hmw2;
        }
        return c2372271Hmw;
    }

    public static C2372271Hmw LIZJ(ViewInfo viewInfo) {
        InflateInfo inflateInfo = viewInfo.getInflateInfo();
        if (inflateInfo != null) {
            Object extraInfo = inflateInfo.getExtraInfo();
            if (extraInfo instanceof C2372271Hmw) {
                return (C2372271Hmw) extraInfo;
            }
            return null;
        }
        return null;
    }

    public final void LIZLLL(C2372261Hmv c2372261Hmv) {
        c2372261Hmv.LIZ = this.LIZ.get();
        c2372261Hmv.LIZIZ = this.LIZIZ.get();
        c2372261Hmv.LIZJ = this.LIZJ.get();
        c2372261Hmv.LIZLLL = this.LIZLLL.get();
        c2372261Hmv.LJ = this.LJ.get();
    }

    public static C2372271Hmw LIZ(View view) {
        if (!(view instanceof TextView) && !(view instanceof AndroidText)) {
            if (view instanceof ViewGroup) {
                return LIZIZ("group");
            }
            if (view instanceof DraweeView) {
                return LIZIZ("net_img");
            }
            if (view instanceof ImageView) {
                return LIZIZ("img");
            }
            if (!(view instanceof TextureView) && !(view instanceof SurfaceView)) {
                return LIZIZ("others");
            }
            return LIZIZ(UGCMonitor.TYPE_VIDEO);
        }
        return LIZIZ("text");
    }

    @Override // com.bytedance.common.jato.view.ViewInfoListener
    public final void onViewAttached(View view, ViewInfo viewInfo) {
        this.LIZIZ.incrementAndGet();
    }

    @Override // com.bytedance.common.jato.view.ViewInfoListener
    public final void onViewDetached(View view, ViewInfo viewInfo) {
        this.LIZJ.incrementAndGet();
    }

    @Override // com.bytedance.common.jato.view.ViewInfoListener
    public final void onViewCreated(View view, ViewInfo viewInfo) {
        this.LIZ.incrementAndGet();
        if (viewInfo.getThreadId() == Process.myPid()) {
            this.LJ.incrementAndGet();
        }
    }
}
