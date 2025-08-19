package X;

import Y.AObjectS170S0100000_33;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.canvas.CanvasFontRegistry;
import com.ss.android.ugc.aweme.ad.innovation.AdFontProviderSettings;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tXj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1673560tXj extends AbstractC1673700tXx {
    public final AObjectS170S0100000_33 A;
    public final AObjectS170S0100000_33 B;
    public final AObjectS170S0100000_33 C;
    public final AObjectS170S0100000_33 D;
    public final AObjectS170S0100000_33 E;
    public C0YXU y;
    public final AObjectS170S0100000_33 z;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<String> c1673830tYA;
        C1673830tYA<Pair<String, String>> c1673830tYA2;
        C1673830tYA<Boolean> c1673830tYA3;
        C1673830tYA<Boolean> c1673830tYA4;
        C1673830tYA<Boolean> c1673830tYA5;
        C1673830tYA<Boolean> c1673830tYA6;
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA6 = c1673740tY1.s) != null) {
            c1673830tYA6.removeObserver(this.A);
        }
        C1673740tY1 c1673740tY12 = this.b;
        if (c1673740tY12 != null && (c1673830tYA5 = c1673740tY12.r) != null) {
            c1673830tYA5.removeObserver(this.z);
        }
        C1673740tY1 c1673740tY13 = this.b;
        if (c1673740tY13 != null && (c1673830tYA4 = c1673740tY13.f3617t) != null) {
            c1673830tYA4.removeObserver(this.B);
        }
        C1673740tY1 c1673740tY14 = this.b;
        if (c1673740tY14 != null && (c1673830tYA3 = c1673740tY14.p) != null) {
            c1673830tYA3.removeObserver(this.C);
        }
        C0YXU c0yxu = this.y;
        if (c0yxu != null && (c1673830tYA2 = c0yxu.b) != null) {
            c1673830tYA2.removeObserver(this.D);
        }
        C0YXU c0yxu2 = this.y;
        if (c0yxu2 != null && (c1673830tYA = c0yxu2.c) != null) {
            c1673830tYA.removeObserver(this.E);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        C0YXU c0yxu;
        C1673830tYA<String> c1673830tYA;
        C1673830tYA<Pair<String, String>> c1673830tYA2;
        C1673830tYA<Boolean> c1673830tYA3;
        C1673830tYA<Boolean> c1673830tYA4;
        C1673830tYA<Boolean> c1673830tYA5;
        C1673830tYA<Boolean> c1673830tYA6;
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA6 = c1673740tY1.s) != null) {
            c1673830tYA6.observe(fragment, this.A, false);
        }
        C1673740tY1 c1673740tY12 = this.b;
        if (c1673740tY12 != null && (c1673830tYA5 = c1673740tY12.r) != null) {
            c1673830tYA5.observe(fragment, this.z, false);
        }
        C1673740tY1 c1673740tY13 = this.b;
        if (c1673740tY13 != null && (c1673830tYA4 = c1673740tY13.f3617t) != null) {
            c1673830tYA4.observe(fragment, this.B, false);
        }
        C1673740tY1 c1673740tY14 = this.b;
        if (c1673740tY14 != null && (c1673830tYA3 = c1673740tY14.p) != null) {
            c1673830tYA3.observe(fragment, this.C, false);
        }
        String strLIZ = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c0yxu = (C0YXU) viewModelProviderLIZ.get(C0YXU.class);
        } else {
            c0yxu = null;
        }
        this.y = c0yxu;
        if (c0yxu != null && (c1673830tYA2 = c0yxu.b) != null) {
            c1673830tYA2.observe(fragment, this.D, false);
        }
        C0YXU c0yxu2 = this.y;
        if (c0yxu2 != null && (c1673830tYA = c0yxu2.c) != null) {
            c1673830tYA.observe(fragment, this.E, false);
        }
        if (((Boolean) AdFontProviderSettings.LIZ.getValue()).booleanValue()) {
            CanvasFontRegistry canvasFontRegistryGetInstance = CanvasFontRegistry.GetInstance();
            if (C1673760tY3.LIZ == null) {
                C1673760tY3.LIZ = new C1673760tY3();
            }
            C1673760tY3 c1673760tY3 = C1673760tY3.LIZ;
            if (c1673760tY3 != null) {
                strLIZ = c1673760tY3.LIZ("innovation_DouyinSansBold");
            }
            canvasFontRegistryGetInstance.registerFont("innovation_DouyinSansBold", strLIZ, 1, 1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1673560tXj(C146D provider, InterfaceC1673490tXc lokiProvider) {
        super(provider, lokiProvider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        this.z = new AObjectS170S0100000_33(this, 95);
        this.A = new AObjectS170S0100000_33(this, 93);
        this.B = new AObjectS170S0100000_33(this, 98);
        this.C = new AObjectS170S0100000_33(this, 94);
        this.D = new AObjectS170S0100000_33(lokiProvider, 96);
        this.E = new AObjectS170S0100000_33(this, 97);
    }

    public final void LJJLIIIJL(int i, boolean z) {
        Unit unit;
        ILokiBus iLokiBusLIZ;
        try {
            C191Z c191zLIZIZ = this.x.LIZIZ();
            if (c191zLIZIZ != null && (iLokiBusLIZ = c191zLIZIZ.LIZ()) != null) {
                iLokiBusLIZ.LJ("onPanelShowEvent", new JSONObject().put("value", z).put("type", i));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.lok.con2.sub23", "senpanssta10", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Log.d("SubLokiCommonController", "sendPanelShowStats: isShow " + z + "  type: " + i);
    }
}
