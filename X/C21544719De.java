package X;

import android.content.Context;
import defpackage.AbsXGetAppInfoMethodIDL;

/* renamed from: X.19De, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21544719De extends AbsXGetAppInfoMethodIDL {
    public final int LIZLLL(Context context, double d) {
        return (int) ((d / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final int LIZJ(Context context, Context context2) {
        boolean z;
        if (context == null) {
            context = context2;
        }
        if (context.getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        int iLIZLLL = LIZLLL(context, C0BT3.LIZIZ(context));
        int iLIZLLL2 = LIZLLL(context, C0BT3.LIZ(context));
        if (z) {
            return Math.min(iLIZLLL, iLIZLLL2);
        }
        return Math.max(iLIZLLL, iLIZLLL2);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00d5  */
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel r21, com.bytedance.ies.xbridge.model.idl.CompletionBlock r22, com.bytedance.ies.xbridge.XBridgePlatformType r23) {
        /*
            Method dump skipped, instructions count: 734
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21544719De.handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel, com.bytedance.ies.xbridge.model.idl.CompletionBlock, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }
}
