package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.DistinctMutableLiveState;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.gamora.recorder.speed.RecordSpeedComponent;
import com.ss.android.ugc.tools.view.widget.BgAnimRadioGroup;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qjc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C682810Qjc extends Scene {
    public final C689040Qtf<Pair<Boolean, Boolean>> a;
    public final DistinctMutableLiveState<Integer> b;
    public final InterfaceC687550QrG c;
    public final RecordSpeedComponent d;
    public BgAnimRadioGroup e;
    public final int f;
    public final int g;
    public final int h;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c8  */
    @Override // com.bytedance.scene.Scene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityCreated(android.os.Bundle r7) {
        /*
            r6 = this;
            super.onActivityCreated(r7)
            android.view.View r2 = r6.getView()
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.tools.view.widget.BgAnimRadioGroup"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            com.ss.android.ugc.tools.view.widget.BgAnimRadioGroup r2 = (com.ss.android.ugc.tools.view.widget.BgAnimRadioGroup) r2
            r6.e = r2
            r4 = 0
            java.lang.String r5 = "speedRadioGroup"
            if (r2 != 0) goto L19
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r2 = r4
        L19:
            r0 = 2131867283(0x7f11b693, float:1.9368604E38)
            java.lang.String r0 = r6.getString(r0)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r2.LIZ(r0)
            r0 = 2131854444(0x7f11846c, float:1.9342563E38)
            java.lang.String r0 = r6.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r2.LIZ(r0)
            r0 = 2131854754(0x7f1185a2, float:1.9343192E38)
            java.lang.String r0 = r6.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r2.LIZ(r0)
            r0 = 2131832627(0x7f112f33, float:1.9298313E38)
            java.lang.String r0 = r6.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r2.LIZ(r0)
            r0 = 2131867281(0x7f11b691, float:1.93686E38)
            java.lang.String r0 = r6.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r2.LIZ(r0)
            X.0QrG r0 = r6.c
            com.ss.android.ugc.aweme.tools.RecordingSpeed r0 = r0.getSpeed()
            int[] r1 = X.C682830Qje.LIZ
            int r0 = r0.ordinal()
            r3 = r1[r0]
            r2 = 1
            r1 = 2
            if (r3 == r2) goto Lcc
            if (r3 == r1) goto Lcf
            r2 = 3
            if (r3 == r2) goto Lca
            r0 = 4
            if (r3 == r0) goto Lcf
            r0 = 5
            if (r3 == r0) goto Lce
            com.ss.android.ugc.tools.view.widget.BgAnimRadioGroup r0 = r6.e
            if (r0 != 0) goto L81
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r0 = r4
        L81:
            r0.setCurrentItem(r1)
        L84:
            com.ss.android.ugc.tools.view.widget.BgAnimRadioGroup r0 = r6.e
            if (r0 != 0) goto Lc8
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
        L8b:
            X.0Qjd r0 = new X.0Qjd
            r0.<init>()
            r4.setOnItemChangeListener(r0)
            X.0Qtf<kotlin.Pair<java.lang.Boolean, java.lang.Boolean>> r2 = r6.a
            Y.AObjectS286S0100000_16 r1 = new Y.AObjectS286S0100000_16
            r0 = 850(0x352, float:1.191E-42)
            r1.<init>(r6, r0)
            r2.observe(r6, r1)
            com.bytedance.als.DistinctMutableLiveState<java.lang.Integer> r2 = r6.b
            Y.AObjectS286S0100000_16 r1 = new Y.AObjectS286S0100000_16
            r0 = 851(0x353, float:1.193E-42)
            r1.<init>(r6, r0)
            r2.observe(r6, r1)
            com.ss.android.ugc.gamora.recorder.speed.RecordSpeedComponent r0 = r6.d
            X.0R5y r2 = r0.f14034t
            Y.AObjectS286S0100000_16 r1 = new Y.AObjectS286S0100000_16
            r0 = 852(0x354, float:1.194E-42)
            r1.<init>(r6, r0)
            r2.observe(r6, r1)
            com.ss.android.ugc.gamora.recorder.speed.RecordSpeedComponent r0 = r6.d
            com.bytedance.als.DistinctMutableLiveState r2 = r0.u
            Y.AObjectS286S0100000_16 r1 = new Y.AObjectS286S0100000_16
            r0 = 853(0x355, float:1.195E-42)
            r1.<init>(r6, r0)
            r2.observe(r6, r1)
            return
        Lc8:
            r4 = r0
            goto L8b
        Lca:
            r2 = 2
            goto Lcf
        Lcc:
            r2 = 0
            goto Lcf
        Lce:
            r2 = 4
        Lcf:
            com.ss.android.ugc.tools.view.widget.BgAnimRadioGroup r0 = r6.e
            if (r0 != 0) goto Ld7
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r0 = r4
        Ld7:
            r0.setCurrentItem(r2)
            goto L84
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C682810Qjc.onActivityCreated(android.os.Bundle):void");
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4450, container, false);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = (int) UIUtils.dip2Px(container.getContext(), 240.0f);
        marginLayoutParams.leftMargin = 0;
        marginLayoutParams.rightMargin = 0;
        marginLayoutParams.setMarginStart(0);
        marginLayoutParams.setMarginEnd(0);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public C682810Qjc(C689040Qtf<Pair<Boolean, Boolean>> relayoutEvent, ShortVideoContext shortVideoContext, DistinctMutableLiveState<Integer> translationY, InterfaceC687550QrG cameraApiComponent, RecordSpeedComponent recordSpeedComponent) {
        Intrinsics.checkNotNullParameter(relayoutEvent, "relayoutEvent");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(translationY, "translationY");
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        Intrinsics.checkNotNullParameter(recordSpeedComponent, "recordSpeedComponent");
        this.a = relayoutEvent;
        this.b = translationY;
        this.c = cameraApiComponent;
        this.d = recordSpeedComponent;
        this.f = C2276541Dwv.LIZIZ();
        this.g = C2276541Dwv.LIZJ() + C423810Gcq.LIZ(131.0d);
        this.h = C2276541Dwv.LIZ();
    }
}
