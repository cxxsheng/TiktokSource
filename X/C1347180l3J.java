package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l3J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1347180l3J extends AbstractC1339370kqi {
    public final ImageView LJFF;

    @Override // X.AbstractC1339370kqi
    public final void LIZLLL() {
    }

    @Override // X.AbstractC1339370kqi
    public final View LIZIZ() {
        return this.LJFF;
    }

    public C1347180l3J(ImageView ivDouyin) {
        Intrinsics.checkNotNullParameter(ivDouyin, "ivDouyin");
        this.LJFF = ivDouyin;
        C1347190l3K c1347190l3KLJII = C21620319cc.LIZIZ.LIZJ().LJII();
        if (c1347190l3KLJII != null && Integer.valueOf(c1347190l3KLJII.LIZJ) != null) {
            ViewGroup.LayoutParams layoutParams = ivDouyin.getLayoutParams();
            layoutParams.width = UtilityKotlinExtentionsKt.LJIIJ(c1347190l3KLJII.LIZJ);
            layoutParams.height = UtilityKotlinExtentionsKt.LJIIJ(c1347190l3KLJII.LIZJ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ivDouyin, layoutParams);
        }
        this.LIZIZ = ivDouyin;
    }
}
