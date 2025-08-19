package X;

import Y.ACListenerS40S0100000_2;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroup;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05d5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1436805d5 extends C1435605ct {
    public static final /* synthetic */ int h = 0;
    public C1437305dA d;
    public final View e;
    public final TextView f;
    public final TextView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1436805d5(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bm5);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bm8);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bm6);
    }

    @Override // X.C1435605ct
    public final void i2(SelfFansGroup selfFansGroup, int i) {
        C1437305dA c1437305dA;
        String strLIZIZ;
        String strLJ;
        C1437305dA c1437305dA2;
        C1437305dA c1437305dA3;
        C1437305dA c1437305dA4;
        this.a = selfFansGroup;
        this.b = i;
        View ivBanner = this.e;
        Intrinsics.checkNotNullExpressionValue(ivBanner, "ivBanner");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(ivBanner, new ACListenerS40S0100000_2(this, 2778));
        String strLJII = null;
        if (selfFansGroup != null) {
            c1437305dA = selfFansGroup.LJIIL;
        } else {
            c1437305dA = null;
        }
        this.d = c1437305dA;
        C555440Ljf c555440Ljf = new C555440Ljf((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bm5));
        if (selfFansGroup != null && (c1437305dA4 = selfFansGroup.LJIIL) != null) {
            strLIZIZ = c1437305dA4.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        c555440Ljf.LIZ.LIZLLL = strLIZIZ;
        c555440Ljf.LIZ("cause_SelfFansGroupBannerViewHolder");
        c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        TextView textView = this.f;
        if (selfFansGroup != null && (c1437305dA3 = selfFansGroup.LJIIL) != null) {
            strLJ = c1437305dA3.LJ();
        } else {
            strLJ = null;
        }
        textView.setText(strLJ);
        TextView textView2 = this.g;
        if (selfFansGroup != null && (c1437305dA2 = selfFansGroup.LJIIL) != null) {
            strLJII = c1437305dA2.LJII();
        }
        textView2.setText(strLJII);
    }
}
