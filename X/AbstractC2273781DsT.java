package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.SceneLifecycleManager;
import com.bytedance.scene.navigation.NavigationScene;
import defpackage.v2;

/* renamed from: X.1DsT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2273781DsT extends FrameLayout {
    public NavigationScene a;
    public InterfaceC709770Rm0 b;
    public InterfaceC2273601DsB c;
    public final SceneLifecycleManager<NavigationScene> d;

    public NavigationScene getNavigationScene() {
        return this.a;
    }

    public void setNavigationScene(NavigationScene navigationScene) {
        this.a = navigationScene;
    }

    public void setRootSceneComponentFactory(InterfaceC709770Rm0 interfaceC709770Rm0) {
        this.b = interfaceC709770Rm0;
    }

    public void setRootScopeFactory(InterfaceC2273601DsB interfaceC2273601DsB) {
        this.c = interfaceC2273601DsB;
    }

    public final void LIZ(Bundle bundle) {
        if (this.a != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    break;
                }
                if (context instanceof Activity) {
                    Activity activity = (Activity) context;
                    if (activity != null) {
                        this.a.b = this.b;
                        this.d.LIZ(activity, this, this.a, this.c, null, false, null);
                        return;
                    }
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            throw new IllegalStateException("cant find Activity attached to this View");
        }
        throw new NullPointerException("NavigationScene is null");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sce.LifeCycleFrameLayout", "com_bytedance_scene_LifeCycleFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AbstractC2273781DsT(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = new InterfaceC2273601DsB() { // from class: X.1Ds9
            @Override // X.InterfaceC2273601DsB
            public final C2273611DsC OU() {
                return C2273611DsC.LJI.OU();
            }
        };
        this.d = new SceneLifecycleManager<>();
    }
}
