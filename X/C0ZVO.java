package X;

import Y.AObjectS160S0100000_22;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.model.PreviewWormholeConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.livesdk.preview.widgets.AbsPlayerWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.InvocationTargetException;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ZVO, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZVO implements C0ZV0 {
    public final TransmitHandler LIZ;
    public AbsPlayerWidget LIZIZ;
    public C2037007rh LIZJ;
    public boolean LIZLLL;
    public final C0ZVN LJ;
    public final AObjectS160S0100000_22 LJFF;

    @Override // X.C0ZV0
    public final boolean isPreload() {
        return this.LIZLLL;
    }

    public static boolean LIZLLL() {
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L != null) {
            return ((Boolean) interfaceC925600a5L.getLiveSettingValue("live_preview_rts_preload_setting", Boolean.FALSE)).booleanValue();
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0ZVN] */
    public C0ZVO() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PreloadPreview_<init>_mHandler");
        this.LIZ = transmitHandler;
        this.LJ = new Runnable() { // from class: X.0ZVN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
                C0ZVU liveSettingService;
                String str;
                Boolean boolValueOf;
                String str2;
                String str3;
                Boolean boolValueOf2;
                C436960Gy3 c436960Gy3;
                Long lValueOf;
                String str4;
                Boolean boolValueOf3;
                ILivePlayerClient iLivePlayerClient;
                Integer numValueOf;
                JSONObject jSONObjectOptJSONObject;
                JSONObject jSONObjectOptJSONObject2;
                String strOptString;
                String strOptString2;
                C1EWD.LIZJ(4, "PreloadPreview", "rts_preview: preload task is run");
                AbsPlayerWidget absPlayerWidget = this.a.LIZIZ;
                if (absPlayerWidget != null && (liveSettingService = ((InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class)).getLiveSettingService()) != null) {
                    Boolean bool = Boolean.FALSE;
                    Boolean bool2 = (Boolean) liveSettingService.LIZ(new C914630Zne("live_preview_rts_preload_setting", bool, bool, Boolean.TYPE));
                    if (bool2 != null && bool2.booleanValue()) {
                        C1EWF.LIZIZ(4, "rtm_preload", "check for rtmPreload");
                        String strCj = absPlayerWidget.cj(absPlayerWidget.o);
                        if (strCj != null) {
                            LiveRequest liveRequestVi = absPlayerWidget.vi("rts_preload");
                            absPlayerWidget.D = liveRequestVi;
                            if (liveRequestVi != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("initResolution=");
                                sb.append(absPlayerWidget.Zi().LIZ);
                                sb.append(",source=");
                                sb.append(absPlayerWidget.Zi().LIZIZ);
                                C1EWF.LIZIZ(4, "rtm_preload", StringBuilderCache.release(sb));
                                LiveRequest liveRequest = absPlayerWidget.D;
                                Intrinsics.checkNotNull(liveRequest);
                                String resolution = liveRequest.LIZIZ;
                                Intrinsics.checkNotNullParameter(resolution, "resolution");
                                String str5 = "";
                                try {
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    JSONObject jSONObjectOptJSONObject3 = new JSONObject(strCj).optJSONObject("data");
                                    if (jSONObjectOptJSONObject3 != null && (((jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject(resolution)) != null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("origin")) != null) && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("main")) != null && (strOptString = jSONObjectOptJSONObject2.optString("sdk_params")) != null && (strOptString2 = new JSONObject(strOptString).optString("SuggestFormat")) != null)) {
                                        str5 = strOptString2;
                                    }
                                    C1EWF.LIZIZ(3, "rtm_preload", "jsonParse cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.li.pre2.wid.abs11", "gsug1for", "org/json/JSONException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                                if (!Intrinsics.areEqual(str5, "lls")) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("format=");
                                    sb2.append(str5);
                                    sb2.append(",return");
                                    C1EWF.LIZIZ(4, "rtm_preload", StringBuilderCache.release(sb2));
                                } else {
                                    C0ZVP c0zvp = new C0ZVP();
                                    LiveRequest liveRequest2 = absPlayerWidget.D;
                                    Integer num = null;
                                    if (liveRequest2 != null) {
                                        str = liveRequest2.LIZIZ;
                                    } else {
                                        str = null;
                                    }
                                    c0zvp.LIZIZ = str;
                                    if (liveRequest2 != null) {
                                        boolValueOf = Boolean.valueOf(liveRequest2.LJII);
                                    } else {
                                        boolValueOf = null;
                                    }
                                    c0zvp.LIZJ = boolValueOf;
                                    LiveRequest liveRequest3 = absPlayerWidget.D;
                                    if (liveRequest3 != null) {
                                        str2 = liveRequest3.LJ;
                                    } else {
                                        str2 = null;
                                    }
                                    c0zvp.LIZLLL = str2;
                                    if (liveRequest3 != null) {
                                        str3 = liveRequest3.LJFF;
                                    } else {
                                        str3 = null;
                                    }
                                    c0zvp.LJ = str3;
                                    if (liveRequest3 != null) {
                                        boolValueOf2 = Boolean.valueOf(liveRequest3.LJIILL);
                                    } else {
                                        boolValueOf2 = null;
                                    }
                                    c0zvp.LJFF = boolValueOf2;
                                    LiveRequest liveRequest4 = absPlayerWidget.D;
                                    if (liveRequest4 != null) {
                                        c436960Gy3 = liveRequest4.LJIILLIIL;
                                    } else {
                                        c436960Gy3 = null;
                                    }
                                    c0zvp.LJI = c436960Gy3;
                                    if (liveRequest4 != null) {
                                        lValueOf = Long.valueOf(liveRequest4.LJIIL);
                                    } else {
                                        lValueOf = null;
                                    }
                                    c0zvp.LJII = lValueOf;
                                    LiveRequest liveRequest5 = absPlayerWidget.D;
                                    if (liveRequest5 != null) {
                                        str4 = liveRequest5.LIZJ;
                                    } else {
                                        str4 = null;
                                    }
                                    c0zvp.LJIIIIZZ = str4;
                                    if (liveRequest5 != null) {
                                        boolValueOf3 = Boolean.valueOf(liveRequest5.LJIIIIZZ);
                                    } else {
                                        boolValueOf3 = null;
                                    }
                                    c0zvp.LJIIIZ = boolValueOf3;
                                    LiveRequest liveRequest6 = absPlayerWidget.D;
                                    if (liveRequest6 != null && (numValueOf = Integer.valueOf(liveRequest6.LJIILJJIL)) != null) {
                                        if (numValueOf.intValue() == 2) {
                                            num = 0;
                                        } else if (numValueOf.intValue() == 1) {
                                            num = 1;
                                        }
                                    }
                                    c0zvp.LJIIJ = num;
                                    if (absPlayerWidget.o != null && (iLivePlayerClient = absPlayerWidget.u) != null) {
                                        iLivePlayerClient.preload(strCj, c0zvp);
                                    }
                                }
                            }
                        }
                    }
                }
                this.a.LIZLLL = true;
            }
        };
        this.LJFF = new AObjectS160S0100000_22(this, 235);
    }

    @Override // X.C0ZV0
    public final void LIZ() {
        if (!LIZLLL()) {
            return;
        }
        C1EWD.LIZJ(4, "PreloadPreview", "rts_preview: enter current room");
        this.LIZLLL = false;
        QmiHandler.removeCallbacks2(this.LIZ, this.LJ);
        C2037007rh c2037007rh = this.LIZJ;
        if (c2037007rh != null) {
            c2037007rh.b.removeObserver(this.LJFF);
        }
    }

    @Override // X.C0ZV0
    public final void LIZJ() {
        AbsPlayerWidget absPlayerWidget;
        if (!LIZLLL()) {
            return;
        }
        C1EWD.LIZJ(4, "PreloadPreview", "rts_preview: exit preload");
        QmiHandler.removeCallbacks2(this.LIZ, this.LJ);
        C2037007rh c2037007rh = this.LIZJ;
        if (c2037007rh != null) {
            c2037007rh.b.removeObserver(this.LJFF);
        }
        if (this.LIZLLL && (absPlayerWidget = this.LIZIZ) != null) {
            absPlayerWidget.Hi(false);
        }
        this.LIZIZ = null;
        this.LIZLLL = false;
    }

    @Override // X.C0ZV0
    public final void onDestroy() {
        AbsPlayerWidget absPlayerWidget;
        C1EWD.LIZJ(4, "PreloadPreview", "rts_preview: destroy preload");
        QmiHandler.removeCallbacks2(this.LIZ, this.LJ);
        C2037007rh c2037007rh = this.LIZJ;
        if (c2037007rh != null) {
            c2037007rh.b.removeObserver(this.LJFF);
        }
        if (this.LIZLLL && (absPlayerWidget = this.LIZIZ) != null) {
            absPlayerWidget.Hi(false);
        }
        this.LIZIZ = null;
        this.LIZLLL = false;
    }

    @Override // X.C0ZV0
    public final void LIZIZ(AbsPlayerWidget playerWidget) {
        PreviewWormholeConfig previewWormholeConfig;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(playerWidget, "playerWidget");
        if (!LIZLLL()) {
            return;
        }
        C1EWD.LIZJ(4, "PreloadPreview", "rts_preview: start preload");
        QmiHandler.removeCallbacks2(this.LIZ, this.LJ);
        VHPreviewContext vHPreviewContextEh = playerWidget.Eh();
        if (vHPreviewContextEh != null && (fragment = vHPreviewContextEh.z) != null) {
            if (fragment.getActivity() != null) {
                this.LIZJ = (C2037007rh) ViewModelProviders.of(fragment).get(C2037007rh.class);
            } else {
                C1EWD.LIZJ(4, "PreloadPreview", "rts_preview: fragment detached");
                LIZJ();
                return;
            }
        }
        this.LIZIZ = playerWidget;
        C2037007rh c2037007rh = this.LIZJ;
        if (c2037007rh != null) {
            QArchLiveData<Boolean> qArchLiveData = c2037007rh.b;
            Intrinsics.checkNotNull(playerWidget, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            qArchLiveData.observe(playerWidget, this.LJFF);
        }
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L == null || (previewWormholeConfig = (PreviewWormholeConfig) interfaceC925600a5L.getLiveSettingValue("live_preview_wormhole_config", new PreviewWormholeConfig())) == null) {
            previewWormholeConfig = new PreviewWormholeConfig();
        }
        if (!previewWormholeConfig.mEnable) {
            if (((InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class)) != null) {
                this.LIZ.postDelayed(this.LJ, ((Number) r2.getLiveSettingValue("live_detect_rts_room_delayed_time", 1000)).intValue());
                return;
            }
            return;
        }
        this.LIZ.post(this.LJ);
    }
}
