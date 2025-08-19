package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IHomePizzaAbility;
import com.ss.android.ugc.aweme.homepage.caption.CaptionShowFailedReason;
import com.ss.android.ugc.aweme.homepage.caption.HomeCaptionAbility$showCaption$1;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarCaptionConsumeTimeExp;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XXx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854660XXx implements C0XYD {
    public final InterfaceC1790950wb4 LIZ;
    public final String LIZIZ;
    public final C0XUW LIZJ;
    public long LIZLLL;

    @Override // X.C0XYD
    public final void onClick() {
    }

    @Override // X.C0XYD
    public final C0XUW LIZLLL() {
        return this.LIZJ;
    }

    @Override // X.C0XYD
    public final String getComponentId() {
        return this.LIZIZ;
    }

    @Override // X.C0XYD
    public final String getType() {
        String strType = this.LIZ.type();
        if (strType == null) {
            return "";
        }
        return strType;
    }

    @Override // X.C0XYD
    public final void LIZIZ() {
        IHomePizzaAbility homePizzaAbility;
        InterfaceC1791130wbM engine;
        if (LIZ() && (homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility()) != null && (engine = homePizzaAbility.getEngine()) != null) {
            engine.M7(this.LIZ);
        }
    }

    @Override // X.C0XYD
    public final void onDismiss() {
        InterfaceC1791130wbM engine;
        IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
        if (homePizzaAbility != null && (engine = homePizzaAbility.getEngine()) != null) {
            engine.z9(this.LIZ);
        }
    }

    @Override // X.C0XYD
    public final void onShow() {
        InterfaceC1791130wbM engine;
        IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
        if (homePizzaAbility != null && (engine = homePizzaAbility.getEngine()) != null) {
            engine.ka(this.LIZ);
        }
        this.LIZLLL = SystemClock.elapsedRealtime();
    }

    public final boolean LIZ() {
        if (this.LIZLLL > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZLLL;
            Lazy lazy = HomeSideBarCaptionConsumeTimeExp.LIZ;
            if (jElapsedRealtime <= ((Number) HomeSideBarCaptionConsumeTimeExp.LIZ.getValue()).intValue() * 1000) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C0XYD
    public final void LIZJ(HomeCaptionAbility$showCaption$1 homeCaptionAbility$showCaption$1) {
        InterfaceC1791130wbM engine;
        C0XUW c0xuw = this.LIZJ;
        if ((c0xuw instanceof C0XUT) && ((C0XUT) c0xuw).LJIIL.length() != 0) {
            IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
            if (homePizzaAbility != null && (engine = homePizzaAbility.getEngine()) != null) {
                engine.LIZLLL(this.LIZ, new ALambdaS904S0100000_20(homeCaptionAbility$showCaption$1, 224));
                return;
            } else {
                homeCaptionAbility$showCaption$1.LIZIZ(CaptionShowFailedReason.UNKNOWN, null);
                return;
            }
        }
        homeCaptionAbility$showCaption$1.LIZIZ(CaptionShowFailedReason.PARAMS_ERROR, null);
    }

    public C854660XXx(InterfaceC1790950wb4 component, String componentId, C0XUW homeCaptionConfig) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(homeCaptionConfig, "homeCaptionConfig");
        this.LIZ = component;
        this.LIZIZ = componentId;
        this.LIZJ = homeCaptionConfig;
        this.LIZLLL = -1L;
    }
}
