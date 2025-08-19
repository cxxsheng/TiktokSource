package X;

import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0shh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641300shh implements C07VH {
    public final AssetsService a;
    public final HashMap<String, C944970aaa> b;

    @Override // X.C07VH
    public final void onStop() {
        this.b.clear();
    }

    @Override // X.C07VH
    public final void onStart() throws Throwable {
        if (C1640800sgt.LIZIZ().isEmpty()) {
            return;
        }
        Single.create(new SingleOnSubscribe() { // from class: X.0shi
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Object> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                C1641300shh c1641300shh = this.LIZ;
                synchronized (c1641300shh.b) {
                    c1641300shh.b.clear();
                    HashMap map = (HashMap) C1649330sue.LJLLILLLL.getValue(null, C1649330sue.LIZ[89]);
                    if (!map.isEmpty()) {
                        boolean z = false;
                        for (Map.Entry entry : map.entrySet()) {
                            String str = (String) entry.getKey();
                            C1641330shk c1641330shk = C1640800sgt.LIZIZ().get(str);
                            if (c1641330shk != null) {
                                C944970aaa c944970aaa = new C944970aaa(c1641330shk.LIZIZ());
                                c944970aaa.LIZ = c1641330shk.LIZ();
                                for (Object obj : ((LinkedHashMap) entry.getValue()).entrySet()) {
                                    Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                                    Map.Entry entry2 = (Map.Entry) obj;
                                    if (new File((String) ((Pair) entry2.getValue()).getSecond()).exists()) {
                                        c944970aaa.put(entry2.getKey(), entry2.getValue());
                                    } else {
                                        z = true;
                                    }
                                }
                                c1641300shh.b.put(str, c944970aaa);
                            }
                        }
                        c1641300shh.LIZ("readFromDisk");
                        if (z) {
                            c1641300shh.LIZIZ();
                        }
                    }
                }
            }
        }).subscribeOn(Schedulers.io()).subscribe(new LiveEmptyObserver());
    }

    public final void LIZIZ() {
        synchronized (this.b) {
            HashMap map = new HashMap();
            for (Map.Entry<String, C944970aaa> entry : this.b.entrySet()) {
                String key = entry.getKey();
                Map<Long, Pair<? extends Integer, ? extends String>> mapSnapshot = entry.getValue().snapshot();
                Intrinsics.checkNotNull(mapSnapshot, "null cannot be cast to non-null type java.util.LinkedHashMap<@[FlexibleNullability] kotlin.Long?, @[FlexibleNullability] kotlin.Pair<kotlin.Int, kotlin.String>?>");
                map.put(key, (LinkedHashMap) mapSnapshot);
            }
            KProperty<Object>[] kPropertyArr = C1649330sue.LIZ;
            C1649330sue.LJLLILLLL.setValue(null, C1649330sue.LIZ[89], map);
            LIZ("writeToDisk");
        }
    }

    public C1641300shh(AssetsService assetsService) {
        Intrinsics.checkNotNullParameter(assetsService, "assetsService");
        this.a = assetsService;
        this.b = new HashMap<>();
    }

    public final void LIZ(String str) {
        Iterator<Map.Entry<String, C944970aaa>> it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            it.next();
        }
    }
}
