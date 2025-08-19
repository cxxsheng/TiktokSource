package X;

import X.AbstractC2319011FjE;
import com.bytedance.ies.ugc.aweme.plugin.trace.IPluginTraceService;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.plugin.common.trace.PluginTraceService;

/* renamed from: X.1FjC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2318991FjC<T extends AbstractC2319011FjE> {

    @SerializedName("chain_type")
    @Expose
    public final String LIZ;
    public final String LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public static InterfaceC2318981FjB LIZIZ(C2319001FjD c2319001FjD) {
        IPluginTraceService iPluginTraceServiceLIZIZ;
        String str = c2319001FjD.LIZ;
        Boolean bool = Boolean.FALSE;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPluginTraceService.class, false);
        if (serviceFromMap != null) {
            iPluginTraceServiceLIZIZ = (IPluginTraceService) serviceFromMap;
        } else {
            iPluginTraceServiceLIZIZ = PluginTraceService.LIZIZ();
        }
        return iPluginTraceServiceLIZIZ.LIZ(c2319001FjD, str, bool);
    }

    public AbstractC2318991FjC(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
