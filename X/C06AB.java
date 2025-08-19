package X;

import android.view.KeyEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.06AB, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06AB implements C06AC {
    public static volatile C06AB LIZ;
    public static DataCenter LIZIZ;

    public static C06AB LIZ() {
        if (LIZ == null) {
            synchronized (C06AB.class) {
                if (LIZ == null) {
                    LIZ = new C06AB();
                }
            }
        }
        return LIZ;
    }

    public final boolean LIZIZ(int i, KeyEvent keyEvent) {
        boolean zBooleanValue;
        RxBus.LIZJ().LIZ(new AnonymousClass0774(i, keyEvent));
        boolean zBooleanValue2 = C06AA.LIZ.getValue().booleanValue();
        DataCenter dataCenter = LIZIZ;
        if (dataCenter != null) {
            zBooleanValue = ((Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (zBooleanValue2 && !zBooleanValue) {
            return true;
        }
        return false;
    }
}
