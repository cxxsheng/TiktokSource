package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbReportWarmingTipsSettings;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uwS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1727330uwS {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<InterfaceC1727360uwV> LIZLLL;
    public final List<C1727350uwU> LJ;

    public final Map<String, String> LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", this.LIZIZ);
        String str = this.LIZJ;
        if (str != null) {
            linkedHashMap.put("enter_method", str);
        }
        Iterator<T> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            linkedHashMap.putAll(((InterfaceC1727360uwV) it.next()).LIZ(this, linkedHashMap));
        }
        if (!((ArrayList) this.LJ).isEmpty()) {
            ((Boolean) ImAbReportWarmingTipsSettings.LIZ.getValue()).booleanValue();
        }
        return linkedHashMap;
    }

    public final void LIZIZ(C1727350uwU error) {
        Intrinsics.checkNotNullParameter(error, "error");
        ((ArrayList) this.LJ).add(error);
        IMModuleTag iMModuleTag = IMModuleTag.MOB;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" error: ");
        sb.append(error.LIZ.getValue());
        sb.append(" : ");
        sb.append(error.LIZIZ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1727330uwS(String eventName, String enterFrom, String str, List<? extends InterfaceC1727360uwV> interceptor) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.LIZ = eventName;
        this.LIZIZ = enterFrom;
        this.LIZJ = str;
        this.LIZLLL = interceptor;
        this.LJ = new ArrayList();
    }
}
