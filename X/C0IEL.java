package X;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IEL, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IEL extends AbstractC1249960iWV<C1250000iWZ> {
    public final Map<String, String> LJIIJ;
    public final Lazy LJIIJJI;
    public final Map<String, String> LJIIL;
    public final String LJIILIIL;

    @Override // X.InterfaceC1242310iKA
    public final String LIZJ() {
        return "";
    }

    @Override // X.InterfaceC1242590iKc
    public final String LIZLLL() {
        return "no_response";
    }

    @Override // X.InterfaceC1242590iKc
    public final String LJFF() {
        return "";
    }

    @Override // X.AbstractC1249960iWV
    public final Map<String, List<String>> LJIIIIZZ() {
        return (Map) this.LJIIJJI.getValue();
    }

    @Override // X.AbstractC1249960iWV
    public final void LJIIJ(String str) {
    }

    @Override // X.AbstractC1249960iWV
    public final void LJIIJJI(String str) {
    }

    @Override // X.InterfaceC1242590iKc
    public final Integer getStatusCode() {
        return null;
    }

    @Override // X.InterfaceC1242310iKA
    public final String LIZ() {
        String str = this.LJIILIIL;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1242590iKc
    public final Map<String, List<String>> LJ() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.AbstractC1249960iWV
    public final Map<String, List<String>> LJIIIZ() {
        return new LinkedHashMap();
    }

    @Override // X.InterfaceC1242310iKA
    public final Map<String, List<String>> getRequestHeaders() {
        return LJIIIIZZ();
    }

    @Override // X.InterfaceC1242370iKG
    public final Object getExtra(String str) {
        return this.LJIIJ.get(str);
    }

    public C0IEL(String str, Uri uri, Map map, String str2) {
        AbstractC1249970iWW<WebResourceRequest, WebResourceResponse> abstractC1249970iWW = new AbstractC1249970iWW<WebResourceRequest, WebResourceResponse>() { // from class: X.0iWZ
        };
        String string = uri.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "uri.toString()");
        super(abstractC1249970iWW, "WebView", string);
        this.LJIIL = map;
        this.LJIILIIL = str2;
        Pair[] pairArr = new Pair[1];
        pairArr[0] = TuplesKt.to("webview_url", str == null ? "" : str);
        this.LJIIJ = MapsKt__MapsKt.mutableMapOf(pairArr);
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new Function0<Map<String, List<String>>>() { // from class: com.bytedance.timon.network.hook.webview.v2.WebViewNetworkCallData$requestHeadersCache$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, List<String>> invoke() {
                Map<String, String> map2 = this.this$0.LJIIL;
                ArrayList arrayList = new ArrayList(map2.size());
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    arrayList.add(TuplesKt.to(entry.getKey(), CollectionsKt__CollectionsKt.mutableListOf(entry.getValue())));
                }
                return MapsKt__MapsKt.toMutableMap(MapsKt__MapsKt.toMap(arrayList));
            }
        });
    }
}
