package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.054r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13362054r extends C0XF0<C409370Fue, C13361054q> {
    public static final float d = UtilityKotlinExtentionsKt.LJIIIZ(1);
    public static final int e = 3;
    public static final float f = 1.3333334f;
    public final boolean b = false;
    public final InterfaceC13360054p c;

    public C13362054r(InterfaceC13360054p interfaceC13360054p) {
        this.c = interfaceC13360054p;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        float fLIZJ;
        float f2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3e5f, parent, false);
        if (PadConfigUtils.LIZJ()) {
            fLIZJ = C1621630sBy.LIZJ(484.0f) * 0.75f;
            f2 = 3.0f;
        } else {
            float screenWidth = ScreenUtils.getScreenWidth();
            int i = e;
            fLIZJ = screenWidth - ((i - 1) * d);
            f2 = i;
        }
        int i2 = (int) (fLIZJ / f2);
        int i3 = (int) (i2 * f);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams().width = i2;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams().height = i3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.l_4_res_0x7f0a52a6);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = i2;
            }
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = i3;
            }
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C13361054q(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this.c);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x014b  */
    @Override // X.C0XF0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(androidx.recyclerview.widget.RecyclerView.ViewHolder r19, X.C409370Fue r20) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13362054r.LIZIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object):void");
    }
}
