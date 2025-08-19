package com.bytedance.android.gamecp.business.init;

import X.C11XN;
import X.C19538511Po;
import X.InterfaceC1568610qoS;
import X.InterfaceC19538311Pm;
import X.InterfaceC19543311Rk;
import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameDownloaderInitProxy {
    public static final GameDownloaderInitProxy INSTANCE = new GameDownloaderInitProxy();

    @JvmStatic
    public static final InterfaceC1568610qoS createGameBridgeDownloadHandler(Context context, InterfaceC19538311Pm interfaceC19538311Pm) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C19538511Po(context, interfaceC19538311Pm);
    }

    @JvmStatic
    public static final void init(Context context, InterfaceC19543311Rk controller) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(controller, "controller");
        C11XN.LIZ.getClass();
        if (!C11XN.LJ) {
            synchronized (C11XN.class) {
                if (!C11XN.LJ) {
                    C11XN.LIZ(context, controller);
                    C11XN.LJ = true;
                }
            }
        }
    }
}
