package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ltZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1379580ltZ extends RecyclerView.ViewHolder {
    public final View a;
    public final View b;
    public final SmartImageView c;
    public final View d;
    public boolean e;
    public final /* synthetic */ MyStickerRecyclerViewContainer f;

    public final void h2() {
        if (!AccountProxyService.get().userService().isLogin() || this.e || !C908380ZdZ.LIZ(this.a)) {
            return;
        }
        if (this.f.a.LJJ() == null) {
            this.f.a.LJIILIIL();
        }
        String strLJJ = this.f.a.LJJ();
        if (strLJJ != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLJJ);
            lightenImageRequestBuilderLoad.into(this.c);
            lightenImageRequestBuilderLoad.display();
            this.c.setVisibility(0);
            this.d.setVisibility(0);
        } else {
            this.c.setVisibility(8);
            this.d.setVisibility(8);
        }
        this.e = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1379580ltZ(MyStickerRecyclerViewContainer myStickerRecyclerViewContainer, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.f = myStickerRecyclerViewContainer;
        this.a = view;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y4g);
        this.c = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y25);
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kf__res_0x7f0a4712), "findViewById(...)");
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y4u);
    }
}
