package X;

import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0ke3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1331520ke3 extends AbstractC1331620keD implements InterfaceC1331550ke6 {
    public final String h;
    public final Context i;
    public final DmtTextView j;
    public final TextView k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f3212m;
    public final TextView n;
    public final ImageView o;
    public final TextView p;
    public final DmtTextView q;
    public final FrameLayout r;
    public final C19PN s;

    /* renamed from: t, reason: collision with root package name */
    public final View f3213t;
    public final View u;
    public final C1331530ke4 v;

    public boolean s2() {
        return false;
    }

    public void t2() {
    }

    public void u2(Throwable th) {
    }

    public void v2(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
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
            if (o2("DetailAwemeViewHolderV2", video)) {
                this.c = true;
            } else {
                m2(video.getCover(), "DetailAwemeViewHolderV2", null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1331620keD
    public final void q2() {
        Video video;
        T t2 = this.a;
        if (t2 != 0 && (video = ((Aweme) t2).getVideo()) != null) {
            if (((Aweme) this.a).isMeteor()) {
                m2(video.blurCover, "DetailAwemeViewHolderV2", this.v);
                return;
            }
            if (o2("DetailAwemeViewHolderV2", video)) {
                this.c = true;
            } else if (C2070707x8.LIZ(video.getOptimizedCover())) {
                m2(video.getOptimizedCover(), "DetailAwemeViewHolderV2", this.v);
            } else {
                m2(video.getCover(), "DetailAwemeViewHolderV2", this.v);
            }
        }
    }

    @Override // X.InterfaceC1331550ke6
    public final void LLLLLLJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        DmtTextView dmtTextView = this.q;
        if (dmtTextView != null && dmtTextView.getVisibility() == 0) {
            x2(aweme);
        }
    }

    public final void x2(Aweme data) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        DmtTextView dmtTextView = this.q;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(0);
            AwemeStatistics statistics = data.getStatistics();
            if (statistics != null) {
                long diggCount = statistics.getDiggCount();
                if (s2()) {
                    strLIZ = C1HGI.LIZIZ(diggCount);
                } else {
                    strLIZ = C1HGI.LIZ(diggCount);
                }
                dmtTextView.setText(strLIZ);
                dmtTextView.setContentDescription(this.i.getString(R.string.__res_0x7f116e5c, strLIZ));
            }
        }
    }

    public final void w2(TextView textView, AwemeTextLabelModel awemeTextLabelModel) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(awemeTextLabelModel, "awemeTextLabelModel");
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
    public final void p2(int i, Aweme aweme, boolean z) {
        r2(i, aweme, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0ke4] */
    public C1331520ke3(View itemView, String eventLabel, InterfaceC1477705jg interfaceC1477705jg) {
        C19PN c19pnCreateHotSpotTopWidget;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        this.h = eventLabel;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.i = context;
        this.v = new ImageDisplayListener() { // from class: X.0ke4
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageFailed(Uri uri, Throwable throwable) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onRelease(Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.LIZIZ.v2(uri);
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.LIZIZ.u2(th);
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.LIZIZ.t2();
            }
        };
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS4S0300000_2(this, smartImageView, interfaceC1477705jg, 1));
        smartImageView.setAnimationListener(this.g);
        this.b = smartImageView;
        this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.muy);
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zym);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nkc);
        this.f3212m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nkq);
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mte);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kfk);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kst);
        this.r = frameLayout;
        View view = null;
        if (frameLayout != null) {
            IHotSpotFeedService.Companion.getClass();
            c19pnCreateHotSpotTopWidget = C1331610keC.LIZIZ.createHotSpotTopWidget(frameLayout);
        } else {
            c19pnCreateHotSpotTopWidget = null;
        }
        this.s = c19pnCreateHotSpotTopWidget;
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.oa__res_0x7f0a5ff4);
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        } else {
            dmtTextView = null;
        }
        this.q = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4d__res_0x7f0ac554);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.f3213t = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b9k);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        }
        this.u = view;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ikr);
        this.o = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lkw);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void r2(int i, Aweme aweme, boolean z) {
        DmtTextView dmtTextView;
        Context context;
        bind(aweme, i);
        SmartImageView mCoverView = this.b;
        Intrinsics.checkNotNullExpressionValue(mCoverView, "mCoverView");
        mCoverView.setContentDescription(this.i.getString(R.string.__res_0x7f11b6e4, Integer.valueOf(i + 1)));
        if (aweme == 0) {
            return;
        }
        this.a = aweme;
        if (z) {
            q2();
        }
        DmtTextView dmtTextView2 = this.j;
        int i2 = 8;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(8);
        }
        TextView textView = this.k;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.l;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = this.f3212m;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        TextView textView4 = this.n;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        View view = this.u;
        if (view != null) {
            view.setVisibility(8);
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        TextView textView5 = this.p;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        if (((Aweme) this.a).isMeteor()) {
            ImageView imageView = this.o;
            if (imageView != null) {
                imageView.setVisibility(0);
                imageView.setImageResource(R.drawable.__res_0x7f081728);
            }
        } else if (C21629519e6.LJJJIL((Aweme) this.a)) {
            ImageView imageView2 = this.o;
            if (imageView2 != null) {
                if (PhotosService.LIZIZ.LJJIJL(imageView2, aweme)) {
                    i2 = 0;
                }
                imageView2.setVisibility(i2);
            }
        } else if (C21629519e6.LJJIJIL((Aweme) this.a) && !C21629519e6.LJIILL((Aweme) this.a)) {
            ImageView imageView3 = this.o;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
                PhotosService.LIZIZ.LJJJ().setLivePhotoIcon(imageView3, aweme);
            }
        } else if (C1073000dv5.LIZJ((Aweme) this.a)) {
            ImageView imageView4 = this.o;
            if (imageView4 != null) {
                imageView4.setVisibility(0);
                imageView4.setImageResource(R.drawable.__res_0x7f08172d);
            }
        } else {
            ImageView imageView5 = this.o;
            if (imageView5 != null) {
                imageView5.setVisibility(8);
            }
        }
        if (s2() && (dmtTextView = this.q) != null && (context = dmtTextView.getContext()) != null) {
            View view2 = this.u;
            if (view2 != null) {
                view2.setVisibility(0);
                view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{1275068416, 0}));
            }
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
            Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f08172c);
            if (drawable != null) {
                float f = 16;
                drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                dmtTextView.setCompoundDrawables(drawable, null, null, null);
            }
            x2(aweme);
        }
    }
}
