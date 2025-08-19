package X;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.model.LiveStreamData;
import com.bytedance.android.livesdk.player.monitor.LivePlayerExceptionLogger;
import com.bytedance.android.livesdk.player.monitor.NewPlayerTrafficMonitor;
import com.bytedance.android.livesdk.player.utils.PlayerGsonHelper;
import com.bytedance.android.livesdk.player.utils.PlayerNetworkUtils;
import com.bytedance.android.livesdkapi.host.HostDataKey;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerMonitorConfig;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.liveplayer.model.c;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZYo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905790ZYo implements C0ZRS, InterfaceC905830ZYs {
    public final LivePlayerClient LIZ;
    public final InterfaceC905830ZYs LIZIZ;
    public boolean LIZJ;
    public final C905800ZYp LIZLLL;
    public final C0ZYM LJ;
    public final C905820ZYr LJFF;
    public final Lazy LJI;
    public String LJII;
    public String LJIIIIZZ;

    @Override // X.InterfaceC905830ZYs
    public final Map<String, String> LIZ() {
        return this.LIZIZ.LIZ();
    }

    @Override // X.InterfaceC905830ZYs
    public final String LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZIZ.LIZJ(key);
    }

    @Override // X.InterfaceC905830ZYs
    public final void LIZLLL() {
        this.LIZIZ.LIZLLL();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap LJIIL() {
        /*
            com.bytedance.android.livesdk.player.LivePlayerService r0 = com.bytedance.android.livesdk.player.LivePlayerService.INSTANCE
            com.bytedance.android.livesdkapi.host.ILivePlayerHostService r0 = r0.hostService()
            if (r0 == 0) goto L19
            boolean r1 = r0.isLocalTest()
            r0 = 1
            if (r1 != r0) goto L19
        Lf:
            r1 = 36
            if (r0 == 0) goto L1b
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>(r1)
            return r0
        L19:
            r0 = 0
            goto Lf
        L1b:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C905790ZYo.LJIIL():java.util.HashMap");
    }

    public final JSONObject LJIIIIZZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : LJII().entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    public final boolean LJIIJJI() {
        View selfView;
        Context context;
        IRenderView renderView = this.LIZ.getRenderView();
        if (renderView == null || (selfView = renderView.getSelfView()) == null || (context = selfView.getContext()) == null || !(context instanceof ContextWrapper) || ((ContextWrapper) context).getBaseContext() == null) {
            return false;
        }
        return true;
    }

    @Override // X.C0ZRS
    public final Map<String, String> LIZIZ() {
        String str;
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("has_switched_network", this.LIZIZ.LIZJ("has_switched_network"));
        pairArr[1] = TuplesKt.to("cellular_play_time", this.LIZIZ.LIZJ("cellular_play_time"));
        pairArr[2] = TuplesKt.to("play_time", this.LIZIZ.LIZJ("play_time"));
        pairArr[3] = TuplesKt.to("cellular_total_download_size", this.LIZIZ.LIZJ("cellular_total_download_size"));
        pairArr[4] = TuplesKt.to("total_download_size", this.LIZIZ.LIZJ("total_download_size"));
        if (this.LIZJ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[5] = TuplesKt.to("switch_network_occurred_during_playback", str);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    @Override // X.C0ZRS
    public final HashMap<String, String> LJ() {
        Map<String, String> mapEmptyMap;
        HashMap<String, String> mapLJIIL = LJIIL();
        C905530ZXo featureManager = this.LIZ.getFeatureManager();
        if (featureManager != null) {
            mapEmptyMap = featureManager.LIZIZ();
        } else {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        mapLJIIL.putAll(mapEmptyMap);
        mapLJIIL.put("identifier", this.LIZ.identifier());
        mapLJIIL.put("render_view_type", LJIIZILJ(this.LIZ));
        mapLJIIL.put("create_scene", this.LIZ.context().LIZIZ.LIZ());
        mapLJIIL.put("use_scene", this.LIZ.context().LIZJ.LIZ());
        LJIIIZ(true, mapLJIIL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("assembleNpthParams: ");
        sb.append(mapLJIIL);
        C0ZZ2.LJI(StringBuilderCache.release(sb));
        return mapLJIIL;
    }

    public final Map<String, String> LJI() {
        String str;
        HashMap map = new HashMap();
        String value = this.LIZ.getEventHub().getPlayerMediaError().getValue();
        String str2 = "un_know";
        if (value != null) {
            try {
                Object objFromJson = PlayerGsonHelper.LIZ().fromJson(value, (Class) new HashMap().getClass());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                str = (String) ((HashMap) objFromJson).get("error_code");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.mon.liv79", "ass2erp", "java/lang/Exception", ProfileManager.VERSION);
                StackTraceElement[] stackTrace = e.getStackTrace();
                Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                C0ZZ2.LIZIZ(ArraysKt___ArraysKt.joinToString$default(stackTrace, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
                str = "un_know";
            }
            if (str != null) {
                str2 = str;
            }
        }
        map.put("error_code", str2);
        return map;
    }

    public final Pair<ViewGroup, Integer> LJIILL() {
        Object parent;
        View view;
        IRenderView renderView = this.LIZ.getRenderView();
        View view2 = null;
        if (renderView != null) {
            parent = renderView.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof ViewGroup) {
            view = (View) parent;
        } else {
            view = null;
        }
        int i = 0;
        if (view == null) {
            return new Pair<>(null, 0);
        }
        Object parent2 = view.getParent();
        if (parent2 instanceof ViewGroup) {
            View view3 = (View) parent2;
            while (true) {
                if (view3 == null) {
                    break;
                }
                if (view3.getVisibility() != 0) {
                    view2 = view3;
                    break;
                }
                i++;
                Object parent3 = view3.getParent();
                if (parent3 instanceof ViewGroup) {
                    view3 = (View) parent3;
                } else {
                    view3 = null;
                }
                if (i > 30) {
                    break;
                }
            }
        }
        return new Pair<>(view2, Integer.valueOf(i));
    }

    @Override // X.InterfaceC905830ZYs
    public final void init() {
        C905800ZYp c905800ZYp = this.LIZLLL;
        c905800ZYp.d = 0L;
        c905800ZYp.e = 0L;
        c905800ZYp.c = 0;
        if (((PlayerMonitorConfig) LivePlayerService.INSTANCE.getConfig(PlayerMonitorConfig.class)).getMonitorListenersOpt()) {
            c905800ZYp.a.getEventController().addEventListener(c905800ZYp, false);
        } else {
            IRoomEventHub eventHub = c905800ZYp.a.getEventHub();
            eventHub.getBindRenderView().observeForever(c905800ZYp.n);
            eventHub.getSurfaceReady().observeForever(c905800ZYp.o);
            eventHub.getPlayPrepared().observeForever(c905800ZYp.p);
            eventHub.getFirstFrame().observeForever(c905800ZYp.q);
            eventHub.getPlaying().observeForever(c905800ZYp.r);
            eventHub.getStartPullStream().observeForever(c905800ZYp.u);
            eventHub.getStopped().observeForever(c905800ZYp.s);
            eventHub.getReleased().observeForever(c905800ZYp.f2674t);
        }
        this.LIZIZ.init();
        C905820ZYr c905820ZYr = this.LJFF;
        if (c905820ZYr != null) {
            c905820ZYr.a.getEventController().addEventListener(c905820ZYr, false);
        }
    }

    public final HashMap<String, String> LJFF() {
        String str;
        Context context;
        Context context2;
        String string;
        String string2;
        LivePlayerExceptionLogger livePlayerExceptionLogger;
        String string3;
        String strAppLogServerDeviceID;
        c cVar;
        JSONObject jSONObject;
        String strOptString;
        String string4;
        Object hostData;
        HashMap<String, String> mapLJIIL = LJIIL();
        LiveRequest liveRequest = this.LIZ.getLiveRequest();
        String str2 = "";
        if (liveRequest == null || (str = liveRequest.LIZJ) == null) {
            str = "";
        }
        mapLJIIL.put("trigger_type", str);
        mapLJIIL.put("create_scene", this.LIZ.context().LIZIZ.LIZ());
        mapLJIIL.put("use_scene", this.LIZ.context().LIZJ.LIZ());
        mapLJIIL.put("cold_first_player", String.valueOf(this.LIZ.getOuterPlayerContext().LIZLLL));
        mapLJIIL.put("identifier", this.LIZ.identifier());
        mapLJIIL.put("client_code", String.valueOf(this.LIZ.hashCode()));
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        ILivePlayerHostService iLivePlayerHostServiceHostService = livePlayerService.hostService();
        C906650Zam c906650Zam = null;
        if (iLivePlayerHostServiceHostService != null) {
            context = iLivePlayerHostServiceHostService.context();
        } else {
            context = null;
        }
        String strLIZIZ = PlayerNetworkUtils.LIZIZ(context);
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        mapLJIIL.put("network_type", strLIZIZ);
        ILivePlayerHostService iLivePlayerHostServiceHostService2 = livePlayerService.hostService();
        if (iLivePlayerHostServiceHostService2 != null) {
            context2 = iLivePlayerHostServiceHostService2.context();
        } else {
            context2 = null;
        }
        String strLIZIZ2 = PlayerNetworkUtils.LIZIZ(context2);
        if (strLIZIZ2 == null) {
            strLIZIZ2 = "";
        }
        mapLJIIL.put("live_player_network_type", strLIZIZ2);
        ILivePlayerHostService iLivePlayerHostServiceHostService3 = livePlayerService.hostService();
        if (iLivePlayerHostServiceHostService3 == null || (hostData = iLivePlayerHostServiceHostService3.getHostData(HostDataKey.NETWORK_QUALITY)) == null || (string = hostData.toString()) == null) {
            string = "";
        }
        mapLJIIL.put("network_quality", string);
        mapLJIIL.put("render_view_type", LJIIZILJ(this.LIZ));
        mapLJIIL.put("state", this.LIZ.getCurrentState().getName());
        mapLJIIL.put("is_share_player", String.valueOf(this.LIZ.context().LIZ()));
        mapLJIIL.put("share_from_other", String.valueOf(this.LIZ.getConfig().LJFF));
        mapLJIIL.put("share_to_other", String.valueOf(this.LIZ.getConfig().LIZLLL));
        mapLJIIL.put("share_route", this.LIZ.context().LJIIIIZZ);
        NewPlayerTrafficMonitor mNewPlayerTrafficMonitor = this.LIZ.getMNewPlayerTrafficMonitor();
        if (mNewPlayerTrafficMonitor == null || (string2 = Boolean.valueOf(mNewPlayerTrafficMonitor.k).toString()) == null) {
            C905720ZYh livePlayerLogger$live_player_impl_release = this.LIZ.getLivePlayerLogger$live_player_impl_release();
            if (livePlayerLogger$live_player_impl_release != null && (livePlayerExceptionLogger = livePlayerLogger$live_player_impl_release.LIZLLL) != null) {
                c906650Zam = livePlayerExceptionLogger.LIZIZ;
            }
            if (!(c906650Zam instanceof C906650Zam) || c906650Zam == null) {
                string2 = "";
            } else {
                string2 = Boolean.valueOf(c906650Zam.g).toString();
            }
        }
        mapLJIIL.put("app_is_background", string2);
        Pair<Integer, Integer> videoSize = this.LIZ.getVideoSize();
        String str3 = "0";
        if (videoSize == null || (string3 = Integer.valueOf(videoSize.getFirst().intValue()).toString()) == null) {
            string3 = "0";
        }
        mapLJIIL.put("video_size_width", string3);
        Pair<Integer, Integer> videoSize2 = this.LIZ.getVideoSize();
        if (videoSize2 != null && (string4 = Integer.valueOf(videoSize2.getSecond().intValue()).toString()) != null) {
            str3 = string4;
        }
        mapLJIIL.put("video_size_height", str3);
        mapLJIIL.put("resolution", this.LIZ.getCurrentResolution());
        mapLJIIL.put("stream_play_url", this.LIZIZ.LIZJ("cdn_play_url"));
        mapLJIIL.put("use_cellular_network_flag", String.valueOf(this.LIZ.getPlayerContext().B));
        LiveStreamData liveStreamData = this.LIZ.getPlayerContext().y;
        if (liveStreamData != null && (cVar = liveStreamData.LIZIZ) != null && (jSONObject = cVar.LIZIZ) != null && jSONObject.has("session_id") && (strOptString = cVar.LIZIZ.optString("session_id")) != null) {
            str2 = strOptString;
        }
        mapLJIIL.put("stream_session_id", str2);
        ILivePlayerHostService iLivePlayerHostServiceHostService4 = livePlayerService.hostService();
        if (iLivePlayerHostServiceHostService4 != null && (strAppLogServerDeviceID = iLivePlayerHostServiceHostService4.appLogServerDeviceID()) != null && strAppLogServerDeviceID.length() > 0) {
            mapLJIIL.put("device_id", strAppLogServerDeviceID);
        }
        return mapLJIIL;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0239 A[PHI: r6 r8
      0x0239: PHI (r6v2 int) = (r6v1 int), (r6v1 int), (r6v5 int), (r6v5 int), (r6v5 int), (r6v5 int), (r6v5 int) binds: [B:190:0x05a2, B:191:0x05a4, B:72:0x0219, B:74:0x021f, B:76:0x0225, B:78:0x022b, B:80:0x0237] A[DONT_GENERATE, DONT_INLINE]
      0x0239: PHI (r8v1 int) = (r8v0 int), (r8v0 int), (r8v4 int), (r8v4 int), (r8v4 int), (r8v4 int), (r8v4 int) binds: [B:190:0x05a2, B:191:0x05a4, B:72:0x0219, B:74:0x021f, B:76:0x0225, B:78:0x022b, B:80:0x0237] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap<java.lang.String, java.lang.String> LJII() {
        /*
            Method dump skipped, instructions count: 1513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C905790ZYo.LJII():java.util.HashMap");
    }

    public static String LJIIZILJ(LivePlayerClient livePlayerClient) {
        if (livePlayerClient.getRenderView() == null) {
            return "undefine";
        }
        IRenderView renderView = livePlayerClient.getRenderView();
        if (renderView instanceof SurfaceRenderView) {
            return "surface_view";
        }
        if (renderView instanceof C0ZR7) {
            return "keep_surface_texture_view";
        }
        return "texture_view";
    }

    public final void LJIILIIL(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        for (Map.Entry<String, String> entry : LJII().entrySet()) {
            if (jSONObject.opt(entry.getKey()) == null) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public C905790ZYo(LivePlayerClient client) {
        C905820ZYr c905820ZYr;
        C435230GvG c435230GvG = new C435230GvG(client);
        Intrinsics.checkNotNullParameter(client, "client");
        this.LIZ = client;
        this.LIZIZ = c435230GvG;
        PlayerMonitorConfig playerMonitorConfig = (PlayerMonitorConfig) LivePlayerService.INSTANCE.getConfig(PlayerMonitorConfig.class);
        this.LIZLLL = new C905800ZYp(client);
        this.LJ = new C0ZYM();
        if (playerMonitorConfig.getEnableSeiParseReport()) {
            c905820ZYr = new C905820ZYr(client);
        } else {
            c905820ZYr = null;
        }
        this.LJFF = c905820ZYr;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(547));
        this.LJII = "";
        this.LJIIIIZZ = "";
    }

    public static String LJIILLIIL(Context context) {
        try {
            Field field = context.getClass().getDeclaredFields()[0];
            String name = field.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (!StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "LynxTemplateRender", false, 2, (Object) null)) {
                return "Non-lynx page";
            }
            field.setAccessible(true);
            Object obj = field.get(context);
            Field declaredField = obj.getClass().getDeclaredField("mContext");
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            Method declaredMethod = obj2.getClass().getDeclaredMethod("getSearchResultFragment", new Class[0]);
            declaredMethod.setAccessible(true);
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, obj2, new Object[0]) != null) {
                return "SearchResultFragment";
            }
            return "Other fragment of cross platform";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.pl.mon.liv79", "glycon5frna", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return "";
        }
    }

    public static String LJIJ(String str) {
        String geckoRootDirPath;
        int iIndexOf$default;
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
        if (iLivePlayerHostServiceHostService != null && (geckoRootDirPath = iLivePlayerHostServiceHostService.getGeckoRootDirPath()) != null && geckoRootDirPath.length() > 0 && (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, geckoRootDirPath, 0, false, 6, (Object) null)) >= 0) {
            String strSubstring = str.substring(iIndexOf$default + geckoRootDirPath.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String separator = File.separator;
            Intrinsics.checkNotNullExpressionValue(separator, "separator");
            int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, separator, 0, false, 6, (Object) null);
            if (iIndexOf$default2 >= 0) {
                int i = iIndexOf$default2 + 1;
                int iIndexOf$default3 = StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, separator, i, false, 4, (Object) null);
                if (iIndexOf$default3 >= 0 && iIndexOf$default3 > iIndexOf$default2) {
                    String strSubstring2 = strSubstring.substring(i, iIndexOf$default3);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    return strSubstring2;
                }
                return "";
            }
            return "";
        }
        return "";
    }

    public final HashMap<String, String> LJIIJ(long j) {
        String strValueOf;
        String str;
        C905720ZYh livePlayerLogger$live_player_impl_release;
        C905790ZYo c905790ZYo;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jLongValue5;
        long jLongValue6;
        long jLongValue7;
        C905800ZYp c905800ZYp = this.LIZLLL;
        c905800ZYp.getClass();
        HashMap<String, String> map = new HashMap<>();
        if (((PlayerMonitorConfig) LivePlayerService.INSTANCE.getConfig(PlayerMonitorConfig.class)).getMonitorListenersOpt()) {
            c905800ZYp.i = C905800ZYp.LJIILIIL(c905800ZYp.h - j);
            c905800ZYp.k = C905800ZYp.LJIILIIL(c905800ZYp.f - j);
            c905800ZYp.l = C905800ZYp.LJIILIIL(c905800ZYp.g - j);
            c905800ZYp.f2673m = C905800ZYp.LJIILIIL(SystemClock.elapsedRealtime() - j);
        } else {
            c905800ZYp.i = C905800ZYp.LJIILIIL(c905800ZYp.h - c905800ZYp.b);
            c905800ZYp.k = C905800ZYp.LJIILIIL(c905800ZYp.f - c905800ZYp.b);
            c905800ZYp.l = C905800ZYp.LJIILIIL(c905800ZYp.g - c905800ZYp.b);
            c905800ZYp.f2673m = C905800ZYp.LJIILIIL(SystemClock.elapsedRealtime() - c905800ZYp.b);
        }
        map.put("render_prepare_cost", String.valueOf(c905800ZYp.j));
        map.put("player_prepare_cost", String.valueOf(c905800ZYp.k));
        map.put("pull_total_cost", String.valueOf(c905800ZYp.i));
        if (c905800ZYp.l != 0 && (livePlayerLogger$live_player_impl_release = c905800ZYp.a.getLivePlayerLogger$live_player_impl_release()) != null && (c905790ZYo = livePlayerLogger$live_player_impl_release.LJFF) != null) {
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(c905790ZYo.LIZJ("sdk_dns_analysis_cost"));
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(c905790ZYo.LIZJ("player_dns_analysis_cost"));
            if (longOrNull2 != null) {
                jLongValue2 = longOrNull2.longValue();
            } else {
                jLongValue2 = 0;
            }
            Long longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(c905790ZYo.LIZJ("tcp_connect_cost"));
            if (longOrNull3 != null) {
                jLongValue3 = longOrNull3.longValue();
            } else {
                jLongValue3 = 0;
            }
            Long longOrNull4 = StringsKt__StringNumberConversionsKt.toLongOrNull(c905790ZYo.LIZJ("tcp_first_package_cost"));
            if (longOrNull4 != null) {
                jLongValue4 = longOrNull4.longValue();
            } else {
                jLongValue4 = 0;
            }
            Long longOrNull5 = StringsKt__StringNumberConversionsKt.toLongOrNull(c905790ZYo.LIZJ("first_video_package_cost"));
            if (longOrNull5 != null) {
                jLongValue5 = longOrNull5.longValue();
            } else {
                jLongValue5 = 0;
            }
            Long longOrNull6 = StringsKt__StringNumberConversionsKt.toLongOrNull(c905790ZYo.LIZJ("first_video_frame_decode_cost"));
            if (longOrNull6 != null) {
                jLongValue6 = longOrNull6.longValue();
            } else {
                jLongValue6 = 0;
            }
            Long longOrNull7 = StringsKt__StringNumberConversionsKt.toLongOrNull(c905790ZYo.LIZJ("first_frame_render_cost"));
            if (longOrNull7 != null) {
                jLongValue7 = longOrNull7.longValue();
            } else {
                jLongValue7 = 0;
            }
            long j2 = jLongValue + jLongValue2 + jLongValue3 + jLongValue4 + jLongValue5 + jLongValue6 + jLongValue7;
            if (c905800ZYp.l - j2 > 50) {
                c905800ZYp.l = j2;
            }
            strValueOf = String.valueOf(c905800ZYp.l);
        } else {
            strValueOf = "0";
        }
        map.put("first_frame_cost", strValueOf);
        map.put("pull_duration", String.valueOf(c905800ZYp.f2673m));
        String str2 = "true";
        if (c905800ZYp.f > 0) {
            str = "true";
        } else {
            str = "false";
        }
        map.put("pull_stream_success", str);
        if (c905800ZYp.h <= 0) {
            str2 = "false";
        }
        map.put("play_success", str2);
        String strValueOf2 = String.valueOf(c905800ZYp.a.getPlayerContext().A);
        if (strValueOf2 == null) {
            strValueOf2 = "undefine";
        }
        map.put("end_to_end_time", strValueOf2);
        map.put("pull_times", String.valueOf(c905800ZYp.c));
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(org.json.JSONObject r8) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C905790ZYo.LJIILJJIL(org.json.JSONObject):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI(android.view.View r11) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C905790ZYo.LJIJI(android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(boolean r8, java.util.HashMap r9) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C905790ZYo.LJIIIZ(boolean, java.util.HashMap):void");
    }
}
