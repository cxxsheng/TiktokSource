package X;

import com.GlobalProxyLancet;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pcD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522580pcD extends AbstractC1523690pe0 {
    public Map<String, String> LIZIZ;

    @Override // X.AbstractC1523690pe0, X.AbstractC1524090pee
    public final boolean LJFF(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return false;
    }

    public C1522580pcD() {
        this(MapsKt__MapsKt.emptyMap());
    }

    @Override // X.AbstractC1523690pe0
    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        C03BY.LIZIZ("rewrite_headers", this.LIZIZ.toString(), jSONObject);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …g())\n        }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public C1522580pcD(Map<String, String> rewriteHeaders) {
        Intrinsics.checkNotNullParameter(rewriteHeaders, "rewriteHeaders");
        this.LIZIZ = rewriteHeaders;
    }
}
