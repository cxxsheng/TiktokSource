package X;

import cn.everphoto.core.localmedia.Asset;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1876400yot {
    public final Asset LIZ;
    public final Map<String, Object> LIZIZ;

    public C1876400yot(Asset asset) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        this.LIZ = asset;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String localId = asset.getLocalId();
        Intrinsics.checkNotNullExpressionValue(localId, "getLocalId(...)");
        linkedHashMap.put("material_id", localId);
        this.LIZIZ = linkedHashMap;
    }
}
