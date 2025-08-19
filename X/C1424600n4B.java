package X;

import com.bytedance.android.live.broadcast.business.InteractionPluginType;
import com.bytedance.android.live.broadcast.business.PluginState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n4B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1424600n4B {
    public PluginState LIZ = PluginState.CLOSE;
    public final List<InterfaceC1424590n4A> LIZIZ = new ArrayList();

    public static void LIZ(C1424600n4B c1424600n4B, PluginState newState, String str, int i, int i2) {
        if ((i2 & 4) != 0) {
            InteractionPluginType.INTERACTION_PLUGIN_TYPE_UNKNOWN.ordinal();
        }
        c1424600n4B.getClass();
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (c1424600n4B.LIZ != newState) {
            c1424600n4B.LIZ = newState;
            Iterator it = ((ArrayList) c1424600n4B.LIZIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC1424590n4A) it.next()).LIZ(newState);
            }
        }
    }
}
