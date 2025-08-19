package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.ForestConfig;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.pollyfill.NetWorker;
import com.bytedance.lynx.hybrid.resource.config.GeckoConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0qe5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562180qe5 implements InterfaceC1563890qgq {
    public final Forest LIZ;
    public String LIZIZ;
    public final NetWorker LIZJ;

    @Override // X.InterfaceC1563890qgq
    public final void onUnRegister() {
    }

    @Override // X.InterfaceC1563890qgq
    public final void onRegister(String str) {
        this.LIZIZ = str;
    }

    public C1562180qe5(Context context, C1562090qdw c1562090qdw) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            Application application = (Application) applicationContext;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, GeckoConfig> entry : c1562090qdw.LIZ.LIZLLL.entrySet()) {
                linkedHashMap.put(entry.getKey(), c1562090qdw.LIZ(entry.getValue()));
            }
            C1562160qe3 c1562160qe3 = c1562090qdw.LIZ;
            List<String> list = c1562160qe3.LIZIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (String str : list) {
                C1562190qe6.LIZIZ.getClass();
                arrayList.add(C1562190qe6.LIZ(str));
            }
            c1562160qe3.LIZIZ = arrayList;
            C1562160qe3 c1562160qe32 = c1562090qdw.LIZ;
            String str2 = c1562160qe32.LIZ;
            com.bytedance.forest.model.GeckoConfig geckoConfigLIZ = c1562090qdw.LIZ(c1562160qe32.LIZJ);
            CollectionsKt___CollectionsKt.toMutableSet(c1562090qdw.LIZ.LIZIZ);
            ForestConfig forestConfig = new ForestConfig(str2, geckoConfigLIZ, linkedHashMap);
            forestConfig.setEnableNegotiation(true);
            this.LIZ = new Forest(application, forestConfig);
            this.LIZIZ = "hybridkit_default_bid";
            this.LIZJ = NetWorker.Downloader;
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.app.Application");
    }

    public final RequestOperation LIZIZ(String str, RequestParams requestParams, Function1<? super Response, Unit> function1) {
        requestParams.LJIILLIIL = this.LIZJ;
        return this.LIZ.fetchResourceAsync(str, requestParams, function1);
    }
}
