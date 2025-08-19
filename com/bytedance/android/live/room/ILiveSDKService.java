package com.bytedance.android.live.room;

import X.C0Q7I;
import X.C1417100ms5;
import X.InterfaceC1417500msj;
import X.InterfaceC1439630nSQ;
import X.InterfaceC1451840nm7;
import X.InterfaceC1451860nm9;
import X.InterfaceC1451870nmA;
import X.InterfaceC1451880nmB;
import X.InterfaceC1454110npm;
import X.InterfaceC1480980oX7;
import X.InterfaceC442770HHs;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;

@ServiceLookup("com.bytedance.android.livesdk.module.LiveSDKService")
/* loaded from: classes25.dex */
public interface ILiveSDKService extends IService, IMiddlewareLiveSDKService {
    @Override // com.bytedance.android.live.room.IMiddlewareLiveSDKService
    C0Q7I createImagePicker(Activity activity, Fragment fragment, String str, int i, int i2, int i3, int i4, InterfaceC1480980oX7 interfaceC1480980oX7, IEntranceContext iEntranceContext, String str2);

    InterfaceC1454110npm createLiveBroadcastEndFragment();

    InterfaceC442770HHs dnsOptimizer();

    @Override // com.bytedance.android.live.room.IMiddlewareLiveSDKService
    /* bridge */ /* synthetic */ InterfaceC1451840nm7 getLottiePlayService();

    @Override // com.bytedance.android.live.room.IMiddlewareLiveSDKService
    InterfaceC1451880nmB getLottiePlayService();

    IMessageManager getMessageManager(long j, boolean z, Context context);

    InterfaceC1451870nmA getXTSDKService();

    void handleRealNameConflict(Activity activity, int i, C1417100ms5 c1417100ms5, Bundle bundle);

    @Override // com.bytedance.android.live.room.IMiddlewareLiveSDKService
    void handleRealNameConflict(Activity activity, int i, C1417100ms5 c1417100ms5, Bundle bundle, String str, InterfaceC1417500msj interfaceC1417500msj);

    void handleRealNameConflictWithoutDialog(Activity activity, int i, C1417100ms5 c1417100ms5, Bundle bundle);

    void handleRealNameConflictWithoutDialog(Activity activity, int i, C1417100ms5 c1417100ms5, Bundle bundle, InterfaceC1417500msj interfaceC1417500msj);

    InterfaceC1439630nSQ hostStickerViewService();

    InterfaceC1451860nm9 liveCommerceService();
}
