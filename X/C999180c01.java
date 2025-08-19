package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.location.dialog.NearbyLocationDialog;

/* renamed from: X.0c01, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999180c01 {
    public static final AbstractC999110bzu LIZ;

    static {
        AbstractC999110bzu abstractC999110bzu;
        if (ABManager.getInstance().getBooleanValue(true, "nearby_use_common_location_interface", 31744, false)) {
            abstractC999110bzu = C1000370c1w.LIZLLL;
        } else {
            abstractC999110bzu = NearbyLocationDialog.LIZLLL;
        }
        LIZ = abstractC999110bzu;
    }
}
