package com.bytedance.android.live.platformplayer.effect;

import X.C0ZLU;
import X.C0ZZ2;
import X.C0ZZ6;
import X.C1765670vwI;
import X.C2359291HGy;
import X.C902420ZLp;
import X.C905480ZXj;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.effect.api.IMiddlewareEffectService;
import com.bytedance.android.live.platformplayer.effect.IPlayerEffectHelper;
import com.bytedance.android.live.platformplayer.effect.VrEffectDownloader;
import com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livehostapi.foundation.depend.IToolsPluginInstallCallback;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.host.ILivePlayerALogger;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.roomplayer.ComposerResult;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.PlayerError;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectCallback;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectInitConfigBuilder;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectMessageListener;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectResourceFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class VrEffectDownloader {
    public static final Set<String> LJI = new LinkedHashSet();
    public static String LJII = "";
    public boolean LJ;
    public long LIZ = -1;
    public long LIZIZ = -1;
    public long LIZJ = -1;
    public long LIZLLL = -1;
    public String LJFF = "";

    public final VideoEffectInitConfigBuilder LJ(final ILivePlayerClient player) {
        IPlayerEffectHelper iPlayerEffectHelperEffectHelper;
        Intrinsics.checkNotNullParameter(player, "player");
        final WeakReference weakReference = new WeakReference(player);
        VideoEffectCallback videoEffectCallback = new VideoEffectCallback() { // from class: X.0ZVn
            @Override // com.bytedance.android.livesdkapi.roomplayer.VideoEffectCallback
            public final void onResult(PlayerError error) {
                int i;
                Intrinsics.checkNotNullParameter(error, "error");
                if (error.getErrorCode() == 0) {
                    ILivePlayerClient iLivePlayerClient = weakReference.get();
                    if (iLivePlayerClient != null) {
                        VrEffectDownloader vrEffectDownloader = this;
                        boolean zIsVrEffectPlusVersion = iLivePlayerClient.isVrEffectPlusVersion();
                        if (zIsVrEffectPlusVersion) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        iLivePlayerClient.setVrEffectLiteMode(i);
                        iLivePlayerClient.setEnable(true, 2);
                        if (zIsVrEffectPlusVersion) {
                            vrEffectDownloader.getClass();
                            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(IRoom.class);
                            if (filter != null && (filter instanceof IMiddlewareRoomFilter)) {
                                ((IMiddlewareRoomFilter) filter).LIZ();
                            }
                        }
                        if (vrEffectDownloader.LJFF.length() > 0) {
                            vrEffectDownloader.LIZ(iLivePlayerClient, vrEffectDownloader.LJFF, CollectionsKt__CollectionsKt.emptyList());
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("init success set enable,player=");
                    sb.append(player);
                    C0ZZ2.LIZJ("LiveVrEffect_VrEffectDownloader", StringBuilderCache.release(sb));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("error=");
                sb2.append(error);
                C0ZZ2.LJ(StringBuilderCache.release(sb2));
            }
        };
        VideoEffectMessageListener videoEffectMessageListener = new VideoEffectMessageListener() { // from class: X.0ZXg
            @Override // com.bytedance.android.livesdkapi.roomplayer.VideoEffectMessageListener
            public final void onMessage(int i, long j, long j2, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMessage=");
                sb.append(i);
                sb.append(',');
                sb.append(j);
                sb.append(',');
                sb.append(j2);
                sb.append('.');
                sb.append(str);
                C0ZZ2.LIZJ("LiveVrEffect_VrEffectDownloader", StringBuilderCache.release(sb));
                if (i != 40 || j != 104 || j2 != 1000001 || str == null) {
                    return;
                }
                ILivePlayerClient iLivePlayerClient = weakReference.get();
                C422301dq c422301dq = (C422301dq) GsonProtectorUtils.fromJson(new Gson(), str, C422301dq.class);
                if (iLivePlayerClient != null) {
                    iLivePlayerClient.updateVrEffectContextId(c422301dq.LIZIZ());
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("message to setup layer,unicId=");
                sb2.append(c422301dq.LIZIZ());
                sb2.append(",player=");
                sb2.append(iLivePlayerClient);
                C0ZZ2.LIZJ("LiveVrEffect_VrEffectDownloader", StringBuilderCache.release(sb2));
            }
        };
        final C1765670vwI c1765670vwI = new C1765670vwI();
        VideoEffectResourceFinder videoEffectResourceFinder = new VideoEffectResourceFinder() { // from class: X.0Zc0
            @Override // com.bytedance.android.livesdkapi.roomplayer.VideoEffectResourceFinder
            public final long createNativeResourceFinder(long j) {
                try {
                    j = c1765670vwI.createNativeResourceFinder(j);
                    return j;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.pla7.ef.VrEffectDownloader$getVrEffectConfigBuilder$resourceFinder$1", "createNativeResourceFinder", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return j;
                }
            }

            @Override // com.bytedance.android.livesdkapi.roomplayer.VideoEffectResourceFinder
            public final void release(long j) {
                try {
                    c1765670vwI.release(j);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.pla7.ef.VrEffectDownloader$getVrEffectConfigBuilder$resourceFinder$1", "rel", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        };
        ILivePlatformPlayerService iLivePlatformPlayerService = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class);
        if (iLivePlatformPlayerService != null && (iPlayerEffectHelperEffectHelper = iLivePlatformPlayerService.effectHelper()) != null) {
            return IPlayerEffectHelper.DefaultImpls.obtainBuilder$default(iPlayerEffectHelperEffectHelper, null, false, null, null, null, videoEffectMessageListener, videoEffectCallback, videoEffectResourceFinder, 31, null);
        }
        return null;
    }

    public final void LIZIZ(ILivePlayerClient playerClient, C902420ZLp c902420ZLp) {
        boolean z;
        Intrinsics.checkNotNullParameter(playerClient, "playerClient");
        if (C0ZLU.LIZ.getValue().booleanValue()) {
            return;
        }
        if (c902420ZLp.LIZ > 0) {
            z = true;
        } else {
            z = false;
        }
        long j = c902420ZLp.LIZJ;
        if (j <= 0) {
            C0ZZ2.LIZJ("LiveVrEffect_VrEffectDownloader", "illegal material id");
        } else if (z) {
            LIZJ(playerClient, String.valueOf(j));
        }
    }

    public final void LIZJ(final ILivePlayerClient playerClient, final String str) {
        ILivePlayerALogger iLivePlayerALoggerAlog;
        LivePlayerClient livePlayerClient;
        C905480ZXj playerContext;
        ILiveLogFilter filter;
        Intrinsics.checkNotNullParameter(playerClient, "playerClient");
        if (C0ZLU.LIZ.getValue().booleanValue()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("effectid=");
        sb.append(str);
        C0ZZ2.LIZJ("LiveVrEffect_VrEffectDownloader", StringBuilderCache.release(sb));
        if (str == null) {
            str = LJII;
        } else {
            LJII = str;
        }
        if (str.length() == 0) {
            return;
        }
        final boolean zIsVrEffectPlusVersion = playerClient.isVrEffectPlusVersion();
        if (zIsVrEffectPlusVersion && (filter = MiddlewareLiveLogger.inst().getFilter(IRoom.class)) != null && (filter instanceof IMiddlewareRoomFilter)) {
            ((IMiddlewareRoomFilter) filter).LIZ();
        }
        if (this.LIZ < 0) {
            this.LIZ = System.currentTimeMillis();
        }
        boolean z = LiveFlavorUtils.isDylite;
        if (!z && !LiveFlavorUtils.LIZIZ && !LiveFlavorUtils.LIZJ) {
            LIZLLL(playerClient, str, zIsVrEffectPlusVersion);
            return;
        }
        Context context = null;
        if ((playerClient instanceof LivePlayerClient) && (livePlayerClient = (LivePlayerClient) playerClient) != null && (playerContext = livePlayerClient.getPlayerContext()) != null) {
            context = playerContext.a;
        }
        final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.live.platformplayer.effect.VrEffectDownloader$checkAndUpdateVrEffectResource$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                this.this$0.LIZLLL(playerClient, str, zIsVrEffectPlusVersion);
                return Unit.INSTANCE;
            }
        };
        if (!z && !LiveFlavorUtils.LIZIZ && !LiveFlavorUtils.LIZJ) {
            return;
        }
        if (((IMiddlewareHostApp) ServiceManager.LJIIJ(IMiddlewareHostApp.class)).isToolsPluginReady()) {
            C0ZZ2.LJII("LiveVrEffect_VrEffectDownloader", "tools plugin is ready");
            function0.invoke();
            return;
        }
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayer.playerService().hostService();
        if (iLivePlayerHostServiceHostService != null && (iLivePlayerALoggerAlog = iLivePlayerHostServiceHostService.alog()) != null) {
            iLivePlayerALoggerAlog.w("LiveVrEffect_VrEffectDownloader", "tools plugin is not ready try install");
        } else {
            Intrinsics.checkNotNull("tools plugin is not ready try install");
        }
        IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
        if (iMiddlewareHostApp == null) {
            return;
        }
        iMiddlewareHostApp.installToolsPlugin(context, new IToolsPluginInstallCallback() { // from class: X.0ZZ4
            @Override // com.bytedance.android.livehostapi.foundation.depend.IToolsPluginInstallCallback
            public final void onSuccess() {
                function0.invoke();
                C0ZZ2.LJII("LiveVrEffect_VrEffectDownloader", "tools plugin install success");
            }

            @Override // com.bytedance.android.livehostapi.foundation.depend.IToolsPluginInstallCallback
            public final void onFailure(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                C0ZZ2.LJ("tools plugin install failed");
            }
        });
    }

    public final void LIZLLL(ILivePlayerClient playerClient, final String effectId, final boolean z) {
        C0ZZ6 c0zz6VrEffectService;
        Intrinsics.checkNotNullParameter(playerClient, "playerClient");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        IMiddlewareEffectService iMiddlewareEffectService = (IMiddlewareEffectService) ServiceManager.getService(IMiddlewareEffectService.class);
        if (iMiddlewareEffectService != null && (c0zz6VrEffectService = iMiddlewareEffectService.vrEffectService()) != null) {
            C0ZZ2.LIZJ("LiveVrEffect_VrEffectDownloader", "do download effect");
            c0zz6VrEffectService.LIZ(new ALambdaS495S0200000_22(this, playerClient, 20), effectId, new Function0<Unit>() { // from class: com.bytedance.android.live.platformplayer.effect.VrEffectDownloader$doDownloadEffect$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    this.this$0.LJFF(effectId, false, z);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final void LIZ(final ILivePlayerClient iLivePlayerClient, String str, List<String> list) {
        int size;
        String[] strArr;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (size <= 0 || list == null || (strArr = (String[]) list.toArray(new String[0])) == null) {
            strArr = new String[]{""};
        }
        String[] strArr2 = (String[]) CollectionsKt__CollectionsJVMKt.listOf(str).toArray(new String[0]);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEffectResource,path=");
        sb.append(str);
        sb.append(",player=");
        sb.append(iLivePlayerClient);
        C0ZZ2.LIZJ("LiveVrEffect_VrEffectDownloader", StringBuilderCache.release(sb));
        LJI.add(str);
        if (this.LIZJ < 0) {
            this.LIZJ = System.currentTimeMillis();
        }
        this.LJFF = str;
        final boolean zIsVrEffectPlusVersion = iLivePlayerClient.isVrEffectPlusVersion();
        iLivePlayerClient.appendComposerNodes(strArr2, strArr, new ComposerResult() { // from class: X.0ZZ3
            @Override // com.bytedance.android.livesdkapi.roomplayer.ComposerResult
            public final void onResult(int i) {
                boolean z;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setResourceRet=");
                sb2.append(i);
                sb2.append(",player=");
                sb2.append(iLivePlayerClient);
                C0ZZ2.LJII("LiveVrEffect_VrEffectDownloader", StringBuilderCache.release(sb2));
                VrEffectDownloader vrEffectDownloader = this;
                if (vrEffectDownloader.LIZLLL < 0) {
                    vrEffectDownloader.LIZLLL = System.currentTimeMillis();
                }
                VrEffectDownloader vrEffectDownloader2 = this;
                Set<String> set = VrEffectDownloader.LJI;
                String str2 = VrEffectDownloader.LJII;
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                vrEffectDownloader2.LJFF(str2, z, zIsVrEffectPlusVersion);
            }
        });
    }

    public final void LJFF(String str, boolean z, boolean z2) {
        String str2;
        String str3;
        if (this.LJ) {
            return;
        }
        this.LJ = true;
        long j = this.LIZLLL;
        long j2 = j - this.LIZJ;
        long j3 = this.LIZIZ;
        long j4 = this.LIZ;
        long j5 = j3 - j4;
        long j6 = j - j4;
        if (j2 >= 0 && j2 <= 10000000 && j5 >= 0 && j5 <= 10000000) {
            HashMap map = new HashMap();
            if (z2) {
                str2 = "6dof";
            } else {
                str2 = "non_6dof";
            }
            map.put("vr_6dof_type", str2);
            map.put("material_duration_all", String.valueOf(j6));
            map.put("sever_material_duration", String.valueOf(j5));
            map.put("client_material_duration", String.valueOf(j2));
            if (z) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            map.put("material_load_state", str3);
            map.put("material_id", str);
            C2359291HGy.LIZLLL().sendLog("livesdk_vr_effect_duration", map, new Object[0]);
        }
    }
}
