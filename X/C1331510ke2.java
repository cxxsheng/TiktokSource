package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.tools.utils.UIUtils;

/* renamed from: X.0ke2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1331510ke2 extends AbstractC1331620keD implements InterfaceC1331550ke6 {
    public String h;
    public final Context i;
    public final String j;
    public final DmtTextView k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f3210m;
    public final TextView n;
    public final TextView o;
    public final ImageView p;
    public final TextView q;
    public final DmtTextView r;
    public final View s;

    /* renamed from: t, reason: collision with root package name */
    public final FrameLayout f3211t;
    public final C19PN u;
    public boolean v;
    public final View w;
    public final C1331500ke1 x;

    public boolean s2() {
        return false;
    }

    public void t2() {
    }

    @Override // X.AbstractC874340YBp
    public final int[] j2() {
        return C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1332560kfj
    public final void K0() {
        Video video;
        T t2 = this.a;
        if (t2 != 0 && (video = ((Aweme) t2).getVideo()) != null) {
            if (o2(this.h, video)) {
                this.c = true;
            } else {
                l2(video.getCover(), this.h);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1331620keD
    public void q2() {
        Video video;
        T t2 = this.a;
        if (t2 != 0 && (video = ((Aweme) t2).getVideo()) != null) {
            if (((Aweme) this.a).isMeteor()) {
                m2(video.blurCover, this.h, this.x);
                return;
            }
            if (this.v && video.isCallback() && video.isUseStaticCover() && C2070707x8.LIZ(video.getOptimizedCover())) {
                m2(video.getOptimizedCover(), this.h, this.x);
                return;
            }
            if (o2(this.h, video)) {
                this.c = true;
            } else if (C2070707x8.LIZ(video.getOptimizedCover())) {
                m2(video.getOptimizedCover(), this.h, this.x);
            } else {
                m2(video.getCover(), this.h, this.x);
            }
        }
    }

    public final void v2(Aweme aweme) {
        String strLIZ;
        this.r.setVisibility(0);
        if (aweme.getStatistics() != null) {
            AwemeStatistics statistics = aweme.getStatistics();
            if (s2()) {
                strLIZ = C1HGI.LIZIZ(statistics.getDiggCount());
            } else {
                strLIZ = C1HGI.LIZ(statistics.getDiggCount());
            }
            this.r.setText(strLIZ);
            this.r.setContentDescription(this.i.getString(R.string.__res_0x7f116e5c, strLIZ));
        }
    }

    @Override // X.InterfaceC1331550ke6
    public final void LLLLLLJ(Aweme aweme) {
        String strLIZ;
        if (this.r.getVisibility() == 0 && aweme.getStatistics() != null) {
            AwemeStatistics statistics = aweme.getStatistics();
            if (s2()) {
                strLIZ = C1HGI.LIZIZ(statistics.getDiggCount());
            } else {
                strLIZ = C1HGI.LIZ(statistics.getDiggCount());
            }
            this.r.setText(strLIZ);
            this.r.setContentDescription(this.i.getString(R.string.__res_0x7f116e5c, strLIZ));
        }
    }

    public final void u2(TextView textView, AwemeTextLabelModel awemeTextLabelModel) {
        if (TextUtils.isEmpty(awemeTextLabelModel.getLabelName())) {
            textView.setVisibility(8);
            return;
        }
        textView.setText(awemeTextLabelModel.getLabelName());
        textView.setTextSize(0, UnitUtils.dp2px(12.0d));
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(awemeTextLabelModel.getTextColor()));
        textView.setBackground(ViewUtils.LIZIZ(UnitUtils.dp2px(2.0d), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(awemeTextLabelModel.getBgColor())));
        textView.setSingleLine();
    }

    @Override // X.AbstractC1331620keD
    public void p2(int i, Aweme aweme, boolean z) {
        r2(i, aweme, z);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0ke1] */
    public C1331510ke2(View view, String str, InterfaceC1477705jg interfaceC1477705jg) {
        super(view);
        this.h = "DetailAwemeViewHolder";
        this.x = new ImageDisplayListener() { // from class: X.0ke1
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageFailed(Uri uri, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onRelease(Uri uri) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view2) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view2, Throwable th) {
                this.LIZIZ.getClass();
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                this.LIZIZ.t2();
            }
        };
        this.i = view.getContext();
        this.j = str;
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cover);
        this.k = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.muy);
        this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zym);
        this.f3210m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nkc);
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nkq);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mte);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kfk);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kst);
        this.f3211t = frameLayout;
        this.u = IHotSpotFeedService.CC.getInst().createHotSpotTopWidget(frameLayout);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oa__res_0x7f0a5ff4);
        this.r = dmtTextView;
        dmtTextView.setVisibility(8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4d__res_0x7f0ac554);
        this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b9k);
        this.w = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ikr);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS16S0200000_2(interfaceC1477705jg, this, 1));
        this.b.setAnimationListener(this.g);
        this.p = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lkw);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void r2(int i, Aweme aweme, boolean z) {
        bind(aweme, i);
        this.b.setContentDescription(this.i.getString(R.string.__res_0x7f11b6e4, Integer.valueOf(i + 1)));
        if (aweme == 0) {
            return;
        }
        this.a = aweme;
        if (z) {
            q2();
        }
        this.k.setVisibility(4);
        this.l.setVisibility(8);
        this.f3210m.setVisibility(8);
        this.n.setVisibility(8);
        this.o.setVisibility(8);
        this.w.setVisibility(8);
        this.f3211t.setVisibility(8);
        this.s.setVisibility(8);
        this.q.setVisibility(8);
        this.q.setVisibility(8);
        if (((Aweme) this.a).isMeteor()) {
            this.p.setImageResource(R.drawable.__res_0x7f081728);
            this.p.setVisibility(0);
        } else if (C21629519e6.LJJJIL((Aweme) this.a) && PhotosService.LIZIZ.LJJIJL(this.p, aweme)) {
            this.p.setVisibility(0);
        } else if (C21629519e6.LJJIJIL((Aweme) this.a) && !C21629519e6.LJIILL((Aweme) this.a)) {
            this.p.setVisibility(0);
            PhotosService.LIZIZ.LJJJ().setLivePhotoIcon(this.p, aweme);
        } else if (C1073000dv5.LIZJ((Aweme) this.a)) {
            this.p.setImageResource(R.drawable.__res_0x7f08172d);
            this.p.setVisibility(0);
        } else {
            this.p.setVisibility(8);
        }
        if (s2() && this.r != null && this.i != null) {
            View view = this.w;
            if (view != null) {
                view.setVisibility(0);
                this.w.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1275068416, 0}));
            }
            this.r.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.i, R.color.ConstTextInverse));
            Drawable drawable = ContextCompat.getDrawable(this.i, R.drawable.__res_0x7f08172c);
            if (drawable != null) {
                int iDip2Px = (int) UIUtils.dip2Px(this.i, 16.0f);
                drawable.setBounds(0, 0, iDip2Px, iDip2Px);
                this.r.setCompoundDrawables(drawable, null, null, null);
            }
            v2(aweme);
        }
    }
}
