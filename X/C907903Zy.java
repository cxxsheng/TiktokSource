package X;

import com.GlobalProxyLancet;
import com.bytedance.retrofit2.mime.TypedByteArray;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* renamed from: X.03Zy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C907903Zy extends TypedByteArray {
    public final Map<String, String> LIZ;
    public final String LIZIZ;

    public C907903Zy() {
        throw null;
    }

    @Override // com.bytedance.retrofit2.mime.TypedByteArray, com.bytedance.retrofit2.mime.AbsTypedOutput, com.bytedance.retrofit2.mime.TypedOutput, com.bytedance.retrofit2.mime.TypedInput
    public final String mimeType() {
        return "application/json";
    }

    @Override // com.bytedance.retrofit2.mime.TypedByteArray
    public final String toString() {
        return this.LIZIZ;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C907903Zy(Map params) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(params));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject(params).toString()");
        Intrinsics.checkNotNullParameter(params, "params");
        byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        super("application/json", bytes, new String[0]);
        this.LIZ = params;
        this.LIZIZ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
