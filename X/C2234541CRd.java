package X;

import android.os.Trace;
import android.text.TextUtils;
import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.highperformanceview.fps.unify.FpsConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CRd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2234541CRd implements InterfaceC538201wX {
    public InterfaceC2220551Boo LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public FpsConfig LIZ = FpsConfig.FPS_FULL;
    public final C2234531CRc LJFF = new C2234531CRc(this);

    public final void LIZIZ() {
        if (this.LJ) {
            this.LIZIZ = null;
            this.LJ = false;
            this.LIZ = FpsConfig.FPS_FULL;
            LIZLLL(this.LIZLLL);
            this.LIZLLL = null;
        }
    }

    public final boolean LIZJ() {
        FpsConfig fpsConfig;
        if (!C2370111HjS.LIZ) {
            return true;
        }
        if (!this.LJ) {
            if (C538301wY.LIZ == null) {
                C538301wY.LIZ = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            }
            if (ThreadMethodProxy.currentThread() == C538301wY.LIZ) {
                this.LJ = true;
                String str = this.LIZJ;
                if (str != null && str.length() != 0) {
                    fpsConfig = C538101wW.LIZ.get(str);
                    if (fpsConfig == null) {
                        fpsConfig = FpsConfig.FPS_FULL;
                    }
                    Intrinsics.checkNotNullExpressionValue(fpsConfig, "{\n            groupCache[groupStr] ?: FpsConfig.FPS_FULL\n        }");
                } else {
                    fpsConfig = FpsConfig.FPS_FULL;
                }
                this.LIZ = fpsConfig;
                LIZLLL(this.LIZLLL);
                String fpsGroup = this.LIZJ;
                if (!TextUtils.isEmpty(fpsGroup)) {
                    Intrinsics.checkNotNullParameter(fpsGroup, "fpsGroup");
                    Map<String, Set<InterfaceC538201wX>> map = C538101wW.LIZIZ;
                    Set set = (Set) ((LinkedHashMap) map).get(fpsGroup);
                    if (set == null || Boolean.valueOf(set.add(this)) == null) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        linkedHashSet.add(this);
                        map.put(fpsGroup, linkedHashSet);
                    }
                }
                this.LIZLLL = this.LIZJ;
            }
        }
        if (this.LIZ == FpsConfig.FPS_FULL) {
            return true;
        }
        if (C538301wY.LIZ == null) {
            C538301wY.LIZ = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        }
        if (ThreadMethodProxy.currentThread() != C538301wY.LIZ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC538201wX
    public final void LIZ(FpsConfig fpsConfig) {
        FpsConfig fpsConfig2 = this.LIZ;
        FpsConfig fpsConfig3 = FpsConfig.FPS_0;
        if (fpsConfig2 == fpsConfig3 && fpsConfig != fpsConfig3) {
            this.LJFF.LIZ(fpsConfig);
        }
        this.LIZ = fpsConfig;
    }

    public final void LIZLLL(String fpsGroup) {
        if (!TextUtils.isEmpty(fpsGroup)) {
            Intrinsics.checkNotNullParameter(fpsGroup, "fpsGroup");
            Intrinsics.checkNotNullParameter(this, "listener");
            Set set = (Set) ((LinkedHashMap) C538101wW.LIZIZ).get(fpsGroup);
            if (set != null) {
                set.remove(this);
            }
        }
    }

    public final void LJ(String str) {
        if (!TextUtils.equals(str, this.LIZJ) && (!TextUtils.isEmpty(this.LIZJ) || !TextUtils.isEmpty(str))) {
            this.LJ = false;
        }
        this.LIZJ = str;
    }

    public final void LJFF(C2220541Bon c2220541Bon) {
        FpsConfig fpsConfig;
        if (c2220541Bon == null) {
            return;
        }
        if (this.LIZIZ == null && (fpsConfig = this.LIZ) != FpsConfig.FPS_0) {
            fpsConfig.append(this.LJFF);
        }
        if (C2370111HjS.LIZIZ) {
            if (this.LIZIZ != null) {
                int iHashCode = c2220541Bon.LIZ.LIZIZ.hashCode();
                C1CRX c1crx = c2220541Bon.LIZ;
                if (iHashCode != c1crx.LIZJ) {
                    c1crx.LIZJ = c1crx.LIZIZ.hashCode();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unifyFps ");
                    sb.append(this.LIZJ);
                    sb.append(" ");
                    sb.append(c2220541Bon.LIZ());
                    Trace.beginSection(StringBuilderCache.release(sb));
                    Trace.endSection();
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("unifyFps ");
                sb2.append(this.LIZJ);
                sb2.append(" ");
                sb2.append(c2220541Bon.LIZ());
                Trace.beginSection(StringBuilderCache.release(sb2));
                Trace.endSection();
            }
        }
        this.LIZIZ = c2220541Bon;
        FpsConfig config = this.LIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        if (config != FpsConfig.FPS_0 && !C2234561CRf.LIZ) {
            Choreographer.getInstance().postFrameCallback(C2234561CRf.LIZIZ);
            C2234561CRf.LIZ = true;
        }
    }
}
