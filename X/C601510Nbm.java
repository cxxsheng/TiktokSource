package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nbm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C601510Nbm extends FrameLayout {
    public C603390Neo a;
    public boolean b;
    public C603580Nf7 c;

    public void LIZ(boolean z, boolean z2) {
    }

    public final C603390Neo getTab() {
        return this.a;
    }

    public final C603580Nf7 getTabBarStyleConfig() {
        return this.c;
    }

    public final C601540Nbp getTabBarStyle() {
        C603580Nf7 c603580Nf7;
        C601540Nbp c601540NbpLJI;
        if (isSelected()) {
            c603580Nf7 = this.c;
            if (c603580Nf7 == null) {
                return null;
            }
        } else {
            C603580Nf7 c603580Nf72 = this.c;
            if (c603580Nf72 != null && (c601540NbpLJI = c603580Nf72.LJI()) != null) {
                return c601540NbpLJI;
            }
            c603580Nf7 = this.c;
            if (c603580Nf7 == null) {
                return null;
            }
        }
        return c603580Nf7.LJIIIIZZ();
    }

    public final C601560Nbr getTabStyleConfig() {
        C603390Neo c603390Neo;
        C601560Nbr c601560NbrLJIIIZ;
        if (this.b) {
            c603390Neo = this.a;
            if (c603390Neo == null) {
                return null;
            }
        } else {
            C603390Neo c603390Neo2 = this.a;
            if (c603390Neo2 != null && (c601560NbrLJIIIZ = c603390Neo2.LJIIIZ()) != null) {
                return c601560NbrLJIIIZ;
            }
            c603390Neo = this.a;
            if (c603390Neo == null) {
                return null;
            }
        }
        return c603390Neo.LJIILJJIL();
    }

    public final C601530Nbo getTabStyle() {
        C601560Nbr tabStyleConfig;
        C601530Nbo c601530NboLIZIZ;
        if (isSelected()) {
            tabStyleConfig = getTabStyleConfig();
            if (tabStyleConfig == null) {
                return null;
            }
        } else {
            C601560Nbr tabStyleConfig2 = getTabStyleConfig();
            if (tabStyleConfig2 != null && (c601530NboLIZIZ = tabStyleConfig2.LIZIZ()) != null) {
                return c601530NboLIZIZ;
            }
            tabStyleConfig = getTabStyleConfig();
            if (tabStyleConfig == null) {
                return null;
            }
        }
        return tabStyleConfig.LIZJ();
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        LIZIZ(z, false);
    }

    public final void setFullScreenState(boolean z) {
        if (this.b != z) {
            this.b = z;
            LIZ(isSelected(), false);
        }
    }

    public final void setTab(C603390Neo c603390Neo) {
        if (!Intrinsics.areEqual(this.a, c603390Neo)) {
            this.a = c603390Neo;
            LIZ(isSelected(), false);
        }
    }

    public final void setTabBarStyleConfig(C603580Nf7 c603580Nf7) {
        if (!Intrinsics.areEqual(this.c, c603580Nf7)) {
            this.c = c603580Nf7;
            LIZ(isSelected(), false);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.tab1.v.BaseTabItemView", "com_bytedance_android_shopping_store_tabkit_view_BaseTabItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(boolean z, boolean z2) {
        boolean z3;
        if (isSelected() != z) {
            z3 = true;
        } else {
            z3 = false;
        }
        super.setSelected(z);
        if (z3 || z2) {
            LIZ(z, z2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C601510Nbm(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = true;
        setClipToPadding(false);
        setClipChildren(false);
    }
}
