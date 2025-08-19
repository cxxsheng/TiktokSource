package X;

import android.content.ComponentCallbacks2;
import com.ss.android.ugc.aweme.property.ToolVideoRecordFragment;

/* renamed from: X.0RZI, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RZI {
    public static boolean LIZ;

    public static boolean LIZ() {
        for (ComponentCallbacks2 componentCallbacks2 : C2317371Fga.LJJIJ.LIZ) {
            if ((componentCallbacks2 instanceof InterfaceC720580S8f) && ((InterfaceC720580S8f) componentCallbacks2).isRecording()) {
                return true;
            }
        }
        if (ToolVideoRecordFragment.LIZ() && C2317371Fga.LJJIJIL) {
            return true;
        }
        return false;
    }
}
