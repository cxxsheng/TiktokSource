package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.hunter.model.HunterConfigCollection;

@ABKey("hunter_config_collection_libra_1")
/* renamed from: X.1ACi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2179731ACi {
    public static final HunterConfigCollection[] LIZ;

    static {
        HunterConfigCollection[] hunterConfigCollectionArr = new HunterConfigCollection[0];
        HunterConfigCollection[] hunterConfigCollectionArr2 = (HunterConfigCollection[]) ABManager.getInstance().getValueSafely(true, "hunter_config_collection_libra_1", 31744, HunterConfigCollection[].class, hunterConfigCollectionArr);
        if (hunterConfigCollectionArr2 != null) {
            hunterConfigCollectionArr = hunterConfigCollectionArr2;
        }
        LIZ = hunterConfigCollectionArr;
    }
}
