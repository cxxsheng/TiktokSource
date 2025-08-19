package X;

import Y.AObjectS157S0100000_19;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.FeedVideoAbstractSectionPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UoQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C787710UoQ extends RecyclerView.ViewHolder {
    public final TextView a;
    public final ImageView b;
    public final SmartImageView c;
    public final View d;
    public View.OnClickListener e;
    public Aweme f;
    public int g;
    public FeedVideoAbstractSectionPresenter.Companion.SectionStatus h;
    public final AObjectS157S0100000_19 i;
    public int j;
    public long k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2322m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C787710UoQ(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3jj_res_0x7f0abfdb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ntj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ntk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4b0_res_0x7f0ac4f8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.g = -2;
        this.h = FeedVideoAbstractSectionPresenter.Companion.SectionStatus.PLAY;
        this.i = new AObjectS157S0100000_19(this, 58);
        this.j = 2;
        this.k = -1L;
        this.l = -1.0f;
    }

    public final void h2(Integer num) {
        FeedVideoAbstractSectionPresenter.Companion.SectionStatus sectionStatus;
        FeedVideoAbstractSectionPresenter.Companion.SectionStatus sectionStatus2;
        int i = this.g;
        if (num != null && num.intValue() == i && (sectionStatus2 = FeedVideoAbstractSectionPresenter.Companion.SectionStatus.LIVE) != this.h) {
            this.h = sectionStatus2;
            this.d.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f081341));
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0815d1);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.autoPlayAnimations(true);
            lightenImageRequestBuilderLoad.into(this.c);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_BOTTOM_START);
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0z1s
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    AnimatedDrawable2 animatedDrawable2;
                    if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                        animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(((AnimatedDrawable2) animatable).getAnimationBackend()));
                    }
                }
            });
            return;
        }
        int i2 = this.g;
        if ((num != null && num.intValue() == i2) || (sectionStatus = FeedVideoAbstractSectionPresenter.Companion.SectionStatus.PLAY) == this.h) {
            return;
        }
        this.h = sectionStatus;
        this.d.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f081340));
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f0815d3);
        lightenImageRequestBuilderLoad2.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad2.autoPlayAnimations(true);
        lightenImageRequestBuilderLoad2.into(this.c);
        lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.FIT_BOTTOM_START);
        lightenImageRequestBuilderLoad2.display();
    }
}
