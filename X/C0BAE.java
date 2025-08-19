package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BAE, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BAE extends C0XF0<C0C4H, C0B89> {
    public static final float d = UtilityKotlinExtentionsKt.LJIIIZ(1);
    public static final int e = 3;
    public static final float f = 1.3333334f;
    public final boolean b;
    public final C0B5Z c;

    public C0BAE(boolean z, C0B5Z c0b5z) {
        this.b = z;
        this.c = c0b5z;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d41e7, parent, false);
        float screenWidth = ScreenUtils.getScreenWidth();
        int i = (int) ((screenWidth - ((r2 - 1) * d)) / e);
        int i2 = (int) (i * f);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams().width = i;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams().height = i2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.l_4_res_0x7f0a52a6);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = i;
            }
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = i2;
            }
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0B89(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this.c);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0121  */
    @Override // X.C0XF0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(androidx.recyclerview.widget.RecyclerView.ViewHolder r17, X.C0C4H r18) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0BAE.LIZIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object):void");
    }
}
