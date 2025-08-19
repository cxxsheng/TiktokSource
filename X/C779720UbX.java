package X;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0UbX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779720UbX {
    public static final Map<String, List<String>> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (InterfaceC779740UbZ interfaceC779740UbZ : CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC779740UbZ() { // from class: X.0UbY
            @Override // X.InterfaceC779740UbZ
            public final void LIZ() {
            }

            @Override // X.InterfaceC779740UbZ
            public final List<String> LIZIZ() {
                return CollectionsKt__CollectionsKt.mutableListOf("comment_permission", "video_reply");
            }
        })) {
            interfaceC779740UbZ.LIZ();
            linkedHashMap.put("mutual", interfaceC779740UbZ.LIZIZ());
        }
        LIZ = linkedHashMap;
    }
}
