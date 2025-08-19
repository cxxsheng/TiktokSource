package com.bytedance.android.livesdk.chatroom;

import X.C04SD;
import X.C04ZT;
import X.C1409160mfH;
import X.C1756906nc;
import X.C18CK;
import X.C18CM;
import X.C18CQ;
import X.C18CU;
import X.C18CV;
import X.C2359291HGy;
import X.C271440Adf;
import X.C275410Ak4;
import X.C277190Amw;
import X.C282520AvX;
import X.C282550Ava;
import X.C282680Avn;
import X.C282750Avu;
import X.InterfaceC1753706n6;
import X.InterfaceC273900Ahd;
import X.InterfaceC282530AvY;
import X.InterfaceC282640Avj;
import X.InterfaceC927350a8A;
import android.os.Bundle;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment;
import com.bytedance.android.livesdk.chatroom.interact.AudiencePortraitInteractionFragment;
import com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.performance.event.EventType;
import com.bytedance.android.livesdkapi.distribution.LiveExternalType;
import com.bytedance.android.livesdkapi.service.ILiveAudienceSDKService;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class AudienceSDKServiceImpl implements ILiveAudienceSDKService {
    public AudienceSDKServiceImpl() {
        ServiceManager.registerService(ILiveAudienceSDKService.class, this);
    }

    private final void triggerEnterRoom() {
        C18CV.LIZIZ.start();
        ConcurrentHashMap<EventType<?>, CopyOnWriteArraySet<C18CM>> concurrentHashMap = C18CU.LIZ;
        C18CU.LIZ(C18CK.LIZLLL, null);
    }

    private final void gcInhibition() {
        Integer value = new SSettingKey<Integer>() { // from class: X.04VN
        }.getValue();
        if (C04SD.LIZ("gc_inhibit") && value.intValue() > 0) {
            boolean z = C18CQ.LIZ;
            Intrinsics.checkNotNull(value);
            C275410Ak4.LIZ(value.intValue());
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveAudienceSDKService
    public List<Class<?>> needPreLoadingClasses() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C271440Adf.class, LivePlayFragment.class, AbsInteractionFragment.class, AbsAudienceInteractionFragment.class, AudiencePortraitInteractionFragment.class});
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveAudienceSDKService
    public InterfaceC273900Ahd createLivePlayFragment(Bundle bundle) {
        return new C277190Amw();
    }

    private final void logEnterVS(Bundle bundle) {
        HashMap map = new HashMap();
        if (bundle != null) {
            String string = bundle.getString("enter_from_merge", "");
            String string2 = bundle.getString("enter_method", "");
            map.put("enter_from_merge", string);
            map.put("enter_method", string2);
        }
        C2359291HGy.LIZLLL().sendLog("live_enter_vs_video_play_room", map, null);
    }

    private final InterfaceC282640Avj createInstance(long j, Bundle bundle) {
        if (C1409160mfH.LIZIZ()) {
            return C04ZT.uV(j, bundle);
        }
        return C271440Adf.XV(j, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveAudienceSDKService
    public InterfaceC927350a8A createLiveDistributionController(boolean z, C282550Ava initParams) {
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        if (initParams.LIZIZ == LiveExternalType.Single && z) {
            return new C282680Avn(initParams);
        }
        return new C282750Avu(initParams);
    }

    @Override // com.bytedance.android.livesdkapi.service.ILiveAudienceSDKService
    public InterfaceC282640Avj createLiveRoomFragment(long j, Bundle bundle) {
        Integer numValueOf;
        triggerEnterRoom();
        gcInhibition();
        InterfaceC282530AvY interfaceC282530AvYLIZ = null;
        if (bundle != null && (numValueOf = Integer.valueOf(bundle.getInt("live.intent.extra.ITEM_TYPE", 1))) != null) {
            if (numValueOf.intValue() == 16) {
                logEnterVS(bundle);
                return createInstance(j, bundle);
            }
            if (numValueOf.intValue() == 25) {
                InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
                if (interfaceC1753706n6LIZJ != null) {
                    interfaceC282530AvYLIZ = interfaceC1753706n6LIZJ.LIZ(j, bundle);
                }
                C282520AvX c282520AvX = new C282520AvX();
                c282520AvX.c = interfaceC282530AvYLIZ;
                return c282520AvX;
            }
        }
        return createInstance(j, bundle);
    }
}
