package X;

import com.bytedance.android.bcm.api.model.BcmRawChain;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.1F3b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304721F3b {
    public static final Map<String, InterfaceC2303211Eyq<?>> LIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        AbstractC2303231Eys<BcmRawChain> abstractC2303231Eys = new AbstractC2303231Eys<BcmRawChain>() { // from class: X.1F3c
            @Override // X.InterfaceC2303211Eyq
            public final String id() {
                return "raw";
            }
        };
        AbstractC2303231Eys<BcmRawChain> abstractC2303231Eys2 = new AbstractC2303231Eys<BcmRawChain>() { // from class: X.1F3a
            @Override // X.InterfaceC2303211Eyq
            public final String id() {
                return "exist";
            }
        };
        AbstractC2303231Eys<BcmRawChain> abstractC2303231Eys3 = new AbstractC2303231Eys<BcmRawChain>() { // from class: X.1F3d
            @Override // X.InterfaceC2303211Eyq
            public final String id() {
                return "reverse";
            }
        };
        linkedHashMap.put("raw", abstractC2303231Eys);
        linkedHashMap.put("exist", abstractC2303231Eys2);
        linkedHashMap.put("reverse", abstractC2303231Eys3);
    }
}
