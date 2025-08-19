package com.bytedance.android.formatimpl.typer;

import X.C2278741E1d;
import X.C2279101E2n;
import X.C2279111E2o;
import X.C779902uQ;
import X.InterfaceC2279161E2t;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes46.dex */
public abstract class BaseTypeWriter {
    public static final C2279111E2o LJIJ = new C2279111E2o();
    public static final ConcurrentHashMap<String, BaseTypeWriter> LJIJI = new ConcurrentHashMap<>();
    public static final Map<String, Double> LJIJJ = new LinkedHashMap();
    public static final CoroutineScope LJIJJLI = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
    public final C2278741E1d LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public boolean LJFF;
    public volatile boolean LJI;
    public volatile boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public volatile int LJIIJJI;
    public volatile String LJIIL;
    public C2279101E2n LJIILIIL;
    public final int LJIILJJIL;
    public InterfaceC2279161E2t LJIILL;
    public final List<String> LJIILLIIL;
    public Long LJIIZILJ;

    public abstract void LIZIZ(boolean z);

    public abstract Object LIZJ();

    public BaseTypeWriter(C2278741E1d config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        config.LIZIZ.name();
        this.LIZIZ = config.LIZ;
        this.LJIIJ = -1;
        this.LJIIL = "";
        this.LJIILJJIL = ((C779902uQ) InnerTyperSetting.LIZIZ.getValue()).LIZIZ();
        this.LJIILLIIL = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP, "，", ".", "。", "?", "？", "！", "!", " "});
    }

    /* JADX WARN: Path cross not found for [B:61:0x025f, B:84:0x02b7], limit reached: 97 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0308  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x02ac -> B:12:0x0039). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 791
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.formatimpl.typer.BaseTypeWriter.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
