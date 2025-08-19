package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.aweme.hunter.settings.HunterBlackListTargetPage;

@ABKey("hunter_blacklist_schema_settings")
/* renamed from: X.013o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3141013o {
    public static final HunterBlackListTargetPage[] LIZ;

    static {
        HunterBlackListTargetPage[] hunterBlackListTargetPageArr = new HunterBlackListTargetPage[0];
        HunterBlackListTargetPage[] hunterBlackListTargetPageArr2 = (HunterBlackListTargetPage[]) ABManager.getInstance().getValueSafely(true, "hunter_blacklist_schema_settings", 31744, HunterBlackListTargetPage[].class, hunterBlackListTargetPageArr);
        if (hunterBlackListTargetPageArr2 != null) {
            hunterBlackListTargetPageArr = hunterBlackListTargetPageArr2;
        }
        LIZ = hunterBlackListTargetPageArr;
    }
}
