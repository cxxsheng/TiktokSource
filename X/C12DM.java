package X;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.cloudplay.common.model.CloudGameState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.constants.SCXError;
import com.bytedance.scx.core.CreateXplayEngineData;
import com.bytedance.scx.core.ISCXGameProxy;
import com.bytedance.scx.core.SCXEventName;
import com.bytedance.scx.core.SCXMgr;
import com.bytedance.scx.utils.SCXMonitor;
import com.bytedance.scx.utils.ScxPool;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.plugin.xground.ground.ab.XplayABImpl;
import com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameBizInterface;
import com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueState;
import com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueStateListener;
import com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueToken;
import com.ss.android.ugc.aweme.plugin.xground.player.api.IResolutionInfo;
import com.ss.android.ugc.aweme.plugin.xground.player.api.VideoRecord;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XGroundPlayerService;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XplayManagerInterface;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XplayStartParams;
import com.ss.android.ugc.aweme.plugin.xground.player.api.XplayViewInterface;
import com.ss.android.ugc.aweme.plugin.xground.player.api.ab.XplayABService;
import com.ss.android.ugc.aweme.plugin.xground.player.depend.XGroundPlayerDependImpl;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.BuildConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12DM, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12DM extends ISCXGameProxy {
    public final CreateXplayEngineData LIZLLL;
    public final String LJ;
    public XplayViewInterface LJFF;
    public XplayManagerInterface LJI;
    public CloudGameBizInterface LJII;
    public C12DT LJIIIIZZ;
    public C19760812Db LJIIIZ;
    public View LJIIJ;
    public IQueueToken LJIIJJI;
    public VideoRecord LJIIL;
    public boolean LJIILIIL;
    public InterfaceC1775540wCD LJIILJJIL;
    public String LJIILL;
    public final Map<String, Object> LJIILLIIL;
    public final C12DX LJIIZILJ;

    public static void LJJIIJZLJL(SurfaceView surfaceView, Bitmap bitmap, PixelCopyOnPixelCopyFinishedListenerC1757860vjh pixelCopyOnPixelCopyFinishedListenerC1757860vjh, TransmitHandler transmitHandler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(surfaceView, bitmap, pixelCopyOnPixelCopyFinishedListenerC1757860vjh, transmitHandler);
            return;
        }
        Object[] objArr = {surfaceView, bitmap, pixelCopyOnPixelCopyFinishedListenerC1757860vjh, transmitHandler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(surfaceView, bitmap, pixelCopyOnPixelCopyFinishedListenerC1757860vjh, transmitHandler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/SurfaceView;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(-162735811);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(surfaceView, bitmap, pixelCopyOnPixelCopyFinishedListenerC1757860vjh, transmitHandler);
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LIZ(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJIILIIL() {
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJIILL() {
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJIIZILJ() {
        this.LJIIJ = null;
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJIJJ(JSONObject msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJJIII() {
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJJIIJ() {
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final SCXMgr.EngineType LJFF() {
        return SCXMgr.EngineType.Xplay;
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final boolean LJIIJ() {
        return this.LJIILIIL;
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final boolean LJIIIZ() {
        XplayViewInterface xplayViewInterface = this.LJFF;
        if (xplayViewInterface != null) {
            return xplayViewInterface.isEnableAudio();
        }
        return false;
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final JSONObject LJ() throws JSONException {
        CloudGameState cloudGameState;
        XplayViewInterface xplayViewInterface = this.LJFF;
        if (xplayViewInterface != null && (cloudGameState = xplayViewInterface.getCloudGameState()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("logId", cloudGameState.getInitLogId());
            jSONObject.put("core", cloudGameState.getCore());
            jSONObject.put("supplierSdkType", cloudGameState.getSupplierSdkType());
            jSONObject.put("roomId", cloudGameState.getRoomId());
            return jSONObject;
        }
        return new JSONObject();
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LIZJ() {
        String str = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exit,last state:");
        sb.append(this.LIZ.name());
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        LJIL(ISCXGameProxy.State.RELEASING);
        XplayViewInterface xplayViewInterface = this.LJFF;
        if (xplayViewInterface != null) {
            xplayViewInterface.stop(true);
        }
        XplayManagerInterface xplayManagerInterface = this.LJI;
        if (xplayManagerInterface != null) {
            xplayManagerInterface.release();
        }
        this.LJIIJ = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        C19760812Db c19760812Db = this.LJIIIZ;
        if (c19760812Db != null) {
            C19802412Tb.LIZ("XplayGameListener", BuildConfig.BUILD_TYPE);
            Lazy lazy = ScxPool.LIZ;
            C12DZ runnable = c19760812Db.LJ;
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            QmiHandler.removeCallbacks2((Handler) ScxPool.LIZIZ.getValue(), runnable);
        }
        this.LJIIIZ = null;
        LJIL(ISCXGameProxy.State.RELEASED);
        this.LJIILJJIL = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [org.json.JSONObject] */
    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final JSONObject LIZLLL() throws JSONException {
        String debugInfo;
        List<IResolutionInfo> supportResolutionInfos;
        IResolutionInfo currentResolutionInfo;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("engine_type", "xplay");
        jSONObject.put("engine_state", this.LIZ.name());
        XplayViewInterface xplayViewInterface = this.LJFF;
        if (xplayViewInterface != null && (debugInfo = xplayViewInterface.getDebugInfo()) != null) {
            try {
                debugInfo = new JSONObject(debugInfo);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.scx.eng.xpl.XplayGameEngineProxy", "gdei", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            debugInfo = null;
        }
        jSONObject.put("cloudInfo", debugInfo);
        XplayViewInterface xplayViewInterface2 = this.LJFF;
        if (xplayViewInterface2 != null && (currentResolutionInfo = xplayViewInterface2.getCurrentResolutionInfo()) != null) {
            jSONObject.put("currentResolution", C12DR.LIZ(currentResolutionInfo));
        }
        XplayViewInterface xplayViewInterface3 = this.LJFF;
        if (xplayViewInterface3 != null && (supportResolutionInfos = xplayViewInterface3.getSupportResolutionInfos()) != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = supportResolutionInfos.iterator();
            while (it.hasNext()) {
                jSONArray.put(C12DR.LIZ((IResolutionInfo) it.next()));
            }
            jSONObject.put("supportResolution", jSONArray);
        }
        return jSONObject;
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final boolean LJIIJJI() {
        String upperCase;
        CloudGameState cloudGameState;
        String core;
        XplayViewInterface xplayViewInterface = this.LJFF;
        if (xplayViewInterface != null && (cloudGameState = xplayViewInterface.getCloudGameState()) != null && (core = cloudGameState.getCore()) != null) {
            upperCase = core.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = "";
        }
        if (!Intrinsics.areEqual(upperCase, "VEG2") && !Intrinsics.areEqual(upperCase, "VEG3")) {
            if (this.LIZLLL.getSupportOrientationCoreList() != null && this.LIZLLL.getSupportOrientationCoreList().contains(upperCase)) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJIILJJIL() {
        String str = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pause, mState:");
        sb.append(this.LIZ.name());
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        if (LJIILLIIL()) {
            XplayViewInterface xplayViewInterface = this.LJFF;
            if (xplayViewInterface != null) {
                xplayViewInterface.pausePlay();
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("state:");
        sb2.append(this.LIZ);
        sb2.append(" not valid");
        SCXMonitor.LIZ("xplay_pause", StringBuilderCache.release(sb2));
        String str2 = this.LJ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("pause abort, state:");
        sb3.append(this.LIZ);
        sb3.append(" not valid");
        C19802412Tb.LIZIZ(str2, StringBuilderCache.release(sb3));
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJIJ() {
        String str = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resume, mState:");
        sb.append(this.LIZ.name());
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        if (LJIILLIIL()) {
            XplayViewInterface xplayViewInterface = this.LJFF;
            if (xplayViewInterface != null) {
                xplayViewInterface.resumePlay();
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("state:");
        sb2.append(this.LIZ);
        sb2.append(" not valid");
        SCXMonitor.LIZ("xplay_resume", StringBuilderCache.release(sb2));
        String str2 = this.LJ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("resume abort, state:");
        sb3.append(this.LIZ);
        sb3.append(" not valid");
        C19802412Tb.LIZIZ(str2, StringBuilderCache.release(sb3));
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJJI() {
        String str = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start,last state:");
        sb.append(this.LIZ.name());
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        if (this.LIZ == ISCXGameProxy.State.INITIALIZED) {
            XplayViewInterface xplayViewInterface = this.LJFF;
            if (xplayViewInterface != null) {
                xplayViewInterface.play();
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("state:");
        sb2.append(this.LIZ);
        sb2.append(" not valid");
        SCXMonitor.LIZ("xplay_start", StringBuilderCache.release(sb2));
        String str2 = this.LJ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("start abort, state:");
        sb3.append(this.LIZ);
        sb3.append(" not valid");
        C19802412Tb.LIZIZ(str2, StringBuilderCache.release(sb3));
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJJII() {
        CloudGameState cloudGameState;
        CloudGameBizInterface cloudGameBizInterface;
        String str = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopRecording: ");
        sb.append(this.LJIIL);
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        VideoRecord videoRecord = this.LJIIL;
        if (videoRecord != null) {
            CloudGameBizInterface cloudGameBizInterface2 = this.LJII;
            if (cloudGameBizInterface2 != null) {
                cloudGameBizInterface2.stopVideoRecord(videoRecord);
            }
        } else {
            InterfaceC1775540wCD interfaceC1775540wCD = this.LJIILJJIL;
            if (interfaceC1775540wCD != null) {
                interfaceC1775540wCD.onRecordError(-1, "[stopRecording]stop before real start.");
            }
            C19802412Tb.LIZIZ(this.LJ, "stopRecording abort, videoRecord is null");
            XplayViewInterface xplayViewInterface = this.LJFF;
            if (xplayViewInterface != null && (cloudGameState = xplayViewInterface.getCloudGameState()) != null && cloudGameState.getSupplierSdkType() == 3 && (cloudGameBizInterface = this.LJII) != null) {
                cloudGameBizInterface.stopVideoRecord(null);
            }
        }
        LJJIJIIJI("stopRecording", false);
        this.LJIIL = null;
    }

    public final void LJJIIZI() {
        XplayABService xplayABServiceLIZJ;
        String strJoinToString$default;
        try {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(XplayABService.class, false);
            if (serviceFromMap != null) {
                xplayABServiceLIZJ = (XplayABService) serviceFromMap;
            } else {
                xplayABServiceLIZJ = XplayABImpl.LIZJ();
            }
            if (xplayABServiceLIZJ != null) {
                String str = this.LJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("rtcPodAbList: ");
                List<String> rtcPodAbList = this.LIZLLL.getRtcPodAbList();
                String strJoinToString$default2 = null;
                if (rtcPodAbList != null) {
                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(rtcPodAbList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                } else {
                    strJoinToString$default = null;
                }
                sb.append(strJoinToString$default);
                C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
                String str2 = this.LJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("middleWareAbList: ");
                List<String> middleWareAbList = this.LIZLLL.getMiddleWareAbList();
                if (middleWareAbList != null) {
                    strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(middleWareAbList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                }
                sb2.append(strJoinToString$default2);
                C19802412Tb.LIZ(str2, StringBuilderCache.release(sb2));
                List<String> rtcPodAbList2 = this.LIZLLL.getRtcPodAbList();
                if (rtcPodAbList2 != null) {
                    Map<String, Object> mapLIZIZ = xplayABServiceLIZJ.LIZIZ(XplayABService.ConfigType.RTC, rtcPodAbList2, this.LIZLLL.getAbEnvMap());
                    String str3 = this.LJ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("getExperimentConfigs result > rtcPodAbMap:");
                    sb3.append(mapLIZIZ);
                    C19802412Tb.LIZ(str3, StringBuilderCache.release(sb3));
                    if (!mapLIZIZ.isEmpty()) {
                        this.LJIILL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(mapLIZIZ));
                        String str4 = this.LJ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("clientLibraLabel:");
                        sb4.append(this.LJIILL);
                        C19802412Tb.LIZ(str4, StringBuilderCache.release(sb4));
                    }
                }
                List<String> middleWareAbList2 = this.LIZLLL.getMiddleWareAbList();
                if (middleWareAbList2 != null) {
                    Map<String, Object> mapLIZIZ2 = xplayABServiceLIZJ.LIZIZ(XplayABService.ConfigType.MIDDLEWARE, middleWareAbList2, this.LIZLLL.getAbEnvMap());
                    String str5 = this.LJ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("getExperimentConfigs result > middleWareAbMap:");
                    sb5.append(mapLIZIZ2);
                    C19802412Tb.LIZ(str5, StringBuilderCache.release(sb5));
                    this.LJIILLIIL.putAll(mapLIZIZ2);
                    return;
                }
                return;
            }
            C19802412Tb.LIZ(this.LJ, "abService is null when getExperimentConfigs");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.eng.xpl.XplayGameEngineProxy", "getExperimentConfigs", "java/lang/Exception", ProfileManager.VERSION);
            String str6 = this.LJ;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("getExperimentConfigs error:");
            sb6.append(e);
            C19802412Tb.LIZIZ(str6, StringBuilderCache.release(sb6));
            SCXMonitor.LIZIZ("getExperimentConfigs", e);
        }
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJIJJLI(boolean z) {
        XplayViewInterface xplayViewInterface = this.LJFF;
        if (xplayViewInterface != null) {
            xplayViewInterface.enableAudio(z);
        }
    }

    public C12DM(CreateXplayEngineData engineData) {
        Intrinsics.checkNotNullParameter(engineData, "engineData");
        this.LIZLLL = engineData;
        this.LJ = "XplayGameEngineProxy";
        this.LJIILLIIL = new LinkedHashMap();
        this.LJIIZILJ = new C12DX(this);
    }

    public static SurfaceView LJJIIZ(View view) {
        if (view instanceof SurfaceView) {
            return (SurfaceView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() > 0) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    Intrinsics.checkNotNull(childAt);
                    SurfaceView surfaceViewLJJIIZ = LJJIIZ(childAt);
                    if (surfaceViewLJJIIZ != null) {
                        return surfaceViewLJJIIZ;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public static JSONObject LJJIJ(VideoRecord videoRecord) throws JSONException {
        if (videoRecord != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("recordId", videoRecord.getRecordId());
            jSONObject.put("tos", videoRecord.LJ);
            jSONObject.put("status", videoRecord.getStatus());
            jSONObject.put("duration", videoRecord.LJI);
            jSONObject.put("videoSize", videoRecord.LJFF);
            jSONObject.put("maxSupportRecordTime", videoRecord.LIZJ);
            return jSONObject;
        }
        return new JSONObject();
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final View LJI(WorldActivity worldActivity) {
        View view = null;
        if (!LJIILLIIL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("state:");
            sb.append(this.LIZ);
            sb.append(" not valid");
            SCXMonitor.LIZ("Xplay_getGameView", StringBuilderCache.release(sb));
            return null;
        }
        if (this.LJIIJ == null) {
            XplayViewInterface xplayViewInterface = this.LJFF;
            if (xplayViewInterface != null) {
                view = xplayViewInterface.getView();
            }
            this.LJIIJ = view;
        }
        return this.LJIIJ;
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJIIIIZZ(WorldActivity worldActivity) {
        if (!(worldActivity instanceof FragmentActivity)) {
            SCXMonitor.LIZ("xplay_init", "context not FragmentActivity");
            SCXError.Companion.getClass();
            SCXError error = SCXError.ErrParamIllegal;
            Intrinsics.checkNotNullParameter(error, "error");
            ScxPool.LIZIZ(new RunnableC19795212Qh(this, error));
            return;
        }
        if (!XGroundPlayerDependImpl.LJ().isPluginInstalled()) {
            try {
                boolean zLoadPlugin = Mira.loadPlugin("com.ss.android.ugc.aweme.plugin.xground.player");
                C19802412Tb.LIZ(this.LJ, "load xground plugin result:" + zLoadPlugin);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.scx.eng.xpl.XplayGameEngineProxy", "chxplpluisrea2", "java/lang/Throwable", ProfileManager.VERSION);
                SCXMonitor.LIZIZ("checkXplayPluginIsReady", th);
            }
            SCXMonitor.LIZ("xplay_init", "xplay plugin not ready");
            SCXError.Companion.getClass();
            SCXError error2 = SCXError.ErrXplayPluginNotReady;
            Intrinsics.checkNotNullParameter(error2, "error");
            ScxPool.LIZIZ(new RunnableC19795212Qh(this, error2));
            return;
        }
        ISCXGameProxy.State state = this.LIZ;
        ISCXGameProxy.State state2 = ISCXGameProxy.State.INITIALIZING;
        if (state.compareTo(state2) >= 0) {
            String str = this.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init abort, state:");
            sb.append(this.LIZ);
            C19802412Tb.LJ(str, StringBuilderCache.release(sb));
            return;
        }
        C405550FoU.LJ("xplay_init", null);
        BdpHostInfo hostInfo = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo();
        String deviceId = hostInfo.getDeviceId(hostInfo.getAppId());
        String str2 = "";
        String str3 = ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo("").userId;
        LJIL(state2);
        XGroundPlayerService.Companion companion = XGroundPlayerService.Companion;
        this.LJI = companion.get().createXplayManager();
        boolean zEnableBoe = LocalTest.get().enableBoe();
        XplayManagerInterface xplayManagerInterface = this.LJI;
        if (xplayManagerInterface != null) {
            xplayManagerInterface.setBoeEvn(zEnableBoe);
        }
        String str4 = this.LJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init userId-->");
        sb2.append(str3);
        sb2.append(", deviceId -->");
        sb2.append(deviceId);
        sb2.append(", isBoeEnv:");
        sb2.append(zEnableBoe);
        C19802412Tb.LIZ(str4, StringBuilderCache.release(sb2));
        XGroundPlayerService xGroundPlayerService = companion.get();
        Intrinsics.checkNotNull(str3);
        Intrinsics.checkNotNull(deviceId);
        xGroundPlayerService.initialize(worldActivity, str3, deviceId);
        this.LJII = companion.get().createCloudGameBusiness(worldActivity);
        this.LJFF = companion.get().createXplayView(this.LJII);
        final ALambdaS923S0100000_39 aLambdaS923S0100000_39 = new ALambdaS923S0100000_39(this, 443);
        final ALambdaS923S0100000_39 aLambdaS923S0100000_392 = new ALambdaS923S0100000_39(this, 444);
        final ALambdaS923S0100000_39 aLambdaS923S0100000_393 = new ALambdaS923S0100000_39(this, 445);
        IQueueStateListener iQueueStateListener = new IQueueStateListener(aLambdaS923S0100000_39, aLambdaS923S0100000_392, aLambdaS923S0100000_393) { // from class: X.12DO
            public final Function1<IQueueToken, Unit> LIZ;
            public final Function1<IQueueToken, Unit> LIZIZ;
            public final Function1<IQueueToken, Unit> LIZJ;

            @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.IQueueStateListener
            public final void onStateChange(IQueueToken iQueueToken) {
                if (iQueueToken == null) {
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onStateChange -->state:");
                sb3.append(iQueueToken.getState());
                sb3.append(" -->ranking: ");
                sb3.append(iQueueToken.getRanking());
                sb3.append(" --> rankTotal:");
                sb3.append(iQueueToken.getRankTotal());
                sb3.append(" --> waitTime:");
                sb3.append(iQueueToken.getWaitTime());
                sb3.append(" --> surpass:");
                sb3.append(iQueueToken.getSurpass());
                C19802412Tb.LIZ("XPlayQueueListener", StringBuilderCache.release(sb3));
                IQueueState state3 = iQueueToken.getState();
                if (state3 != null) {
                    int i = C12C7.LIZ[state3.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                this.LIZJ.invoke(iQueueToken);
                                return;
                            }
                            return;
                        }
                        this.LIZIZ.invoke(iQueueToken);
                        return;
                    }
                    this.LIZ.invoke(iQueueToken);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aLambdaS923S0100000_39, "onQueueUpdate");
                Intrinsics.checkNotNullParameter(aLambdaS923S0100000_392, "onQueueReady");
                Intrinsics.checkNotNullParameter(aLambdaS923S0100000_393, "onQueueError");
                this.LIZ = aLambdaS923S0100000_39;
                this.LIZIZ = aLambdaS923S0100000_392;
                this.LIZJ = aLambdaS923S0100000_393;
            }
        };
        XplayViewInterface xplayViewInterface = this.LJFF;
        if (xplayViewInterface != null) {
            xplayViewInterface.setQueueStateListener(iQueueStateListener);
        }
        this.LJIIIZ = new C19760812Db(this, new ALambdaS870S0100000_39(this, 442), new ALambdaS870S0100000_39(this, 443), new ALambdaS923S0100000_39(this, 446));
        String str5 = this.LJ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("init cloudCore:");
        sb3.append(this.LIZLLL.getVendorCore());
        C19802412Tb.LIZ(str5, StringBuilderCache.release(sb3));
        try {
            ((LinkedHashMap) this.LJIILLIIL).clear();
            this.LJIILLIIL.putAll(this.LIZLLL.getExtra2Game());
            LJJIIZI();
            XplayStartParams xplayStartParams = new XplayStartParams();
            String gameId = this.LIZLLL.getGameId();
            Intrinsics.checkNotNullParameter(gameId, "<set-?>");
            xplayStartParams.LIZ = gameId;
            String channelId = this.LIZLLL.getChannelId();
            Intrinsics.checkNotNullParameter(channelId, "<set-?>");
            xplayStartParams.LIZIZ = channelId;
            if (StringExtKt.isNotNullOrEmpty(this.LJIILL)) {
                xplayStartParams.LIZ(this.LJIILL);
            }
            if (!this.LIZLLL.getExtra2Sever().isEmpty()) {
                Map<String, ? extends Object> extra2Sever = this.LIZLLL.getExtra2Sever();
                Intrinsics.checkNotNullParameter(extra2Sever, "<set-?>");
                xplayStartParams.LJIIIIZZ = extra2Sever;
            }
            Map<String, ? extends Object> map = this.LJIILLIIL;
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            xplayStartParams.LJII = map;
            if (this.LIZLLL.getInnerExtra() != null) {
                Map<String, ? extends Object> innerExtra = this.LIZLLL.getInnerExtra();
                Intrinsics.checkNotNullParameter(innerExtra, "<set-?>");
                xplayStartParams.LJIIIZ = innerExtra;
            }
            xplayStartParams.LIZLLL = this.LIZLLL.getHeight();
            xplayStartParams.LIZJ = this.LIZLLL.getWidth();
            String vendorCore = this.LIZLLL.getVendorCore();
            if (vendorCore != null) {
                str2 = vendorCore;
            }
            xplayStartParams.LJIIZILJ = str2;
            xplayStartParams.LJIIJJI = true;
            String str6 = this.LJ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("xplay init, gameId:");
            sb4.append(xplayStartParams.getGameId());
            sb4.append(", channel:");
            sb4.append(xplayStartParams.getChannel());
            sb4.append(", core:");
            sb4.append(xplayStartParams.getCore());
            sb4.append(", displayHeight:");
            sb4.append(xplayStartParams.getDisplayHeight());
            sb4.append(", displayWidth:");
            sb4.append(xplayStartParams.getDisplayWidth());
            C19802412Tb.LIZ(str6, StringBuilderCache.release(sb4));
            String str7 = this.LJ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("xplay init, clientLibraLabel:");
            sb5.append(xplayStartParams.getClientLibraLabel());
            C19802412Tb.LIZ(str7, StringBuilderCache.release(sb5));
            String str8 = this.LJ;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("xplay init, extra2Game:");
            sb6.append(xplayStartParams.getExtra2Game());
            sb6.append(", extra2Sever:");
            sb6.append(xplayStartParams.getExtra2Sever());
            sb6.append(", innerExtra:");
            sb6.append(xplayStartParams.getInnerExtra());
            C19802412Tb.LIZ(str8, StringBuilderCache.release(sb6));
            XplayViewInterface xplayViewInterface2 = this.LJFF;
            if (xplayViewInterface2 != null) {
                xplayViewInterface2.init(xplayStartParams, this.LJIIIZ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.eng.xpl.XplayGameEngineProxy", "init$scx_basic_release", "java/lang/Exception", ProfileManager.VERSION);
            SCXError.Companion.getClass();
            LJII(SCXError.ErrXplayInitError);
            LIZIZ(SCXEventName.XPLAY_INIT_CODE_FAILED, null);
            SCXMonitor.LIZIZ("xplay_init_error", e);
        }
    }

    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJIJI(JSONObject msg, C12RT c12rt) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C12DT c12dt = this.LJIIIIZZ;
        if (c12dt != null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(msg);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            XplayViewInterface xplayViewInterface = c12dt.LIZ;
            if (xplayViewInterface != null) {
                xplayViewInterface.sendCustomMessage(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, new C12DV(c12rt));
            }
        }
    }

    public final void LJJIJIIJI(String str, boolean z) {
        this.LJIILIIL = z;
        String str2 = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRecordingState,state:");
        sb.append(z);
        sb.append(",reason:");
        sb.append(str);
        C19802412Tb.LIZ(str2, StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [X.0vjh] */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, android.graphics.Bitmap] */
    @Override // com.bytedance.scx.core.ISCXGameProxy
    public final void LJJ(final C19762712Du c19762712Du, final String filePath) {
        View view;
        SurfaceView surfaceViewLJJIIZ;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        String str = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snapshot filePath:");
        sb.append(filePath);
        C19802412Tb.LIZ(str, StringBuilderCache.release(sb));
        if (Build.VERSION.SDK_INT < 24) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        XplayViewInterface xplayViewInterface = this.LJFF;
        if (xplayViewInterface != null && (view = xplayViewInterface.getView()) != null && (surfaceViewLJJIIZ = LJJIIZ(view)) != null) {
            if (surfaceViewLJJIIZ.getHolder().getSurface() == null) {
                C19802412Tb.LIZIZ(this.LJ, "snapshot abort, surface is null");
                c19762712Du.LIZ(0, 0, "", false);
                return;
            }
            if (!surfaceViewLJJIIZ.getHolder().getSurface().isValid()) {
                C19802412Tb.LIZIZ(this.LJ, "snapshot abort, surface is not valid");
                c19762712Du.LIZ(0, 0, "", false);
                return;
            }
            try {
                ?? Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(surfaceViewLJJIIZ.getWidth(), surfaceViewLJJIIZ.getHeight(), Bitmap.Config.ARGB_8888);
                objectRef.element = Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                ?? r2 = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0vjh
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i) {
                        final C12DM c12dm = this.LIZ;
                        final Bitmap bitmap = objectRef.element;
                        final String str2 = filePath;
                        final InterfaceC1757820vjd interfaceC1757820vjd = c19762712Du;
                        if (bitmap != null) {
                            c12dm.getClass();
                            ScxPool.LIZ(new Runnable() { // from class: X.0vjg
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() throws IOException {
                                    try {
                                        final File file = new File(str2);
                                        if (!file.exists()) {
                                            file.createNewFile();
                                        }
                                        final int width = bitmap.getWidth();
                                        final int height = bitmap.getHeight();
                                        Bitmap bitmap2 = bitmap;
                                        if (bitmap2 != null) {
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            bitmap2.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                                            fileOutputStream.flush();
                                            fileOutputStream.close();
                                        }
                                        Lazy lazy = ScxPool.LIZ;
                                        final InterfaceC1757820vjd interfaceC1757820vjd2 = interfaceC1757820vjd;
                                        ScxPool.LIZIZ(new Runnable() { // from class: X.0vjc
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                InterfaceC1757820vjd interfaceC1757820vjd3 = interfaceC1757820vjd2;
                                                if (interfaceC1757820vjd3 != null) {
                                                    interfaceC1757820vjd3.LIZ(width, height, file.getAbsolutePath(), true);
                                                }
                                            }
                                        });
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.scx.eng.xpl.XplayGameEngineProxy$saveBitmapToFile$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                        String str3 = c12dm.LJ;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("snapshot error:");
                                        sb2.append(e.getMessage());
                                        C19802412Tb.LIZIZ(str3, StringBuilderCache.release(sb2));
                                        Lazy lazy2 = ScxPool.LIZ;
                                        final InterfaceC1757820vjd interfaceC1757820vjd3 = interfaceC1757820vjd;
                                        ScxPool.LIZIZ(new Runnable() { // from class: X.0vje
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                InterfaceC1757820vjd interfaceC1757820vjd4 = interfaceC1757820vjd3;
                                                if (interfaceC1757820vjd4 != null) {
                                                    interfaceC1757820vjd4.LIZ(0, 0, "", false);
                                                }
                                            }
                                        });
                                    }
                                }
                            });
                        } else {
                            C19802412Tb.LIZIZ(c12dm.LJ, "snapshot bitmap null");
                            ScxPool.LIZIZ(new Runnable() { // from class: X.0vjf
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    InterfaceC1757820vjd interfaceC1757820vjd2 = interfaceC1757820vjd;
                                    if (interfaceC1757820vjd2 != null) {
                                        interfaceC1757820vjd2.LIZ(0, 0, "", false);
                                    }
                                }
                            });
                        }
                    }
                };
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "XplayGameEngineProxy_snapshot");
                LJJIIJZLJL(surfaceViewLJJIIZ, Com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, r2, transmitHandler);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.scx.eng.xpl.XplayGameEngineProxy", "snapshot", "java/lang/Throwable", ProfileManager.VERSION);
                String str2 = this.LJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("snapshot error:");
                sb2.append(th.getMessage());
                C19802412Tb.LIZIZ(str2, StringBuilderCache.release(sb2));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.12DN] */
    @Override // com.bytedance.scx.core.ISCXGameProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI(boolean r6, java.lang.String r7, final X.InterfaceC1775540wCD r8) {
        /*
            r5 = this;
            java.lang.String r0 = "filePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r2 = r5.LJ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "startRecording filePath:"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C19802412Tb.LIZ(r2, r0)
            r5.LJIILJJIL = r8
            if (r8 == 0) goto L24
            java.lang.String r1 = "xplay"
            r0 = 0
            r8.onRecordStart(r1, r0)
        L24:
            java.lang.String r0 = "startRecording"
            r4 = 1
            r5.LJJIJIIJI(r0, r4)
            com.bytedance.scx.core.CreateXplayEngineData r0 = r5.LIZLLL
            java.lang.Integer r1 = r0.getLlamaRecordQuality()
            if (r1 == 0) goto L74
            int r0 = r1.intValue()
            if (r0 != 0) goto L61
            com.ss.android.ugc.aweme.plugin.xground.player.api.LLamaRecordQuality r3 = com.ss.android.ugc.aweme.plugin.xground.player.api.LLamaRecordQuality.Low
        L3a:
            java.lang.String r2 = r5.LJ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "startRecording llamaRecordQuality:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C19802412Tb.LIZ(r2, r0)
            com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameBizInterface r2 = r5.LJII
            if (r2 == 0) goto L60
            X.12DN r1 = new X.12DN
            r1.<init>()
            com.ss.android.ugc.aweme.plugin.xground.player.api.VideoRecordRequest r0 = new com.ss.android.ugc.aweme.plugin.xground.player.api.VideoRecordRequest
            r0.<init>(r3, r1, r4)
            r2.startVideoRecord(r0)
        L60:
            return
        L61:
            int r0 = r1.intValue()
            if (r0 != r4) goto L6a
            com.ss.android.ugc.aweme.plugin.xground.player.api.LLamaRecordQuality r3 = com.ss.android.ugc.aweme.plugin.xground.player.api.LLamaRecordQuality.Middle
            goto L3a
        L6a:
            int r1 = r1.intValue()
            r0 = 2
            if (r1 != r0) goto L74
            com.ss.android.ugc.aweme.plugin.xground.player.api.LLamaRecordQuality r3 = com.ss.android.ugc.aweme.plugin.xground.player.api.LLamaRecordQuality.High
            goto L3a
        L74:
            com.ss.android.ugc.aweme.plugin.xground.player.api.LLamaRecordQuality r3 = com.ss.android.ugc.aweme.plugin.xground.player.api.LLamaRecordQuality.High
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C12DM.LJJIFFI(boolean, java.lang.String, X.0wCD):void");
    }
}
