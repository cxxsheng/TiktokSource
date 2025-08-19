package com.bytedance.android.livesdk.gamecp;

import X.C0CMG;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.service.gamecp.ILiveMultiLinkService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.utils.TimeUtils;
import io.reactivex.disposables.Disposable;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LiveMultiLinkService implements ILiveMultiLinkService {
    public final HashMap<String, AudioDeviceModule.AudioRenderSink> LIZ = new HashMap<>();

    @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveMultiLinkService
    public final boolean isAudioLinkType() {
        if (LIZ() == 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveMultiLinkService
    public final boolean isVideoOrAvatarLinkType() {
        int iLIZ = LIZ();
        if (iLIZ == 1 || iLIZ == 3) {
            return true;
        }
        return false;
    }

    public static int LIZ() {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        Collection onlineUserList;
        Object idString;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != null) {
            Iterator it = onlineUserList.iterator();
            while (true) {
                idString = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                IBaseUser user = ((ILinkPlayerInfoBridge) next).getUser();
                if (user != null) {
                    idString = user.getIdString();
                }
                if (Intrinsics.areEqual(idString, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
                    idString = next;
                    break;
                }
            }
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) idString;
            if (iLinkPlayerInfoBridge != null) {
                return iLinkPlayerInfoBridge.getLinkType();
            }
            return 0;
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveMultiLinkService
    public final void onAudioRelease(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        AudioDeviceModule.AudioRenderSink audioRenderSinkRemove = this.LIZ.remove(roomId);
        if (audioRenderSinkRemove != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("release renderSink ");
            sb.append(audioRenderSinkRemove);
            ALogger.i("LiveMultiLinkService", StringBuilderCache.release(sb));
            audioRenderSinkRemove.release();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveMultiLinkService
    public final Disposable onMultiLinkAudiencePreInitRtc(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C0CMG.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(block, (Function0<Unit>) 396), 173), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(128), 173));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // com.bytedance.android.livesdkapi.service.gamecp.ILiveMultiLinkService
    public final void onAudioData(String roomId, ByteBuffer byteBuffer, int i, int i2, int i3, boolean z) {
        AudioDeviceModule adm;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        AudioDeviceModule.AudioRenderSink audioRenderSinkCreateRenderSink = this.LIZ.get(roomId);
        if (audioRenderSinkCreateRenderSink == null) {
            LiveCore liveCore = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLiveCore(z);
            if (liveCore != null && (adm = liveCore.getADM()) != null && (audioRenderSinkCreateRenderSink = adm.createRenderSink()) != null) {
                audioRenderSinkCreateRenderSink.setQuirks(0L);
                this.LIZ.put(roomId, audioRenderSinkCreateRenderSink);
            } else {
                audioRenderSinkCreateRenderSink = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create renderSink ");
            sb.append(audioRenderSinkCreateRenderSink);
            ALogger.i("LiveMultiLinkService", StringBuilderCache.release(sb));
            if (audioRenderSinkCreateRenderSink == null) {
                return;
            }
        }
        audioRenderSinkCreateRenderSink.onData(byteBuffer, i, i2, i3, TimeUtils.nanoTime() / 1000000);
    }
}
