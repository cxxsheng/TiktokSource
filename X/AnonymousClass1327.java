package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSdkConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1327, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1327 extends C131Z {
    public final SmartSceneConfig LIZIZ;
    public final AnonymousClass1328 LIZJ;
    public final ArrayList<C132A> LIZLLL;
    public final boolean LJ;

    @Override // X.C131Z
    public final boolean LIZIZ() {
        AnonymousClass1328 anonymousClass1328 = this.LIZJ;
        if (anonymousClass1328 != null) {
            return anonymousClass1328.LIZIZ();
        }
        return false;
    }

    @Override // X.C131Z
    public final boolean LIZJ() {
        AnonymousClass1328 anonymousClass1328 = this.LIZJ;
        if (anonymousClass1328 != null) {
            return anonymousClass1328.LIZJ();
        }
        return false;
    }

    @Override // X.C131Z
    public final boolean LIZLLL() {
        AnonymousClass1328 anonymousClass1328 = this.LIZJ;
        if (anonymousClass1328 != null) {
            return anonymousClass1328.LIZLLL();
        }
        return false;
    }

    @Override // X.C131Z
    public final boolean LJIIIIZZ() {
        AnonymousClass1328 anonymousClass1328 = this.LIZJ;
        if (anonymousClass1328 != null) {
            return anonymousClass1328.LJIIIIZZ();
        }
        return false;
    }

    @Override // X.C131Z
    public final void LJ() {
        AnonymousClass1328 anonymousClass1328 = this.LIZJ;
        if (anonymousClass1328 != null) {
            anonymousClass1328.LJ();
        }
        Iterator<C132A> it = this.LIZLLL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C132A next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LIZJ.LJ();
        }
    }

    @Override // X.C131Z
    public final void LJFF() {
        AnonymousClass1328 anonymousClass1328 = this.LIZJ;
        if (anonymousClass1328 != null) {
            anonymousClass1328.LJFF();
        }
        Iterator<C132A> it = this.LIZLLL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C132A next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LIZJ.LJFF();
        }
    }

    public final List<C132A> LJIIIZ(C19948512ue c19948512ue) {
        if (c19948512ue != null && this.LJ) {
            ArrayList arrayList = new ArrayList();
            Iterator<C132A> it = this.LIZLLL.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C132A next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C132A c132a = next;
                ConcurrentHashMap<String, C20019913Es> concurrentHashMap = C20019713Eq.LIZ;
                if (C20019713Eq.LIZJ(c132a.LIZIZ.getFilter(), c19948512ue)) {
                    arrayList.add(c132a);
                }
            }
            return arrayList;
        }
        return this.LIZLLL;
    }

    @Override // X.C131Z
    public final SmartOutputData LJII(SmartInputData inputData) {
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        AnonymousClass1328 anonymousClass1328 = this.LIZJ;
        if (anonymousClass1328 != null) {
            SmartOutputData smartOutputDataLJII = anonymousClass1328.LJII(inputData);
            if (smartOutputDataLJII != null && smartOutputDataLJII.success()) {
                ArrayList arrayList = (ArrayList) LJIIIZ(C470830IRq.LIZ(inputData));
                if (arrayList.size() > 0) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C132A c132a = (C132A) it.next();
                        SmartOutputData smartOutputDataLJII2 = c132a.LIZJ.LJII(inputData);
                        if (smartOutputDataLJII2 != null) {
                            C199875132g.LJIIIIZZ(smartOutputDataLJII, c132a.LIZ, smartOutputDataLJII2);
                        }
                    }
                    return smartOutputDataLJII;
                }
                return smartOutputDataLJII;
            }
            return smartOutputDataLJII;
        }
        return null;
    }

    @Override // X.C131Z
    public final void LJI(final SmartInputData inputData, final SmartService.Callback callback) {
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        final ArrayList arrayList = (ArrayList) LJIIIZ(C470830IRq.LIZ(inputData));
        if (arrayList.size() > 0) {
            AnonymousClass1328 anonymousClass1328 = this.LIZJ;
            if (anonymousClass1328 != null) {
                anonymousClass1328.LJI(inputData, new SmartService.Callback() { // from class: X.132B
                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                    public final void onSmartResult(SmartOutputData smartOutputData) {
                        if (smartOutputData != null && smartOutputData.success()) {
                            this.LIZ.LJIIJ(inputData, smartOutputData, arrayList, callback);
                            return;
                        }
                        SmartService.Callback callback2 = callback;
                        if (callback2 == null) {
                            return;
                        }
                        callback2.onSmartResult(smartOutputData);
                    }
                });
                return;
            }
            return;
        }
        AnonymousClass1328 anonymousClass13282 = this.LIZJ;
        if (anonymousClass13282 == null) {
            return;
        }
        anonymousClass13282.LJI(inputData, callback);
    }

    @Override // X.C131Z
    public final C19948512ue LIZ(String method, C19948512ue c19948512ue) {
        C19948512ue c19948512ueLIZ;
        Intrinsics.checkNotNullParameter(method, "method");
        AnonymousClass1328 anonymousClass1328 = this.LIZJ;
        if (anonymousClass1328 != null) {
            c19948512ueLIZ = anonymousClass1328.LIZ(method, c19948512ue);
        } else {
            c19948512ueLIZ = null;
        }
        ArrayList arrayList = (ArrayList) LJIIIZ(c19948512ue);
        if (arrayList.size() > 0) {
            if (c19948512ue == null) {
                c19948512ue = new C19948512ue();
            }
            c19948512ue.LJIIJJI(Boolean.TRUE, "__isMultiRunner");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C132A c132a = (C132A) it.next();
                c19948512ue.LJIIJJI(c132a.LIZ, "__multiName");
                c132a.LIZJ.LIZ(method, c19948512ue);
            }
            Map<String, Object> map = c19948512ue.LIZ;
            if (map != null) {
                ((ConcurrentHashMap) map).remove("__multiName");
            }
            Map<String, Object> map2 = c19948512ue.LIZ;
            if (map2 != null) {
                ((ConcurrentHashMap) map2).remove("__isMultiRunner");
            }
        }
        return c19948512ueLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass1327(SmartSceneConfig config, String name) {
        ArrayList<Pair<String, SmartSdkConfig>> arrayListBuildMultipleSmartSdkConfigs;
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ = config;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ml#");
        sb.append(name);
        StringBuilderCache.release(sb);
        this.LIZJ = C199876132h.LIZ(name, config.getSdkConfig(), config);
        this.LIZLLL = new ArrayList<>();
        SmartSdkConfig sdkConfig = config.getSdkConfig();
        if (sdkConfig != null && (arrayListBuildMultipleSmartSdkConfigs = sdkConfig.buildMultipleSmartSdkConfigs()) != null) {
            Iterator<Pair<String, SmartSdkConfig>> it = arrayListBuildMultipleSmartSdkConfigs.iterator();
            while (it.hasNext()) {
                Pair<String, SmartSdkConfig> next = it.next();
                String first = next.getFirst();
                SmartSdkConfig second = next.getSecond();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(name);
                sb2.append('_');
                sb2.append(first);
                AnonymousClass1328 anonymousClass1328LIZ = C199876132h.LIZ(StringBuilderCache.release(sb2), second, this.LIZIZ);
                if (anonymousClass1328LIZ != null) {
                    this.LIZLLL.add(new C132A(first, second, anonymousClass1328LIZ));
                    if (second.getFilter() != null && !Intrinsics.areEqual(second.getFilter(), "")) {
                        this.LJ = true;
                    }
                }
            }
        }
    }

    public final void LJIIJ(final SmartInputData smartInputData, final SmartOutputData smartOutputData, final List<C132A> list, final SmartService.Callback callback) {
        final int size = list.size();
        if (size <= 0) {
            if (callback != null) {
                callback.onSmartResult(smartOutputData);
            }
        } else {
            final C132A c132a = list.get(0);
            c132a.LIZJ.LJI(smartInputData, new SmartService.Callback() { // from class: X.1329
                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                public final void onSmartResult(SmartOutputData smartOutputData2) {
                    if (smartOutputData2 != null) {
                        C199875132g.LJIIIIZZ(smartOutputData, c132a.LIZ, smartOutputData2);
                    }
                    int i = size;
                    if (i > 1) {
                        this.LIZ.LJIIJ(smartInputData, smartOutputData, list.subList(1, i), callback);
                    } else {
                        SmartService.Callback callback2 = callback;
                        if (callback2 == null) {
                            return;
                        }
                        callback2.onSmartResult(smartOutputData);
                    }
                }
            });
        }
    }
}
