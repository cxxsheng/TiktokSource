package com.bytedance.android.live.broadcast.liveprocast;

import O.O;
import X.C06KB;
import X.C2118908Bs;
import X.C2211991Bb0;
import X.C2212041Bb5;
import X.C2213131Bcq;
import X.C2359291HGy;
import X.C274870AjC;
import X.C442650HHg;
import X.C446130HUq;
import X.C647710PLy;
import X.C657202ad;
import X.InterfaceC1485280oe3;
import X.InterfaceC2213031Bcg;
import X.InterfaceC2213151Bcs;
import X.InterfaceC627850OdA;
import X.InterfaceC646430PHa;
import Y.AConsumerS134S0100000_47;
import Y.ARunnableS383S0100000_47;
import Y.ARunnableS42S0400000_47;
import android.app.Application;
import android.os.Build;
import android.text.TextUtils;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.Logger;
import com.byted.cast.common.api.CodecType;
import com.byted.cast.common.api.ICastSink;
import com.byted.cast.common.api.ILogger;
import com.byted.cast.common.api.ISendResultListener;
import com.byted.cast.common.api.ISinkDataListener;
import com.byted.cast.common.api.pin.IQRListener;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.IInitListener;
import com.byted.cast.common.sink.CastInfo;
import com.byted.cast.common.sink.ClientInfo;
import com.byted.cast.common.sink.IMessageListener;
import com.byted.cast.common.sink.IMirrorListener;
import com.byted.cast.common.sink.IServerListener;
import com.byted.cast.common.sink.ServerInfo;
import com.byted.cast.common.sink.ServiceInfo;
import com.byted.cast.common.sink.Statistics;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.liveprocast.ByteCastSinkWrapper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.avframework.buffer.SurfaceTextureHelper;
import com.ss.cast.sink.ByteCastSinkImpl$11;
import com.ss.cast.sink.api.ByteCastSink;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS171S1200000_47;
import kotlin.jvm.internal.ALambdaS221S1100000_47;
import kotlin.jvm.internal.ALambdaS48S2200000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class ByteCastSinkWrapper {
    public Function0<Unit> LIZJ;
    public Function2<? super String, ? super String, Unit> LIZLLL;
    public String LJ;
    public volatile boolean LJIIJJI;
    public long LJIIL;
    public CastInfo LJIILJJIL;
    public SurfaceTextureHelper LJIILL;
    public Config LJIILLIIL;
    public boolean LJIIZILJ;
    public CompositeDisposable LJIJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(7));
    public String LIZIZ = "";
    public final ConcurrentHashMap<String, CopyOnWriteArraySet<InterfaceC2213151Bcs>> LJFF = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, CopyOnWriteArraySet<InterfaceC2213031Bcg>> LJI = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, CopyOnWriteArraySet<InterfaceC646430PHa>> LJII = new ConcurrentHashMap<>();
    public final C647710PLy LJIIIIZZ = new C647710PLy(0);
    public int LJIIIZ = 1080;
    public int LJIIJ = 1920;
    public String LJIILIIL = "";

    public final ByteCastSink LIZJ() {
        return (ByteCastSink) this.LIZ.getValue();
    }

    public static String LIZIZ() {
        Object objCreateFailure;
        boolean z;
        String str = "";
        try {
            if (C442650HHg.LIZ().getApplicationInfo().targetSdkVersion <= 31) {
                try {
                    String strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString(C442650HHg.LIZ().getContentResolver(), "bluetooth_name");
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString, "getString(...)");
                    str = strCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getString;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.bro.liveprocast.ut.dev30", "getDeviceName", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            if (Build.VERSION.SDK_INT >= 25) {
                try {
                    String strLIZ = C446130HUq.LIZ(C442650HHg.LIZ().getContentResolver());
                    Intrinsics.checkNotNullExpressionValue(strLIZ, "getString(...)");
                    str = strLIZ;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.l.bro.liveprocast.ut.dev30", "getDeviceName", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.a.l.bro.liveprocast.ut.dev30", "getDeviceName", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String PRODUCT = Build.PRODUCT;
            Intrinsics.checkNotNullExpressionValue(PRODUCT, "PRODUCT");
            return PRODUCT;
        }
        return str;
    }

    public final void LIZ() {
        C2211991Bb0 c2211991Bb0;
        ALogger.i("ByteCastSinkSetup", "disconnect");
        if (!TextUtils.isEmpty(this.LJIILIIL) && (c2211991Bb0 = LIZJ().LIZ.LJJJI) != null) {
            c2211991Bb0.stop(this.LJIILIIL, true);
        }
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        ByteCastSink byteCastSinkLIZJ = LIZJ();
        byteCastSinkLIZJ.getClass();
        Dispatcher.getInstance().runOnByteCastThread(new ARunnableS383S0100000_47(byteCastSinkLIZJ, 6));
        ByteCastSink byteCastSinkLIZJ2 = LIZJ();
        byteCastSinkLIZJ2.getClass();
        Dispatcher.getInstance().runOnByteCastThread(new ARunnableS383S0100000_47(byteCastSinkLIZJ2, 4));
        this.LJIIJJI = false;
        CompositeDisposable compositeDisposable = this.LJIJ;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    public final void LJ(String str) {
        Object objCreateFailure;
        C2211991Bb0 c2211991Bb0;
        ALogger.i("ByteCastSinkSetup", "onDisconnect, source = ".concat(str));
        try {
            if (!TextUtils.isEmpty(this.LJIILIIL) && (c2211991Bb0 = LIZJ().LIZ.LJJJI) != null) {
                c2211991Bb0.stop(this.LJIILIIL, true);
            }
            Dispatcher.getInstance().runOnByteCastThread(new ARunnableS383S0100000_47(LIZJ(), 6));
            Dispatcher.getInstance().runOnByteCastThread(new ARunnableS383S0100000_47(LIZJ(), 4));
            this.LJIIJJI = false;
            this.LJIILIIL = null;
            this.LJIILJJIL = null;
            SurfaceTextureHelper surfaceTextureHelper = this.LJIILL;
            if (surfaceTextureHelper != null) {
                surfaceTextureHelper.stopListening();
            }
            SurfaceTextureHelper surfaceTextureHelper2 = this.LJIILL;
            if (surfaceTextureHelper2 != null) {
                surfaceTextureHelper2.dispose();
            }
            this.LJIILL = null;
            C647710PLy c647710PLy = this.LJIIIIZZ;
            c647710PLy.LIZ = "";
            c647710PLy.LIZIZ = "";
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.liveprocast.ByteCastSinkWrapper", "onDisconnect", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALogger.e("ByteCastSinkSetup", O.C("onDisconnect exception, source: ", str, ", error: ", thM1869exceptionOrNullimpl.getMessage()));
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [com.bytedance.android.live.broadcast.liveprocast.ByteCastSinkWrapper$initSink$mirrorListener$1] */
    public final void LIZLLL(final String scene, C2213131Bcq appStateListener, final String str) {
        String string;
        Boolean value;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(appStateListener, "appStateListener");
        ALogger.i("ByteCastSinkSetup", "initSink");
        this.LIZIZ = scene;
        LIZJ().LIZLLL(new IServerListener() { // from class: com.bytedance.android.live.broadcast.liveprocast.ByteCastSinkWrapper$initSink$serverListener$1
            @Override // com.byted.cast.common.sink.IServerListener
            public final void onStop(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStop: serviceId:");
                sb.append(i);
                ALogger.i("ByteCastSinkSetup", StringBuilderCache.release(sb));
            }

            @Override // com.byted.cast.common.sink.IServerListener
            public final void onStart(int i, ServerInfo serverInfo) {
                Intrinsics.checkNotNullParameter(serverInfo, "serverInfo");
                Function2<? super String, ? super String, Unit> function2 = this.LIZ.LIZLLL;
                if (function2 != null) {
                    String rtmpUrl = serverInfo.rtmpUrl;
                    Intrinsics.checkNotNullExpressionValue(rtmpUrl, "rtmpUrl");
                    function2.invoke(rtmpUrl, this.LIZ.LIZIZ);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStart: ");
                sb.append(serverInfo.rtmpUrl);
                sb.append("   serverInfo:");
                sb.append(serverInfo);
                ALogger.i("ByteCastSinkSetup", StringBuilderCache.release(sb));
            }

            @Override // com.byted.cast.common.sink.IServerListener
            public final void onDisconnect(int i, ClientInfo info) {
                Intrinsics.checkNotNullParameter(info, "info");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDisconnect: isVideoConnected: ");
                sb.append(this.LIZ.LJIIJJI);
                sb.append(" id=");
                sb.append(i);
                sb.append(", info=");
                sb.append(info);
                ALogger.i("ByteCastSinkSetup", StringBuilderCache.release(sb));
                if (this.LIZ.LJIIJJI) {
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS878S0100000_47(this.LIZ, 10));
                }
            }

            @Override // com.byted.cast.common.sink.IServerListener
            public final void onConnect(int i, ClientInfo info) {
                Object objCreateFailure;
                String currentUserIdStr;
                InterfaceC1485280oe3 interfaceC1485280oe3User;
                Intrinsics.checkNotNullParameter(info, "info");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onConnect: id=");
                sb.append(i);
                sb.append(", info=");
                sb.append(info);
                ALogger.i("ByteCastSinkSetup", StringBuilderCache.release(sb));
                if ("ReverseConnection".equals(info.ip)) {
                    ALogger.i("ByteCastSinkSetup", "Reverse connection established");
                    return;
                }
                this.LIZ.LJIIJJI = true;
                ByteCastSinkWrapper byteCastSinkWrapper = this.LIZ;
                byteCastSinkWrapper.getClass();
                try {
                    CastInfo castInfo = new CastInfo();
                    castInfo.clientID = info.clientID;
                    HashMap map = new HashMap();
                    IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                    if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                        currentUserIdStr = "";
                    }
                    map.put("uid", currentUserIdStr);
                    map.put(Scene.SCENE_SERVICE, byteCastSinkWrapper.LIZIZ);
                    map.put("system", "Android");
                    map.put("app", "douyin");
                    String string2 = C657202ad.LIZJ(map).toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    byteCastSinkWrapper.LIZJ().LIZ(castInfo, string2, new ISendResultListener() { // from class: X.1Bci
                        @Override // com.byted.cast.common.api.ISendResultListener
                        public final /* synthetic */ void onReceive(String str2) {
                            ISendResultListener.CC.$default$onReceive(this, str2);
                        }

                        @Override // com.byted.cast.common.api.ISendResultListener
                        public final void onSuccess() {
                            ALogger.i("ByteCastSinkSetup", "send uid check info, onSuccess");
                        }

                        @Override // com.byted.cast.common.api.ISendResultListener
                        public final void onFailure(int i2, String str2) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("send uid check info, onFailure, code: ");
                            sb2.append(i2);
                            sb2.append(", message: ");
                            sb2.append(str2);
                            ALogger.i("ByteCastSinkSetup", StringBuilderCache.release(sb2));
                        }
                    });
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.bro.liveprocast.ByteCastSinkWrapper", "sendUserInfoMessage", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1869exceptionOrNullimpl(objCreateFailure);
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS221S1100000_47(this.LIZ, scene, 3));
            }

            @Override // com.byted.cast.common.sink.IServerListener
            public final void onError(int i, int i2, String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError: serviceId=");
                sb.append(i);
                sb.append(", errCode=");
                sb.append(i2);
                sb.append(", errMsg=");
                sb.append(errMsg);
                ALogger.i("ByteCastSinkSetup", StringBuilderCache.release(sb));
                this.LIZ.LJIIJJI = false;
            }
        });
        LIZJ().LIZIZ(new IMessageListener() { // from class: com.bytedance.android.live.broadcast.liveprocast.ByteCastSinkWrapper$initSink$messageListener$1
            @Override // com.byted.cast.common.sink.IMessageListener
            public final String onMessageSync(String message) {
                ServiceInfo serviceInfo;
                ICastSink iCastSink;
                Intrinsics.checkNotNullParameter(message, "message");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("test onMessageSync from sink:");
                C2212041Bb5 c2212041Bb5 = this.LIZ.LIZJ().LIZ;
                List<String> list = c2212041Bb5.LJIJJ;
                if (list != null && ((CopyOnWriteArrayList) list).contains("BDLink") && (iCastSink = c2212041Bb5.LIZ) != null && iCastSink.getServiceInfo() != null) {
                    serviceInfo = c2212041Bb5.LIZ.getServiceInfo();
                    serviceInfo.name = c2212041Bb5.LJIJJLI;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("get serviceInfo:");
                    sb2.append(serviceInfo);
                    sb2.append(",for link protocol:");
                    sb2.append("BDLink");
                    Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb2));
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("get serviceInfo:");
                    serviceInfo = null;
                    sb3.append((Object) null);
                    sb3.append(",for protocol:");
                    sb3.append("BDLink");
                    Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb3));
                }
                sb.append(serviceInfo);
                return StringBuilderCache.release(sb);
            }

            @Override // com.byted.cast.common.sink.IMessageListener
            public final void onMessage(ServiceInfo serviceInfo, String message) {
                String strLIZIZ;
                Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
                Intrinsics.checkNotNullParameter(message, "message");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMessage: message=");
                sb.append(message);
                sb.append(", serviceInfo=");
                sb.append(serviceInfo);
                ALogger.i("onMessage", StringBuilderCache.release(sb));
                C2118908Bs c2118908Bs = (C2118908Bs) GsonProtectorUtils.fromJson(GsonHelper.get(), message, C2118908Bs.class);
                if (c2118908Bs != null && (strLIZIZ = c2118908Bs.LIZIZ()) != null) {
                    int iHashCode = strLIZIZ.hashCode();
                    if (iHashCode != -1773881689) {
                        if (iHashCode != -1466356978) {
                            if (iHashCode == 629345267) {
                                strLIZIZ.equals("dual_device_camera_open_status");
                                return;
                            }
                            return;
                        }
                        if (!strLIZIZ.equals("dual_device_device_name")) {
                            return;
                        }
                        if (c2118908Bs.LIZ().has("name")) {
                            C647710PLy c647710PLy = this.LIZ.LJIIIIZZ;
                            String asString = c2118908Bs.LIZ().get("name").getAsString();
                            Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                            c647710PLy.getClass();
                            c647710PLy.LIZ = asString;
                        }
                        if (c2118908Bs.LIZ().has("")) {
                            String string2 = c2118908Bs.LIZ().get("").toString();
                            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                            C647710PLy c647710PLy2 = this.LIZ.LJIIIIZZ;
                            c647710PLy2.getClass();
                            c647710PLy2.LIZIZ = string2;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onMessage: linked device info: ");
                        sb2.append(this.LIZ.LJIIIIZZ);
                        ALogger.i("ByteCastSinkSetup", StringBuilderCache.release(sb2));
                        return;
                    }
                    if (!strLIZIZ.equals("source_clarity_change_message")) {
                        return;
                    }
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS171S1200000_47(this.LIZ, scene, c2118908Bs, 0));
                }
            }
        });
        ?? r4 = new IMirrorListener() { // from class: com.bytedance.android.live.broadcast.liveprocast.ByteCastSinkWrapper$initSink$mirrorListener$1
            @Override // com.byted.cast.common.sink.IMirrorListener
            public final void onAudioOutput(String clientId, CodecType.ACODEC_ID acodecId, byte[] buffer, int i, int i2, int i3, int i4, long j) {
                Intrinsics.checkNotNullParameter(clientId, "clientId");
                Intrinsics.checkNotNullParameter(acodecId, "acodecId");
                Intrinsics.checkNotNullParameter(buffer, "buffer");
            }

            @Override // com.byted.cast.common.sink.IMirrorListener
            public final void onSinkLatencyStat(int i, String ip, String stat) {
                Intrinsics.checkNotNullParameter(ip, "ip");
                Intrinsics.checkNotNullParameter(stat, "stat");
            }

            @Override // com.byted.cast.common.sink.IMirrorListener
            public final void onStatistics(Statistics stat) {
                Intrinsics.checkNotNullParameter(stat, "stat");
            }

            @Override // com.byted.cast.common.sink.IMirrorListener
            public final void onVideoOutput(String clientId, CodecType.VCODEC_ID vcodecId, byte[] data, int i, int i2, long j, int i3) {
                Intrinsics.checkNotNullParameter(clientId, "clientId");
                Intrinsics.checkNotNullParameter(vcodecId, "vcodecId");
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // com.byted.cast.common.sink.IMirrorListener
            public final void onVolume(String clientId, int i) {
                Intrinsics.checkNotNullParameter(clientId, "clientId");
            }

            @Override // com.byted.cast.common.sink.IMirrorListener
            public final void onInviteResult(boolean z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onInviteResult: success=");
                sb.append(z);
                ALogger.i("ByteCastSinkSetup", StringBuilderCache.release(sb));
            }

            @Override // com.byted.cast.common.sink.IMirrorListener
            public final void onCast(int i, CastInfo castInfo) {
                Integer numValueOf;
                String str2;
                CopyOnWriteArraySet<InterfaceC2213151Bcs> copyOnWriteArraySet;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCast: castType: ");
                Integer numValueOf2 = null;
                if (castInfo != null) {
                    numValueOf = Integer.valueOf(castInfo.castType);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", infoType: ");
                if (castInfo != null) {
                    numValueOf2 = Integer.valueOf(castInfo.infoType);
                }
                sb.append(numValueOf2);
                ALogger.i("ByteCastSinkSetup", StringBuilderCache.release(sb));
                if (castInfo != null && castInfo.mimeType == 102 && castInfo.castType == 2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onCast: id = ");
                    sb2.append(i);
                    sb2.append(", mimeType=");
                    sb2.append(castInfo.mimeType);
                    sb2.append(", castType: ");
                    sb2.append(castInfo.castType);
                    sb2.append(", infoType: ");
                    sb2.append(castInfo.infoType);
                    ALogger.d("ByteCastSinkSetup", StringBuilderCache.release(sb2));
                    switch (castInfo.infoType) {
                        case 101:
                            ByteCastSink byteCastSinkLIZJ = this.LIZ.LIZJ();
                            this.LIZ.getClass();
                            String name = ByteCastSinkWrapper.LIZIZ();
                            Intrinsics.checkNotNullParameter(name, "name");
                            JsonObject jsonObject = new JsonObject();
                            jsonObject.addProperty("name", name);
                            jsonObject.addProperty("", "Android");
                            byteCastSinkLIZJ.LIZ(castInfo, C657202ad.LIZ(jsonObject, "dual_device_device_name").toString(), new ISendResultListener() { // from class: X.1Bax
                                @Override // com.byted.cast.common.api.ISendResultListener
                                public final /* synthetic */ void onFailure(int i2, String str3) {
                                    ISendResultListener.CC.$default$onFailure(this, i2, str3);
                                }

                                @Override // com.byted.cast.common.api.ISendResultListener
                                public final /* synthetic */ void onReceive(String str3) {
                                    ISendResultListener.CC.$default$onReceive(this, str3);
                                }

                                @Override // com.byted.cast.common.api.ISendResultListener
                                public final void onSuccess() {
                                }
                            });
                            this.LIZ.LJIIL = System.currentTimeMillis();
                            ByteCastSinkWrapper byteCastSinkWrapper = this.LIZ;
                            byteCastSinkWrapper.LJIILJJIL = castInfo;
                            byteCastSinkWrapper.LJIILIIL = castInfo.clientID;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("previousClientID: ");
                            sb3.append(this.LIZ.LJIILIIL);
                            sb3.append("   size:");
                            sb3.append(castInfo.sizeInfo);
                            ALogger.i("ByteCastSinkSetup", StringBuilderCache.release(sb3));
                            String scene2 = this.LIZ.LIZIZ;
                            Intrinsics.checkNotNullParameter(scene2, "scene");
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("scene, ");
                            sb4.append(scene2);
                            sb4.append(", reportReceiveRequest");
                            ALogger.d("ByteCastSinkEventTrackUtils", StringBuilderCache.release(sb4));
                            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                            Pair[] pairArr = new Pair[4];
                            pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, scene2);
                            String str3 = castInfo.clientID;
                            if (str3 == null) {
                                str3 = "";
                            }
                            pairArr[1] = TuplesKt.to("client_id", str3);
                            String str4 = castInfo.connectID;
                            if (str4 == null) {
                                str4 = "";
                            }
                            pairArr[2] = TuplesKt.to("connect_id", str4);
                            pairArr[3] = TuplesKt.to("escape_prefix_check", "");
                            iLiveLoggerLIZLLL.sendLog("bytecast_dual_sink_mirror_request", MapsKt__MapsKt.mutableMapOf(pairArr), new Object[0]);
                            final ByteCastSinkWrapper byteCastSinkWrapper2 = this.LIZ;
                            String str5 = byteCastSinkWrapper2.LJIILIIL;
                            if (str5 != null && C274870AjC.LIZJ(str5)) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("bindFrameAvailableCallback previousClientID = ");
                                sb5.append(byteCastSinkWrapper2.LJIILIIL);
                                ALogger.i("ByteCastSinkSetup", StringBuilderCache.release(sb5));
                                final String str6 = byteCastSinkWrapper2.LJIILIIL;
                                Intrinsics.checkNotNull(str6);
                                if (byteCastSinkWrapper2.LJIILL == null) {
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("CastRender_");
                                    sb6.append(str6);
                                    SurfaceTextureHelper surfaceTextureHelperCreate = SurfaceTextureHelper.create(StringBuilderCache.release(sb6));
                                    byteCastSinkWrapper2.LJIILL = surfaceTextureHelperCreate;
                                    if (surfaceTextureHelperCreate != null) {
                                        byteCastSinkWrapper2.LIZJ().LIZJ(10021, str6, new Surface(surfaceTextureHelperCreate.getSurfaceTexture()));
                                    }
                                }
                                SurfaceTextureHelper surfaceTextureHelper = byteCastSinkWrapper2.LJIILL;
                                if (surfaceTextureHelper != null) {
                                    surfaceTextureHelper.stopListening();
                                }
                                SurfaceTextureHelper surfaceTextureHelper2 = byteCastSinkWrapper2.LJIILL;
                                if (surfaceTextureHelper2 != null) {
                                    surfaceTextureHelper2.startListening(new InterfaceC627850OdA() { // from class: X.1Bck
                                        public volatile boolean a = true;

                                        @Override // X.InterfaceC627850OdA
                                        public final void onTextureFrameAvailable(int i2, float[] fArr, long j) {
                                            String str7;
                                            String str8;
                                            ConcurrentHashMap<String, CopyOnWriteArraySet<InterfaceC2213151Bcs>> concurrentHashMap = byteCastSinkWrapper2.LJFF;
                                            if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
                                                ByteCastSinkWrapper byteCastSinkWrapper3 = byteCastSinkWrapper2;
                                                CopyOnWriteArraySet<InterfaceC2213151Bcs> copyOnWriteArraySet2 = byteCastSinkWrapper3.LJFF.get(byteCastSinkWrapper3.LIZIZ);
                                                if (copyOnWriteArraySet2 != null && copyOnWriteArraySet2.size() > 0) {
                                                    ByteCastSinkWrapper byteCastSinkWrapper4 = byteCastSinkWrapper2;
                                                    CopyOnWriteArraySet<InterfaceC2213151Bcs> copyOnWriteArraySet3 = byteCastSinkWrapper4.LJFF.get(byteCastSinkWrapper4.LIZIZ);
                                                    if (copyOnWriteArraySet3 != null) {
                                                        ByteCastSinkWrapper byteCastSinkWrapper5 = byteCastSinkWrapper2;
                                                        String str9 = str6;
                                                        Iterator<InterfaceC2213151Bcs> it = copyOnWriteArraySet3.iterator();
                                                        while (it.hasNext()) {
                                                            InterfaceC2213151Bcs next = it.next();
                                                            if (next != null) {
                                                                next.LIZ(i2, fArr, byteCastSinkWrapper5.LJIIIZ, byteCastSinkWrapper5.LJIIJ, str9, this.a);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            if (this.a) {
                                                ByteCastSinkWrapper byteCastSinkWrapper6 = byteCastSinkWrapper2;
                                                String scene3 = byteCastSinkWrapper6.LIZIZ;
                                                CastInfo castInfo2 = byteCastSinkWrapper6.LJIILJJIL;
                                                Intrinsics.checkNotNullParameter(scene3, "scene");
                                                StringBuilder sb7 = StringBuilderCache.get();
                                                sb7.append("scene, ");
                                                sb7.append(scene3);
                                                sb7.append(", reportFirstSinkFrame");
                                                ALogger.d("ByteCastSinkEventTrackUtils", StringBuilderCache.release(sb7));
                                                ILiveLogger iLiveLoggerLIZLLL2 = C2359291HGy.LIZLLL();
                                                Pair[] pairArr2 = new Pair[4];
                                                pairArr2[0] = TuplesKt.to(Scene.SCENE_SERVICE, scene3);
                                                if (castInfo2 == null || (str7 = castInfo2.clientID) == null) {
                                                    str7 = "";
                                                }
                                                pairArr2[1] = TuplesKt.to("client_id", str7);
                                                if (castInfo2 == null || (str8 = castInfo2.connectID) == null) {
                                                    str8 = "";
                                                }
                                                pairArr2[2] = TuplesKt.to("connect_id", str8);
                                                pairArr2[3] = TuplesKt.to("escape_prefix_check", "");
                                                iLiveLoggerLIZLLL2.sendLog("bytecast_dual_sink_mirror_first_frame", MapsKt__MapsKt.mutableMapOf(pairArr2), new Object[0]);
                                            }
                                            this.a = false;
                                            SurfaceTextureHelper surfaceTextureHelper3 = byteCastSinkWrapper2.LJIILL;
                                            if (surfaceTextureHelper3 != null) {
                                                surfaceTextureHelper3.returnTextureFrame();
                                            }
                                        }
                                    });
                                }
                            }
                            this.LIZ.LJIIL = System.currentTimeMillis();
                            break;
                        case 102:
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("stopInfo: ");
                            sb7.append(castInfo.stopInfo);
                            ALogger.i("ByteCastSinkSetup", StringBuilderCache.release(sb7));
                            CastInfo.StopInfo stopInfo = castInfo.stopInfo;
                            if (stopInfo != null && stopInfo.stopReason == 1) {
                                if (stopInfo.stopDetail == 102) {
                                    str2 = "remote";
                                } else {
                                    str2 = "local";
                                }
                            } else {
                                str2 = "error";
                            }
                            String str7 = this.LIZ.LJIIIIZZ.LIZ;
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("deviceName: ");
                            sb8.append(str7);
                            sb8.append(", disconnectReason: ");
                            sb8.append(str2);
                            ALogger.i("ByteCastSinkSetup", StringBuilderCache.release(sb8));
                            this.LIZ.LJ("cast_stop");
                            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS48S2200000_47(this.LIZ, str7, str2, castInfo, 0));
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            ByteCastSinkWrapper byteCastSinkWrapper3 = this.LIZ;
                            long j = jCurrentTimeMillis - byteCastSinkWrapper3.LJIIL;
                            String scene3 = byteCastSinkWrapper3.LIZIZ;
                            String duration = String.valueOf(j);
                            Intrinsics.checkNotNullParameter(scene3, "scene");
                            Intrinsics.checkNotNullParameter(duration, "duration");
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("scene, ");
                            sb9.append(scene3);
                            sb9.append(", reportSinkDuration, duration: ");
                            sb9.append(duration);
                            ALogger.d("ByteCastSinkEventTrackUtils", StringBuilderCache.release(sb9));
                            ILiveLogger iLiveLoggerLIZLLL2 = C2359291HGy.LIZLLL();
                            Pair[] pairArr2 = new Pair[5];
                            pairArr2[0] = TuplesKt.to(Scene.SCENE_SERVICE, scene3);
                            pairArr2[1] = TuplesKt.to("duration", duration);
                            String str8 = castInfo.clientID;
                            if (str8 == null) {
                                str8 = "";
                            }
                            pairArr2[2] = TuplesKt.to("client_id", str8);
                            String str9 = castInfo.connectID;
                            if (str9 == null) {
                                str9 = "";
                            }
                            pairArr2[3] = TuplesKt.to("connect_id", str9);
                            pairArr2[4] = TuplesKt.to("escape_prefix_check", "");
                            iLiveLoggerLIZLLL2.sendLog("bytecast_dual_sink_mirror_duration", MapsKt__MapsKt.mutableMapOf(pairArr2), new Object[0]);
                            break;
                        case 103:
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append("TYPE_SIZE_CHANGED: ");
                            sb10.append(castInfo.sizeInfo);
                            ALogger.i("ByteCastSinkSetup", StringBuilderCache.release(sb10));
                            if (Intrinsics.areEqual(scene, "external_camera")) {
                                ByteCastSinkWrapper byteCastSinkWrapper4 = this.LIZ;
                                byteCastSinkWrapper4.getClass();
                                CastInfo.SizeInfo sizeInfo = castInfo.sizeInfo;
                                byteCastSinkWrapper4.LJIIIZ = sizeInfo.width;
                                byteCastSinkWrapper4.LJIIJ = sizeInfo.height;
                                CopyOnWriteArraySet<InterfaceC2213151Bcs> copyOnWriteArraySet2 = byteCastSinkWrapper4.LJFF.get(byteCastSinkWrapper4.LIZIZ);
                                if (copyOnWriteArraySet2 != null && copyOnWriteArraySet2.size() > 0 && (copyOnWriteArraySet = byteCastSinkWrapper4.LJFF.get(byteCastSinkWrapper4.LIZIZ)) != null) {
                                    Iterator<InterfaceC2213151Bcs> it = copyOnWriteArraySet.iterator();
                                    while (it.hasNext()) {
                                        InterfaceC2213151Bcs next = it.next();
                                        if (next != null) {
                                            next.LIZIZ(byteCastSinkWrapper4.LJIIIZ, byteCastSinkWrapper4.LJIIJ);
                                        }
                                    }
                                    break;
                                }
                            }
                            break;
                    }
                }
            }

            @Override // com.byted.cast.common.sink.IMirrorListener
            public final void onNotifyLatency(String clientId, Long l, HashMap latencyMap) {
                l.longValue();
                Intrinsics.checkNotNullParameter(clientId, "clientId");
                Intrinsics.checkNotNullParameter(latencyMap, "latencyMap");
            }

            @Override // com.byted.cast.common.sink.IMirrorListener
            public final void onError(String clientId, int i, String errMsg) {
                Intrinsics.checkNotNullParameter(clientId, "clientId");
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError, clientId: ");
                sb.append(clientId);
                sb.append(", errCode: ");
                sb.append(i);
                sb.append(", errMsg: ");
                sb.append(errMsg);
                ALogger.i("ByteCastSinkSetup", StringBuilderCache.release(sb));
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0071  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x00b6  */
            @Override // com.byted.cast.common.sink.IMirrorListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSinkStuckStat(int r12, java.lang.String r13, java.lang.String r14) {
                /*
                    r11 = this;
                    java.lang.String r0 = "ip"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    java.lang.String r0 = "stat"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    com.bytedance.android.live.broadcast.liveprocast.ByteCastSinkWrapper r0 = r11.LIZ
                    java.lang.String r1 = r0.LIZIZ
                    java.lang.String r0 = "external_camera"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Lb5
                    com.bytedance.android.live.broadcast.liveprocast.ByteCastSinkWrapper r0 = r11.LIZ
                    r0.getClass()
                    java.lang.String r7 = "0"
                    java.lang.Class<X.0PLK> r0 = X.C0PLK.class
                    com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                    X.0PLK r0 = (X.C0PLK) r0
                    r5 = 0
                    if (r0 == 0) goto L2d
                    X.0PLR r10 = r0.LJJJLIIL()
                    goto L2e
                L2d:
                    r10 = r5
                L2e:
                    com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil r0 = com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil.INSTANCE     // Catch: java.lang.Exception -> L49
                    org.json.JSONObject r1 = r0.getRawSeiJsonObject(r14)     // Catch: java.lang.Exception -> L49
                    java.lang.String r0 = "stuckMs"
                    java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Exception -> L49
                    java.lang.String r9 = r0.toString()     // Catch: java.lang.Exception -> L49
                    java.lang.String r0 = "pts"
                    java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Exception -> L4c
                    java.lang.String r7 = r0.toString()     // Catch: java.lang.Exception -> L4c
                    goto L58
                L49:
                    r4 = move-exception
                    r9 = r7
                    goto L4d
                L4c:
                    r4 = move-exception
                L4d:
                    java.lang.String r3 = "c.b.a.l.bro.liveprocast.ByteCastSinkWrapper"
                    java.lang.String r2 = "mobOnstuck"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                L58:
                    com.bytedance.android.livesdk.log.ILiveLogger r3 = X.C2359291HGy.LIZLLL()
                    r8 = 2
                    java.lang.Object[] r2 = new java.lang.Object[r8]
                    r0 = 5
                    kotlin.Pair[] r4 = new kotlin.Pair[r0]
                    if (r10 == 0) goto Lb6
                    java.lang.String r1 = r10.LJI
                L66:
                    java.lang.String r0 = "camera_company"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                    r6 = 0
                    r4[r6] = r0
                    if (r10 == 0) goto L73
                    java.lang.String r5 = r10.LJ
                L73:
                    java.lang.String r0 = "camera_type"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r5)
                    r5 = 1
                    r4[r5] = r0
                    java.lang.String r0 = "stuck_duration"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r9)
                    r4[r8] = r0
                    java.lang.String r0 = "stuck_pts"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r7)
                    r0 = 3
                    r4[r0] = r1
                    X.06KB r0 = X.C06KB.LIZ
                    java.lang.Object r0 = r0.getValue()
                    X.0PME r0 = (X.C0PME) r0
                    int r0 = r0.LJFF()
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    java.lang.String r0 = "fps"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 4
                    r4[r0] = r1
                    java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r4)
                    r2[r6] = r0
                    java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = com.bytedance.android.livesdkapi.depend.model.live.Room.class
                    r2[r5] = r0
                    java.lang.String r0 = "livesdk_bytecast_sport_camera_onstuck_tech"
                    r3.sendLog(r0, r2)
                Lb5:
                    return
                Lb6:
                    r1 = r5
                    goto L66
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.liveprocast.ByteCastSinkWrapper$initSink$mirrorListener$1.onSinkStuckStat(int, java.lang.String, java.lang.String):void");
            }
        };
        C2212041Bb5 c2212041Bb5 = LIZJ().LIZ;
        c2212041Bb5.getClass();
        ByteCastSinkImpl$11 byteCastSinkImpl$11 = new ByteCastSinkImpl$11(r4);
        c2212041Bb5.LJJIFFI = byteCastSinkImpl$11;
        ICastSink iCastSink = c2212041Bb5.LIZLLL;
        if (iCastSink != null) {
            iCastSink.setMirrorListener(byteCastSinkImpl$11);
        }
        ICastSink iCastSink2 = c2212041Bb5.LJ;
        if (iCastSink2 != null) {
            iCastSink2.setMirrorListener(byteCastSinkImpl$11);
        }
        ICastSink iCastSink3 = c2212041Bb5.LIZJ;
        if (iCastSink3 != null) {
            iCastSink3.setMirrorListener(byteCastSinkImpl$11);
        }
        ICastSink iCastSink4 = c2212041Bb5.LJIIIZ;
        if (iCastSink4 != null) {
            iCastSink4.setMirrorListener(byteCastSinkImpl$11);
        }
        ISinkDataListener iSinkDataListener = new ISinkDataListener() { // from class: X.1Bcf
            @Override // com.byted.cast.common.api.ISinkDataListener
            public final void onNotifyLatency(String str2, Long l, HashMap<String, Long> map) {
                ISinkDataListener.CC.$default$onNotifyLatency(this, str2, l, map);
            }

            @Override // com.byted.cast.common.api.ISinkDataListener
            public final void onVideoOutput(String str2, CodecType.VCODEC_ID vcodec_id, byte[] bArr, int i, int i2, long j, int i3) {
                ISinkDataListener.CC.$default$onVideoOutput(this, str2, vcodec_id, bArr, i, i2, j, i3);
            }

            @Override // com.byted.cast.common.api.ISinkDataListener
            public final void onAudioOutput(String str2, CodecType.ACODEC_ID acodec_id, byte[] bArr, int i, int i2, int i3, int i4, long j) {
                String strName;
                ISinkDataListener.CC.$default$onAudioOutput(this, str2, acodec_id, bArr, i, i2, i3, i4, j);
                if (acodec_id != null) {
                    strName = acodec_id.name();
                } else {
                    strName = null;
                }
                if ("PCM".equals(strName) && this.LIZ.LJII.size() > 0) {
                    ByteCastSinkWrapper byteCastSinkWrapper = this.LIZ;
                    CopyOnWriteArraySet<InterfaceC646430PHa> copyOnWriteArraySet = byteCastSinkWrapper.LJII.get(byteCastSinkWrapper.LIZIZ);
                    if (copyOnWriteArraySet != null) {
                        ByteCastSinkWrapper byteCastSinkWrapper2 = this.LIZ;
                        Iterator<InterfaceC646430PHa> it = copyOnWriteArraySet.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ(j, bArr, i, i2, byteCastSinkWrapper2.LJIIZILJ);
                        }
                    }
                }
            }
        };
        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
        if (iHostContext == null || (string = Integer.valueOf(iHostContext.appId()).toString()) == null) {
            string = "";
        }
        String serverDeviceId = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getServerDeviceId();
        String strLIZIZ = LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appId: ");
        sb.append(string);
        sb.append(", deviceId: ");
        sb.append(serverDeviceId);
        sb.append(", deviceName: ");
        sb.append(strLIZIZ);
        ALogger.i("ByteCastSinkSetup", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(this.LIZIZ, "douyin_screencast")) {
            value = new SSettingKey<Boolean>() { // from class: X.0Or0
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue();
        } else {
            value = Boolean.FALSE;
        }
        Config.Builder builder = new Config.Builder();
        builder.setAppId(string);
        builder.setDeviceId(serverDeviceId);
        builder.setServiceName(LIZIZ());
        builder.setLocalProtocols("VastCast,ByteLink");
        builder.setProjectId("124de749-98f2-4f8f-a479-efbe58a556f6");
        builder.enableCallbackPcm(true);
        Intrinsics.checkNotNull(value);
        builder.enableAudioPlaying(value.booleanValue());
        builder.setSinkDataListener(iSinkDataListener);
        builder.setAppStateListener(appStateListener);
        builder.enableDebug(C06KB.LIZ.getValue().LJ());
        builder.setLogger(new ILogger() { // from class: X.1Bco
            @Override // com.byted.cast.common.api.ILogger
            public final void onVerbose(String str2, String str3) {
            }

            @Override // com.byted.cast.common.api.ILogger
            public final void onDebug(String str2, String str3) {
                if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                    ALogger.d(str2, str3);
                }
            }

            @Override // com.byted.cast.common.api.ILogger
            public final void onError(String str2, String str3) {
                if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                    ALogger.e(str2, str3);
                }
            }

            @Override // com.byted.cast.common.api.ILogger
            public final void onInfo(String str2, String str3) {
                if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                    ALogger.i(str2, str3);
                }
            }

            @Override // com.byted.cast.common.api.ILogger
            public final void onWarn(String str2, String str3) {
                if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                    ALogger.w(str2, str3);
                }
            }

            @Override // com.byted.cast.common.api.ILogger
            public final void onError(String str2, String str3, Throwable th) {
                if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                    ALogger.e(str2, str3);
                }
            }
        });
        Config configBuild = builder.build();
        this.LJIILLIIL = configBuild;
        if (configBuild != null) {
            ByteCastSink byteCastSinkLIZJ = LIZJ();
            Application applicationLIZ = C442650HHg.LIZ();
            Config config = this.LJIILLIIL;
            IInitListener iInitListener = new IInitListener(this) { // from class: X.1Bch
                public final /* synthetic */ ByteCastSinkWrapper LIZIZ;

                @Override // com.byted.cast.common.config.IInitListener
                public final void onSuccess() {
                    ALogger.i("ByteCastSinkSetup", "ws init onSuccess");
                    if (C274870AjC.LIZJ(str)) {
                        this.LIZIZ.LIZJ().LIZJ(33, str);
                    }
                    ByteCastSink byteCastSinkLIZJ2 = this.LIZIZ.LIZJ();
                    byteCastSinkLIZJ2.getClass();
                    Dispatcher.getInstance().runOnByteCastThread(new ARunnableS383S0100000_47(byteCastSinkLIZJ2, 5));
                    if (Intrinsics.areEqual(this.LIZIZ.LIZIZ, "external_camera")) {
                        this.LIZIZ.LIZJ().LIZJ(MessageConstant.MessageType.MESSAGE_NOTIFICATION, "运动相机连接中");
                    }
                    this.LIZIZ.getClass();
                }

                {
                    this.LIZIZ = this;
                }

                @Override // com.byted.cast.common.config.IInitListener
                public final void onError(int i, String str2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onError, errCode:");
                    sb2.append(i);
                    sb2.append(", errMsg: ");
                    sb2.append(str2);
                    ALogger.i("ByteCastSinkSetup", StringBuilderCache.release(sb2));
                    this.LIZIZ.getClass();
                }

                @Override // com.byted.cast.common.config.IInitListener
                public final void onFail(int i, String errMsg, Exception e) {
                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                    Intrinsics.checkNotNullParameter(e, "e");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onFail, errCode: ");
                    sb2.append(i);
                    sb2.append(", errMsg: ");
                    sb2.append(errMsg);
                    ALogger.i("ByteCastSinkSetup", StringBuilderCache.release(sb2));
                    this.LIZIZ.getClass();
                }
            };
            byteCastSinkLIZJ.getClass();
            Dispatcher.getInstance().runOnByteCastThread(new ARunnableS42S0400000_47(byteCastSinkLIZJ, config, applicationLIZ, iInitListener, 0));
        }
        LIZJ().LIZ.LJJIJL = new IQRListener() { // from class: X.1Bcm
            @Override // com.byted.cast.common.api.pin.IQRListener
            public final void onQRReady(String s) {
                Intrinsics.checkNotNullParameter(s, "s");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("qrcode content ready: ");
                sb2.append(s);
                ALogger.i("ByteCastSinkSetup", StringBuilderCache.release(sb2));
                ByteCastSinkWrapper byteCastSinkWrapper = this.LIZ;
                byteCastSinkWrapper.LJ = s;
                Function0<Unit> function0 = byteCastSinkWrapper.LIZJ;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        };
        if ("douyin_screencast".equals(this.LIZIZ)) {
            this.LJIJ = new CompositeDisposable();
            Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(LiveEvent.class).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(this, 10), 6));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            CompositeDisposable compositeDisposable = this.LJIJ;
            if (compositeDisposable != null) {
                compositeDisposable.add(disposableSubscribe);
            }
        }
    }
}
