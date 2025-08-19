package X;

import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Dy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1615106Dy {
    public static ElementConstraint LIZ(C1567305y8 layerContext) {
        boolean zLJIIJ;
        PadOrientation value;
        InterfaceC1162704Zy<PadOrientation> interfaceC1162704ZyMm1;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        if (PadConfigUtils.LIZJ()) {
            RoomContext roomContextLIZIZ = layerContext.LIZIZ();
            if (roomContextLIZIZ != null && (interfaceC1162704ZyMm1 = roomContextLIZIZ.mm1()) != null) {
                value = interfaceC1162704ZyMm1.getValue();
            } else {
                value = null;
            }
            if (value == PadOrientation.PORTRAIT) {
                zLJIIJ = true;
            } else {
                zLJIIJ = false;
            }
        } else {
            zLJIIJ = C1618306Fe.LJIIJ(layerContext);
        }
        if (zLJIIJ) {
            AFLambdaS355S0000000_3 aFLambdaS355S0000000_3 = AFLambdaS355S0000000_3.get$arr$(567);
            ElementConstraint elementConstraint = new ElementConstraint(0.0f, 3);
            aFLambdaS355S0000000_3.invoke(elementConstraint);
            return elementConstraint;
        }
        AFLambdaS355S0000000_3 aFLambdaS355S0000000_32 = AFLambdaS355S0000000_3.get$arr$(564);
        ElementConstraint elementConstraint2 = new ElementConstraint(0.0f, 3);
        aFLambdaS355S0000000_32.invoke(elementConstraint2);
        return elementConstraint2;
    }
}
