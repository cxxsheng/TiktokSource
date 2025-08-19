package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.hunter.model.HunterConfigCollection;

@ABKey("hunter_config_collection_libra_3")
/* renamed from: X.1ACk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2179751ACk {
    public static final HunterConfigCollection[] LIZ;

    static {
        HunterConfigCollection[] hunterConfigCollectionArr = new HunterConfigCollection[0];
        HunterConfigCollection[] hunterConfigCollectionArr2 = (HunterConfigCollection[]) ABManager.getInstance().getValueSafely(true, "hunter_config_collection_libra_3", 31744, HunterConfigCollection[].class, hunterConfigCollectionArr);
        if (hunterConfigCollectionArr2 != null) {
            hunterConfigCollectionArr = hunterConfigCollectionArr2;
        }
        LIZ = hunterConfigCollectionArr;
    }
}
