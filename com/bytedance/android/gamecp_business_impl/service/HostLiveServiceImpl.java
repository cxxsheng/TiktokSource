package com.bytedance.android.gamecp_business_impl.service;

import X.C0PKS;
import X.C11NP;
import X.C1460600o0F;
import X.C1460990o0s;
import X.C19534511Oa;
import X.C19609411h3;
import X.C19715511yA;
import X.C19775212Ip;
import X.C19775312Iq;
import X.C19775412Ir;
import X.C2399611Ipw;
import X.C264870AJm;
import X.C468020IGv;
import X.C920130ZwW;
import X.C937420aOP;
import X.InterfaceC1236290iAS;
import X.InterfaceC1415550mpa;
import X.InterfaceC1460490o04;
import X.InterfaceC19775612It;
import Y.AConsumerS126S0100000_39;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.business.download.GameCenterStrategy$doSubscribe$1;
import com.bytedance.android.gamecp.host_api.im.IMMessageListener;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.service.IHostLiveService;
import com.bytedance.android.gamecp.host_api.service.ILiveCloudGameTraceMonitor;
import com.bytedance.android.gamecp.host_api.service.ILiveGameTraceMonitor;
import com.bytedance.android.gamecp.host_api.service.depend.GameDownloadInfo;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveImService;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveMonitorService;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveMultiLinkService;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveRoomLandScapeService;
import com.bytedance.android.gamecp_business_impl.service.depend.LiveFloatViewService;
import com.bytedance.android.gamecp_business_impl.service.trace.GameTraceMonitorProxy;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveInnerService;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live_ad.ILiveAdOuterService;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.live_ad.game_promote.LiveAdGameDownloader;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class HostLiveServiceImpl implements IHostLiveService {
    public C19534511Oa a;
    public LiveFloatViewService b;
    public C19775312Iq c;
    public C1460990o0s d;
    public C1460600o0F e;
    public C19775412Ir f;
    public C19775212Ip g;
    public final HashMap<String, Room> h = new HashMap<>();
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(164));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 169));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(131));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 167));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5527m = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 168));

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final boolean isPreviewMergeInteract() {
        return C920130ZwW.LIZ;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final ILiveCloudGameTraceMonitor getCloudGameTraceMonitor() {
        return new ILiveCloudGameTraceMonitor() { // from class: X.12Iv
            public InterfaceC19776012Ix LIZ;

            @Override // com.bytedance.android.gamecp.host_api.service.ILiveCloudGameTraceMonitor
            public final void reportTraceEvent(String businessType, String eventType, String step, String str, String str2, Map<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
                com.bytedance.android.livesdkapi.livetrace.ILiveCloudGameTraceMonitor iLiveCloudGameTraceMonitor;
                C19775912Iw cloudGameTraceMonitor;
                Intrinsics.checkNotNullParameter(businessType, "businessType");
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                Intrinsics.checkNotNullParameter(step, "step");
                if (this.LIZ == null) {
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null) {
                        cloudGameTraceMonitor = iLiveOuterServiceLLLLLLIL.getCloudGameTraceMonitor();
                    } else {
                        cloudGameTraceMonitor = null;
                    }
                    this.LIZ = cloudGameTraceMonitor;
                }
                InterfaceC19776012Ix interfaceC19776012Ix = this.LIZ;
                if (interfaceC19776012Ix != null && (iLiveCloudGameTraceMonitor = ((C19775912Iw) interfaceC19776012Ix).LIZ) != null) {
                    iLiveCloudGameTraceMonitor.reportTraceEvent(businessType, eventType, step, str, str2, map, jSONObject, jSONObject2, jSONObject3);
                }
            }
        };
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final ILiveGameTraceMonitor getGameTraceMonitor() {
        return new GameTraceMonitorProxy();
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final boolean LIZIZ() {
        return LiveOuterService.LLLLLLIL().LIZIZ();
    }

    public final boolean LJI() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    public final IGamecpDependService LJIIIZ() {
        return (IGamecpDependService) this.l.getValue();
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final void gamePrivacyMonitorEnsureRelease() {
        IGamecpDependService iGamecpDependServiceLJIIIZ = LJIIIZ();
        if (iGamecpDependServiceLJIIIZ != null) {
            iGamecpDependServiceLJIIIZ.gamePrivacyMonitorEnsureRelease();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0o0s] */
    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final ILiveImService getImService() {
        if (this.d == null) {
            this.d = new ILiveImService() { // from class: X.0o0s
                public final HashMap<IMMessageListener, OnMessageListener> LIZ = new HashMap<>();

                @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveImService
                public final void removeMessageListener(long j, IMMessageListener listener) {
                    InterfaceC1460980o0r liveIMService;
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    OnMessageListener onMessageListener = this.LIZ.get(listener);
                    if (onMessageListener == null) {
                        return;
                    }
                    IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                    if (iGamecpDependServiceGamecpDependService != null && (liveIMService = iGamecpDependServiceGamecpDependService.getLiveIMService()) != null) {
                        liveIMService.LIZIZ(j, onMessageListener);
                    }
                    this.LIZ.remove(listener);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v0, types: [X.0o0t, java.lang.Object] */
                @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveImService
                public final void addMessageListener(long j, final String type, final IMMessageListener listener) {
                    InterfaceC1460980o0r liveIMService;
                    Intrinsics.checkNotNullParameter(type, "type");
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    ?? r1 = new OnMessageListener() { // from class: X.0o0t
                        @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                        public final void onMessage(IMessage iMessage) {
                            IMMessageListener iMMessageListener = listener;
                            String str = type;
                            String json = GsonProtectorUtils.toJson(C09E0.LIZ(), iMessage);
                            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                            iMMessageListener.onMessage(str, json);
                        }
                    };
                    this.LIZ.put(listener, r1);
                    IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                    if (iGamecpDependServiceGamecpDependService != null && (liveIMService = iGamecpDependServiceGamecpDependService.getLiveIMService()) != 0) {
                        liveIMService.LIZ(j, type, r1);
                    }
                }
            };
        }
        return this.d;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final ILiveFloatViewService getLiveFloatViewService() {
        if (this.b == null) {
            this.b = new LiveFloatViewService();
        }
        return this.b;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0o0F] */
    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final C0PKS getLiveMiniGamePlayService() {
        if (this.e == null) {
            this.e = new C0PKS() { // from class: X.0o0F
                @Override // X.C0PKS
                public final void LIZIZ(String schema) {
                    InterfaceC1095690eVg liveMiniGamePlayService;
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                    if (iGamecpDependServiceGamecpDependService != null && (liveMiniGamePlayService = iGamecpDependServiceGamecpDependService.getLiveMiniGamePlayService()) != null) {
                        liveMiniGamePlayService.LIZIZ(schema);
                    }
                }

                @Override // X.C0PKS
                public final void LIZ(String schema, Map<String, ? extends Object> startParmaMap) {
                    InterfaceC1095690eVg liveMiniGamePlayService;
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    Intrinsics.checkNotNullParameter(startParmaMap, "startParmaMap");
                    IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                    if (iGamecpDependServiceGamecpDependService != null && (liveMiniGamePlayService = iGamecpDependServiceGamecpDependService.getLiveMiniGamePlayService()) != null) {
                        liveMiniGamePlayService.LIZ(schema, startParmaMap);
                    }
                }
            };
        }
        return this.e;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.12Ir] */
    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final ILiveMonitorService getLiveMonitorService() {
        if (this.f == null) {
            this.f = new ILiveMonitorService() { // from class: X.12Ir
                @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveMonitorService
                public final Double getCpuRate() {
                    com.bytedance.android.livesdkapi.service.gamecp.ILiveMonitorService liveMonitorService;
                    IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                    if (iGamecpDependServiceGamecpDependService != null && (liveMonitorService = iGamecpDependServiceGamecpDependService.getLiveMonitorService()) != null) {
                        return liveMonitorService.getCpuRate();
                    }
                    return null;
                }

                @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveMonitorService
                public final Double getGpuUsed() {
                    com.bytedance.android.livesdkapi.service.gamecp.ILiveMonitorService liveMonitorService;
                    IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                    if (iGamecpDependServiceGamecpDependService != null && (liveMonitorService = iGamecpDependServiceGamecpDependService.getLiveMonitorService()) != null) {
                        return liveMonitorService.getGpuUsed();
                    }
                    return null;
                }

                @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveMonitorService
                public final Float getTemperature() {
                    com.bytedance.android.livesdkapi.service.gamecp.ILiveMonitorService liveMonitorService;
                    IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                    if (iGamecpDependServiceGamecpDependService != null && (liveMonitorService = iGamecpDependServiceGamecpDependService.getLiveMonitorService()) != null) {
                        return liveMonitorService.getTemperature();
                    }
                    return null;
                }

                @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveMonitorService
                public final void onModuleStop(String name) {
                    com.bytedance.android.livesdkapi.service.gamecp.ILiveMonitorService liveMonitorService;
                    Intrinsics.checkNotNullParameter(name, "name");
                    IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                    if (iGamecpDependServiceGamecpDependService != null && (liveMonitorService = iGamecpDependServiceGamecpDependService.getLiveMonitorService()) != null) {
                        liveMonitorService.onModuleStop(name);
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveMonitorService
                public final void onModuleStart(String name, Map<String, String> extra) {
                    com.bytedance.android.livesdkapi.service.gamecp.ILiveMonitorService liveMonitorService;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                    if (iGamecpDependServiceGamecpDependService != null && (liveMonitorService = iGamecpDependServiceGamecpDependService.getLiveMonitorService()) != null) {
                        liveMonitorService.onModuleStart(name, extra);
                    }
                }
            };
        }
        return this.f;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.12Ip] */
    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final ILiveMultiLinkService getLiveMultiLinkService() {
        if (this.g == null) {
            this.g = new ILiveMultiLinkService() { // from class: X.12Ip
                @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveMultiLinkService
                public final boolean isAudienceLinkEngineOn() {
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.isAudienceLinkEngineOn()) {
                        return true;
                    }
                    return false;
                }

                @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveMultiLinkService
                public final Boolean isAudioLinkType() {
                    com.bytedance.android.livesdkapi.service.gamecp.ILiveMultiLinkService liveMultiLinkService;
                    IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                    if (iGamecpDependServiceGamecpDependService != null && (liveMultiLinkService = iGamecpDependServiceGamecpDependService.getLiveMultiLinkService()) != null) {
                        return Boolean.valueOf(liveMultiLinkService.isAudioLinkType());
                    }
                    return null;
                }

                @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveMultiLinkService
                public final Boolean isVideoOrAvatarLinkType() {
                    com.bytedance.android.livesdkapi.service.gamecp.ILiveMultiLinkService liveMultiLinkService;
                    IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                    if (iGamecpDependServiceGamecpDependService != null && (liveMultiLinkService = iGamecpDependServiceGamecpDependService.getLiveMultiLinkService()) != null) {
                        return Boolean.valueOf(liveMultiLinkService.isVideoOrAvatarLinkType());
                    }
                    return null;
                }

                @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveMultiLinkService
                public final void onAudioRelease(String roomId) {
                    com.bytedance.android.livesdkapi.service.gamecp.ILiveMultiLinkService liveMultiLinkService;
                    Intrinsics.checkNotNullParameter(roomId, "roomId");
                    IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                    if (iGamecpDependServiceGamecpDependService != null && (liveMultiLinkService = iGamecpDependServiceGamecpDependService.getLiveMultiLinkService()) != null) {
                        liveMultiLinkService.onAudioRelease(roomId);
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveMultiLinkService
                public final Disposable onMultiLinkAudiencePreInitRtc(Function0<Unit> block) {
                    com.bytedance.android.livesdkapi.service.gamecp.ILiveMultiLinkService liveMultiLinkService;
                    Intrinsics.checkNotNullParameter(block, "block");
                    IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                    if (iGamecpDependServiceGamecpDependService != null && (liveMultiLinkService = iGamecpDependServiceGamecpDependService.getLiveMultiLinkService()) != null) {
                        return liveMultiLinkService.onMultiLinkAudiencePreInitRtc(block);
                    }
                    return null;
                }

                @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveMultiLinkService
                public final void onAudioData(String roomId, ByteBuffer byteBuffer, int i, int i2, int i3, boolean z) {
                    com.bytedance.android.livesdkapi.service.gamecp.ILiveMultiLinkService liveMultiLinkService;
                    Intrinsics.checkNotNullParameter(roomId, "roomId");
                    IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                    if (iGamecpDependServiceGamecpDependService != null && (liveMultiLinkService = iGamecpDependServiceGamecpDependService.getLiveMultiLinkService()) != null) {
                        liveMultiLinkService.onAudioData(roomId, byteBuffer, i, i2, i3, z);
                    }
                }
            };
        }
        return this.g;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.12Iq] */
    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final ILiveRoomLandScapeService getLiveRoomLandScapeService() {
        if (this.c == null) {
            this.c = new ILiveRoomLandScapeService() { // from class: X.12Iq
                @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveRoomLandScapeService
                public final void dismissDialog(String key) {
                    com.bytedance.android.livesdkapi.service.gamecp.ILiveRoomLandScapeService liveRoomLandScapeService;
                    Intrinsics.checkNotNullParameter(key, "key");
                    IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                    if (iGamecpDependServiceGamecpDependService != null && (liveRoomLandScapeService = iGamecpDependServiceGamecpDependService.getLiveRoomLandScapeService()) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("gamecp_");
                        sb.append(key);
                        liveRoomLandScapeService.dismissDialog(StringBuilderCache.release(sb));
                    }
                }

                @Override // com.bytedance.android.gamecp.host_api.service.depend.ILiveRoomLandScapeService
                public final void showDialog(String key, DialogFragment dialogFragment, Integer num) {
                    com.bytedance.android.livesdkapi.service.gamecp.ILiveRoomLandScapeService liveRoomLandScapeService;
                    Intrinsics.checkNotNullParameter(key, "key");
                    IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
                    if (iGamecpDependServiceGamecpDependService != null && (liveRoomLandScapeService = iGamecpDependServiceGamecpDependService.getLiveRoomLandScapeService()) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("gamecp_");
                        sb.append(key);
                        liveRoomLandScapeService.showDialog(StringBuilderCache.release(sb), dialogFragment, num);
                    }
                }
            };
        }
        return this.c;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.11Oa] */
    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final C11NP LJIIIIZZ() {
        if (this.a == null) {
            this.a = new C11NP() { // from class: X.11Oa
                @Override // X.C11NP
                public final void LIZIZ(Function1<Object, Unit> function1, Function2<Object, ? super String, Unit> function2) {
                    LiveAdGameDownloader liveAdGameDownloaderLJIIIIZZ;
                    ILiveAdOuterService iLiveAdOuterServiceLJIIL = LiveAdOuterService.LJIIL();
                    if (iLiveAdOuterServiceLJIIL != null && (liveAdGameDownloaderLJIIIIZZ = iLiveAdOuterServiceLJIIL.LJIIIIZZ()) != null) {
                        liveAdGameDownloaderLJIIIIZZ.LJIIIIZZ = function1;
                        liveAdGameDownloaderLJIIIIZZ.LJIIIZ = function2;
                    }
                }

                @Override // X.C11NP
                public final void action(Context context, JSONObject params, JSONObject extra) {
                    LiveAdGameDownloader liveAdGameDownloaderLJIIIIZZ;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    ILiveAdOuterService iLiveAdOuterServiceLJIIL = LiveAdOuterService.LJIIL();
                    if (iLiveAdOuterServiceLJIIL != null && (liveAdGameDownloaderLJIIIIZZ = iLiveAdOuterServiceLJIIL.LJIIIIZZ()) != null) {
                        liveAdGameDownloaderLJIIIIZZ.LIZ(context, params, extra);
                    }
                }

                @Override // X.C11NP
                public final void cancelDownload(Context context, JSONObject params, JSONObject extra) {
                    LiveAdGameDownloader liveAdGameDownloaderLJIIIIZZ;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    ILiveAdOuterService iLiveAdOuterServiceLJIIL = LiveAdOuterService.LJIIL();
                    if (iLiveAdOuterServiceLJIIL != null && (liveAdGameDownloaderLJIIIIZZ = iLiveAdOuterServiceLJIIL.LJIIIIZZ()) != null) {
                        liveAdGameDownloaderLJIIIIZZ.LIZIZ(context, params, extra);
                    }
                }

                @Override // X.C11NP
                public final void unSubscribe(Context context, JSONObject params, JSONObject extra) {
                    LiveAdGameDownloader liveAdGameDownloaderLJIIIIZZ;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    ILiveAdOuterService iLiveAdOuterServiceLJIIL = LiveAdOuterService.LJIIL();
                    if (iLiveAdOuterServiceLJIIL != null && (liveAdGameDownloaderLJIIIIZZ = iLiveAdOuterServiceLJIIL.LJIIIIZZ()) != null) {
                        liveAdGameDownloaderLJIIIIZZ.LJI(context, params, extra);
                    }
                }

                @Override // X.C11NP
                public final void LIZ(Context context, JSONObject params, JSONObject extra, final GameCenterStrategy$doSubscribe$1 gameCenterStrategy$doSubscribe$1) {
                    LiveAdGameDownloader liveAdGameDownloaderLJIIIIZZ;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    ILiveAdOuterService iLiveAdOuterServiceLJIIL = LiveAdOuterService.LJIIL();
                    if (iLiveAdOuterServiceLJIIL != null && (liveAdGameDownloaderLJIIIIZZ = iLiveAdOuterServiceLJIIL.LJIIIIZZ()) != null) {
                        liveAdGameDownloaderLJIIIIZZ.LJFF(context, params, extra, new C11PG() { // from class: X.11QY
                            @Override // X.C11PG
                            public final void LIZ(C11QX gameDownloadInfo) {
                                Intrinsics.checkNotNullParameter(gameDownloadInfo, "gameDownloadInfo");
                                GameDownloadInfo gameDownloadInfo2 = new GameDownloadInfo(0, -1L, -1L, -1L, -1L, null, 0, false, null, null, -1L, "", 0, 0, null);
                                gameDownloadInfo2.setCurrentBytes(gameDownloadInfo.LIZJ);
                                gameDownloadInfo2.setEnableFeature(gameDownloadInfo.LJIIJ);
                                gameDownloadInfo2.setFailStatus(gameDownloadInfo.LJI);
                                gameDownloadInfo2.setFileName(gameDownloadInfo.LJFF);
                                gameDownloadInfo2.setOnlyWifi(gameDownloadInfo.LJII);
                                gameDownloadInfo2.setReserveInfo(gameDownloadInfo.LJIIIZ);
                                gameDownloadInfo2.setStatus(gameDownloadInfo.LIZ);
                                gameDownloadInfo2.setTotalBytes(gameDownloadInfo.LIZIZ);
                                gameDownloadInfo2.setRealCurrentBytes(gameDownloadInfo.LIZLLL);
                                gameDownloadInfo2.setDownloadTime(gameDownloadInfo.LJ);
                                gameDownloadInfo2.setRealPercent(gameDownloadInfo.LJIIIIZZ);
                                C11NO c11no = gameCenterStrategy$doSubscribe$1;
                                if (c11no != null) {
                                    c11no.LIZ(gameDownloadInfo2);
                                }
                            }
                        });
                    }
                }
            };
        }
        C19534511Oa c19534511Oa = this.a;
        Intrinsics.checkNotNull(c19534511Oa);
        return c19534511Oa;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final Class LJLJLJ() {
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.LLJJJ() != null) {
            return ((ILiveInnerService) C937420aOP.LIZIZ(ILiveInnerService.class)).getHostActivity(35);
        }
        return null;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final String getGamePromoteSceneSub() {
        String gamePromoteSceneSub;
        IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService != null && (gamePromoteSceneSub = iGamecpDependServiceGamecpDependService.getGamePromoteSceneSub()) != null) {
            return gamePromoteSceneSub;
        }
        return "";
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final String getLiveSdkVersion() {
        if (LJI()) {
            return String.valueOf(C468020IGv.LIZ);
        }
        IGamecpDependService iGamecpDependServiceLJIIIZ = LJIIIZ();
        if (iGamecpDependServiceLJIIIZ != null) {
            return iGamecpDependServiceLJIIIZ.getLiveSdkVersion();
        }
        return "";
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final Map<String, Object> getLiveSettingMap() {
        Map<String, Object> liveSettingMap;
        IGamecpDependService iGamecpDependServiceLJIIIZ = LJIIIZ();
        if (iGamecpDependServiceLJIIIZ == null || (liveSettingMap = iGamecpDependServiceLJIIIZ.getLiveSettingMap()) == null) {
            return new LinkedHashMap();
        }
        return liveSettingMap;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final String getLiveTypeForH5() {
        String liveTypeForH5;
        IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService != null && (liveTypeForH5 = iGamecpDependServiceGamecpDependService.getLiveTypeForH5()) != null) {
            return liveTypeForH5;
        }
        return "screen_record";
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final long getStartRoomTime() {
        IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService != null) {
            return iGamecpDependServiceGamecpDependService.getStartRoomTime();
        }
        return -1L;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final boolean hasFullWatchRight() {
        IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService != null) {
            return iGamecpDependServiceGamecpDependService.hasFullWatchRight();
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final boolean isNewLandscape() {
        IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService != null) {
            return iGamecpDependServiceGamecpDependService.isNewLandscape();
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final void muteLivePlayerClient() {
        IGamecpDependService iGamecpDependServiceLJIIIZ;
        if (LJI()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null) {
                iGamecpDependServiceLJIIIZ = iLiveLLLFF.gamecpDependService();
            } else {
                return;
            }
        } else {
            iGamecpDependServiceLJIIIZ = LJIIIZ();
        }
        if (iGamecpDependServiceLJIIIZ != null) {
            iGamecpDependServiceLJIIIZ.muteLivePlayerClient();
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final void pauseLive() {
        IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService != null) {
            iGamecpDependServiceGamecpDependService.pauseLive();
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final void unMuteLivePlayerClient() {
        IGamecpDependService iGamecpDependServiceLJIIIZ;
        if (LJI()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null) {
                iGamecpDependServiceLJIIIZ = iLiveLLLFF.gamecpDependService();
            } else {
                return;
            }
        } else {
            iGamecpDependServiceLJIIIZ = LJIIIZ();
        }
        if (iGamecpDependServiceLJIIIZ != null) {
            iGamecpDependServiceLJIIIZ.unMuteLivePlayerClient();
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final int getCurrentScene() {
        IGamecpDependService iGamecpDependServiceLJIIIZ;
        if (LJI()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null) {
                iGamecpDependServiceLJIIIZ = iLiveLLLFF.gamecpDependService();
            } else {
                return 0;
            }
        } else {
            iGamecpDependServiceLJIIIZ = LJIIIZ();
        }
        if (iGamecpDependServiceLJIIIZ != null) {
            return iGamecpDependServiceLJIIIZ.getCurrentScene();
        }
        return 0;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final String getEventLiveType() {
        IGamecpDependService iGamecpDependServiceLJIIIZ;
        String eventLiveType;
        if (LJI()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null) {
                iGamecpDependServiceLJIIIZ = iLiveLLLFF.gamecpDependService();
            }
            return "";
        }
        iGamecpDependServiceLJIIIZ = LJIIIZ();
        if (iGamecpDependServiceLJIIIZ == null || (eventLiveType = iGamecpDependServiceLJIIIZ.getEventLiveType()) == null) {
            return "";
        }
        return eventLiveType;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final String getIfClearModeValueWithClick() {
        IGamecpDependService iGamecpDependServiceLJIIIZ;
        String ifClearModeValueWithClick;
        if (LJI()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null) {
                iGamecpDependServiceLJIIIZ = iLiveLLLFF.gamecpDependService();
            }
            return "";
        }
        iGamecpDependServiceLJIIIZ = LJIIIZ();
        if (iGamecpDependServiceLJIIIZ == null || (ifClearModeValueWithClick = iGamecpDependServiceLJIIIZ.getIfClearModeValueWithClick()) == null) {
            return "";
        }
        return ifClearModeValueWithClick;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final String getIfClearModeValueWithIntroCardShow() {
        IGamecpDependService iGamecpDependServiceLJIIIZ;
        String ifClearModeValueWithIntroCardShow;
        if (LJI()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null) {
                iGamecpDependServiceLJIIIZ = iLiveLLLFF.gamecpDependService();
            }
            return "";
        }
        iGamecpDependServiceLJIIIZ = LJIIIZ();
        if (iGamecpDependServiceLJIIIZ == null || (ifClearModeValueWithIntroCardShow = iGamecpDependServiceLJIIIZ.getIfClearModeValueWithIntroCardShow()) == null) {
            return "";
        }
        return ifClearModeValueWithIntroCardShow;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final String getPreviewEventLiveType() {
        IGamecpDependService iGamecpDependServiceLJIIIZ;
        String previewEventLiveType;
        if (LJI()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null) {
                iGamecpDependServiceLJIIIZ = iLiveLLLFF.gamecpDependService();
            }
            return "";
        }
        iGamecpDependServiceLJIIIZ = LJIIIZ();
        if (iGamecpDependServiceLJIIIZ == null || (previewEventLiveType = iGamecpDependServiceLJIIIZ.getPreviewEventLiveType()) == null) {
            return "";
        }
        return previewEventLiveType;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final boolean isAnchor() {
        IGamecpDependService iGamecpDependServiceLJIIIZ;
        if (LJI()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null) {
                iGamecpDependServiceLJIIIZ = iLiveLLLFF.gamecpDependService();
            } else {
                return false;
            }
        } else {
            iGamecpDependServiceLJIIIZ = LJIIIZ();
        }
        if (iGamecpDependServiceLJIIIZ != null) {
            return iGamecpDependServiceLJIIIZ.isAnchor();
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final boolean isEqualOnVoice() {
        IGamecpDependService iGamecpDependServiceLJIIIZ;
        if (LJI()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null) {
                iGamecpDependServiceLJIIIZ = iLiveLLLFF.gamecpDependService();
            } else {
                return false;
            }
        } else {
            iGamecpDependServiceLJIIIZ = LJIIIZ();
        }
        if (iGamecpDependServiceLJIIIZ != null) {
            return iGamecpDependServiceLJIIIZ.isEqualOnVoice();
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final boolean isLivePlayerClientMute() {
        IGamecpDependService iGamecpDependServiceLJIIIZ;
        if (LJI()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null) {
                iGamecpDependServiceLJIIIZ = iLiveLLLFF.gamecpDependService();
            } else {
                return false;
            }
        } else {
            iGamecpDependServiceLJIIIZ = LJIIIZ();
        }
        if (iGamecpDependServiceLJIIIZ != null) {
            return iGamecpDependServiceLJIIIZ.isLivePlayerClientMute();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e5  */
    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.gamecp.host_api.model.Room LIZJ() {
        /*
            r7 = this;
            boolean r0 = r7.LJI()
            r5 = 0
            if (r0 == 0) goto Lda
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            com.ss.android.ugc.aweme.live.ILive r0 = r0.LLLFF()
            if (r0 == 0) goto Ld7
            com.bytedance.android.livesdkapi.depend.live.ILiveRoomService r0 = r0.roomService()
        L15:
            if (r0 == 0) goto Ld7
            com.bytedance.android.livesdkapi.depend.model.live.Room r2 = r0.getCurrentRoomFromRoomContext()
            if (r2 != 0) goto L23
            if (r0 == 0) goto Ld7
            com.bytedance.android.livesdkapi.depend.model.live.Room r2 = r0.getCurrentRoom()
        L23:
            kotlin.Lazy r0 = r7.j
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Le5
            if (r2 == 0) goto Le4
            long r0 = r2.getId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r3 = r0.toString()
            if (r3 == 0) goto Le4
            java.util.HashMap<java.lang.String, com.bytedance.android.gamecp.host_api.model.Room> r0 = r7.h
            boolean r0 = r0.containsKey(r3)
            if (r0 != 0) goto L52
            java.util.HashMap<java.lang.String, com.bytedance.android.gamecp.host_api.model.Room> r1 = r7.h
            com.bytedance.android.gamecp.host_api.model.Room r0 = X.C264870AJm.LIZIZ(r2)
            r1.put(r3, r0)
        L52:
            java.util.HashMap<java.lang.String, com.bytedance.android.gamecp.host_api.model.Room> r0 = r7.h
            java.lang.Object r6 = r0.get(r3)
            com.bytedance.android.gamecp.host_api.model.Room r6 = (com.bytedance.android.gamecp.host_api.model.Room) r6
            if (r6 == 0) goto Le4
            java.lang.String r0 = r2.getRequestId()
            r6.setRequestId(r0)
            long r0 = r2.diggCount
            r6.setDiggCount(r0)
            int r0 = r2.getUserCount()
            r6.setUserCount(r0)
            X.0aCG r0 = X.C929890aCG.LIZ
            java.lang.Object r0 = r0.getValue()
            X.0aCH r0 = (X.C929900aCH) r0
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto Ld4
            com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData r0 = r2.toolbarData
            if (r0 == 0) goto Ld4
            java.util.List r0 = r0.getToolbarDataList()
            if (r0 == 0) goto Ld4
            java.util.Iterator r2 = r0.iterator()
        L8b:
            boolean r0 = r2.hasNext()
            r4 = 5
            if (r0 == 0) goto Ld5
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData r0 = (com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData) r0
            int r0 = r0.getId()
            if (r0 != r4) goto L8b
        L9f:
            com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData r1 = (com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData) r1
            if (r1 == 0) goto Ld4
            java.lang.String r3 = r1.getExtraData()
            if (r3 == 0) goto Ld4
            com.bytedance.android.gamecp.host_api.model.toolbar.LiveToolbarData r0 = r6.getToolbarData()
            if (r0 == 0) goto Ld4
            java.util.List r0 = r0.getToolbarDataList()
            if (r0 == 0) goto Ld4
            java.util.Iterator r2 = r0.iterator()
        Lb9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lcd
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.android.gamecp.host_api.model.toolbar.ToolbarComponentData r0 = (com.bytedance.android.gamecp.host_api.model.toolbar.ToolbarComponentData) r0
            int r0 = r0.getId()
            if (r0 != r4) goto Lb9
            r5 = r1
        Lcd:
            com.bytedance.android.gamecp.host_api.model.toolbar.ToolbarComponentData r5 = (com.bytedance.android.gamecp.host_api.model.toolbar.ToolbarComponentData) r5
            if (r5 == 0) goto Ld4
            r5.setExtraData(r3)
        Ld4:
            return r6
        Ld5:
            r1 = r5
            goto L9f
        Ld7:
            r2 = r5
            goto L23
        Lda:
            kotlin.Lazy r0 = r7.f5527m
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.live.ILiveRoomService r0 = (com.bytedance.android.livesdkapi.depend.live.ILiveRoomService) r0
            goto L15
        Le4:
            return r5
        Le5:
            com.bytedance.android.gamecp.host_api.model.Room r0 = X.C264870AJm.LIZIZ(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp_business_impl.service.HostLiveServiceImpl.LIZJ():com.bytedance.android.gamecp.host_api.model.Room");
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final Pair<Bitmap, String> getLiveGeckoImgSrc(String str) {
        return ((ILiveService) this.k.getValue()).getLiveGeckoImgSrc(str);
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final void setOrientation(int i) {
        IGamecpDependService iGamecpDependServiceLJIIIZ = LJIIIZ();
        if (iGamecpDependServiceLJIIIZ != null) {
            iGamecpDependServiceLJIIIZ.setOrientation(i);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final void LJLJI(final InterfaceC19775612It callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService != null) {
            iGamecpDependServiceGamecpDependService.resumeLive(new InterfaceC1460490o04() { // from class: X.12Is
                @Override // X.InterfaceC1460490o04
                public final void onCancel() {
                    InterfaceC19775612It interfaceC19775612It = callback;
                    if (interfaceC19775612It != null) {
                        interfaceC19775612It.onCancel();
                    }
                }

                @Override // X.InterfaceC1460490o04
                public final void onGranted() {
                    InterfaceC19775612It interfaceC19775612It = callback;
                    if (interfaceC19775612It != null) {
                        interfaceC19775612It.onGranted();
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final boolean hideToolbar(boolean z) {
        IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService != null) {
            return iGamecpDependServiceGamecpDependService.hideToolbar(z);
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final void onRoomExit(long j) {
        if (((Boolean) this.j.getValue()).booleanValue()) {
            this.h.remove(String.valueOf(j));
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final void setLiveLogData(HashMap<String, String> map) {
        IGamecpDependService iGamecpDependServiceLJIIIZ;
        Intrinsics.checkNotNullParameter(map, "map");
        if (LJI()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null) {
                iGamecpDependServiceLJIIIZ = iLiveLLLFF.gamecpDependService();
            } else {
                return;
            }
        } else {
            iGamecpDependServiceLJIIIZ = LJIIIZ();
        }
        if (iGamecpDependServiceLJIIIZ != null) {
            iGamecpDependServiceLJIIIZ.setLiveLogData(map);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final void setPromoteInstanceId(String id) {
        IGamecpDependService iGamecpDependServiceLJIIIZ;
        Intrinsics.checkNotNullParameter(id, "id");
        if (LJI()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null) {
                iGamecpDependServiceLJIIIZ = iLiveLLLFF.gamecpDependService();
            } else {
                return;
            }
        } else {
            iGamecpDependServiceLJIIIZ = LJIIIZ();
        }
        if (iGamecpDependServiceLJIIIZ != null) {
            iGamecpDependServiceLJIIIZ.setPromoteInstanceId(id);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final void showInteractionAndEnterRoom(String roomId) {
        IGamecpDependService iGamecpDependServiceLJIIIZ;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        if (LJI()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null) {
                iGamecpDependServiceLJIIIZ = iLiveLLLFF.gamecpDependService();
            } else {
                return;
            }
        } else {
            iGamecpDependServiceLJIIIZ = LJIIIZ();
        }
        if (iGamecpDependServiceLJIIIZ != null) {
            iGamecpDependServiceLJIIIZ.showInteractionAndEnterRoom(roomId);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final Disposable LLILII(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (LIZIZ()) {
            runnable.run();
            return null;
        }
        try {
            return LiveOuterService.LLLLLLIL().LLILLIZIL(Boolean.FALSE).subscribeOn(Schedulers.computation()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS903S0100000_19(runnable, 12), 88));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.hos33", "doaflivin", "java/lang/Exception", ProfileManager.VERSION);
            runnable.run();
            return null;
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final void updatePlayData(String playId, int i) {
        Intrinsics.checkNotNullParameter(playId, "playId");
        IGamecpDependService iGamecpDependServiceLJIIIZ = LJIIIZ();
        if (iGamecpDependServiceLJIIIZ != null) {
            iGamecpDependServiceLJIIIZ.updatePlayData(playId, i);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final <T> T getLiveSettingsValue(String key, T defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return (T) LJIIIZ().getLiveSettingsValue(key, defaultValue);
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final long getTimeStamp(String scene, String milestone) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(milestone, "milestone");
        IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService != null) {
            return iGamecpDependServiceGamecpDependService.getTimeStamp(scene, milestone);
        }
        return 0L;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final void putFunctionTypeToLogMap(Map<String, String> logMap, int i) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService != null) {
            iGamecpDependServiceGamecpDependService.putFunctionTypeToLogMap(logMap, i);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final boolean shouldRegisterAnimationListener(String uniqueKey, String name) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(name, "name");
        IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService != null) {
            return iGamecpDependServiceGamecpDependService.shouldRegisterAnimationListener(uniqueKey, name);
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final void toolbarMoveToFold(boolean z, int i) {
        IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService != null) {
            iGamecpDependServiceGamecpDependService.toolbarMoveToFold(true, 1);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final void fullDialogHoverStateChange(int i, int i2, int i3) {
        IGamecpDependService iGamecpDependServiceLJIIIZ = LJIIIZ();
        if (iGamecpDependServiceLJIIIZ != null) {
            iGamecpDependServiceLJIIIZ.fullDialogHoverStateChange(i, i2, i3);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final void updateTeamApplyMsg(String name, boolean z, long j) {
        Intrinsics.checkNotNullParameter(name, "name");
        IGamecpDependService iGamecpDependServiceLJIIIZ = LJIIIZ();
        if (iGamecpDependServiceLJIIIZ != null) {
            iGamecpDependServiceLJIIIZ.updateTeamApplyMsg(name, z, j);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final void showLiveAdLandingPage(Context context, Bundle arguments, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        IGamecpDependService iGamecpDependServiceLJIIIZ = LJIIIZ();
        if (iGamecpDependServiceLJIIIZ != null) {
            iGamecpDependServiceLJIIIZ.showLiveAdLandingPage(context, arguments, fragmentManager);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final Room LJJJJZ(long j, String uniqueKey, String name) {
        ILiveRoomService iLiveRoomServiceRoomService;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(name, "name");
        com.bytedance.android.livesdkapi.depend.model.live.Room previewRoomFromRoomContext = null;
        if (LJI()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null) {
                iLiveRoomServiceRoomService = iLiveLLLFF.roomService();
            }
            return C264870AJm.LIZIZ(previewRoomFromRoomContext);
        }
        iLiveRoomServiceRoomService = (ILiveRoomService) this.f5527m.getValue();
        if (iLiveRoomServiceRoomService != null) {
            previewRoomFromRoomContext = iLiveRoomServiceRoomService.getPreviewRoomFromRoomContext(Long.valueOf(j), uniqueKey, name);
        }
        return C264870AJm.LIZIZ(previewRoomFromRoomContext);
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final Map<String, Object> getPreviewTrackParams(String roomId, String uniqueKey, String source) {
        IGamecpDependService iGamecpDependServiceLJIIIZ;
        Map<String, Object> previewTrackParams;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        if (LJI()) {
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null) {
                iGamecpDependServiceLJIIIZ = iLiveLLLFF.gamecpDependService();
            }
            return new HashMap();
        }
        iGamecpDependServiceLJIIIZ = LJIIIZ();
        if (iGamecpDependServiceLJIIIZ != null && (previewTrackParams = iGamecpDependServiceLJIIIZ.getPreviewTrackParams(roomId, uniqueKey, source)) != null) {
            return previewTrackParams;
        }
        return new HashMap();
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final Object dataCenterOperate(boolean z, String key, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(key, "key");
        IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService != null) {
            return iGamecpDependServiceGamecpDependService.dataCenterOperate(z, key, obj, obj2);
        }
        return null;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final void updateAnchorFloatBallDownloadData(int i, boolean z, int i2, boolean z2, boolean z3) {
        IGamecpDependService iGamecpDependServiceLJIIIZ = LJIIIZ();
        if (iGamecpDependServiceLJIIIZ != null) {
            iGamecpDependServiceLJIIIZ.updateAnchorFloatBallDownloadData(i, z, i2, z2, z3);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final void LJZ(Activity activity, String str, Bundle bundle, final C19715511yA c19715511yA, Map map) {
        IGamecpDependService iGamecpDependServiceLJIIIZ = LJIIIZ();
        if (iGamecpDependServiceLJIIIZ != null) {
            iGamecpDependServiceLJIIIZ.verify(activity, "recharge", str, bundle, new InterfaceC1236290iAS() { // from class: X.11yC
                @Override // X.InterfaceC1236290iAS
                public final void onVerify(boolean z, Map<String, Object> map2) {
                    InterfaceC19715611yB interfaceC19715611yB = c19715511yA;
                    if (interfaceC19715611yB != null) {
                        interfaceC19715611yB.LIZ(z);
                    }
                }
            }, map, false);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final void LJJZ(Activity activity, String scene, String flow, boolean z, final C19609411h3 c19609411h3) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(flow, "flow");
        IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService != null) {
            iGamecpDependServiceGamecpDependService.verifyV3(activity, scene, flow, z, new InterfaceC1415550mpa() { // from class: X.11h7
                @Override // X.InterfaceC1415550mpa
                public final void LIZ(int i) {
                    InterfaceC19609711h6 interfaceC19609711h6 = c19609411h3;
                    if (interfaceC19609711h6 != null) {
                        interfaceC19609711h6.LIZ(i);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final <T> T getLiveSettingValue(String key, Type type, T t2, T t3, Boolean bool) {
        T t4;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        if (C2399611Ipw.LIZ.LJIIIIZZ()) {
            return (T) LiveOuterService.LLLLLLIL().LLJZ(key, t2, type, bool);
        }
        if (LJI()) {
            return (T) LiveOuterService.LLLLLLIL().LLJZ(key, t2, type, bool);
        }
        IGamecpDependService iGamecpDependServiceLJIIIZ = LJIIIZ();
        if (iGamecpDependServiceLJIIIZ == null || (t4 = (T) iGamecpDependServiceLJIIIZ.getLiveSettingValue(key, type, t2, t3, bool)) == null) {
            return t2;
        }
        return t4;
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostLiveService
    public final void showAnchorFloatBallGamePromoteNotice(Integer num, String promoteText, String introduceText, String gameIcon, String gameName, long j, String gameId) {
        Intrinsics.checkNotNullParameter(promoteText, "promoteText");
        Intrinsics.checkNotNullParameter(introduceText, "introduceText");
        Intrinsics.checkNotNullParameter(gameIcon, "gameIcon");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        IGamecpDependService iGamecpDependServiceLJIIIZ = LJIIIZ();
        if (iGamecpDependServiceLJIIIZ != null) {
            iGamecpDependServiceLJIIIZ.showAnchorFloatBallGamePromoteNotice(num, promoteText, introduceText, gameIcon, gameName, j, gameId);
        }
    }
}
