package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0LcI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550870LcI implements InterfaceC566110M2c {
    public final /* synthetic */ Context LIZ;

    @Override // X.InterfaceC566110M2c
    public final View LIZ() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = new DoubleColorBallAnimationView(this.LIZ, null);
        float f = 36;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(doubleColorBallAnimationView, new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 17));
        return doubleColorBallAnimationView;
    }

    public C550870LcI(Context context) {
        this.LIZ = context;
    }
}
