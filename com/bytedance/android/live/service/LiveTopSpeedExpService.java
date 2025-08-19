package com.bytedance.android.live.service;

import X.C1621020sAz;
import X.C1621250sBM;
import X.InterfaceC1611180rv7;
import X.InterfaceC1620800sAd;
import com.bytedance.android.live.TopSpeedPushHelper;
import com.bytedance.android.live.room.api.experience.service.ILiveTopSpeedExpService;
import com.bytedance.android.live.room.api.playopt.topspeed.TopSpeedModeManager;
import com.bytedance.android.live.room.api.playopt.topspeed.TopSpeedModeUtils;
import com.bytedance.android.live.room.api.playopt.topspeed.base.LivePrefStatus;
import com.bytedance.android.live.room.api.playopt.topspeed.base.LiveRiskStatus;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes27.dex */
public class LiveTopSpeedExpService implements ILiveTopSpeedExpService {
    public LiveTopSpeedExpService() {
        ServiceManager.registerService(ILiveTopSpeedExpService.class, this);
    }

    @Override // com.bytedance.android.live.room.api.experience.service.ILiveTopSpeedExpService
    public void showExpOptDialog() {
        RxBus.LIZJ().LIZ(new C1621020sAz());
    }

    @Override // com.bytedance.android.live.room.api.experience.service.ILiveTopSpeedExpService
    public void showTopSpeedGuideDialog() {
        RxBus.LIZJ().LIZ(new Object() { // from class: X.06tU
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.room.api.experience.service.ILiveTopSpeedExpService
    public boolean isDegradingForScene(InterfaceC1611180rv7 scene) {
        String strRelease;
        Intrinsics.checkNotNullParameter(scene, "scene");
        TopSpeedModeManager topSpeedModeManager = TopSpeedModeManager.LJIIIZ;
        topSpeedModeManager.getClass();
        if (topSpeedModeManager.LIZJ == 0 || ((Boolean) C1621250sBM.LJI.c).booleanValue()) {
            return false;
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) scene.getKey(), (CharSequence) "live_resource_", false, 2, (Object) null)) {
            strRelease = scene.getKey();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live_resource_");
            sb.append(scene.getKey());
            strRelease = StringBuilderCache.release(sb);
        }
        return topSpeedModeManager.LIZIZ.contains(strRelease);
    }

    @Override // com.bytedance.android.live.room.api.experience.service.ILiveTopSpeedExpService
    public void registerExpBizListener(InterfaceC1611180rv7 scene, InterfaceC1620800sAd listener) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(listener, "listener");
        TopSpeedModeManager topSpeedModeManager = TopSpeedModeManager.LJIIIZ;
        TopSpeedModeManager.LJIIIZ.LIZJ(scene, listener);
    }

    @Override // com.bytedance.android.live.room.api.experience.service.ILiveTopSpeedExpService
    public void unregisterExpBizListener(InterfaceC1611180rv7 scene, InterfaceC1620800sAd listener) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(listener, "listener");
        TopSpeedModeManager topSpeedModeManager = TopSpeedModeManager.LJIIIZ;
        TopSpeedModeManager.LJIIIZ.LIZJ(scene, listener);
    }

    @Override // com.bytedance.android.live.room.api.experience.service.ILiveTopSpeedExpService
    public void showTopSpeedPush(int i, int i2) {
        if (i == LivePrefStatus.PREF_NORMAL.getCode() && i2 == LiveRiskStatus.HIGH_RISK.getCode() && !TopSpeedModeUtils.LIZLLL().LIZLLL()) {
            TopSpeedPushHelper.LJ();
        } else if (i == LivePrefStatus.PREF_MEDIUM.getCode()) {
            TopSpeedPushHelper.LIZLLL();
        } else {
            if (i != LivePrefStatus.PREF_SERIOUS.getCode()) {
                return;
            }
            TopSpeedPushHelper.LIZJ();
        }
    }
}
