package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scx.core.ISCXGameProxy;
import com.bytedance.scx.core.SCXMgr;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hamlet.api.WorldEngineType;
import com.ss.android.ugc.aweme.hamlet.impl.cache.VBUnityResModule;
import com.ss.android.ugc.aweme.hamlet.impl.message.VBChatModule;
import com.ss.android.ugc.aweme.hamlet.impl.perf.VBTimePerfModule;
import com.ss.android.ugc.aweme.hamlet.impl.recorder.VBRecorderModule;
import com.ss.android.ugc.aweme.hamlet.impl.rtc.VBCallRtcModule;
import com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.IRemoteCall;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeManager;
import com.ss.android.ugc.aweme.hamlet.impl.view.HamletMenuLynxView;
import com.ss.android.ugc.aweme.hamlet.impl.world.CommonCallModule;
import com.ss.android.ugc.aweme.hamlet.impl.world.FeCallModule;
import com.ss.android.ugc.aweme.hamlet.impl.world.UnityCallModule;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivityManager;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12R8, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12R8 {
    public static boolean LIZIZ;
    public static WorldActivity LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;
    public static final C12R8 LIZ = new C12R8();
    public static final C12RE LJI = new IRemoteCall() { // from class: X.12RE
        /* JADX WARN: Removed duplicated region for block: B:22:0x0052 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
        @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IRemoteCall
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void callRemote(org.json.JSONObject r4) {
            /*
                r3 = this;
                if (r4 == 0) goto L5b
                java.lang.String r0 = "target"
                java.lang.String r1 = r4.optString(r0)
            L8:
                r2 = 1
                if (r1 == 0) goto L53
                java.lang.String r0 = "getUnityPerfData"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 != 0) goto L33
                java.lang.String r0 = "recordMove"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 != 0) goto L33
                java.lang.String r0 = "recordRotate"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 != 0) goto L33
                java.lang.String r0 = "recordFOV"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 != 0) goto L33
                java.lang.String r0 = "syncGroupChatMessage"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto L53
            L33:
                boolean r0 = com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper.LIZ()
                if (r0 == 0) goto L50
                boolean r0 = com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper.LJIIIIZZ
                if (r0 == 0) goto L50
            L3d:
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "callUnity:"
                r1.append(r0)
                r1.append(r4)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                com.ss.android.ugc.aweme.hamlet.impl.vbridge.utils.VBridgeLogger.d(r0)
            L50:
                if (r4 != 0) goto L5d
                return
            L53:
                boolean r0 = X.C12R8.LJIIJJI(r4)
                if (r0 != 0) goto L33
                r2 = 0
                goto L3d
            L5b:
                r1 = 0
                goto L8
            L5d:
                com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity r0 = X.C12R8.LIZJ
                if (r0 != 0) goto L74
                com.bytedance.scx.core.SCXMgr r1 = com.bytedance.scx.core.SCXMgr.LIZ
                java.lang.String r0 = "SC"
                com.bytedance.scx.core.ISCXGameProxy r1 = r1.LIZIZ(r0)
            L69:
                if (r1 == 0) goto L73
                X.12RT r0 = new X.12RT
                r0.<init>(r2, r4)
                r1.LJIJI(r4, r0)
            L73:
                return
            L74:
                com.bytedance.scx.core.ISCXGameProxy r1 = com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivityManager.LIZIZ()
                goto L69
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C12RE.callRemote(org.json.JSONObject):void");
        }
    };
    public static final C12RB LJII = new C12RB();

    public static ISCXGameProxy LIZIZ() {
        return WorldActivityManager.LIZIZ();
    }

    public static boolean LJIIJ() {
        return LIZIZ() instanceof C12DM;
    }

    public static String LIZJ() {
        if (LJIIJ()) {
            return "xplay";
        }
        return C1799820wpN.LIZIZ.getValue();
    }

    public static void LJ() {
        LogUtil.LIZ("WorldController", "handleUnityDestroy");
        if (!C12RL.LIZ) {
            LIZLLL = false;
        }
    }

    public static boolean LJIIL() {
        WorldActivity worldActivity = LIZJ;
        if (worldActivity != null && !worldActivity.isFinishing()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LJIIIZ() {
        WorldTechMonitor.LIZ.injectSCXReporter();
        Lazy lazy = LogUtil.LIZ;
        C19797412Rd ability = LogUtil.LIZJ;
        Intrinsics.checkNotNullParameter(ability, "ability");
        C19802412Tb.LIZ = ability;
    }

    public static WorldEngineType LIZLLL() {
        ISCXGameProxy iSCXGameProxyLIZIZ = LIZIZ();
        if (iSCXGameProxyLIZIZ != null) {
            int i = C12RW.LIZ[iSCXGameProxyLIZIZ.LJFF().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return WorldEngineType.NONE;
                }
                return WorldEngineType.NATIVE;
            }
            return WorldEngineType.CLOUD_GAME;
        }
        return WorldEngineType.NONE;
    }

    public static void LJII() {
        LJIIIZ();
        SCXMgr.LIZJ = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init, context-->");
        sb.append(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication());
        C19802412Tb.LIZ("SCXMgr", StringBuilderCache.release(sb));
    }

    public final synchronized void LJI() {
        if (LIZIZ) {
            LogUtil.LIZ("WorldController", "init abort, already inited");
            return;
        }
        LogUtil.LIZ("WorldController", "init");
        Npth.addAttachUserData(new AttachUserData() { // from class: X.0hpU
            @Override // com.bytedance.crash.AttachUserData
            public final Map<? extends String, ? extends String> getUserData(CrashType crashType) throws JSONException {
                HashMap map = new HashMap();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("env", C1223300hpV.LIZIZ().getEnv());
                jSONObject.put("lane", C1223300hpV.LIZIZ().LIZIZ());
                jSONObject.put("isBoe", ((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).enableBoe());
                map.put("Hamlet/Mars/Env", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                return map;
            }
        }, CrashType.ALL);
        LJII();
        LJIIIIZZ();
        LIZIZ = true;
    }

    public static void LJFF() {
        boolean z;
        if (LIZLLL) {
            LogUtil.LJI("WorldController", "handleUnityInitEnd, already unityInitEnd");
            return;
        }
        LogUtil.LIZ("WorldController", "handleUnityInitEnd");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasWorldActivity:");
        if (LIZJ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        WorldTechMonitor.enterRoomFlow(0, "unity_initEnd_dy", StringBuilderCache.release(sb));
        LIZLLL = true;
        if (WorldActivityManager.LJIIIZ) {
            LogUtil.LIZ("WorldController", "handleUnityInitEnd, find worldActivity in background, pause engine");
            WorldActivityManager.LJIIIZ();
        } else {
            LJIILIIL();
        }
    }

    public static void LJIIIIZZ() {
        VBridgeManager.registerModule(new CommonCallModule("tunnel_fe_native"));
        VBridgeManager.registerModule(new CommonCallModule("tunnel_unity_native"));
        VBridgeManager.registerModule(new UnityCallModule());
        VBridgeManager.registerModule(new FeCallModule());
        VBridgeManager.registerModule(new VBCallRtcModule("tunnel_fe_native"));
        VBridgeManager.registerModule(new VBRecorderModule("tunnel_fe_native"));
        VBridgeManager.registerModule(new VBRecorderModule("tunnel_unity_native"));
        VBridgeManager.registerModule(new VBUnityResModule());
        VBridgeManager.registerModule(new VBTimePerfModule("tunnel_fe_native"));
        VBridgeManager.registerModule(new VBTimePerfModule("tunnel_unity_native"));
        VBridgeManager.registerModule(new VBChatModule("tunnel_fe_native"));
        VBridgeManager.initTunnel(VBridgeManager.TUNNEL_UNITY, LJI);
        VBridgeManager.initTunnel(VBridgeManager.TUNNEL_FE, LJII);
    }

    public static void LJIILIIL() {
        Long l;
        HamletMenuLynxView hamletMenuLynxView;
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryEnterRoom, worldActivity:");
        sb.append(LIZJ);
        sb.append(", unityInitEnd:");
        sb.append(LIZLLL);
        LogUtil.LIZ("WorldController", StringBuilderCache.release(sb));
        boolean z = false;
        if (DebugHelper.LIZ() && DebugHelper.LJIILJJIL) {
            WorldActivity worldActivity = LIZJ;
            if (worldActivity != null && (hamletMenuLynxView = worldActivity.d) != null) {
                hamletMenuLynxView.setVisibility(8);
            }
            LogUtil.LJI("WorldController", "tryEnterRoom abort, directLaunch mode");
            return;
        }
        if (LIZJ != null && LIZLLL) {
            if (DebugHelper.LIZ()) {
                z = DebugHelper.LIZIZ;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            if (DebugHelper.LIZ()) {
                l = DebugHelper.LIZJ;
            } else {
                l = null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (C12TL.LIZJ()) {
                if (boolValueOf != null) {
                    linkedHashMap.put("autoCreate", boolValueOf);
                }
                if (l != null) {
                    linkedHashMap.put("roomId", l.toString());
                }
            }
            C12QL.LIZ("enterRoom", linkedHashMap, null);
            return;
        }
        LogUtil.LJI("WorldController", "tryEnterRoom abort, not ready");
    }

    public static boolean LJIIJJI(JSONObject jSONObject) {
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("param");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("__VB_PARAM_HF__")) {
                return true;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.has("__VB_PARAM_HF__")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZ(boolean z, String str) {
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("closeWorld, finish:");
        sb.append(z);
        sb.append(", reason:");
        sb.append(str);
        LogUtil.LIZ("WorldController", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("reason:");
        sb2.append(str);
        String strRelease = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("finish:");
        sb3.append(z);
        WorldTechMonitor.containerFlow(0L, "closeWorld", strRelease, StringBuilderCache.release(sb3));
        C19762912Dw c19762912Dw = C19762912Dw.LIZ;
        if (C19762912Dw.LIZLLL()) {
            c19762912Dw.LIZIZ();
            LogUtil.LIZ("WorldController", "closeWorld cancelRecording");
        }
        LogUtil.LIZ("WorldController", "resetState");
        LJ = false;
        C12QL.LIZ("resetState", null, null);
        ISCXGameProxy iSCXGameProxyLIZIZ = LIZIZ();
        if (iSCXGameProxyLIZIZ != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("releaseEngine:");
            sb4.append(iSCXGameProxyLIZIZ);
            LogUtil.LIZ("WorldController", StringBuilderCache.release(sb4));
            SCXMgr.LIZ.LIZJ(iSCXGameProxyLIZIZ);
        }
        C12RG.LIZJ(false);
        if (z) {
            WorldTechMonitor.containerFlow(0L, "CloseActivity", null, null);
            WorldActivity worldActivity = LIZJ;
            if (worldActivity != null) {
                worldActivity.finish();
            }
        }
        if (str == null) {
            str = "CloseWorld";
        }
        WorldTechMonitor.monitorWorldPlayEnd(str);
    }
}
