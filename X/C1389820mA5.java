package X;

import android.content.Context;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS962S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mA5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389820mA5 {
    public static final Map<String, C1389830mA6> LIZ = new ConcurrentHashMap();

    public static void LIZ(final String templateId, boolean z, Context context, final InterfaceC1389850mA8 callback) {
        C1388330m7g c1388330m7gLIZ;
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZ;
        C1389830mA6 c1389830mA6 = (C1389830mA6) concurrentHashMap.get(templateId);
        if (c1389830mA6 != null) {
            c1389830mA6.LIZ(callback);
            return;
        }
        C1389830mA6 c1389830mA62 = new C1389830mA6(templateId, context, z);
        c1389830mA62.LIZ(new InterfaceC1389850mA8() { // from class: X.0mA7
            @Override // X.InterfaceC1389850mA8
            public final void onCancel() {
                callback.onCancel();
                ((ConcurrentHashMap) C1389820mA5.LIZ).remove(templateId);
            }

            @Override // X.InterfaceC1389850mA8
            public final void onProgress(float f) {
                callback.onProgress(f);
            }

            @Override // X.InterfaceC1389850mA8
            public final void LIZ(C1388330m7g model, boolean z2) {
                Intrinsics.checkNotNullParameter(model, "model");
                callback.LIZ(model, z2);
                ((ConcurrentHashMap) C1389820mA5.LIZ).remove(templateId);
            }

            @Override // X.InterfaceC1389850mA8
            public final void onError(int i, String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                callback.onError(i, message);
                ((ConcurrentHashMap) C1389820mA5.LIZ).remove(templateId);
            }
        });
        if (c1389830mA62.LJ instanceof C1389900mAD) {
            c1389830mA62.LJ = C1389890mAC.LIZ;
            if (c1389830mA62.LIZJ && (c1388330m7gLIZ = C1140970fgi.LIZ(c1389830mA62.LIZ)) != null) {
                c1389830mA62.LIZJ(c1388330m7gLIZ, true);
            } else {
                C2268221DjV.LIZ().LJLILLLLZI().LIZ(c1389830mA62.LIZ, new ALambdaS909S0100000_25(c1389830mA62, 266), new ALambdaS962S0100000_25(c1389830mA62, 22));
            }
        }
        concurrentHashMap.put(templateId, c1389830mA62);
    }
}
