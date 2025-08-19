package com.bytedance.android.live.room.api.messagewindow.service;

import X.AbstractC1625090sHY;
import X.C06NX;
import X.C1616760s47;
import X.C1623590sF8;
import X.C1623620sFB;
import X.C1623890sFc;
import X.InterfaceC1623880sFb;
import X.InterfaceC1623900sFd;
import X.InterfaceC1623990sFm;
import X.InterfaceC1625120sHb;
import X.InterfaceC1625280sHr;
import X.InterfaceC1625470sIA;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import kotlin.jvm.JvmStatic;

@ServiceLookup("com.bytedance.android.live.messagewindow.service.PlatformCardService")
/* loaded from: classes27.dex */
public interface IPlatformCardService extends IService {
    public static final C1623890sFc Companion = C1623890sFc.LIZ;

    /* renamed from: com.bytedance.android.live.room.api.messagewindow.service.IPlatformCardService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static IPlatformCardService inst() {
            IPlatformCardService.Companion.getClass();
            return C1623890sFc.LIZ();
        }
    }

    InterfaceC1623900sFd cardMonitor();

    InterfaceC1625120sHb newCardAbilityImpl(AbstractC1625090sHY abstractC1625090sHY);

    C06NX newCardBuilder();

    InterfaceC1623990sFm newCardManager(InterfaceC1625280sHr interfaceC1625280sHr);

    InterfaceC1625470sIA newCardScheduler(InterfaceC1625280sHr interfaceC1625280sHr);

    InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> newRecordManager(C1616760s47<C1623590sF8> c1616760s47);
}
