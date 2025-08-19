package X;

import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Is, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C353501Is {
    /* JADX WARN: Multi-variable type inference failed */
    public static final LinkedHashMap<String, List<InteractStickerStruct>> LIZ(Map<String, ? extends InteractStickerStruct> map) {
        LinkedHashMap<String, List<InteractStickerStruct>> linkedHashMap = new LinkedHashMap<>();
        if (map == null) {
            return linkedHashMap;
        }
        for (Object obj : map.keySet()) {
            if (linkedHashMap.get(obj) == null) {
                linkedHashMap.put(obj, new ArrayList());
            }
            InteractStickerStruct interactStickerStruct = map.get(obj);
            if (interactStickerStruct != null) {
                Object obj2 = linkedHashMap.get(obj);
                Intrinsics.checkNotNull(obj2);
                ((List) obj2).add(interactStickerStruct);
            }
        }
        return linkedHashMap;
    }
}
