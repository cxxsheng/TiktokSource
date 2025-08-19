package X;

import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiCardRenderInfo;
import com.ss.android.ugc.aweme.search.module.OperationType;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hSE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208870hSE extends AbstractC1209280hSt {
    public final String a;
    public final String b;
    public final InterfaceC1208200hR9 c;
    public final boolean d;
    public final Set<OperationType> e;
    public final String f;
    public final String g;
    public final Map<String, Object> h;
    public final Map<String, Object> i;
    public final Map<String, Object> j;
    public final InterfaceC1208540hRh k;
    public final AiCardRenderInfo l;

    public C1208870hSE() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public C1208870hSE(String identity, String feedbackUrl, InterfaceC1208200hR9 interfaceC1208200hR9, boolean z, Set set, String str, String str2, Map map, Map map2, Map map3, InterfaceC1208540hRh interfaceC1208540hRh, AiCardRenderInfo aiCardRenderInfo, int i) {
        z = (i & 8) != 0 ? true : z;
        set = (i & 16) != 0 ? null : set;
        str = (i & 32) != 0 ? null : str;
        str2 = (i & 64) != 0 ? null : str2;
        map = (i & 128) != 0 ? null : map;
        map2 = (i & 256) != 0 ? null : map2;
        map3 = (i & 512) != 0 ? null : map3;
        interfaceC1208540hRh = (i & 1024) != 0 ? null : interfaceC1208540hRh;
        aiCardRenderInfo = (i & 2048) != 0 ? null : aiCardRenderInfo;
        Intrinsics.checkNotNullParameter(identity, "identity");
        Intrinsics.checkNotNullParameter(feedbackUrl, "feedbackUrl");
        this.a = identity;
        this.b = feedbackUrl;
        this.c = interfaceC1208200hR9;
        this.d = z;
        this.e = set;
        this.f = str;
        this.g = str2;
        this.h = map;
        this.i = map2;
        this.j = map3;
        this.k = interfaceC1208540hRh;
        this.l = aiCardRenderInfo;
    }
}
