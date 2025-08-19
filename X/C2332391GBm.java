package X;

import O.O;
import Y.ARunnableS157S0200000_20;
import Y.ARunnableS386S0100000_50;
import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.setting.Config;
import com.bytedance.pia.core.utils.DefaultResourceLoader;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GBm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332391GBm extends C2332381GBl {
    public final ConcurrentLinkedQueue<AbstractC2332661GCn> LJIL;
    public volatile WeakReference<View> LJJ;
    public final C1GCT LJJI;
    public final boolean LJJIFFI;
    public final long LJJII;
    public final AtomicBoolean LJJIII;
    public final AtomicBoolean LJJIIJ;
    public final AtomicBoolean LJJIIJZLJL;
    public final AtomicBoolean LJJIIZ;
    public final AtomicBoolean LJJIIZI;
    public volatile InterfaceC2332971GDs LJJIJ;

    public final View LJI() {
        if (this.LJJ != null) {
            return this.LJJ.get();
        }
        return null;
    }

    public final boolean LJIIIZ() {
        this.LIZLLL.getClass();
        return !Intrinsics.areEqual(r1, Config.LJI);
    }

    public final void LJII() {
        if (this.LJJIIZI.get()) {
            C1GBK.LIZIZ("[Runtime] call initialize after release.");
            return;
        }
        if (!this.LJJIII.compareAndSet(false, true)) {
            C1GBK.LIZIZ("[Runtime] initialize more than once!");
            return;
        }
        Iterator<AbstractC2332661GCn> it = this.LJIL.iterator();
        while (it.hasNext()) {
            AbstractC2332661GCn next = it.next();
            try {
                next.LIZIZ();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pi.co.ru.PiaRuntime", "ini", "java/lang/Throwable", ProfileManager.VERSION);
                C1GBK.LIZJ(O.C("[Runtime] ", next.LIZ(), "initialize error:"), th);
                this.LJIL.remove(next);
            }
        }
    }

    @Override // X.C1FSB, X.C1FSC
    public final void release() {
        if (!this.LJJIIZI.compareAndSet(false, true)) {
            C1GBK.LIZIZ("[Runtime] release more than once!");
            return;
        }
        this.LJJIJ.remove("ctx-pia-runtime");
        this.LJJIJ = null;
        super.release();
        Iterator<AbstractC2332661GCn> it = this.LJIL.iterator();
        while (it.hasNext()) {
            it.next().release();
        }
        this.LJIL.clear();
        C1GCT c1gct = this.LJJI;
        c1gct.getClass();
        ThreadUtil.LIZJ(new ARunnableS386S0100000_50(c1gct, 9));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Runtime] release runtime. url=");
        sb.append(this.LJI);
        C1GBK.LJFF(StringBuilderCache.release(sb));
    }

    public final AbstractC2332661GCn LJFF(String str) {
        if (this.LJJIIZI.get()) {
            C1GBK.LIZIZ("[Runtime] call getPlugin after release.");
            return null;
        }
        if (!str.isEmpty()) {
            Object obj = get(str);
            if (obj instanceof AbstractC2332661GCn) {
                return (AbstractC2332661GCn) obj;
            }
        }
        return null;
    }

    public final void LJIIJ(View view) {
        if (this.LJJIIZI.get()) {
            C1GBK.LIZIZ("[Runtime] call onBindView after release.");
            return;
        }
        if (!this.LJJIIJ.compareAndSet(false, true)) {
            C1GBK.LIZIZ("[Runtime] onBindView more than once!");
            return;
        }
        if (view instanceof WebView) {
            ThreadUtil.LIZLLL(new ARunnableS157S0200000_20(this.LJIIIZ, (WebView) view, 11));
        }
        this.LJJ = new WeakReference<>(view);
        Iterator<AbstractC2332661GCn> it = this.LJIL.iterator();
        while (it.hasNext()) {
            AbstractC2332661GCn next = it.next();
            try {
                next.LJ(view);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pi.co.ru.PiaRuntime", "onBindView", "java/lang/Throwable", ProfileManager.VERSION);
                C1GBK.LIZJ(O.C("[Runtime] ", next.LIZ(), " onBindView error:"), th);
            }
        }
    }

    public final void LJIIJJI(String str, Object... objArr) {
        if (!this.LJJIII.get()) {
            C1GBK.LIZIZ("[Runtime] can not send event before initialize!");
            return;
        }
        if (this.LJJIIZI.get()) {
            C1GBK.LIZIZ("[Runtime] can not send event after released!");
            return;
        }
        Iterator<AbstractC2332661GCn> it = this.LJIL.iterator();
        while (it.hasNext()) {
            AbstractC2332661GCn next = it.next();
            try {
                next.onEvent(str, objArr);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pi.co.ru.PiaRuntime", "sene", "java/lang/Throwable", ProfileManager.VERSION);
                C1GBK.LIZJ(O.C("[Runtime] ", next.LIZ(), " onEvent error:"), th);
            }
        }
    }

    public final void LJIIIIZZ(Class<? extends AbstractC2332661GCn> cls, Object obj) {
        AbstractC2332661GCn abstractC2332661GCnNewInstance;
        if (this.LJJIII.get()) {
            C1GBK.LIZIZ("[Runtime] can not install plugin after initialized!");
            return;
        }
        if (this.LJJIIZI.get()) {
            C1GBK.LIZIZ("[Runtime] call installPlugin after release.");
            return;
        }
        try {
            if (obj != null) {
                abstractC2332661GCnNewInstance = cls.getConstructor(C2332391GBm.class, obj.getClass()).newInstance(this, obj);
            } else {
                abstractC2332661GCnNewInstance = cls.getConstructor(C2332391GBm.class).newInstance(this);
            }
            if (get(abstractC2332661GCnNewInstance.LIZ()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[Runtime] duplicate plugin registered, name=");
                sb.append(abstractC2332661GCnNewInstance.LIZ());
                C1GBK.LJFF(StringBuilderCache.release(sb));
                return;
            }
            LIZ(abstractC2332661GCnNewInstance, abstractC2332661GCnNewInstance.LIZ());
            this.LJIL.add(abstractC2332661GCnNewInstance);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[Runtime] install plugin success, name=");
            sb2.append(abstractC2332661GCnNewInstance.LIZ());
            C1GBK.LJFF(StringBuilderCache.release(sb2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.ru.PiaRuntime", "installPlugin", "java/lang/Throwable", ProfileManager.VERSION);
            C1GBK.LIZJ("[Runtime] install plugin error:", th);
        }
    }

    public C2332391GBm(Uri uri, String str, String str2, Object obj, boolean z, DefaultResourceLoader defaultResourceLoader, InterfaceC410580Fwb interfaceC410580Fwb, String str3, Config config, Map map, C1GB2 c1gb2, C2332211GAu c2332211GAu, C1GBE c1gbe) {
        super(uri, str, str2, obj, defaultResourceLoader, interfaceC410580Fwb, str3, config, map, c1gb2, c2332211GAu, c1gbe);
        this.LJIL = new ConcurrentLinkedQueue<>();
        this.LJJ = null;
        this.LJJI = new C1GCT(PiaMethod.Scope.Render, this, this.LJIIIIZZ);
        this.LJJIII = new AtomicBoolean(false);
        this.LJJIIJ = new AtomicBoolean(false);
        this.LJJIIJZLJL = new AtomicBoolean(false);
        this.LJJIIZ = new AtomicBoolean(false);
        this.LJJIIZI = new AtomicBoolean(false);
        this.LJJIJ = null;
        this.LJJIFFI = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Runtime] created runtime. url=");
        sb.append(uri);
        C1GBK.LJFF(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJJII = jCurrentTimeMillis;
        this.LJIILLIIL.LIZIZ("initialize.end", jCurrentTimeMillis);
    }
}
