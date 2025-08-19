package X;

import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zod, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1914680zod {
    public final DitoPage LIZ;
    public final Map<String, String> LIZIZ;
    public final Map<String, Object> LIZJ;

    public C1914680zod(DitoPage ditoPage, Map<String, String> header, Map<String, Object> extraInfo) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        this.LIZ = ditoPage;
        this.LIZIZ = header;
        this.LIZJ = extraInfo;
    }

    public /* synthetic */ C1914680zod(DitoPage ditoPage, Map map, int i) {
        LinkedHashMap linkedHashMap;
        map = (i & 2) != 0 ? new LinkedHashMap() : map;
        if ((i & 4) != 0) {
            linkedHashMap = new LinkedHashMap();
        } else {
            linkedHashMap = null;
        }
        this(ditoPage, (Map<String, String>) map, linkedHashMap);
    }
}
