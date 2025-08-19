package X;

import com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel;
import com.bytedance.android.live.multilink.layoutconfig.resource.producer.ProducerResStep;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QCx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670840QCx {
    public static final /* synthetic */ int LIZJ = 0;
    public final C0Q58 LIZ;
    public final C670820QCv LIZIZ;

    public final void LIZIZ() {
        final C670820QCv c670820QCv = this.LIZIZ;
        c670820QCv.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c670820QCv.LIZ.LIZ);
        sb.append("entrance.json");
        String strRelease = StringBuilderCache.release(sb);
        C0Q58 c0q58 = c670820QCv.LIZ;
        if (c0q58.LIZJ.LIZIZ) {
            if (c0q58.LIZLLL.LIZ(strRelease)) {
                c670820QCv.LIZ.LJ.LIZ("LayoutConfigResManager", "tryPreloadGeckoRes: already loaded.", false);
            } else {
                c670820QCv.LIZ.LJ.LIZ("LayoutConfigResManager", "tryPreloadGeckoRes: start load.", true);
                c670820QCv.LIZ.LIZLLL.LIZIZ(strRelease, new InterfaceC670960QDj() { // from class: X.0QCz
                    @Override // X.InterfaceC670960QDj
                    public final void onError(Throwable th) {
                        C0Q5K c0q5k = c670820QCv.LIZ.LJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("tryPreloadGeckoRes: load failed, throwable: ");
                        sb2.append(th);
                        c0q5k.LIZ("LayoutConfigResManager", StringBuilderCache.release(sb2), true);
                    }

                    @Override // X.InterfaceC670960QDj
                    public final void onSuccess(String str) {
                        C0Q5K c0q5k = c670820QCv.LIZ.LJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("tryPreloadGeckoRes: load success, filePath: ");
                        sb2.append(str);
                        c0q5k.LIZ("LayoutConfigResManager", StringBuilderCache.release(sb2), true);
                    }
                });
            }
        }
    }

    public C670840QCx(C0Q58 c0q58) {
        this.LIZ = c0q58;
        this.LIZIZ = new C670820QCv(c0q58);
    }

    public final void LIZ(C668750Q4w request, final InterfaceC670790QCs listener) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final C670820QCv c670820QCv = this.LIZIZ;
        c670820QCv.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C408340Fsz c408340FszLJ = c670820QCv.LIZ.LIZLLL.LIZJ().LJ(request);
        C0Q5K c0q5k = c670820QCv.LIZ.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadLayoutConfig: start load, request = ");
        sb.append(request);
        sb.append(", modifiedRequestParams = ");
        sb.append(c408340FszLJ);
        c0q5k.LIZ("LayoutConfigResManager", StringBuilderCache.release(sb), false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0QD5(c670820QCv.LIZLLL, c670820QCv));
        arrayList.add(new C0QD9(c670820QCv.LIZIZ, c670820QCv));
        arrayList.add(new C0QD8(c670820QCv.LIZJ, c670820QCv));
        Iterator it = arrayList.iterator();
        C0QD1 c0qd1LIZ = null;
        while (it.hasNext()) {
            c0qd1LIZ = ((C0QDC) it.next()).LIZ(c0qd1LIZ);
        }
        if (c0qd1LIZ != null) {
            c0qd1LIZ.LIZ(request, c408340FszLJ, new C0QDB() { // from class: X.0QCw
                @Override // X.C0QDB
                public final void LIZIZ(C668750Q4w request2, C408340Fsz modifiedRequestParams) {
                    Intrinsics.checkNotNullParameter(request2, "request");
                    Intrinsics.checkNotNullParameter(modifiedRequestParams, "modifiedRequestParams");
                    C0Q5K c0q5k2 = c670820QCv.LIZ.LJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("LayoutConfigGeckoResManager#onFailed: traceInfo = ");
                    sb2.append((Object) request2.LJ().LIZ);
                    c0q5k2.LIZ("LayoutConfigResManager", StringBuilderCache.release(sb2), false);
                    listener.LIZIZ(request2);
                }

                @Override // X.C0QDB
                public final void LIZJ(C668750Q4w request2, C408340Fsz modifiedRequestParams, final LayoutConfigModel originLayoutConfig, final ProducerResStep step) {
                    C0Q5B c0q5b;
                    Intrinsics.checkNotNullParameter(request2, "request");
                    Intrinsics.checkNotNullParameter(modifiedRequestParams, "modifiedRequestParams");
                    Intrinsics.checkNotNullParameter(originLayoutConfig, "originLayoutConfig");
                    Intrinsics.checkNotNullParameter(step, "step");
                    Map<String, C0Q5B> mapLIZJ = originLayoutConfig.LIZJ();
                    if (mapLIZJ != null && (c0q5b = mapLIZJ.get("android")) != null) {
                        originLayoutConfig.LJJIIZ(c0q5b.LIZIZ());
                    }
                    C0Q5K c0q5k2 = c670820QCv.LIZ.LJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("loadLayoutConfig#onResult: request = ");
                    sb2.append(request2);
                    sb2.append(", step = ");
                    sb2.append(step);
                    sb2.append(", duration = ");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb2.append(", layoutConfig = ");
                    sb2.append(originLayoutConfig);
                    sb2.append(", \ntraceInfo: ");
                    sb2.append((Object) request2.LJ().LIZ);
                    c0q5k2.LIZ("LayoutConfigResManager", StringBuilderCache.release(sb2), false);
                    C670820QCv c670820QCv2 = c670820QCv;
                    String strLIZ = c670820QCv2.LIZ.LIZLLL.LIZJ().LIZ(request2, modifiedRequestParams);
                    if (!c670820QCv2.LIZLLL.containsKey(strLIZ)) {
                        c670820QCv2.LIZLLL.put(strLIZ, originLayoutConfig.LIZ());
                    }
                    final C670820QCv c670820QCv3 = c670820QCv;
                    final InterfaceC670790QCs interfaceC670790QCs = listener;
                    c670820QCv3.getClass();
                    if (request2.LIZ()) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(new C0QD3(c670820QCv3.LJI, c670820QCv3));
                        arrayList2.add(new C0QDF(c670820QCv3.LJ, c670820QCv3.LJFF, c670820QCv3));
                        arrayList2.add(new C0QDE(c670820QCv3.LJ, c670820QCv3.LJFF, c670820QCv3));
                        Iterator it2 = arrayList2.iterator();
                        C0QD1 c0qd1LIZ2 = null;
                        while (it2.hasNext()) {
                            c0qd1LIZ2 = ((C0QDC) it2.next()).LIZ(c0qd1LIZ2);
                        }
                        if (c0qd1LIZ2 != null) {
                            c0qd1LIZ2.LIZ(request2, modifiedRequestParams, new C0QDB() { // from class: X.0QCy
                                @Override // X.C0QDB
                                public final void LIZIZ(C668750Q4w request3, C408340Fsz modifiedRequestParams2) {
                                    Intrinsics.checkNotNullParameter(request3, "request");
                                    Intrinsics.checkNotNullParameter(modifiedRequestParams2, "modifiedRequestParams");
                                    c670820QCv3.LIZLLL(request3, originLayoutConfig, null, modifiedRequestParams2, step, interfaceC670790QCs);
                                }

                                @Override // X.C0QDB
                                public final void LIZJ(C668750Q4w request3, C408340Fsz modifiedRequestParams2, LayoutConfigModel offsetLayoutConfigModel, ProducerResStep offsetStep) {
                                    Intrinsics.checkNotNullParameter(request3, "request");
                                    Intrinsics.checkNotNullParameter(modifiedRequestParams2, "modifiedRequestParams");
                                    Intrinsics.checkNotNullParameter(offsetLayoutConfigModel, "offsetLayoutConfigModel");
                                    Intrinsics.checkNotNullParameter(offsetStep, "offsetStep");
                                    C670820QCv c670820QCv4 = c670820QCv3;
                                    String strLIZIZ = c670820QCv4.LIZ.LIZLLL.LIZJ().LIZIZ(request3, modifiedRequestParams2);
                                    if (!c670820QCv4.LJI.containsKey(strLIZIZ)) {
                                        c670820QCv4.LJI.put(strLIZIZ, offsetLayoutConfigModel.LIZ());
                                    }
                                    C668700Q4r c668700Q4rLIZJ = c670820QCv3.LIZ.LIZLLL.LIZJ();
                                    LayoutConfigModel layoutConfigModel = originLayoutConfig;
                                    c668700Q4rLIZJ.LJFF(request3, modifiedRequestParams2, layoutConfigModel, offsetLayoutConfigModel);
                                    c670820QCv3.LIZLLL(request3, layoutConfigModel, offsetLayoutConfigModel, modifiedRequestParams2, step, interfaceC670790QCs);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    c670820QCv3.LIZLLL(request2, originLayoutConfig, null, modifiedRequestParams, step, interfaceC670790QCs);
                }
            });
        }
    }
}
