package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0PMM, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PMM {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(DataCenter dataCenter) {
        if (!C270760AcZ.LJIIIIZZ() || dataCenter == null || dataCenter.get("data_live_mode", (String) LiveMode.VIDEO) != LiveMode.AUDIO) {
            return true;
        }
        return false;
    }
}
