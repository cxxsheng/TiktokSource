package com.bytedance.android.live.profit.dress;

import X.C0PWU;
import X.InterfaceC21096517aK;
import X.InterfaceC670420QBh;

/* loaded from: classes39.dex */
public interface IDressService extends InterfaceC670420QBh {
    /* synthetic */ void clearDressCache();

    /* synthetic */ void fetchAllDress(String str);

    /* synthetic */ void fetchDressById(String str, String str2, InterfaceC21096517aK interfaceC21096517aK);

    @Override // X.InterfaceC670420QBh
    /* synthetic */ <T extends C0PWU> T getDressData(String str, int i, long j, String str2, InterfaceC21096517aK interfaceC21096517aK);

    @Override // X.InterfaceC670420QBh
    /* synthetic */ <T extends C0PWU> T getDressData(String str, int i, String str2);

    /* synthetic */ <T extends C0PWU> T getDressData(String str, int i, String str2, String str3, InterfaceC21096517aK interfaceC21096517aK);

    IDressModel getDressModel(String str, int i, String str2);

    IDressModelWrapper getDressModelRaw(String str, int i, String str2);

    /* synthetic */ void onRoomChanged(String str);
}
