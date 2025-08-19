package X;

import com.bytedance.ies.ugc.aweme.plugin.service.IPluginInternalExperiment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.morpheus.mira.MiraMorpheusHelper;
import com.ss.android.ugc.aweme.plugin.common.util.PluginLogger;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FkH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319661FkH implements InterfaceC2320041Fkt {
    public final List<String> LIZ;
    public final String LIZIZ;
    public final Function1<? super Integer, Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function4<? super Integer, ? super String, ? super Integer, ? super Throwable, Unit> LJ;
    public final Executor LJFF;
    public final String LJI;
    public final Map<String, C2320001Fkp> LJII;

    public final void LIZIZ(boolean z) {
        String str = this.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.LIZIZ);
        sb.append("] start called");
        PluginLogger.LIZLLL(str, StringBuilderCache.release(sb));
        ((CopyOnWriteArrayList) C2320021Fkr.LIZ().LIZIZ).add(this);
        if (z) {
            for (String str2 : this.LIZ) {
                C2319721FkN.LJIIJ(str2, this.LIZIZ);
                MiraMorpheusHelper.LIZ(str2);
                IPluginInternalExperiment.LIZ.getClass();
                C781702ui.LIZ().LIZJ();
            }
            return;
        }
        for (String str3 : this.LIZ) {
            C2319721FkN.LJIIJ(str3, this.LIZIZ);
            C2320111Fl0.LJ().LIZIZ(0, str3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f1  */
    @Override // X.InterfaceC2320041Fkt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C2320001Fkp r15) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2319661FkH.LIZ(X.1Fkp):void");
    }

    public /* synthetic */ C2319661FkH(List list, String str) {
        this(list, str, null, null, null, null);
    }

    public C2319661FkH(List<String> targetPlugins, String track, Function1<? super Integer, Unit> function1, Function0<Unit> function0, Function4<? super Integer, ? super String, ? super Integer, ? super Throwable, Unit> function4, Executor executor) {
        Intrinsics.checkNotNullParameter(targetPlugins, "targetPlugins");
        Intrinsics.checkNotNullParameter(track, "track");
        this.LIZ = targetPlugins;
        this.LIZIZ = track;
        this.LIZJ = function1;
        this.LIZLLL = function0;
        this.LJ = function4;
        this.LJFF = executor;
        this.LJI = "plugin/installer";
        this.LJII = new LinkedHashMap();
    }
}
