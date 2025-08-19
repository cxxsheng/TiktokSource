package X;

import com.bytedance.ies.fluent2.builder.LogConfig;
import com.bytedance.ies.fluent2.net.FluentRepository;
import com.bytedance.ies.fluent2.net.RequestType;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ADa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2179911ADa<Item, Response, RequestParam> {
    public static final /* synthetic */ int LJIIJ = 0;
    public final RequestType LIZ;
    public final FluentRepository<Item, Response, RequestParam> LIZIZ;
    public final C2180031ADm<Item, Response, RequestParam> LIZJ;
    public final LogConfig<Item> LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final C1AFJ<C1ADO<RequestParam>> LJI;
    public volatile boolean LJII;
    public final AtomicInteger LJIIIIZZ;
    public final ConcurrentHashMap<Integer, Boolean> LJIIIZ;

    public final void LIZ() {
        synchronized (this) {
            this.LJII = false;
        }
    }

    public final void LIZJ() {
        synchronized (this) {
            if (this.LJII) {
                Iterator<Map.Entry<Integer, Boolean>> it = this.LJIIIZ.entrySet().iterator();
                while (it.hasNext()) {
                    this.LJIIIZ.put(Integer.valueOf(it.next().getKey().intValue()), Boolean.TRUE);
                }
                this.LJII = false;
            }
        }
    }

    public final void LIZIZ(C1ADX c1adx, RequestParam requestparam, C1ADP c1adp) {
        Class<?> cls;
        C1ADX c1adx2;
        C1ADO<RequestParam> c1ado = this.LJI.LIZIZ;
        if (c1ado != null && (c1adx2 = c1ado.LIZ) != null) {
            cls = c1adx2.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls, c1adx.getClass())) {
            this.LJI.LJ(new C1ADO<>(c1adx, requestparam, c1adp, false));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(final java.lang.Object r11, final java.lang.String r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2179911ADa.LIZLLL(java.lang.Object, java.lang.String, boolean):void");
    }

    public C2179911ADa(RequestType type, FluentRepository<Item, Response, RequestParam> repository, C2180031ADm<Item, Response, RequestParam> responseHandler, C1AE4<Item, Response, RequestParam> netConfig, LogConfig<Item> logConfig) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(responseHandler, "responseHandler");
        Intrinsics.checkNotNullParameter(netConfig, "netConfig");
        this.LIZ = type;
        this.LIZIZ = repository;
        this.LIZJ = responseHandler;
        this.LIZLLL = logConfig;
        this.LJ = netConfig.LIZIZ;
        this.LJFF = false;
        this.LJI = new C1AFJ<>(true);
        this.LJIIIIZZ = new AtomicInteger(0);
        this.LJIIIZ = new ConcurrentHashMap<>();
    }
}
