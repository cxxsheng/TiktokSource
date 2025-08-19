package X;

import com.bytedance.android.formatimpl.typer.BaseTypeWriter;
import com.bytedance.android.formatimpl.typer.BaseTypeWriter$start$1;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* renamed from: X.1E2p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2279121E2p implements InterfaceC2279041E2h {
    public static final C2279121E2p LIZ = new C2279121E2p();

    @Override // X.InterfaceC2279041E2h
    public final void LIZLLL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (id.length() == 0) {
            return;
        }
        BaseTypeWriter.LJIJ.getClass();
        BaseTypeWriter baseTypeWriter = BaseTypeWriter.LJIJI.get(id);
        if (baseTypeWriter == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interrupt typer with id ");
        sb.append(id);
        ALogger.i("StreamTyperService", StringBuilderCache.release(sb));
        baseTypeWriter.LJII = true;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(ThreadMethodProxy.currentThread().getName());
        sb2.append(" set isInterrupt true");
        ALogger.i("StreamTyperService", StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC2279041E2h
    public final void LIZ(C2278741E1d config, C2279091E2m strategy) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create typer with id ");
        sb.append(config.LIZ);
        sb.append(", from scene ");
        sb.append(config.LIZIZ.name());
        ALogger.i("StreamTyperService", StringBuilderCache.release(sb));
        BaseTypeWriter.LJIJ.getClass();
        C2279111E2o.LIZ(config, strategy);
    }

    @Override // X.InterfaceC2279041E2h
    public final void LIZIZ(C2278741E1d config, C2279081E2l strategy) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create typer with id ");
        sb.append(config.LIZ);
        sb.append(", from scene ");
        sb.append(config.LIZIZ.name());
        ALogger.i("StreamTyperService", StringBuilderCache.release(sb));
        BaseTypeWriter.LJIJ.getClass();
        C2279111E2o.LIZ(config, strategy);
    }

    @Override // X.InterfaceC2279041E2h
    public final void LIZJ(String id, InterfaceC2279161E2t onStreamObserver) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(onStreamObserver, "onStreamObserver");
        if (id.length() == 0) {
            return;
        }
        BaseTypeWriter.LJIJ.getClass();
        BaseTypeWriter baseTypeWriter = BaseTypeWriter.LJIJI.get(id);
        if (baseTypeWriter == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindObserver with id ");
        sb.append(id);
        ALogger.i("StreamTyperService", StringBuilderCache.release(sb));
        if (baseTypeWriter.LJIILL == null) {
            baseTypeWriter.LJIILL = onStreamObserver;
        }
    }

    @Override // X.InterfaceC2279041E2h
    public final void LJ(C2278741E1d config, C2279051E2i strategy) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create typer with id ");
        sb.append(config.LIZ);
        sb.append(", from scene ");
        sb.append(config.LIZIZ.name());
        ALogger.i("StreamTyperService", StringBuilderCache.release(sb));
        BaseTypeWriter.LJIJ.getClass();
        C2279111E2o.LIZ(config, strategy);
    }

    @Override // X.InterfaceC2279041E2h
    public final void LJFF(C2278741E1d config, C2279071E2k strategy) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create typer with id ");
        sb.append(config.LIZ);
        sb.append(", from scene ");
        sb.append(config.LIZIZ.name());
        ALogger.i("StreamTyperService", StringBuilderCache.release(sb));
        BaseTypeWriter.LJIJ.getClass();
        C2279111E2o.LIZ(config, strategy);
    }

    @Override // X.InterfaceC2279041E2h
    public final void LJI(String id, String sourceText, boolean z) {
        boolean z2;
        String str;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(sourceText, "sourceText");
        boolean z3 = false;
        if (id.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("feed data with id ");
            sb.append(id);
            sb.append(" failed: id isEmpty");
            ALogger.i("StreamTyperService", StringBuilderCache.release(sb));
            return;
        }
        BaseTypeWriter.LJIJ.getClass();
        BaseTypeWriter baseTypeWriter = BaseTypeWriter.LJIJI.get(id);
        if (baseTypeWriter == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("feed data with id ");
            sb2.append(id);
            sb2.append(" failed: typer isEmpty");
            ALogger.i("StreamTyperService", StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(ThreadMethodProxy.currentThread().getName());
        sb3.append(" feed data with id ");
        sb3.append(id);
        sb3.append(", ");
        if (z) {
            str = "";
        } else {
            str = "!";
        }
        sb3.append(str);
        sb3.append("isLast: ");
        sb3.append(sourceText);
        ALogger.i("StreamTyperService", StringBuilderCache.release(sb3));
        if (baseTypeWriter.LJI) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(ThreadMethodProxy.currentThread().getName());
            sb4.append(" isInterrupt:");
            sb4.append(baseTypeWriter.LJII);
            sb4.append(" feedFinished:");
            sb4.append(baseTypeWriter.LJI);
            ALogger.i("StreamTyperService", StringBuilderCache.release(sb4));
            return;
        }
        if (sourceText.length() <= baseTypeWriter.LJIIL.length()) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("invalid feed: text:");
            sb5.append(sourceText);
            sb5.append(", content:");
            sb5.append(baseTypeWriter.LJIIL);
            ALogger.i("BaseTypewriter", StringBuilderCache.release(sb5));
        } else {
            if (baseTypeWriter.LIZ.LIZJ && baseTypeWriter.LJIIJ == -1 && baseTypeWriter.LJIIL.length() > 0) {
                baseTypeWriter.LJIIJ = baseTypeWriter.LJIIL.length() - 1;
            }
            if (baseTypeWriter.LJIIL.length() == 0) {
                z3 = true;
            }
            baseTypeWriter.LIZIZ(z3);
            String str2 = baseTypeWriter.LJIIL;
            if (sourceText.length() < str2.length()) {
                sourceText = str2;
            }
            baseTypeWriter.LJIIL = sourceText;
            baseTypeWriter.LJIIJJI = baseTypeWriter.LJIIL.length() - 1;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(ThreadMethodProxy.currentThread().getName());
            sb6.append(" update content: ");
            sb6.append(baseTypeWriter.LJIIL);
            ALogger.i("BaseTypewriter", StringBuilderCache.release(sb6));
        }
        if (z) {
            baseTypeWriter.LJI = true;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(ThreadMethodProxy.currentThread().getName());
            sb7.append(" set feedFinished true");
            ALogger.i("StreamTyperService", StringBuilderCache.release(sb7));
        }
        if (!baseTypeWriter.LJIIIIZZ) {
            baseTypeWriter.LJIIIIZZ = true;
            InterfaceC2279161E2t interfaceC2279161E2t = baseTypeWriter.LJIILL;
            if (interfaceC2279161E2t != null) {
                interfaceC2279161E2t.LIZ();
            }
            C2279101E2n c2279101E2n = baseTypeWriter.LJIILIIL;
            if (c2279101E2n != null) {
                c2279101E2n.LJII = System.currentTimeMillis();
            }
        }
        BuildersKt__Builders_commonKt.launch$default(BaseTypeWriter.LJIJJLI, null, null, new BaseTypeWriter$start$1(baseTypeWriter, null), 3, null);
    }
}
