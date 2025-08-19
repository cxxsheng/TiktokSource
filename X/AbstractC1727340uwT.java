package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.utils.report.MobErrorType;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uwT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1727340uwT implements InterfaceC1727360uwV {
    public boolean LIZIZ() {
        return this instanceof C1713390uZy;
    }

    public abstract Map<String, String> LIZJ(C1727330uwS c1727330uwS, Map<String, String> map);

    @Override // X.InterfaceC1727360uwV
    public Map<String, String> LIZ(C1727330uwS engine, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(params, "params");
        Map<String, String> mapLIZJ = LIZJ(engine, params);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : mapLIZJ.entrySet()) {
            if (params.containsKey(entry.getKey())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(entry.getKey());
                sb.append(" : ");
                sb.append((String) ((LinkedHashMap) params).get(entry.getKey()));
                sb.append(" -> ");
                sb.append(entry.getValue());
                sb.append(" by ");
                sb.append(this);
                sb.append(".javaClass.simpleName}");
                arrayList.add(StringBuilderCache.release(sb));
            }
        }
        if (!arrayList.isEmpty()) {
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            IMModuleTag iMModuleTag = IMModuleTag.MOB;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(engine.LIZ);
            sb2.append(" override params: ");
            sb2.append(strJoinToString$default);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            if (!LIZIZ()) {
                engine.LIZIZ(new C1727350uwU(MobErrorType.PARAMS_OVERRIDE, strJoinToString$default));
            }
        }
        return mapLIZJ;
    }
}
