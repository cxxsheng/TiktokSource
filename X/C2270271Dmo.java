package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.port.in.live.ILivePreviewFrameController;
import com.ss.android.ugc.aweme.port.in.live.SurfaceInfo;
import com.ss.android.ugc.aweme.services.recording.IRecordingOperationPanel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.1Dmo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2270271Dmo implements InterfaceC694690R6q {
    public AbstractC2270291Dmq LIZ;
    public volatile boolean LIZIZ;
    public Effect LIZJ;
    public int LIZLLL;
    public final C2270311Dms LJ = new ILivePreviewFrameController() { // from class: X.1Dms
        @Override // com.ss.android.ugc.aweme.port.in.live.ILivePreviewFrameController
        public final void LIZ(InterfaceC1776170wDE interfaceC1776170wDE) {
            AbstractC2270291Dmq abstractC2270291Dmq = this.LIZ.LIZ;
            if (abstractC2270291Dmq != null) {
                abstractC2270291Dmq.LJIIIIZZ(interfaceC1776170wDE);
            }
        }

        @Override // com.ss.android.ugc.aweme.port.in.live.ILivePreviewFrameController
        public final SurfaceInfo getLiveCoreInputSurface(int i) {
            AbstractC2270291Dmq abstractC2270291Dmq = this.LIZ.LIZ;
            if (abstractC2270291Dmq != null) {
                return abstractC2270291Dmq.getLiveCoreInputSurface(i);
            }
            return null;
        }

        @Override // com.ss.android.ugc.aweme.port.in.live.ILivePreviewFrameController
        public final void sendCameraPipelineLog(String str, String str2) {
            AbstractC2270291Dmq abstractC2270291Dmq = this.LIZ.LIZ;
            if (abstractC2270291Dmq != null) {
                abstractC2270291Dmq.sendCameraPipelineLog(str, str2);
            }
        }
    };
    public final C694770R6y LJFF = new InterfaceC688700Qt7() { // from class: X.0R6y
    };

    @Override // X.InterfaceC694690R6q
    public final void LIZ() {
    }

    @Override // X.InterfaceC694690R6q
    public final void LJIIJJI() {
    }

    @Override // X.InterfaceC694690R6q
    public final void LJIIL() {
    }

    @Override // X.InterfaceC694690R6q
    public final void LJIILIIL() {
    }

    @Override // X.InterfaceC694690R6q
    public final void LJIJ() {
    }

    @Override // X.InterfaceC694690R6q
    public final C2270311Dms LJIIIIZZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC694690R6q
    public final C694770R6y LJIIZILJ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC694690R6q
    public final View LJIILL() {
        return this.LIZ.getView();
    }

    @Override // X.InterfaceC694690R6q
    public final void LIZJ() {
        if (Live.getService() != null) {
            Live.getService().destroyInitStartLiveData(true);
        }
    }

    @Override // X.InterfaceC694690R6q
    public final void LJIIJ() {
        if (Live.getService() != null) {
            Live.getService().destroyInitStartLiveData(false);
        }
    }

    @Override // X.InterfaceC694690R6q
    public final void LIZLLL(C694700R6r c694700R6r) {
        AbstractC2270291Dmq abstractC2270291Dmq = this.LIZ;
        if (abstractC2270291Dmq != null) {
            abstractC2270291Dmq.LIZLLL(c694700R6r);
        }
    }

    @Override // X.InterfaceC694690R6q
    public final void LJ(C695810RAy c695810RAy) {
        AbstractC2270291Dmq abstractC2270291Dmq = this.LIZ;
        if (abstractC2270291Dmq != null) {
            abstractC2270291Dmq.LJ(c695810RAy);
        }
    }

    @Override // X.InterfaceC694690R6q
    public final void LJFF(Bundle bundle) {
        this.LIZ.LJFF(bundle);
    }

    @Override // X.InterfaceC694690R6q
    public final void LJI(C694710R6s c694710R6s) {
        AbstractC2270291Dmq abstractC2270291Dmq = this.LIZ;
        if (abstractC2270291Dmq != null) {
            abstractC2270291Dmq.LJI(c694710R6s);
        }
    }

    @Override // X.InterfaceC694690R6q
    public final void LJJJLZIJ(Bundle bundle) {
        this.LIZ.LJJJLZIJ(bundle);
    }

    @Override // X.InterfaceC694690R6q
    public final void LJIILLIIL(final ViewGroup viewGroup) {
        if (this.LIZ != null && this.LIZIZ) {
            this.LIZ.LJIIIZ();
            this.LIZIZ = false;
            this.LIZJ = null;
            this.LIZLLL = 0;
            TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.1Dmr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (viewGroup != null && !this.b.LIZIZ && this.b.LIZ.getView() != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.b.LIZ.getView());
                    }
                }
            }, 300L);
            C944780aaH.LIZIZ();
        }
    }

    @Override // X.InterfaceC694690R6q
    public final void LJII(Bundle bundle) {
        Long lValueOf = Long.valueOf(bundle.getLong("duration"));
        IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(ILiveService.class);
        Boolean bool = Boolean.FALSE;
        if (iMiddlewareLiveService != null) {
            bool = (Boolean) iMiddlewareLiveService.getLiveSettingValue("live_takepage_load_time_opt", bool);
        }
        if (Live.getService() != null) {
            if (bool.booleanValue()) {
                Live.getService().preInitStartLiveData(lValueOf, "roomCreateInfo", "userPermission");
            } else {
                Live.getService().preInitStartLiveData(lValueOf, "roomCreateInfo");
            }
        }
    }

    @Override // X.InterfaceC694690R6q
    public final void LJIIIZ(final Bundle bundle) {
        final boolean zBooleanValue;
        final long jCurrentTimeMillis;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            zBooleanValue = ((Boolean) iLiveOuterServiceLLLLLLIL.LLJJJJ().LIZ("live_pre_create_info_cut", Boolean.FALSE)).booleanValue();
            if (zBooleanValue) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LiveModule_onLiveComponentCreated_mainHandler");
                final TransmitHandler transmitHandler2 = transmitHandler;
                ILiveService liveService = TTLiveService.getLiveService();
                jCurrentTimeMillis = System.currentTimeMillis();
                if (liveService != null && liveService.startAiPredict("awe_enter_plus_purpose", new JSONObject(), new InterfaceC910970Zhk() { // from class: X.1Dmn
                    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
                    /* JADX WARN: Removed duplicated region for block: B:38:0x011e  */
                    @Override // X.InterfaceC910970Zhk
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(final org.json.JSONObject r16) {
                        /*
                            Method dump skipped, instructions count: 314
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2270261Dmn.LIZ(org.json.JSONObject):void");
                    }
                })) {
                    return;
                }
            }
            LJIJJ(bundle, "false", null, Boolean.valueOf(zBooleanValue), String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
        zBooleanValue = false;
        jCurrentTimeMillis = 0;
        LJIJJ(bundle, "false", null, Boolean.valueOf(zBooleanValue), String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // X.InterfaceC694690R6q
    public final void LIZIZ(int i, Effect effect) {
        AbstractC2270291Dmq abstractC2270291Dmq = this.LIZ;
        if (abstractC2270291Dmq != null) {
            abstractC2270291Dmq.LIZIZ(i, effect);
            if (this.LIZIZ) {
                effect = null;
            }
            this.LIZJ = effect;
            if (this.LIZIZ) {
                i = 0;
            }
            this.LIZLLL = i;
        }
    }

    @Override // X.InterfaceC694690R6q
    public final void LJIILJJIL(Bundle bundle, ViewGroup viewGroup) {
        if (this.LIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            this.LIZIZ = true;
            viewGroup.addView(this.LIZ.getView());
            this.LIZ.LJII(bundle);
            Effect effect = this.LIZJ;
            if (effect != null) {
                this.LIZ.LIZIZ(this.LIZLLL, effect);
            }
            C944780aaH.LIZ();
        }
    }

    @Override // X.InterfaceC694690R6q
    public final void LJIJI(Context context, IRecordingOperationPanel iRecordingOperationPanel, boolean z, boolean z2, int[] iArr) {
        if (this.LIZ == null) {
            if (z) {
                this.LIZ = new C2352281Gvn(context, iRecordingOperationPanel, z2, iArr);
            } else {
                this.LIZ = new C2352271Gvm(context, iRecordingOperationPanel);
            }
        }
    }

    public static void LJIJJ(Bundle bundle, String str, JSONObject jSONObject, Boolean bool, String str2) {
        String strOptString;
        Long lValueOf = Long.valueOf(bundle.getLong("duration"));
        if (Live.getService() != null) {
            if (((Boolean) LiveOuterService.LLLLLLIL().LLJJJJ().LIZ("live_enable_normal_live", Boolean.FALSE)).booleanValue()) {
                Live.getService().preInitStartLiveDataWithBundle(bundle, lValueOf, "roomCreateInfo", "userPermission", "preRoomCreateInfo");
            } else {
                Live.getService().preInitStartLiveData(lValueOf, "roomCreateInfo", "userPermission", "preRoomCreateInfo");
            }
            Live.getService().preInitStartLiveOnComponentCreate(lValueOf, "roomCreateInfo");
        }
        if (bool.booleanValue()) {
            String strOptString2 = "";
            if (jSONObject == null) {
                strOptString = "";
            } else {
                strOptString = jSONObject.optString("result_message");
                strOptString2 = jSONObject.optString("enter_purpose");
            }
            AbstractMap.SimpleEntry simpleEntry = new AbstractMap.SimpleEntry("aiPreDicRet", str);
            int i = 0;
            Map.Entry[] entryArr = {simpleEntry, new AbstractMap.SimpleEntry("resultMessage", strOptString), new AbstractMap.SimpleEntry("enterPurpose", strOptString2), new AbstractMap.SimpleEntry("finalBehavior", "preLoad"), new AbstractMap.SimpleEntry("aiCostTime", str2)};
            HashMap map = new HashMap(5);
            do {
                Map.Entry entry = entryArr[i];
                Object key = entry.getKey();
                Objects.requireNonNull(key);
                Object value = entry.getValue();
                Objects.requireNonNull(value);
                if (map.put(key, value) == null) {
                    i++;
                } else {
                    throw new IllegalArgumentException("duplicate key: " + key);
                }
            } while (i < 5);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_click_plus_use_ai", (Map<String, String>) Collections.unmodifiableMap(map), "com.ss.android.ugc.aweme.live.LiveModule", "com.ss.android.ugc.aweme.live.LiveModule", "liveComponentCreated", "(Landroid/os/Bundle;Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/Boolean;Ljava/lang/String;)V", "0");
        }
    }
}
