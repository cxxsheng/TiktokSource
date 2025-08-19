package X;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.ToolVideoRecordFragment;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.VideoRecordScene;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DsU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2273791DsU extends AbstractC2273781DsT {
    @Override // android.view.View
    public final boolean isOpaque() {
        if (ToolVideoRecordFragment.LIZ()) {
            return true;
        }
        return super.isOpaque();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2273791DsU(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZIZ(final VideoRecordScene rootScene) {
        Intrinsics.checkNotNullParameter(rootScene, "rootScene");
        C2274671Dtu c2274671Dtu = new C2274671Dtu((Class<? extends Scene>) VideoRecordScene.class, (Bundle) null);
        c2274671Dtu.LIZJ = false;
        c2274671Dtu.LIZLLL = true;
        c2274671Dtu.LJ = R.color.__res_0x7f0603d9;
        NavigationScene navigationScene = new NavigationScene();
        navigationScene.setArguments(c2274671Dtu.LIZ());
        setNavigationScene(navigationScene);
        setRootSceneComponentFactory(new InterfaceC709770Rm0() { // from class: X.1DsV
            @Override // X.InterfaceC709770Rm0
            public final Scene LIZ(ClassLoader classLoader, String className, Bundle bundle) {
                Intrinsics.checkNotNullParameter(classLoader, "<unused var>");
                Intrinsics.checkNotNullParameter(className, "className");
                if (Intrinsics.areEqual(className, rootScene.getClass().getName())) {
                    return rootScene;
                }
                return null;
            }
        });
    }

    @Override // X.AbstractC2273781DsT, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.cam1.VideoRecordLifeCycleFrameLayout", "com_ss_android_ugc_aweme_shortvideo_ui_camera_VideoRecordLifeCycleFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
