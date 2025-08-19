package X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.search.visualsearch.adapter.BaseSelectorViewHolder;
import com.ss.android.ugc.aweme.search.visualsearch.ui.roundcorner.RoundCornerLayout;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wn9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837880Wn9 extends BaseSelectorViewHolder {
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public Bitmap i;

    @Override // com.ss.android.ugc.aweme.search.visualsearch.adapter.BaseSelectorViewHolder
    public final String k2() {
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.adapter.BaseSelectorViewHolder
    public final Bitmap j2() {
        return this.i;
    }

    public final ImageView p2() {
        return (ImageView) this.g.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C837880Wn9(View view) {
        super(view, "vision_general");
        Intrinsics.checkNotNullParameter(view, "view");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1027));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 679));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 677));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 678));
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.adapter.BaseSelectorViewHolder
    public final void i2(int i, Integer num) {
        if (num != null && i == num.intValue()) {
            ((RoundCornerLayout) this.h.getValue()).setStrokeWidth(UIUtils.dip2Px(this.itemView.getContext(), 2.4f));
        } else {
            ((RoundCornerLayout) this.h.getValue()).setStrokeWidth(0.0f);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.adapter.BaseSelectorViewHolder
    public final void h2(C837910WnC data, int i, Integer num) {
        boolean z;
        MutableLiveData<Bitmap> mutableLiveData;
        Bitmap value;
        float f;
        Intrinsics.checkNotNullParameter(data, "data");
        RectF rectF = data.LIZ;
        if (rectF != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int dimensionPixelSize = this.itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a22) * 2;
            VisualSearchResultViewModel visualSearchResultViewModel = (VisualSearchResultViewModel) this.f.getValue();
            if (visualSearchResultViewModel != null && (mutableLiveData = visualSearchResultViewModel.b) != null && (value = mutableLiveData.getValue()) != null) {
                float f2 = rectF.left;
                if (f2 < 0.0f) {
                    f2 = 0.0f;
                }
                float f3 = rectF.top;
                if (f3 < 0.0f) {
                    f3 = 0.0f;
                }
                float f4 = rectF.right;
                float f5 = 1.0f;
                if (f4 > 1.0f) {
                    f4 = 1.0f;
                }
                float f6 = rectF.bottom;
                if (f6 > 1.0f) {
                    f6 = 1.0f;
                }
                rectF.set(new RectF(f2, f3, f4, f6));
                RectF rectF2 = new RectF(rectF.left * value.getWidth(), rectF.top * value.getHeight(), rectF.right * value.getWidth(), rectF.bottom * value.getHeight());
                try {
                    float fWidth = rectF2.width();
                    float fHeight = rectF2.height();
                    if (fWidth <= 0.0f) {
                        f = 1.0f;
                    } else {
                        f = (dimensionPixelSize * 1.0f) / fWidth;
                    }
                    if (fHeight > 0.0f) {
                        f5 = (dimensionPixelSize * 1.0f) / fHeight;
                    }
                    if (f > f5) {
                        f = f5;
                    }
                    Bitmap bitmapLJI = C1218180hhF.LJI(value, rectF2, f);
                    if (bitmapLJI != null) {
                        p2().setImageBitmap(bitmapLJI);
                        this.i = bitmapLJI;
                        Bitmap bitmapLIZ = C1218180hhF.LIZ(this.itemView.getContext(), bitmapLJI, 20.0f);
                        if (bitmapLIZ != null) {
                            p2().setBackground(new BitmapDrawable(bitmapLIZ));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.ada.vis33", "set3img", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error in VisualSearchSelectorAdapter.bind; realRectF = ");
                    sb.append(rectF2);
                    sb.append("; bm.width = ");
                    sb.append(value.getWidth());
                    sb.append("; bm.height = ");
                    sb.append(value.getHeight());
                    C1181120gjT.LIZJ("VisualSearchALog", StringBuilderCache.release(sb), e);
                }
            }
        } else {
            C1194990h5q c1194990h5q = data.LIZIZ;
            if (c1194990h5q != null) {
                final String strLIZJ = c1194990h5q.LIZJ();
                p2().setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F2161823")));
                p2().setImageBitmap(null);
                if (strLIZJ != null && strLIZJ.length() != 0) {
                    p2().setTag(strLIZJ);
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZJ);
                    lightenImageRequestBuilderLoad.with(this.itemView.getContext());
                    lightenImageRequestBuilderLoad.callerId("search");
                    lightenImageRequestBuilderLoad.LJIIZILJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F2161823"));
                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0WnA
                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th) {
                            this.a.p2().setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F2161823")));
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) throws Resources.NotFoundException {
                            if (bitmap != null && !bitmap.isRecycled()) {
                                if (Intrinsics.areEqual(this.a.p2().getTag(), strLIZJ)) {
                                    this.a.itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a22);
                                    this.a.p2().setImageBitmap(bitmap);
                                    C837880Wn9 c837880Wn9 = this.a;
                                    c837880Wn9.i = bitmap;
                                    Bitmap bitmapLIZ2 = C1218180hhF.LIZ(c837880Wn9.itemView.getContext(), bitmap, 20.0f);
                                    if (bitmapLIZ2 != null) {
                                        this.a.p2().setBackground(new BitmapDrawable(bitmapLIZ2));
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            this.a.p2().setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F2161823")));
                        }
                    });
                }
            }
        }
        if (num != null && i == num.intValue()) {
            ((RoundCornerLayout) this.h.getValue()).setStrokeWidth(UIUtils.dip2Px(this.itemView.getContext(), 2.4f));
        } else {
            ((RoundCornerLayout) this.h.getValue()).setStrokeWidth(0.0f);
        }
    }
}
