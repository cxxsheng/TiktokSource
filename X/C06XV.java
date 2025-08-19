package X;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS255S0300000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06XV, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06XV {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(Context context, RoomContext roomContext, DataCenter dataCenter) {
        InterfaceC1583400rCJ interfaceC1583400rCJLIZJ;
        InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406epQf;
        Intrinsics.checkNotNullParameter(context, "context");
        if (roomContext != null && dataCenter != null && (interfaceC1583400rCJLIZJ = C1674706aM.LIZJ(roomContext)) != null && (interfaceC1702406epQf = interfaceC1583400rCJLIZJ.Qf()) != null) {
            interfaceC1702406epQf.LIZ(new ALambdaS255S0300000_32(roomContext, dataCenter, context, 13));
        }
    }
}
