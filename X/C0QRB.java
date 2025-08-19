package X;

import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$1;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.social.camera.exp.SocialTextPopoverDurationSetting;
import com.ss.android.ugc.aweme.social.camera.exp.SocialTextPopoverHintSetting;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* renamed from: X.0QRB, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QRB extends LogicComponent<InterfaceC421930GZo> implements InterfaceC421930GZo, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "SocialTextPopoverHintComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.SHOOT_PAGE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0QRB.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0QRB.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        d = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC421930GZo
    public final boolean RR0() {
        final View viewLIZ;
        TrackExtKt$asTrackingContext$1 trackExtKt$asTrackingContext$1LIZIZ;
        C680160QfL c680160QfL = this.b;
        KProperty<?>[] kPropertyArr = d;
        final Activity activity = (Activity) c680160QfL.getValue(this, kPropertyArr[0]);
        if (activity == null || (viewLIZ = C0QW0.LIZIZ.LIZ(this.a, CameraShootMode.SHOOT_MODE_STORY_TEXT.getUiTag())) == null) {
            return false;
        }
        TimonTransmit.android_view_View_post(viewLIZ, new Runnable() { // from class: X.0R1v
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity activity2 = activity;
                C1386130m48 c1386130m48 = new C1386130m48();
                c1386130m48.LIZ.LJIIIZ = 48;
                c1386130m48.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                c1386130m48.LIZ.LJIIL = (String) SocialTextPopoverHintSetting.LIZ.getValue();
                c1386130m48.LIZJ(14.0f);
                c1386130m48.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                C1386110m46 c1386110m46 = c1386130m48.LIZ;
                c1386110m46.LJ = true;
                c1386110m46.LJIIZILJ = true;
                c1386130m48.LIZ.LIZIZ = ((Number) SocialTextPopoverDurationSetting.LIZ.getValue()).longValue();
                CreativeStylePopoverFactory.LIZ(activity2, 1610, c1386130m48).LJIILIIL(viewLIZ, 48, true);
            }
        });
        ShortVideoContext shortVideoContext = (ShortVideoContext) this.c.getValue(this, kPropertyArr[1]);
        if (shortVideoContext != null) {
            trackExtKt$asTrackingContext$1LIZIZ = C0T61.LIZIZ(shortVideoContext);
        } else {
            trackExtKt$asTrackingContext$1LIZIZ = null;
        }
        CreativeMonitorExperiment.LJFF("text_guide_toast", trackExtKt$asTrackingContext$1LIZIZ, new ALambdaS900S0100000_16(this, 777));
        return true;
    }

    public C0QRB(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, Activity.class);
        this.c = C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
    }
}
