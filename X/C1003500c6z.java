package X;

import android.text.TextUtils;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0c6z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003500c6z implements InterfaceC1913620zmv {
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"activity_id", "detail_enter_page", "biz_code"});
    public final String LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    @Override // X.InterfaceC1913620zmv
    public final JSONObject LIZ() {
        return new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("generatedKey", this.LIZ)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1003500c6z) {
            return TextUtils.equals(this.LIZ, ((C1003500c6z) obj).LIZ);
        }
        return super.equals(obj);
    }

    public C1003500c6z(String str, List keyList, Map params) {
        Intrinsics.checkNotNullParameter(keyList, "keyList");
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (str != null && C028N.LIZ(str)) {
            sb.append(str);
        }
        for (Object obj : keyList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str2 = (String) obj;
            if (i > 0) {
                sb.append("&");
            }
            sb.append(str2);
            sb.append("=");
            String str3 = (String) params.get(str2);
            if (str3 == null) {
                str3 = "";
            }
            sb.append(str3);
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "result.toString()");
        this.LIZ = string;
    }
}
