package com.bytedance.android.ec.adapter.impl.utils;

import X.C09S1;
import X.C09S5;
import X.C09S9;
import X.C09TE;
import X.C09TG;
import X.C09TI;
import X.C09TK;
import X.C09TM;
import X.C09TO;
import X.C09TQ;
import X.C09TS;
import X.C09UD;
import X.C09UI;
import X.C0A51;
import X.C0AEM;
import X.C21194417q7;
import X.C2421809Uf;
import X.C2493309j6;
import X.C2587109yE;
import X.C260180A1l;
import X.C262410AAa;
import X.C264340AHl;
import com.bytedance.android.ec.adapter.impl.message.LiveShoppingMessage;
import com.bytedance.android.livesdkapi.message.ExternalMessageInject;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class MessageUtil {
    public static final MessageUtil INSTANCE = new MessageUtil();

    @JvmStatic
    public static final void injectMessage() {
        HashMap map = new HashMap();
        map.put("WebcastLiveShoppingMessage", LiveShoppingMessage.class);
        map.put("WebcastLiveEcomGeneralMessage", C2493309j6.class);
        map.put("WebcastLiveEcomVirtualMessage", C2493309j6.class);
        ExternalMessageInject.LIZIZ().injectAllMessageClz(map);
        if (Intrinsics.areEqual("modelx", "modelx")) {
            C21194417q7.LJ.LIZIZ();
            C2587109yE.LJ.LIZIZ();
            C09TE.LJ.LIZIZ();
            C260180A1l.LJ.LIZIZ();
            C09S5.LJ.LIZIZ();
            C09UI.LJ.LIZIZ();
            C09TM.LJ.LIZIZ();
            C09TI.LJ.LIZIZ();
            C09TG.LJ.LIZIZ();
            C262410AAa.LJ.LIZIZ();
            C09S9.LJ.LIZIZ();
            C0AEM.LJ.LIZIZ();
            C09TS.LJ.LIZIZ();
            C09S1.LJ.LIZIZ();
            C2421809Uf.LJ.LIZIZ();
            C09TO.LJ.LIZIZ();
            C09TK.LJ.LIZIZ();
            C264340AHl.LJ.LIZIZ();
            C0A51.LJ.LIZIZ();
            C09TQ.LJ.LIZIZ();
        }
        C09UD.LJ.LIZIZ();
    }
}
