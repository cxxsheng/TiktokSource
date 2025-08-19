package X;

import O.O;
import Y.AComparatorS72S0000000_19;
import com.bytedance.ies.argus.bean.ArgusContainerAspect;
import com.bytedance.ies.argus.bean.ArgusGlobalAspect;
import com.bytedance.ies.argus.bean.ArgusLynxViewAspect;
import com.bytedance.ies.argus.bean.ArgusWebViewAspect;
import com.bytedance.ies.argus.bean.AspectConfigItem;
import com.bytedance.ies.argus.util.ArgusGsonUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pf8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524390pf8 {
    public final C435290GvM LIZ;
    public final C435290GvM LIZIZ;
    public final C435290GvM LIZJ;
    public final Map<InterfaceC1524380pf7, AspectConfigItem> LIZLLL;

    public C1524390pf8(String secCId, C435290GvM aspect, C435290GvM strategyConf, C435290GvM plugin) {
        InterfaceC1524280pex interfaceC1524280pex;
        Intrinsics.checkNotNullParameter(secCId, "secCId");
        Intrinsics.checkNotNullParameter(aspect, "aspect");
        Intrinsics.checkNotNullParameter(strategyConf, "strategyConf");
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        this.LIZ = aspect;
        this.LIZIZ = strategyConf;
        this.LIZJ = plugin;
        this.LIZLLL = MapsKt__MapsKt.emptyMap();
        if (aspect.LIZ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = aspect.LIZ.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "aspect.conf.keys()");
            while (itKeys.hasNext()) {
                String aspectName = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(aspectName, "aspectName");
                InterfaceC1524280pex[] interfaceC1524280pexArrValues = ArgusContainerAspect.values();
                int length = interfaceC1524280pexArrValues.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        interfaceC1524280pex = interfaceC1524280pexArrValues[i];
                        if (Intrinsics.areEqual(interfaceC1524280pex.getStringValue(), aspectName)) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        InterfaceC1524280pex[] interfaceC1524280pexArrValues2 = ArgusWebViewAspect.values();
                        int length2 = interfaceC1524280pexArrValues2.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 < length2) {
                                interfaceC1524280pex = interfaceC1524280pexArrValues2[i2];
                                if (Intrinsics.areEqual(interfaceC1524280pex.getStringValue(), aspectName)) {
                                    break;
                                } else {
                                    i2++;
                                }
                            } else {
                                InterfaceC1524280pex[] interfaceC1524280pexArrValues3 = ArgusLynxViewAspect.values();
                                int length3 = interfaceC1524280pexArrValues3.length;
                                int i3 = 0;
                                while (true) {
                                    if (i3 < length3) {
                                        interfaceC1524280pex = interfaceC1524280pexArrValues3[i3];
                                        if (Intrinsics.areEqual(interfaceC1524280pex.getStringValue(), aspectName)) {
                                            break;
                                        } else {
                                            i3++;
                                        }
                                    } else {
                                        InterfaceC1524280pex[] interfaceC1524280pexArrValues4 = ArgusGlobalAspect.values();
                                        int length4 = interfaceC1524280pexArrValues4.length;
                                        for (int i4 = 0; i4 < length4; i4++) {
                                            interfaceC1524280pex = interfaceC1524280pexArrValues4[i4];
                                            if (!Intrinsics.areEqual(interfaceC1524280pex.getStringValue(), aspectName)) {
                                            }
                                        }
                                        C1524950pg2.LIZIZ("ContainerConfigProvider", O.C("aspect type not found: ", aspectName), null, 12);
                                    }
                                }
                            }
                        }
                    }
                }
                JSONObject jSONObjectOptJSONObject = this.LIZ.LIZ.optJSONObject(aspectName);
                if (jSONObjectOptJSONObject != null) {
                    Lazy lazy = ArgusGsonUtils.LIZ;
                    AspectConfigItem aspectConfigItem = (AspectConfigItem) ArgusGsonUtils.LIZIZ(AspectConfigItem.class, jSONObjectOptJSONObject);
                    if (aspectConfigItem != null) {
                        Map<String, C1524080ped> mapLIZIZ = aspectConfigItem.LIZIZ();
                        if (mapLIZIZ != null) {
                            int iLIZJ = aspectConfigItem.LIZJ();
                            for (Map.Entry<String, C1524080ped> entry : mapLIZIZ.entrySet()) {
                                String key = entry.getKey();
                                C1524080ped value = entry.getValue();
                                value.LJ = key;
                                if (value.LIZJ() == null) {
                                    value.LJ(Integer.valueOf(iLIZJ));
                                }
                            }
                            List<C1524080ped> list = CollectionsKt___CollectionsKt.toList(CollectionsKt___CollectionsKt.sortedWith(mapLIZIZ.values(), new AComparatorS72S0000000_19(13)));
                            Intrinsics.checkNotNullParameter(list, "<set-?>");
                            aspectConfigItem.LIZLLL = list;
                        }
                        linkedHashMap.put(interfaceC1524280pex, aspectConfigItem);
                    }
                }
            }
            this.LIZLLL = MapsKt__MapsKt.toMap(linkedHashMap);
        }
    }
}
