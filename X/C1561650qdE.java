package X;

import android.text.TextUtils;
import com.bytedance.ies.android.base.runtime.depend.INetworkDepend;
import com.bytedance.ies.android.base.runtime.network.RequestMethod;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "com.bytedance.android.ad.sdk.api.IAdNetworkDepend", imports = {}))
/* renamed from: X.0qdE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561650qdE {
    public static INetworkDepend LJIIIIZZ;
    public String LIZ;
    public LinkedHashMap<String, String> LIZIZ;
    public boolean LIZJ;
    public Map<String, String> LIZLLL;
    public byte[] LJ;
    public String LJFF;
    public LinkedHashMap<String, File> LJI;
    public LinkedHashMap<String, Pair<byte[], String>> LJII;

    public final AbstractC1518490pVc LIZIZ() {
        return C1561640qdD.LIZ(RequestMethod.POST, this);
    }

    public final AbstractC1518490pVc LIZ() {
        String str;
        Map<String, String> map = this.LIZLLL;
        if (map != null && (!map.isEmpty())) {
            C602802Gp c602802Gp = new C602802Gp(this.LIZ);
            for (String str2 : map.keySet()) {
                if (!TextUtils.isEmpty(str2) && (str = map.get(str2)) != null) {
                    c602802Gp.LIZ(str2, str);
                }
            }
            this.LIZ = c602802Gp.LIZIZ();
        }
        return C1561640qdD.LIZ(RequestMethod.GET, this);
    }

    public C1561650qdE(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
    }
}
