package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import com.ss.android.ugc.aweme.listen.v2.experiment.LAFeedMusicCoverStyleAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VqQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C814430VqQ extends AbstractC807080VeZ {
    public static float LIZ = 44.0f;

    @Override // X.AbstractC807080VeZ
    public final void LIZIZ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        LIZLLL(root, 42.0f, 0.9f, 11.5f);
    }

    @Override // X.AbstractC807080VeZ
    public final void LIZJ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        LIZLLL(root, 40.0f, 0.95f, 13.5f);
    }

    public static void LIZLLL(View view, float f, float f2, float f3) {
        int i;
        LIZ = f;
        UiSizeChangeExtKt.LJIIJ(UiSizeChangeExtKt.LJIIZILJ(R.id.rq1, view), Float.valueOf(f3), Float.valueOf(f));
        UiSizeChangeExtKt.LJIIJ(UiSizeChangeExtKt.LJIIZILJ(R.id.oy8, view), Float.valueOf(f), Float.valueOf(f));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oy__res_0x7f0a63c2);
        boolean z = false;
        if (textView != null) {
            C807130Vee c807130VeeLJIJJ = C21620319cc.LIZIZ.LIZJ().LJIJJ();
            if (c807130VeeLJIJJ != null && (i = c807130VeeLJIJJ.LIZJ) > 0) {
                textView.setTextSize(1, i);
            } else {
                textView.setTextSize(1, 10.0f * f2);
            }
        }
        if (LAFeedMusicCoverStyleAB.LIZ() == 1) {
            z = true;
        }
        if (z) {
            UiSizeChangeExtKt.LIZLLL(view, R.id.oy__res_0x7f0a63c0, Float.valueOf(24.0f), Float.valueOf(24.0f), f2);
        } else {
            UiSizeChangeExtKt.LIZLLL(view, R.id.oy__res_0x7f0a63c0, Float.valueOf(20.0f), Float.valueOf(20.0f), f2);
        }
    }
}
