package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;

/* renamed from: X.0lZA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366930lZA extends RecyclerView.ViewHolder implements Observer<LiveDataWrapper<ProviderEffect>> {
    public final EffectResourceStickerView a;
    public boolean b;
    public FragmentActivity c;
    public C709790Rm2 d;

    public C1366930lZA(View view) {
        super(view);
        EffectResourceStickerView.Builder builder = new EffectResourceStickerView.Builder(view.getContext());
        builder.setTextSelectedColor(R.color.__res_0x7f061c03);
        builder.setCircle(false);
        int iDip2Px = (int) UIUtils.dip2Px(93.0f);
        builder.setImageWidth(iDip2Px);
        builder.setImageHeight(iDip2Px);
        builder.setBorderColorRes(R.color.__res_0x7f061c03);
        builder.setPlaceHolderRes(R.drawable.__res_0x7f0840d4);
        EffectResourceStickerView effectResourceStickerViewBuild = builder.build();
        this.a = effectResourceStickerViewBuild;
        effectResourceStickerViewBuild.setShowDownloadIcon(true);
        effectResourceStickerViewBuild.LJIIZILJ(true);
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y4n)).addView(effectResourceStickerViewBuild);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        if (liveDataWrapper != null) {
            int i = C414500G6z.LIZ[liveDataWrapper.LIZIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        C709790Rm2 c709790Rm2 = this.d;
                        c709790Rm2.LIZ = 5;
                        c709790Rm2.LIZIZ = liveDataWrapper.LIZJ;
                        ((ProviderEffect) liveDataWrapper.LIZ).getId();
                        this.d.getClass();
                        throw null;
                    }
                    return;
                }
                this.d.LIZ = 1;
                this.a.LJIJJLI();
                C1375450lmu.LIZJ(this.c).Yk1().setValue(new C432300GqX().apply((ProviderEffect) liveDataWrapper.LIZ));
                return;
            }
            this.d.LIZ = 3;
            this.a.LJJ();
            if (NetworkUtils.isNetworkAvailable(this.c)) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1115ff, this.c);
            } else {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f112c36, this.c);
            }
        }
    }
}
