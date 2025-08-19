package X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.fluent2.builder.LogConfig;
import com.bytedance.ies.fluent2.cache.ListCache;
import com.bytedance.ies.fluent2.net.DataCallback;
import com.bytedance.ies.fluent2.net.FluentRepository;
import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ADl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2180021ADl<Item, Response, RequestParam> {
    public final FluentRepository<Item, Response, RequestParam> LIZ;
    public final InterfaceC2180411AEy<Item> LIZIZ;
    public final LogConfig<Item> LIZJ;
    public final Map<RequestType, RequestParam> LIZLLL;
    public final Map<RequestType, C1AFJ<Response>> LJ;
    public final C2180031ADm<Item, Response, RequestParam> LJFF;
    public final Map<RequestType, C2179911ADa<Item, Response, RequestParam>> LJI;
    public final AtomicBoolean LJII;
    public final C1AFJ<Boolean> LJIIIIZZ;
    public C2180021ADl<Item, Response, RequestParam>.c LJIIIZ;
    public C2180021ADl<Item, Response, RequestParam>.c LJIIJ;
    public C2180021ADl<Item, Response, RequestParam>.a LJIIJJI;
    public volatile boolean LJIIL;
    public volatile boolean LJIILIIL;
    public boolean LJIILJJIL;
    public C2180391AEw<Item, Response, RequestParam> LJIILL;

    public final boolean LIZIZ() {
        return !this.LJII.get();
    }

    /* renamed from: X.1ADl$a */
    public class a implements DataCallback<Response> {
        public Response LIZ;
        public final C1ADQ LIZIZ;
        public final Boolean LIZJ;
        public volatile Boolean LIZLLL;
        public volatile boolean LJ;
        public final /* synthetic */ C2180021ADl<Item, Response, RequestParam> LJFF;

        public final void LIZ() {
            this.LIZLLL = Boolean.FALSE;
            Response response = this.LIZ;
            if (response != null) {
                C2180021ADl<Item, Response, RequestParam> c2180021ADl = this.LJFF;
                c2180021ADl.LJFF.LJFF(RequestType.REFRESH, response);
                this.LIZ = null;
                LogConfig<Item> logConfig = c2180021ADl.LIZJ;
                if (logConfig != null) {
                    logConfig.LIZ("FluentDataSource", "占位加载，由于首刷失败，使用占位数据作为首刷");
                }
            }
        }

        @Override // com.bytedance.ies.fluent2.net.BaseDataCallback
        public final void showLoading() {
            if (this.LJFF.LIZIZ()) {
                C2180021ADl<Item, Response, RequestParam> c2180021ADl = this.LJFF;
                RequestType requestType = RequestType.REFRESH;
                c2180021ADl.LIZJ(requestType).LJ(new C1ADO<>(new C1ADF(requestType), null, this.LIZIZ, false));
            }
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [X.1ADQ] */
        public a(C2180021ADl this$0) {
            FluentRepository.Cache cache;
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.LJFF = this$0;
            this.LIZIZ = new C1ADP() { // from class: X.1ADQ
            };
            FluentRepository<Item, Response, RequestParam> fluentRepository = this$0.LIZ;
            Boolean boolValueOf = null;
            if ((fluentRepository instanceof FluentRepository.Cache) && (cache = (FluentRepository.Cache) fluentRepository) != null) {
                boolValueOf = Boolean.valueOf(cache.placeHolder());
            }
            this.LIZJ = boolValueOf;
            this.LIZLLL = boolValueOf;
            this$0.LJIIJJI = this;
        }

        /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
        @Override // com.bytedance.ies.fluent2.net.BaseDataCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onDataLoad(Response r13) {
            /*
                r12 = this;
                boolean r0 = r12.LJ
                if (r0 == 0) goto L5
                return
            L5:
                r0 = 1
                r12.LJ = r0
                X.1ADl<Item, Response, RequestParam> r0 = r12.LJFF
                com.bytedance.ies.fluent2.net.FluentRepository<Item, Response, RequestParam> r0 = r0.LIZ
                r9 = r13
                java.util.List r3 = r0.convert(r9)
                X.1ADl<Item, Response, RequestParam> r0 = r12.LJFF
                r0.getClass()
                r12.LIZ = r9
                java.lang.Boolean r0 = r12.LIZLLL
                java.lang.Boolean r4 = java.lang.Boolean.FALSE
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
                r2 = 0
                r5 = 0
                if (r0 == 0) goto L92
                r12.LIZ()
                X.1ADl<Item, Response, RequestParam> r0 = r12.LJFF
                com.bytedance.ies.fluent2.net.FluentRepository<Item, Response, RequestParam> r0 = r0.LIZ
                java.util.List r8 = r0.convert(r9)
                X.1ADl<Item, Response, RequestParam> r0 = r12.LJFF
                X.1ADm<Item, Response, RequestParam> r6 = r0.LJFF
                com.bytedance.ies.fluent2.net.RequestType r7 = com.bytedance.ies.fluent2.net.RequestType.REFRESH
                r10 = 0
                com.bytedance.ies.fluent2.builder.LogConfig<Item> r11 = r0.LIZJ
                java.util.List r3 = r6.LIZ(r7, r8, r9, r10, r11)
                X.1ADl<Item, Response, RequestParam> r0 = r12.LJFF
                r0.getClass()
                if (r3 == 0) goto L6f
                boolean r0 = r3.isEmpty()
                if (r0 != 0) goto L6f
                X.1ADl<Item, Response, RequestParam> r0 = r12.LJFF
                X.1ADm<Item, Response, RequestParam> r1 = r0.LJFF
                r0 = 3
                r1.LIZJ(r7, r3, r0)
                java.lang.Boolean r0 = r12.LIZJ
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
                if (r0 == 0) goto L6e
                X.1ADl<Item, Response, RequestParam> r0 = r12.LJFF
                X.1AFJ r4 = r0.LIZJ(r7)
                X.1ADO r3 = new X.1ADO
                X.1ADH r1 = new X.1ADH
                r1.<init>(r7)
                X.1ADQ r0 = r12.LIZIZ
                r3.<init>(r1, r2, r0, r5)
                r4.LJ(r3)
            L6e:
                return
            L6f:
                X.1ADl<Item, Response, RequestParam> r0 = r12.LJFF
                r0.getClass()
                java.lang.Boolean r0 = r12.LIZJ
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
                if (r0 == 0) goto L6e
                X.1ADl<Item, Response, RequestParam> r0 = r12.LJFF
                X.1AFJ r4 = r0.LIZJ(r7)
                X.1ADO r3 = new X.1ADO
                X.1ADG r1 = new X.1ADG
                r1.<init>(r7)
                X.1ADQ r0 = r12.LIZIZ
                r3.<init>(r1, r2, r0, r5)
                r4.LJ(r3)
                return
            L92:
                X.1ADl<Item, Response, RequestParam> r0 = r12.LJFF
                boolean r0 = r0.LIZIZ()
                if (r0 == 0) goto Lcf
                if (r3 == 0) goto Ld7
                boolean r0 = r3.isEmpty()
                if (r0 != 0) goto Ld1
                X.1ADl<Item, Response, RequestParam> r0 = r12.LJFF
                X.1AEy<Item> r0 = r0.LIZIZ
                int r0 = r0.size()
                if (r0 != 0) goto Lcf
                X.1ADl<Item, Response, RequestParam> r1 = r12.LJFF
                com.bytedance.ies.fluent2.net.RequestType r0 = com.bytedance.ies.fluent2.net.RequestType.REFRESH
                X.1AFJ r0 = r1.LIZJ(r0)
                Data r0 = r0.LIZIZ
                X.1ADO r0 = (X.C1ADO) r0
                if (r0 == 0) goto Lbc
                X.1ADX r2 = r0.LIZ
            Lbc:
                boolean r0 = r2 instanceof X.C1ADJ
                if (r0 == 0) goto Lc3
                r12.LIZ()
            Lc3:
                X.1ADl<Item, Response, RequestParam> r2 = r12.LJFF
                Y.ARunnableS177S0200000_46 r1 = new Y.ARunnableS177S0200000_46
                r0 = 1
                r1.<init>(r2, r3, r0)
                com.bytedance.ies.fluent2.util.FluentExecutors.LIZ(r1)
                return
            Lcf:
                if (r3 == 0) goto Ld7
            Ld1:
                boolean r0 = r3.isEmpty()
                if (r0 == 0) goto L6e
            Ld7:
                X.1ADl<Item, Response, RequestParam> r0 = r12.LJFF
                r0.getClass()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C2180021ADl.a.onDataLoad(java.lang.Object):void");
        }

        @Override // com.bytedance.ies.fluent2.net.DataCallback
        public void onError(Throwable th, boolean z) {
            if (this.LJ) {
                return;
            }
            this.LJ = true;
            this.LJFF.getClass();
            if (this.LJFF.LIZIZ() && (z || !this.LJFF.LIZ())) {
                C2180021ADl<Item, Response, RequestParam> c2180021ADl = this.LJFF;
                c2180021ADl.LJIILJJIL = true;
                RequestType requestType = RequestType.REFRESH;
                c2180021ADl.LIZJ(requestType).LJ(new C1ADO<>(new C1ADJ(requestType, th), null, this.LIZIZ, false));
                return;
            }
            Boolean bool = this.LIZLLL;
            Boolean bool2 = Boolean.FALSE;
            if (Intrinsics.areEqual(bool, bool2)) {
                C2180021ADl<Item, Response, RequestParam> c2180021ADl2 = this.LJFF;
                FluentRepository<Item, Response, RequestParam> fluentRepository = c2180021ADl2.LIZ;
                if (!(fluentRepository instanceof InterfaceC2179991ADi) && !(fluentRepository instanceof FluentRepository.Preload)) {
                    c2180021ADl2.LIZLLL(RequestType.REFRESH).LIZLLL(null, "prefetch", false);
                    return;
                }
            }
            if (!Intrinsics.areEqual(this.LIZLLL, bool2)) {
                return;
            }
            C2180021ADl<Item, Response, RequestParam> c2180021ADl3 = this.LJFF;
            FluentRepository<Item, Response, RequestParam> fluentRepository2 = c2180021ADl3.LIZ;
            if (!(fluentRepository2 instanceof InterfaceC2179991ADi) && !(fluentRepository2 instanceof FluentRepository.Preload)) {
                return;
            }
            RequestType requestType2 = RequestType.REFRESH;
            c2180021ADl3.LIZJ(requestType2).LJ(new C1ADO<>(new C1ADJ(requestType2, th), null, this.LIZIZ, false));
        }
    }

    /* renamed from: X.1ADl$c */
    public class c implements InterfaceC2180001ADj<Response> {
        public final boolean LIZ;
        public Response LIZIZ;
        public final C1ADP LIZJ;
        public volatile boolean LIZLLL;

        public final void LIZ() {
            C2180031ADm<Item, Response, RequestParam> c2180031ADm = C2180021ADl.this.LJFF;
            RequestType requestType = RequestType.REFRESH;
            Response response = this.LIZIZ;
            Intrinsics.checkNotNull(response);
            c2180031ADm.LJFF(requestType, response);
            C2180021ADl.this.LIZJ(requestType).LJ(new C1ADO<>(new C1ADH(requestType), null, this.LIZJ, false));
        }

        @Override // com.bytedance.ies.fluent2.net.BaseDataCallback
        public final void showLoading() {
            if (!this.LIZLLL && C2180021ADl.this.LIZIZ()) {
                C2180021ADl<Item, Response, RequestParam> c2180021ADl = C2180021ADl.this;
                RequestType requestType = RequestType.REFRESH;
                c2180021ADl.LIZJ(requestType).LJ(new C1ADO<>(new C1ADF(requestType), null, this.LIZJ, false));
            }
        }

        public final void LIZIZ() {
            if (this.LIZLLL) {
                return;
            }
            this.LIZLLL = true;
            if (C2180021ADl.this.LIZIZ()) {
                C2180021ADl<Item, Response, RequestParam>.a aVar = C2180021ADl.this.LJIIJJI;
                if (aVar != null && !aVar.LJ) {
                    aVar.LIZLLL = Boolean.FALSE;
                } else {
                    C2180021ADl<Item, Response, RequestParam> c2180021ADl = C2180021ADl.this;
                    RequestType requestType = RequestType.REFRESH;
                    c2180021ADl.LIZJ(requestType).LJ(new C1ADO<>(new C1ADG(requestType), null, this.LIZJ, false));
                    C2180021ADl.this.LIZJ(RequestType.APPEND).LJ(null);
                    C2180021ADl.this.LIZJ(RequestType.PREPEND).LJ(null);
                }
            } else {
                LIZ();
            }
            C2180021ADl.this.LJIIIIZZ.LJ(Boolean.FALSE);
        }

        public /* synthetic */ c() {
            this(C2180021ADl.this, false);
        }

        @Override // com.bytedance.ies.fluent2.net.BaseDataCallback
        public void onDataLoad(Response response) {
            C1ADX c1adx;
            C1ADX c1adx2;
            if (!this.LIZLLL && response != null) {
                List<Item> listConvert = C2180021ADl.this.LIZ.convert(response);
                if (this.LIZ) {
                    C2180021ADl.this.getClass();
                }
                C2180021ADl<Item, Response, RequestParam> c2180021ADl = C2180021ADl.this;
                C2180031ADm<Item, Response, RequestParam> c2180031ADm = c2180021ADl.LJFF;
                RequestType requestType = RequestType.REFRESH;
                List<Item> listLIZ = c2180031ADm.LIZ(requestType, listConvert, response, null, c2180021ADl.LIZJ);
                if (this.LIZ) {
                    C2180021ADl.this.getClass();
                }
                if (listLIZ != null && !listLIZ.isEmpty()) {
                    if (this.LIZIZ == null) {
                        if (this.LIZ) {
                            C2180021ADl.this.LJFF.LIZJ(requestType, listLIZ, 4);
                        } else {
                            C2180021ADl.this.LJFF.LIZJ(requestType, listLIZ, 0);
                        }
                        C2180021ADl<Item, Response, RequestParam> c2180021ADl2 = C2180021ADl.this;
                        RequestType requestType2 = RequestType.PREPEND;
                        C1AFJ<C1ADO<RequestParam>> c1afjLIZJ = c2180021ADl2.LIZJ(requestType2);
                        C1ADO<RequestParam> c1ado = c1afjLIZJ.LIZIZ;
                        if (c1ado == null) {
                            c1adx = null;
                        } else {
                            c1adx = c1ado.LIZ;
                        }
                        if (!(c1adx instanceof C1ADF)) {
                            c1afjLIZJ.LJ(new C1ADO<>(new C1ADF(requestType2), null, this.LIZJ, false));
                        }
                        C2180021ADl<Item, Response, RequestParam> c2180021ADl3 = C2180021ADl.this;
                        RequestType requestType3 = RequestType.APPEND;
                        C1AFJ<C1ADO<RequestParam>> c1afjLIZJ2 = c2180021ADl3.LIZJ(requestType3);
                        C1ADO<RequestParam> c1ado2 = c1afjLIZJ2.LIZIZ;
                        if (c1ado2 == null) {
                            c1adx2 = null;
                        } else {
                            c1adx2 = c1ado2.LIZ;
                        }
                        if (!(c1adx2 instanceof C1ADF)) {
                            c1afjLIZJ2.LJ(new C1ADO<>(new C1ADF(requestType3), null, this.LIZJ, false));
                        }
                    } else {
                        RequestType requestType4 = RequestType.APPEND;
                        if (this.LIZ) {
                            C2180021ADl.this.LJFF.LIZJ(requestType4, listLIZ, 4);
                        } else {
                            C2180021ADl.this.LJFF.LIZJ(requestType4, listLIZ, 0);
                        }
                    }
                    C2180021ADl.this.LJII.set(true);
                } else if (this.LIZ) {
                    C2180021ADl.this.getClass();
                }
                this.LIZIZ = response;
            }
        }

        public c(C2180021ADl this$0, boolean z) {
            C1ADP c1adr;
            C2180021ADl<Item, Response, RequestParam>.c cVar;
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            C2180021ADl.this = this$0;
            this.LIZ = z;
            if (z) {
                c1adr = new C1ADT();
            } else {
                c1adr = new C1ADR();
            }
            this.LIZJ = c1adr;
            C2180021ADl<Item, Response, RequestParam>.c cVar2 = this$0.LJIIJ;
            if (cVar2 != null && cVar2.LIZLLL) {
                this$0.LJII.set(false);
            }
            this$0.LJIIIIZZ.LJ(Boolean.TRUE);
            C2180021ADl<Item, Response, RequestParam>.c cVar3 = this$0.LJIIJ;
            if (cVar3 != null && cVar3.LIZLLL) {
                cVar = null;
            } else {
                cVar = this$0.LJIIJ;
            }
            this$0.LJIIIZ = cVar;
            if (cVar != null) {
                cVar.LIZLLL = true;
            }
            this$0.LJIIJ = this;
        }

        @Override // X.InterfaceC2180001ADj
        public void onError(Throwable th, boolean z) {
            RequestType requestType;
            if (this.LIZLLL) {
                return;
            }
            boolean z2 = true;
            this.LIZLLL = true;
            C2180021ADl<Item, Response, RequestParam> c2180021ADl = C2180021ADl.this;
            C2180021ADl<Item, Response, RequestParam>.c cVar = c2180021ADl.LJIIIZ;
            c2180021ADl.LJIILJJIL = z;
            if (!z && c2180021ADl.LIZ()) {
                if (C2180021ADl.this.LIZIZ()) {
                    C2180021ADl<Item, Response, RequestParam> c2180021ADl2 = C2180021ADl.this;
                    C2180021ADl<Item, Response, RequestParam>.a aVar = c2180021ADl2.LJIIJJI;
                    RequestType requestType2 = RequestType.REFRESH;
                    C1AFJ<C1ADO<RequestParam>> c1afjLIZJ = c2180021ADl2.LIZJ(requestType2);
                    C1ADJ c1adj = new C1ADJ(requestType2, th);
                    C1ADP c1adp = this.LIZJ;
                    if (aVar == null || aVar.LJ) {
                        z2 = false;
                    }
                    c1afjLIZJ.LJ(new C1ADO<>(c1adj, null, c1adp, z2));
                    if (aVar != null) {
                        aVar.LIZLLL = Boolean.FALSE;
                    }
                } else if (this.LIZIZ == null && cVar != null && cVar.LIZIZ != null) {
                    C2180031ADm<Item, Response, RequestParam> c2180031ADm = C2180021ADl.this.LJFF;
                    RequestType requestType3 = RequestType.REFRESH;
                    Response response = cVar.LIZIZ;
                    Intrinsics.checkNotNull(response);
                    c2180031ADm.LJFF(requestType3, response);
                    C2180021ADl.this.LIZJ(requestType3).LJ(new C1ADO<>(new C1ADJ(requestType3, th), null, this.LIZJ, false));
                } else {
                    LIZ();
                }
            } else {
                Response response2 = this.LIZIZ;
                if (response2 != null) {
                    C2180021ADl.this.LJFF.LJFF(RequestType.REFRESH, response2);
                }
                if (C2180021ADl.this.LIZIZ()) {
                    requestType = RequestType.REFRESH;
                } else {
                    requestType = RequestType.APPEND;
                }
                C2180021ADl.this.LIZJ(requestType).LJ(new C1ADO<>(new C1ADJ(requestType, th), null, this.LIZJ, false));
            }
            C2180021ADl.this.LJIIIIZZ.LJ(Boolean.FALSE);
        }
    }

    public final boolean LIZ() {
        try {
            C2180391AEw<Item, Response, RequestParam> c2180391AEw = this.LJIILL;
            if (c2180391AEw == null) {
                Intrinsics.throwUninitializedPropertyAccessException("manager");
                c2180391AEw = null;
            }
            Context context = c2180391AEw.LJ.get();
            if (context == null) {
                return true;
            }
            Object systemService = context.getSystemService("connectivity");
            if (systemService != null) {
                NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) systemService);
                if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                    return false;
                }
                return true;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.net.ConnectivityManager");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.flu6.dat3.flu2", "isnetava", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    /* renamed from: X.1ADl$e */
    public class e extends C2180021ADl<Item, Response, RequestParam>.c {
        public final /* synthetic */ C2180021ADl<Item, Response, RequestParam> LJFF;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C2180021ADl this$0) {
            super(this$0, true);
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.LJFF = this$0;
        }

        @Override // X.C2180021ADl.c, com.bytedance.ies.fluent2.net.BaseDataCallback
        public final void onDataLoad(Response response) {
            boolean z;
            LogConfig<Item> logConfig = this.LJFF.LIZJ;
            if (logConfig != null) {
                if (response == null) {
                    z = true;
                } else {
                    z = false;
                }
                logConfig.LIZ("FluentDataSource", Intrinsics.stringPlus("预加载成功，数据是否为空(response is null): ", Boolean.valueOf(z)));
            }
            synchronized (this.LJFF) {
                super.onDataLoad(response);
                LIZIZ();
            }
        }

        @Override // X.C2180021ADl.c, X.InterfaceC2180001ADj
        public final void onError(Throwable th, boolean z) {
            LogConfig<Item> logConfig = this.LJFF.LIZJ;
            if (logConfig != null) {
                logConfig.LIZ("FluentDataSource", Intrinsics.stringPlus("预加载失败，具体异常: ", Log.getStackTraceString(th)));
            }
            synchronized (this.LJFF) {
                super.onError(th, z);
            }
        }
    }

    public final C1AFJ<C1ADO<RequestParam>> LIZJ(RequestType requestType) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        return LIZLLL(requestType).LJI;
    }

    public final C2179911ADa<Item, Response, RequestParam> LIZLLL(RequestType requestType) {
        C2179911ADa<Item, Response, RequestParam> c2179911ADa = this.LJI.get(requestType);
        Intrinsics.checkNotNull(c2179911ADa);
        return c2179911ADa;
    }

    public C2180021ADl(FluentRepository repository, ListCache listCache, C1AE4 netConfig, C2180121ADv c2180121ADv, LogConfig logConfig) {
        C2180131ADw<Response, RequestParam> c2180131ADw;
        C2180131ADw<Response, RequestParam> c2180131ADw2;
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(listCache, "listCache");
        Intrinsics.checkNotNullParameter(netConfig, "netConfig");
        this.LIZ = repository;
        this.LIZIZ = listCache;
        this.LIZJ = logConfig;
        netConfig.getClass();
        Map<RequestType, RequestParam> linkedHashMap = (c2180121ADv == null || (c2180131ADw2 = c2180121ADv.LIZJ) == null || (linkedHashMap = c2180131ADw2.LIZ) == null) ? new LinkedHashMap<>() : linkedHashMap;
        this.LIZLLL = linkedHashMap;
        Map<RequestType, C1AFJ<Response>> linkedHashMap2 = (c2180121ADv == null || (c2180131ADw = c2180121ADv.LIZJ) == null || (linkedHashMap2 = c2180131ADw.LIZIZ) == null) ? new LinkedHashMap<>() : linkedHashMap2;
        this.LJ = linkedHashMap2;
        C2180031ADm<Item, Response, RequestParam> c2180031ADm = new C2180031ADm<>(repository, listCache, netConfig.LIZ, linkedHashMap, linkedHashMap2);
        this.LJFF = c2180031ADm;
        RequestType requestType = RequestType.PREPEND;
        RequestType requestType2 = RequestType.APPEND;
        RequestType requestType3 = RequestType.REFRESH;
        this.LJI = MapsKt__MapsKt.mapOf(TuplesKt.to(requestType, new C2179911ADa(requestType, repository, c2180031ADm, netConfig, logConfig)), TuplesKt.to(requestType2, new C2179911ADa(requestType2, repository, c2180031ADm, netConfig, logConfig)), TuplesKt.to(requestType3, new C2179911ADa(requestType3, repository, c2180031ADm, netConfig, logConfig)));
        this.LJII = new AtomicBoolean(false);
        this.LJIIIIZZ = new C1AFJ<>(true);
        LIZJ(requestType3).LJI(new C1AFQ() { // from class: X.1ADe
            @Override // X.C1AFQ
            public final void update(Object obj) {
                C2180021ADl this$0 = this.LIZ;
                C1ADO c1ado = (C1ADO) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (c1ado != null) {
                    C1ADX c1adx = c1ado.LIZ;
                    if ((c1adx instanceof C1ADH) || ((c1adx instanceof C1ADG) && this$0.LIZIZ.size() == 0)) {
                        RequestType requestType4 = RequestType.APPEND;
                        this$0.LIZLLL(requestType4).LIZJ();
                        RequestType requestType5 = RequestType.PREPEND;
                        this$0.LIZLLL(requestType5).LIZJ();
                        if ((c1ado.LIZ instanceof C1ADH) && (this$0.LJFF.LIZIZ(requestType4) == null || this$0.LJFF.LIZIZ(requestType5) == null)) {
                            if (this$0.LJFF.LIZIZ(requestType5) == null) {
                                this$0.LIZJ(requestType5).LJ(new C1ADO(new C1ADG(requestType5), null, new C1ADM(), false));
                            } else {
                                this$0.LIZJ(requestType5).LJ(null);
                            }
                            if (this$0.LJFF.LIZIZ(requestType4) == null) {
                                this$0.LIZJ(requestType4).LJ(new C1ADO(new C1ADG(requestType4), null, new C1ADM(), false));
                                return;
                            } else {
                                this$0.LIZJ(requestType4).LJ(null);
                                return;
                            }
                        }
                        this$0.LIZJ(requestType5).LJ(null);
                        this$0.LIZJ(requestType4).LJ(null);
                    }
                }
            }
        });
    }
}
