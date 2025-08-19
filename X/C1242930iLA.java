package X;

import android.net.Uri;
import com.bytedance.timon.network.hook.api.AbsNetworkHookApi;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0iLA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242930iLA extends AbstractC1242970iLE {
    public boolean LIZ;
    public Map<String, ? extends List<String>> LIZIZ;
    public Map<String, ? extends List<String>> LIZJ;
    public final String LIZLLL;
    public final Uri LJ;
    public final Map<String, String> LJFF;
    public final String LJI;

    @Override // X.InterfaceC1243020iLJ
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1243020iLJ
    public final void LIZJ(Map<String, String> map) {
    }

    @Override // X.InterfaceC1243020iLJ
    public final void LIZLLL() {
        this.LIZ = true;
    }

    @Override // X.InterfaceC1243020iLJ
    public final void LJ(Map<String, String> map) {
    }

    @Override // X.InterfaceC1243020iLJ
    public final void LJFF(Set<String> set) {
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getBody() {
        return null;
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String name() {
        return "webview_request";
    }

    @Override // X.InterfaceC1095720eVj
    public final String LIZ() {
        return this.LJI;
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final boolean isModify() {
        return this.LIZ;
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getHost() {
        return this.LJ.getHost();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getPath() {
        return this.LJ.getPath();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getSchema() {
        return this.LJ.getScheme();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getUrl() {
        return this.LJ.toString();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final Map<String, List<String>> getHeaders() {
        Map map = this.LIZIZ;
        if (map != null) {
            return map;
        }
        Map<String, String> map2 = this.LJFF;
        ArrayList arrayList = new ArrayList(map2.size());
        for (Map.Entry<String, String> entry : map2.entrySet()) {
            arrayList.add(TuplesKt.to(entry.getKey(), CollectionsKt__CollectionsJVMKt.listOf(entry.getValue())));
        }
        Map<String, List<String>> map3 = MapsKt__MapsKt.toMap(arrayList);
        this.LIZIZ = map3;
        return map3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1095720eVj
    public final Map<String, List<String>> getQueries() {
        List listListOf;
        Map map = this.LIZJ;
        Map map2 = map;
        if (map == null) {
            Set<String> queryParameterNames = this.LJ.getQueryParameterNames();
            Intrinsics.checkExpressionValueIsNotNull(queryParameterNames, "uri.queryParameterNames");
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(queryParameterNames, 10)), 16));
            for (String str : queryParameterNames) {
                if (this.LJ.getQueryParameter(str) != null) {
                    String queryParameter = this.LJ.getQueryParameter(str);
                    if (queryParameter == null) {
                        Intrinsics.throwNpe();
                    }
                    listListOf = CollectionsKt__CollectionsJVMKt.listOf(queryParameter);
                } else {
                    listListOf = null;
                }
                Pair pair = TuplesKt.to(str, listListOf);
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            this.LIZJ = linkedHashMap;
            map2 = linkedHashMap;
        }
        return map2;
    }

    public C1242930iLA(String str, Uri uri, Map map, String str2, C1242750iKs c1242750iKs, AbsNetworkHookApi.Stage stage) {
        super(stage);
        this.LIZLLL = str;
        this.LJ = uri;
        this.LJFF = map;
        this.LJI = str2;
        putExtra("webview_url", str);
    }
}
