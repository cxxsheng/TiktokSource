package X;

import X.C676690QZk;
import Y.AObjectS286S0100000_16;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0Qxp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C691620Qxp extends UIScene<C676690QZk, C691610Qxo> {
    public final C689040Qtf<Pair<Boolean, Boolean>> a;
    public final ShortVideoContext b;
    public TextView c;
    public final int d;
    public final int e;
    public final int f;

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.gnu);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        TextView textView = (TextView) viewRequireViewById;
        this.c = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("switchBtn");
            textView = null;
        }
        C1373670lk2.LJ(textView, LivePhotoEditExperiments.DEFAULT, new ALambdaS847S0100000_16(this, 457));
        C689040Qtf<Pair<Boolean, Boolean>> c689040Qtf = this.a;
        if (c689040Qtf != null) {
            c689040Qtf.observe(this, new AObjectS286S0100000_16(this, 183));
        }
        getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.duet.switchmain.DuetSwitchMainScene$initObserver$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C676690QZk) obj).LIZ;
            }
        }).observe(this, Lifecycle.State.STARTED, new ALambdaS900S0100000_16(this, 453));
    }

    public C691620Qxp(C689040Qtf<Pair<Boolean, Boolean>> c689040Qtf, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.a = c689040Qtf;
        this.b = shortVideoContext;
        this.d = C2276541Dwv.LIZIZ();
        this.e = C2276541Dwv.LIZJ();
        this.f = C2276541Dwv.LIZ();
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2db3, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
