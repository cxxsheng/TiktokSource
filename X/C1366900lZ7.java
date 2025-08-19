package X;

import Y.AConsumerS116S0100000_29;
import Y.AConsumerS97S0100000_9;
import Y.AObjectS166S0100000_29;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Lists;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.StickerWrapper;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import io.reactivex.android.schedulers.AndroidSchedulers;

/* renamed from: X.0lZ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366900lZ7 extends RecyclerView.ViewHolder {
    public final FragmentActivity a;
    public final EffectResourceStickerView b;
    public boolean c;
    public StickerWrapper d;
    public final C1366880lZ5 e;
    public String f;
    public String g;
    public FragmentActivity h;

    public final void i2(FragmentActivity fragmentActivity, StickerWrapper stickerWrapper) {
        C1354650lFM c1354650lFMLIZJ = C1375450lmu.LIZJ(fragmentActivity);
        c1354650lFMLIZJ.getClass();
        MutableLiveData mutableLiveData = new MutableLiveData();
        c1354650lFMLIZJ.getCompositeDisposable().add(c1354650lFMLIZJ.b.LIZJ(stickerWrapper.a, true).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29(mutableLiveData, 92), new AConsumerS97S0100000_9(mutableLiveData, 30)));
        mutableLiveData.observe(fragmentActivity, new AObjectS166S0100000_29(this, 158));
    }

    public C1366900lZ7(View view, FragmentActivity fragmentActivity, C1366880lZ5 c1366880lZ5) {
        super(view);
        this.a = fragmentActivity;
        this.e = c1366880lZ5;
        EffectResourceStickerView.Builder builder = new EffectResourceStickerView.Builder(view.getContext());
        builder.setTextSelectedColor(R.color.__res_0x7f061c03);
        builder.setCircle(false);
        int iDip2Px = (int) UIUtils.dip2Px(93.0f);
        builder.setImageWidth(iDip2Px);
        builder.setImageHeight(iDip2Px);
        builder.setBorderColorRes(R.color.__res_0x7f061c03);
        builder.setPlaceHolderRes(R.drawable.__res_0x7f0840d4);
        EffectResourceStickerView effectResourceStickerViewBuild = builder.build();
        this.b = effectResourceStickerViewBuild;
        effectResourceStickerViewBuild.setShowDownloadIcon(true);
        effectResourceStickerViewBuild.LJIIZILJ(true);
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y4n)).addView(effectResourceStickerViewBuild);
    }

    public final void h2(FragmentActivity fragmentActivity, StickerWrapper stickerWrapper, String str) {
        if (stickerWrapper == null) {
            return;
        }
        this.f = str;
        this.d = stickerWrapper;
        this.h = fragmentActivity;
        this.b.LJIILL(stickerWrapper.c, stickerWrapper.e);
        if (!Lists.isEmpty(stickerWrapper.a.getIconUrl().getUrlList())) {
            C1369740ldh.LIZJ(this.b, stickerWrapper.a.getIconUrl().getUrlList().get(0));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new C1366920lZ9(this, stickerWrapper, fragmentActivity, C1375450lmu.LIZJ(fragmentActivity).g, str));
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        float f = C1366810lYy.LJIILL;
        layoutParams.width = (int) f;
        layoutParams.height = (int) f;
        int iDip2Px = (int) com.bytedance.common.utility.UIUtils.dip2Px(fragmentActivity, 3.0f);
        this.itemView.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.b.getLayoutParams();
        float f2 = C1366810lYy.LJIILLIIL;
        layoutParams2.width = (int) f2;
        layoutParams2.height = (int) f2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams2);
    }
}
