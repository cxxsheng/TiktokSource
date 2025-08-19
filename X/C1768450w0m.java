package X;

import android.app.Activity;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0w0m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1768450w0m extends C0RQ2 implements C0ROB, ByteXGenericLifecycleObserver {
    public final Activity b;
    public final InterfaceC687550QrG c;

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C0RQ2
    public final void LJ() {
        this.c.BJ0(false, new TECameraSettings.ARConfig(), C1496380ovx.LIZ("bpea-camera_tools_switch_ar_to_common"));
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        Effect effect = session.LIZ;
        if (!C0RQX.LJIIL(effect)) {
            return false;
        }
        return effect.getTypes().contains("ARCore");
    }

    public C1768450w0m(AppCompatActivity activity, LifecycleOwner lifecycleOwner, InterfaceC690560Qw7 cameraApiComponent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        this.b = activity;
        this.c = cameraApiComponent;
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    @Override // X.C0ROB
    public final void onMessageReceived(int i, int i2, int i3, String str) {
        if (i != 80 || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            final TECameraSettings.ARConfig aRConfig = new TECameraSettings.ARConfig();
            JSONObject jSONObject = new JSONObject(str);
            aRConfig.LIZ = TECameraSettings.ARConfig.AugmentedFaceMode.values()[jSONObject.optInt("augmentedFaceMode", 0)];
            aRConfig.LIZIZ = TECameraSettings.ARConfig.CloudAnchorMode.values()[jSONObject.optInt("cloudAnchorMode", 0)];
            aRConfig.LIZJ = TECameraSettings.ARConfig.DepthMode.values()[jSONObject.optInt("depthMode", 0)];
            aRConfig.LIZLLL = TECameraSettings.ARConfig.FocusMode.values()[jSONObject.optInt("focusMode", 0)];
            aRConfig.LJ = TECameraSettings.ARConfig.LightEstimationMode.values()[jSONObject.optInt("lightEstimationMode", 0)];
            aRConfig.LJFF = TECameraSettings.ARConfig.PlaneFindingMode.values()[jSONObject.optInt("planeFindingMode", 0)];
            TimonTransmit.android_app_Activity_runOnUiThread(this.b, new Runnable() { // from class: X.0RQ3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c.BJ0(true, aRConfig, C1496380ovx.LIZ("bpea-camera_tools_switch_common_to_ar"));
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.ar.arc2.arc3", "omerec3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
