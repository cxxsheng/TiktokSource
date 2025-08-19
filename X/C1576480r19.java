package X;

import com.bytedance.android.livesdk.interactivity.api.comment.data.IntercomChangeSyncData;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;

/* renamed from: X.0r19, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576480r19 {
    public static final boolean LIZ() {
        WRDSSettingItem<IntercomChangeSyncData> wRDSSettingItemAl1;
        IntercomChangeSyncData intercomChangeSyncDataLIZJ;
        C1580630r7q c1580630r7qLJFF = C1578090r3k.LJFF();
        if (c1580630r7qLJFF == null || (wRDSSettingItemAl1 = c1580630r7qLJFF.al1()) == null || (intercomChangeSyncDataLIZJ = wRDSSettingItemAl1.LIZJ()) == null || !intercomChangeSyncDataLIZJ.isInIntercom()) {
            return false;
        }
        return true;
    }
}
