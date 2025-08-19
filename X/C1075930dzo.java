package X;

import Y.AObjectS162S0100000_24;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.text.style.StyleSpan;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.chapter.detailbutton.AbstractSize;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.FeedVideoAbstractSectionPresenter;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.search.videoabstract.VideoAbstractBottomSupportLargeText;
import com.ss.ugc.aweme.ChapterInfo;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0dzo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1075930dzo extends RecyclerView.ViewHolder {
    public final TextView a;
    public final SmartImageView b;
    public final View c;
    public View.OnClickListener d;
    public Aweme e;
    public int f;
    public FeedVideoAbstractSectionPresenter.Companion.SectionStatus g;
    public final AObjectS162S0100000_24 h;
    public final int i;
    public long j;
    public float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public ChapterInfo f2916m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1075930dzo(View itemView) {
        AbstractSize abstractSize;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3jj_res_0x7f0abfdb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ntk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = smartImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4b0_res_0x7f0ac4f8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.f = -2;
        this.g = FeedVideoAbstractSectionPresenter.Companion.SectionStatus.PLAY;
        this.h = new AObjectS162S0100000_24(this, 16);
        this.i = 1;
        this.j = -1L;
        this.k = -1.0f;
        if (VideoAbstractBottomSupportLargeText.LIZ()) {
            C1075940dzp c1075940dzp = AbstractSize.Companion;
            Lazy lazy = SearchTools.LIZ;
            float fLJIIL = SearchTools.LJIIL();
            c1075940dzp.getClass();
            if (fLJIIL <= 1.0f) {
                abstractSize = AbstractSize.NORMAl;
            } else if (fLJIIL > 1.0f && fLJIIL <= 1.15f) {
                abstractSize = AbstractSize.LARGE;
            } else if (fLJIIL > 1.15f) {
                abstractSize = AbstractSize.SUPER_LARGE;
            } else {
                abstractSize = AbstractSize.NORMAl;
            }
            C408770Ftg data = abstractSize.getData();
            textView.setTextSize(0, data.LIZIZ);
            ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
            int i = (int) data.LIZ;
            layoutParams.width = i;
            layoutParams.height = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
        }
    }

    public final void h2(Integer num) {
        FeedVideoAbstractSectionPresenter.Companion.SectionStatus sectionStatus;
        FeedVideoAbstractSectionPresenter.Companion.SectionStatus sectionStatus2;
        int i = this.f;
        if (num != null && num.intValue() == i && (sectionStatus2 = FeedVideoAbstractSectionPresenter.Companion.SectionStatus.LIVE) != this.g) {
            this.g = sectionStatus2;
            this.c.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f081341));
            ChapterInfo chapterInfo = this.f2916m;
            if (chapterInfo != null) {
                i2(chapterInfo, true);
                SmartImageView smartImageView = this.b;
                if (smartImageView != null) {
                    smartImageView.setVisibility(0);
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0815d1);
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                lightenImageRequestBuilderLoad.into(this.b);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_BOTTOM_START);
                lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0z1n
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
            return;
        }
        int i2 = this.f;
        if ((num != null && num.intValue() == i2) || (sectionStatus = FeedVideoAbstractSectionPresenter.Companion.SectionStatus.PLAY) == this.g) {
            return;
        }
        this.g = sectionStatus;
        this.c.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f081340));
        ChapterInfo chapterInfo2 = this.f2916m;
        if (chapterInfo2 == null) {
            return;
        }
        SmartImageView smartImageView2 = this.b;
        if (smartImageView2 != null) {
            smartImageView2.setVisibility(8);
        }
        i2(chapterInfo2, false);
    }

    public final void i2(ChapterInfo chapterInfo, boolean z) {
        boolean z2;
        float f;
        DisplayMetrics displayMetrics;
        String strLIZ = C792870Uwk.LIZ.LIZ(C792870Uwk.LIZJ(chapterInfo.timestamp), false);
        String str = chapterInfo.desc;
        String str2 = chapterInfo.detail;
        if (str != null && str.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        String strRelease = "";
        if (!z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(StringsKt__StringsJVMKt.replace$default(str, "\n", " ", false, 4, (Object) null));
            strRelease = StringBuilderCache.release(sb);
        } else if (str2 != null && str2.length() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(StringsKt__StringsJVMKt.replace$default(str2, "\n", " ", false, 4, (Object) null));
            strRelease = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strLIZ);
        sb3.append(' ');
        sb3.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb3);
        this.a.setLines(this.i);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strRelease2);
        spannableStringBuilder.setSpan(new StyleSpan(0), 0, strLIZ.length(), 33);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(0);
        Rect rect = new Rect();
        rect.top = 0;
        rect.left = 0;
        rect.bottom = 0;
        rect.right = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        shapeDrawable.setBounds(rect);
        spannableStringBuilder.setSpan(new ImageSpan(shapeDrawable), strLIZ.length(), strLIZ.length() + 1, 33);
        View view = this.c;
        int paddingLeft = view.getPaddingLeft();
        int paddingTop = this.c.getPaddingTop();
        if (z) {
            f = 10;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f = 23;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        view.setPadding(paddingLeft, paddingTop, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics)), this.c.getPaddingBottom());
        if (this.n != 0) {
            this.a.getLayoutParams().width = this.n;
        } else {
            this.a.getLayoutParams().width = -1;
        }
        this.a.setText(spannableStringBuilder);
    }
}
