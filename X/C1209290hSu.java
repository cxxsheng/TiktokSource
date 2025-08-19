package X;

import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiCardRenderInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hSu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209290hSu extends AbstractC1209280hSt {
    public final String a;
    public final String b;
    public final C1208130hR2 c;
    public final C1209560hTL d;
    public final Map<String, Object> e;
    public final Map<String, Object> f;
    public final String g;
    public final Map<String, String> h;
    public final InterfaceC1209350hT0 i;
    public final InterfaceC1208490hRc<C1208440hRX> j;
    public final InterfaceC1209360hT1 k;
    public final C2300151Etu l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f3073m;
    public final AiCardRenderInfo n;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public C1209290hSu(String str, String str2, C1208130hR2 c1208130hR2, C1209560hTL c1209560hTL, Map map, Map map2, Map map3, C1207340hPl textDataProvider, InterfaceC1208490hRc interfaceC1208490hRc, InterfaceC1209360hT1 interfaceC1209360hT1, C2300151Etu aiMarkdownService, boolean z, AiCardRenderInfo aiCardRenderInfo) {
        Intrinsics.checkNotNullParameter(textDataProvider, "textDataProvider");
        Intrinsics.checkNotNullParameter(aiMarkdownService, "aiMarkdownService");
        this.a = str;
        this.b = str2;
        this.c = c1208130hR2;
        this.d = c1209560hTL;
        this.e = map;
        this.f = map2;
        this.g = "a1128.b91781.c32539";
        this.h = map3;
        this.i = textDataProvider;
        this.j = interfaceC1208490hRc;
        this.k = interfaceC1209360hT1;
        this.l = aiMarkdownService;
        this.f3073m = z;
        this.n = aiCardRenderInfo;
    }
}
